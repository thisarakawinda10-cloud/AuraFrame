package com.example.decorations

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

internal const val TWO_PI = (2.0 * PI).toFloat()

internal fun DrawScope.renderAuraGroupA(
  style: AuraStyle,
  phase: Float,
  avatarRadius: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
  scratchPath: Path,
) {
  when (style) {
    AuraStyle.PRISM_HALO ->
      drawPrismHalo(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    AuraStyle.CYBER_CIRCUIT ->
      drawCyberCircuit(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    AuraStyle.SAKURA_DRIFT ->
      drawSakuraDrift(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness, scratchPath)
    AuraStyle.SOLAR_FLARE ->
      drawSolarFlare(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness, scratchPath)
    AuraStyle.FROSTBITE_CRYSTAL ->
      drawFrostbiteCrystal(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    AuraStyle.NEON_GLITCH ->
      drawNeonGlitch(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    AuraStyle.GALAXY_VORTEX ->
      drawGalaxyVortex(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    AuraStyle.LIGHTNING_SURGE ->
      drawLightningSurge(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness, scratchPath)
    AuraStyle.PIXEL_ARCADE ->
      drawPixelArcade(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    AuraStyle.EMERALD_MATRIX ->
      drawEmeraldMatrix(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    else -> Unit
  }
}

private fun DrawScope.drawPrismHalo(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  val strokeW = r * 0.085f * thickness
  val ringR = r * 1.08f
  drawCircle(
    brush =
      Brush.radialGradient(
        colors = listOf(primary.copy(alpha = 0.35f * intensity), Color.Transparent),
        center = center,
        radius = r * 1.38f,
      ),
    radius = r * 1.38f,
  )
  rotate(degrees = phase * 360f, pivot = center) {
    drawCircle(
      brush =
        Brush.sweepGradient(
          colors = listOf(primary, secondary, tertiary, primary),
          center = center,
        ),
      radius = ringR,
      style = Stroke(width = strokeW),
    )
  }
  // Orbiting prism lens flares
  for (i in 0 until 4) {
    val angle = phase * TWO_PI + i * (TWO_PI / 4f)
    val orbPos = Offset(center.x + cos(angle) * ringR, center.y + sin(angle) * ringR)
    val pulse = 0.65f + 0.35f * sin(phase * TWO_PI * 2f + i)
    val flareR = strokeW * 1.4f * pulse * intensity
    drawCircle(
      brush = Brush.radialGradient(listOf(Color.White, primary.copy(alpha = 0.4f), Color.Transparent), orbPos, flareR * 2f),
      radius = flareR * 2f,
      center = orbPos,
    )
    drawCircle(color = Color.White, radius = flareR * 0.42f, center = orbPos)
  }
}

private fun DrawScope.drawCyberCircuit(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  val ringInner = r * 1.06f
  val ringOuter = r * 1.18f
  val strokeBase = r * 0.045f * thickness

  // Segmented outer HUD arc (clockwise)
  for (i in 0 until 6) {
    val start = phase * 360f + i * 60f
    drawArc(
      color = if (i % 2 == 0) primary else secondary,
      startAngle = start,
      sweepAngle = 36f,
      useCenter = false,
      topLeft = Offset(center.x - ringOuter, center.y - ringOuter),
      size = Size(ringOuter * 2f, ringOuter * 2f),
      style = Stroke(width = strokeBase, cap = StrokeCap.Butt),
    )
  }

  // Counter-rotating inner trace
  for (i in 0 until 4) {
    val start = -phase * 360f * 1.5f + i * 90f
    drawArc(
      color = tertiary.copy(alpha = 0.85f),
      startAngle = start,
      sweepAngle = 54f,
      useCenter = false,
      topLeft = Offset(center.x - ringInner, center.y - ringInner),
      size = Size(ringInner * 2f, ringInner * 2f),
      style = Stroke(width = strokeBase * 0.75f, cap = StrokeCap.Round),
    )
  }

  // Data nodes snapping around the outer circuit
  for (i in 0 until 3) {
    val angle = phase * TWO_PI * 2f + i * (TWO_PI / 3f)
    val nodePos = Offset(center.x + cos(angle) * ringOuter, center.y + sin(angle) * ringOuter)
    drawCircle(
      color = primary.copy(alpha = 0.35f * intensity),
      radius = strokeBase * 2.1f,
      center = nodePos,
    )
    drawCircle(color = Color.White, radius = strokeBase * 0.7f, center = nodePos)
  }
}

private fun DrawScope.drawSakuraDrift(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
  path: Path,
) {
  val ringR = r * 1.07f
  val strokeW = r * 0.06f * thickness
  drawCircle(
    brush =
      Brush.sweepGradient(
        listOf(primary, secondary, tertiary.copy(alpha = 0.7f), primary),
        center = center,
      ),
    radius = ringR,
    style = Stroke(width = strokeW),
  )

  val petalCount = 7
  for (i in 0 until petalCount) {
    val baseAngle = phase * TWO_PI + i * (TWO_PI / petalCount)
    val wobble = sin(phase * TWO_PI * 2f + i * 1.7f) * r * 0.08f
    val orbitR = r * (1.13f + 0.05f * (i % 2)) + wobble
    val px = center.x + cos(baseAngle) * orbitR
    val py = center.y + sin(baseAngle) * orbitR
    val petalSize = r * (0.11f + 0.025f * (i % 3)) * intensity
    val spin = phase * 360f * 2f + i * 52f

    rotate(degrees = spin, pivot = Offset(px, py)) {
      for (p in 0 until 5) {
        val pAngle = p * 72f
        rotate(degrees = pAngle, pivot = Offset(px, py)) {
          path.reset()
          path.moveTo(px, py)
          path.cubicTo(
            px - petalSize * 0.45f,
            py - petalSize * 0.6f,
            px + petalSize * 0.45f,
            py - petalSize * 0.6f,
            px,
            py - petalSize,
          )
          path.close()
          drawPath(
            path = path,
            color = if (p % 2 == 0) primary.copy(alpha = 0.92f) else secondary.copy(alpha = 0.9f),
          )
        }
      }
      drawCircle(color = tertiary, radius = petalSize * 0.18f, center = Offset(px, py))
    }
  }
}

private fun DrawScope.drawSolarFlare(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
  path: Path,
) {
  val baseR = r * 1.05f
  val segments = 64
  path.reset()
  for (i in 0..segments) {
    val theta = (i.toFloat() / segments) * TWO_PI
    val wave1 = sin(theta * 7f - phase * TWO_PI * 2f) * r * 0.065f * intensity
    val wave2 = cos(theta * 11f + phase * TWO_PI * 3f) * r * 0.04f * intensity
    val rad = baseR + r * 0.06f * thickness + wave1 + wave2
    val x = center.x + cos(theta) * rad
    val y = center.y + sin(theta) * rad
    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
  }
  path.close()

  drawPath(
    path = path,
    brush =
      Brush.radialGradient(
        0.0f to Color.Transparent,
        0.74f to Color.Transparent,
        0.86f to primary.copy(alpha = 0.72f * intensity),
        0.95f to secondary.copy(alpha = 0.55f * intensity),
        1.0f to Color.Transparent,
        center = center,
        radius = r * 1.38f,
      ),
    style = Stroke(width = r * 0.16f * thickness),
  )

  drawCircle(
    brush = Brush.sweepGradient(listOf(secondary, primary, tertiary, secondary), center),
    radius = baseR,
    style = Stroke(width = r * 0.07f * thickness),
  )

  // Rising glowing embers
  for (i in 0 until 8) {
    val life = (phase + i * 0.125f) % 1f
    val angle = i * (TWO_PI / 8f) + sin(life * TWO_PI) * 0.18f
    val dist = r * (1.04f + life * 0.30f * intensity)
    val pos = Offset(center.x + cos(angle) * dist, center.y + sin(angle) * dist)
    val alpha = (1f - life).coerceIn(0f, 1f)
    drawCircle(
      color = secondary.copy(alpha = alpha),
      radius = r * 0.035f * (1f - life * 0.5f),
      center = pos,
    )
  }
}

private fun DrawScope.drawFrostbiteCrystal(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  val ringR = r * 1.07f
  drawCircle(
    brush = Brush.radialGradient(listOf(primary.copy(alpha = 0.3f * intensity), Color.Transparent), center, r * 1.36f),
    radius = r * 1.36f,
  )
  drawCircle(
    brush = Brush.sweepGradient(listOf(primary, secondary, tertiary, primary), center),
    radius = ringR,
    style = Stroke(width = r * 0.065f * thickness),
  )

  // 6 orbiting snowflake crystals
  val count = 6
  for (i in 0 until count) {
    val angle = phase * TWO_PI + i * (TWO_PI / count)
    val dist = r * 1.15f
    val cx = center.x + cos(angle) * dist
    val cy = center.y + sin(angle) * dist
    val crystalR = r * 0.095f * intensity
    rotate(degrees = phase * 360f + i * 30f, pivot = Offset(cx, cy)) {
      for (arm in 0 until 3) {
        val armRad = arm * (PI.toFloat() / 3f)
        val dx = cos(armRad) * crystalR
        val dy = sin(armRad) * crystalR
        drawLine(
          color = secondary,
          start = Offset(cx - dx, cy - dy),
          end = Offset(cx + dx, cy + dy),
          strokeWidth = r * 0.022f * thickness,
          cap = StrokeCap.Round,
        )
      }
      drawCircle(color = Color.White, radius = crystalR * 0.25f, center = Offset(cx, cy))
    }
  }
}

private fun DrawScope.drawNeonGlitch(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  val ringR = r * 1.08f
  val strokeW = r * 0.065f * thickness
  val glitchPulse = sin(phase * TWO_PI * 6f)
  val offsetMag = if (glitchPulse > 0.55f) r * 0.045f * intensity else r * 0.015f

  // Chromatic RGB split rings
  drawCircle(
    color = secondary.copy(alpha = 0.85f),
    radius = ringR,
    center = Offset(center.x - offsetMag, center.y + offsetMag * 0.4f),
    style = Stroke(width = strokeW),
  )
  drawCircle(
    color = primary.copy(alpha = 0.9f),
    radius = ringR,
    center = Offset(center.x + offsetMag, center.y - offsetMag * 0.4f),
    style = Stroke(width = strokeW),
  )
  drawCircle(
    color = tertiary.copy(alpha = 0.7f),
    radius = ringR,
    center = center,
    style = Stroke(width = strokeW * 0.6f),
  )

  // Glitch scan bars around perimeter
  for (i in 0 until 4) {
    val t = (phase * 3f + i * 0.27f) % 1f
    val yOff = (t - 0.5f) * r * 2.1f
    val barW = r * (0.28f + 0.18f * sin(phase * TWO_PI * 4f + i))
    val xDir = if (i % 2 == 0) 1f else -1f
    val startX = center.x + xDir * (r * 0.85f)
    drawLine(
      color = if (i % 2 == 0) primary else secondary,
      start = Offset(startX - barW * 0.5f, center.y + yOff),
      end = Offset(startX + barW * 0.5f, center.y + yOff),
      strokeWidth = r * 0.03f * thickness,
      cap = StrokeCap.Square,
    )
  }
}

private fun DrawScope.drawGalaxyVortex(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  // Deep nebula glow
  drawCircle(
    brush = Brush.radialGradient(listOf(primary.copy(alpha = 0.45f * intensity), Color.Transparent), center, r * 1.4f),
    radius = r * 1.4f,
  )

  // Two spiral arms as tapered sweeping arcs
  for (arm in 0 until 2) {
    val baseDeg = phase * 360f + arm * 180f
    for (step in 0 until 5) {
      val frac = step / 5f
      val arcR = r * (1.04f + frac * 0.16f)
      drawArc(
        color = (if (arm == 0) primary else secondary).copy(alpha = (1f - frac * 0.65f) * 0.9f),
        startAngle = baseDeg + step * 24f,
        sweepAngle = 72f,
        useCenter = false,
        topLeft = Offset(center.x - arcR, center.y - arcR),
        size = Size(arcR * 2f, arcR * 2f),
        style = Stroke(width = r * (0.055f - frac * 0.025f) * thickness, cap = StrokeCap.Round),
      )
    }
  }

  // Twinkling starfield
  for (i in 0 until 10) {
    val angle = i * (TWO_PI / 10f) + phase * TWO_PI * 0.5f
    val dist = r * (1.09f + (i % 3) * 0.08f)
    val twinkle = 0.4f + 0.6f * ((sin(phase * TWO_PI * 3f + i * 1.9f) + 1f) * 0.5f)
    val pos = Offset(center.x + cos(angle) * dist, center.y + sin(angle) * dist)
    drawCircle(
      color = (if (i % 2 == 0) Color.White else tertiary).copy(alpha = twinkle),
      radius = r * 0.028f * twinkle * intensity,
      center = pos,
    )
  }
}

private fun DrawScope.drawLightningSurge(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
  path: Path,
) {
  val ringR = r * 1.07f
  drawCircle(
    color = primary.copy(alpha = 0.55f),
    radius = ringR,
    style = Stroke(width = r * 0.045f * thickness),
  )

  // 3 jagged electric arc segments around perimeter
  val boltCount = 3
  val tick = (phase * 12f).toInt()
  for (b in 0 until boltCount) {
    val startAngle = phase * TWO_PI + b * (TWO_PI / boltCount)
    val span = 0.85f
    val steps = 8
    path.reset()
    for (s in 0..steps) {
      val f = s.toFloat() / steps
      val a = startAngle + f * span
      val jitter =
        if (s == 0 || s == steps) 0f
        else sin((s * 19 + b * 7 + tick * 13).toFloat()) * r * 0.11f * intensity
      val rad = ringR + r * 0.04f + jitter
      val x = center.x + cos(a) * rad
      val y = center.y + sin(a) * rad
      if (s == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    drawPath(
      path = path,
      color = tertiary.copy(alpha = 0.55f),
      style = Stroke(width = r * 0.075f * thickness, cap = StrokeCap.Round),
    )
    drawPath(
      path = path,
      color = secondary,
      style = Stroke(width = r * 0.028f * thickness, cap = StrokeCap.Round),
    )
  }
}

private fun DrawScope.drawPixelArcade(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  val blockCount = 24
  val orbitR = r * 1.12f
  val blockSize = r * 0.085f * thickness
  val activeHead = ((phase * blockCount).toInt()) % blockCount

  for (i in 0 until blockCount) {
    val angle = (i.toFloat() / blockCount) * TWO_PI
    val bx = center.x + cos(angle) * orbitR - blockSize * 0.5f
    val by = center.y + sin(angle) * orbitR - blockSize * 0.5f
    val distFromHead = (activeHead - i + blockCount) % blockCount
    val color =
      when {
        distFromHead == 0 -> Color.White
        distFromHead in 1..3 -> secondary
        distFromHead in 4..7 -> primary
        else -> tertiary.copy(alpha = 0.35f)
      }
    drawRect(
      color = color,
      topLeft = Offset(bx, by),
      size = Size(blockSize, blockSize),
    )
  }

  // Retro 8-bit plus sparkles
  for (s in 0 until 4) {
    val a = phase * TWO_PI * 0.5f + s * (TWO_PI / 4f)
    val d = r * 1.25f
    val px = center.x + cos(a) * d
    val py = center.y + sin(a) * d
    val u = r * 0.03f * intensity
    drawRect(color = secondary, topLeft = Offset(px - u * 1.5f, py - u * 0.5f), size = Size(u * 3f, u))
    drawRect(color = secondary, topLeft = Offset(px - u * 0.5f, py - u * 1.5f), size = Size(u, u * 3f))
  }
}

private fun DrawScope.drawEmeraldMatrix(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  val tickCount = 36
  val innerR = r * 1.04f
  val sweepHead = phase * tickCount

  for (i in 0 until tickCount) {
    val angle = (i.toFloat() / tickCount) * TWO_PI
    val delta = ((sweepHead - i + tickCount) % tickCount) / tickCount.toFloat()
    val alpha = (1f - delta).coerceIn(0.18f, 1f)
    val len = r * (0.07f + (if (i % 3 == 0) 0.07f else 0.02f) * intensity)
    val start = Offset(center.x + cos(angle) * innerR, center.y + sin(angle) * innerR)
    val end = Offset(center.x + cos(angle) * (innerR + len), center.y + sin(angle) * (innerR + len))
    drawLine(
      color = if (delta < 0.08f) secondary else primary.copy(alpha = alpha),
      start = start,
      end = end,
      strokeWidth = r * 0.028f * thickness,
      cap = StrokeCap.Round,
    )
  }

  // Outer faint phosphor halo
  drawCircle(
    color = tertiary.copy(alpha = 0.4f),
    radius = r * 1.19f,
    style = Stroke(width = r * 0.02f * thickness),
  )
}
