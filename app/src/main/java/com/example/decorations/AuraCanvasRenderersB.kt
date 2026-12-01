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
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

internal fun DrawScope.renderAuraGroupB(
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
    AuraStyle.GOLDEN_LAUREL ->
      drawGoldenLaurel(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness, scratchPath)
    AuraStyle.BUBBLEGUM_POP ->
      drawBubblegumPop(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    AuraStyle.VOID_ECLIPSE ->
      drawVoidEclipse(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    AuraStyle.AURORA_RIBBON ->
      drawAuroraRibbon(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness, scratchPath)
    AuraStyle.HEARTWAVE_PULSE ->
      drawHeartwavePulse(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness, scratchPath)
    AuraStyle.SYNTHWAVE_HORIZON ->
      drawSynthwaveHorizon(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    AuraStyle.FIREFLY_MEADOW ->
      drawFireflyMeadow(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    AuraStyle.AUDIO_EQUALIZER ->
      drawAudioEqualizer(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    AuraStyle.LIQUID_MERCURY ->
      drawLiquidMercury(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness, scratchPath)
    AuraStyle.METEOR_SHOWER ->
      drawMeteorShower(phase, avatarRadius, primary, secondary, tertiary, intensity, thickness)
    else -> Unit
  }
}

private fun DrawScope.drawGoldenLaurel(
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
  rotate(degrees = phase * 360f, pivot = center) {
    drawCircle(
      brush = Brush.sweepGradient(listOf(primary, secondary, tertiary, secondary, primary), center),
      radius = ringR,
      style = Stroke(width = r * 0.065f * thickness),
    )
  }

  // Symmetrical laurel leaves left & right
  val leafCount = 6
  for (side in listOf(-1f, 1f)) {
    for (i in 0 until leafCount) {
      val t = i.toFloat() / (leafCount - 1)
      val baseDeg = if (side > 0) -60f + t * 120f else 120f + t * 120f
      val rad = Math.toRadians(baseDeg.toDouble()).toFloat()
      val sway = sin(phase * TWO_PI * 2f + i * 0.8f) * 4f
      val lx = center.x + cos(rad) * r * 1.15f
      val ly = center.y + sin(rad) * r * 1.15f
      val leafLen = r * 0.13f * intensity

      rotate(degrees = baseDeg + 90f + sway, pivot = Offset(lx, ly)) {
        path.reset()
        path.moveTo(lx, ly + leafLen * 0.4f)
        path.quadraticTo(lx - leafLen * 0.45f, ly, lx, ly - leafLen * 0.6f)
        path.quadraticTo(lx + leafLen * 0.45f, ly, lx, ly + leafLen * 0.4f)
        path.close()
        drawPath(path = path, color = if (i % 2 == 0) secondary else primary)
      }
    }
  }

  // Shimmering gold motes
  for (i in 0 until 5) {
    val a = phase * TWO_PI + i * (TWO_PI / 5f)
    val pos = Offset(center.x + cos(a) * r * 1.24f, center.y + sin(a) * r * 1.24f)
    drawCircle(color = secondary.copy(alpha = 0.85f), radius = r * 0.022f * intensity, center = pos)
  }
}

private fun DrawScope.drawBubblegumPop(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  drawCircle(
    brush = Brush.sweepGradient(listOf(primary, secondary, tertiary, primary), center),
    radius = r * 1.07f,
    style = Stroke(width = r * 0.06f * thickness),
  )

  val bubbles = 8
  for (i in 0 until bubbles) {
    val angle = phase * TWO_PI + i * (TWO_PI / bubbles)
    val bounce = sin(phase * TWO_PI * 3f + i * 1.3f) * r * 0.05f
    val dist = r * 1.14f + bounce
    val bx = center.x + cos(angle) * dist
    val by = center.y + sin(angle) * dist
    val bRadius = r * (0.065f + (i % 3) * 0.025f) * intensity
    val bubbleColor = when (i % 3) {
      0 -> primary
      1 -> secondary
      else -> tertiary
    }

    drawCircle(
      color = bubbleColor.copy(alpha = 0.42f),
      radius = bRadius,
      center = Offset(bx, by),
    )
    drawCircle(
      color = bubbleColor.copy(alpha = 0.9f),
      radius = bRadius,
      center = Offset(bx, by),
      style = Stroke(width = r * 0.015f),
    )
    // Glossy specular dot
    drawCircle(
      color = Color.White.copy(alpha = 0.85f),
      radius = bRadius * 0.28f,
      center = Offset(bx - bRadius * 0.3f, by - bRadius * 0.3f),
    )
  }
}

private fun DrawScope.drawVoidEclipse(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  // Gravitational shockwaves expanding & fading
  for (w in 0 until 2) {
    val t = (phase + w * 0.5f) % 1f
    val waveR = r * (1.03f + t * 0.30f * intensity)
    drawCircle(
      color = tertiary.copy(alpha = (1f - t) * 0.65f),
      radius = waveR,
      style = Stroke(width = r * 0.025f * (1f - t * 0.5f)),
    )
  }

  // Deep void accretion corona (ring-only so avatar stays clear)
  drawCircle(
    brush = Brush.radialGradient(
      0.0f to Color.Transparent,
      0.72f to Color.Transparent,
      0.83f to primary.copy(alpha = 0.65f * intensity),
      0.92f to secondary.copy(alpha = 0.45f * intensity),
      1.0f to Color.Transparent,
      center = center,
      radius = r * 1.32f,
    ),
    radius = r * 1.32f,
  )

  rotate(degrees = -phase * 360f, pivot = center) {
    drawCircle(
      brush = Brush.sweepGradient(listOf(secondary, primary, tertiary, primary, secondary), center),
      radius = r * 1.07f,
      style = Stroke(width = r * 0.075f * thickness),
    )
  }
}

private fun DrawScope.drawAuroraRibbon(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
  path: Path,
) {
  val ribbonColors = listOf(primary, secondary, tertiary)
  for (layer in 0 until 3) {
    path.reset()
    val segs = 60
    val freq = 3f + layer
    val dir = if (layer % 2 == 0) 1f else -1f
    for (i in 0..segs) {
      val theta = (i.toFloat() / segs) * TWO_PI
      val offset = sin(theta * freq + phase * TWO_PI * dir + layer * 1.4f) * r * 0.075f * intensity
      val rad = r * (1.08f + layer * 0.03f) + offset
      val x = center.x + cos(theta) * rad
      val y = center.y + sin(theta) * rad
      if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(
      path = path,
      color = ribbonColors[layer].copy(alpha = 0.68f),
      style = Stroke(width = r * 0.048f * thickness),
    )
  }
}

private fun DrawScope.drawHeartwavePulse(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
  path: Path,
) {
  val beat = abs(sin(phase * TWO_PI * 2f))
  val pulseR = r * (1.06f + beat * 0.06f * intensity)
  drawCircle(
    color = primary.copy(alpha = 0.85f),
    radius = pulseR,
    style = Stroke(width = r * 0.06f * thickness),
  )

  // Expanding sonar pulse
  val sonarT = (phase * 2f) % 1f
  drawCircle(
    color = secondary.copy(alpha = (1f - sonarT) * 0.7f),
    radius = r * (1.05f + sonarT * 0.25f * intensity),
    style = Stroke(width = r * 0.025f),
  )

  // Floating mini hearts
  for (i in 0 until 4) {
    val angle = phase * TWO_PI + i * (TWO_PI / 4f)
    val hx = center.x + cos(angle) * r * 1.18f
    val hy = center.y + sin(angle) * r * 1.18f
    val hs = r * 0.075f * intensity
    path.reset()
    path.moveTo(hx, hy + hs * 0.45f)
    path.cubicTo(hx - hs, hy - hs * 0.1f, hx - hs * 0.55f, hy - hs * 0.85f, hx, hy - hs * 0.25f)
    path.cubicTo(hx + hs * 0.55f, hy - hs * 0.85f, hx + hs, hy - hs * 0.1f, hx, hy + hs * 0.45f)
    path.close()
    drawPath(path = path, color = if (i % 2 == 0) primary else tertiary)
  }
}

private fun DrawScope.drawSynthwaveHorizon(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  val ringR = r * 1.09f
  drawCircle(
    brush = Brush.verticalGradient(listOf(secondary, primary, tertiary)),
    radius = ringR,
    style = Stroke(width = r * 0.085f * thickness),
  )

  // Laser outrunner sparks
  for (i in 0 until 2) {
    val a = phase * TWO_PI + i * Math.PI.toFloat()
    val pos = Offset(center.x + cos(a) * ringR, center.y + sin(a) * ringR)
    drawCircle(color = tertiary.copy(alpha = 0.45f * intensity), radius = r * 0.11f, center = pos)
    drawCircle(color = Color.White, radius = r * 0.035f, center = pos)
  }

  // Retro horizontal scan bars below center
  for (bar in 0 until 3) {
    val t = (phase * 2f + bar * 0.33f) % 1f
    val y = center.y + r * (0.4f + t * 0.72f)
    val halfW = r * (0.9f - t * 0.45f)
    drawLine(
      color = tertiary.copy(alpha = (1f - t) * 0.7f),
      start = Offset(center.x - halfW, y),
      end = Offset(center.x + halfW, y),
      strokeWidth = r * 0.022f * thickness,
      cap = StrokeCap.Round,
    )
  }
}

private fun DrawScope.drawFireflyMeadow(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  drawCircle(
    brush = Brush.sweepGradient(listOf(secondary, primary, secondary), center),
    radius = r * 1.06f,
    style = Stroke(width = r * 0.05f * thickness),
  )

  for (i in 0 until 9) {
    val a = phase * TWO_PI * (if (i % 2 == 0) 1f else -0.7f) + i * 0.72f
    val wander = sin(phase * TWO_PI * 3f + i * 2.1f) * r * 0.09f
    val dist = r * 1.15f + wander
    val pos = Offset(center.x + cos(a) * dist, center.y + sin(a) * dist)
    val glow = (sin(phase * TWO_PI * 2f + i * 1.5f) + 1f) * 0.5f
    val glowR = r * (0.06f + 0.05f * glow) * intensity
    drawCircle(
      brush = Brush.radialGradient(listOf(tertiary.copy(alpha = 0.9f * glow), primary.copy(alpha = 0.3f), Color.Transparent), pos, glowR * 1.8f),
      radius = glowR * 1.8f,
      center = pos,
    )
    drawCircle(color = tertiary, radius = glowR * 0.35f, center = pos)
  }
}

private fun DrawScope.drawAudioEqualizer(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  val bars = 32
  val baseR = r * 1.04f
  for (i in 0 until bars) {
    val angle = (i.toFloat() / bars) * TWO_PI
    val waveA = abs(sin(phase * TWO_PI * 3f + i * 0.45f))
    val waveB = abs(cos(phase * TWO_PI * 2f - i * 0.25f))
    val amp = (0.3f + 0.7f * ((waveA + waveB) * 0.5f)) * intensity
    val barLen = r * 0.20f * amp
    val start = Offset(center.x + cos(angle) * baseR, center.y + sin(angle) * baseR)
    val end = Offset(center.x + cos(angle) * (baseR + barLen), center.y + sin(angle) * (baseR + barLen))
    val barColor = when {
      amp > 0.78f -> secondary
      amp > 0.5f -> primary
      else -> tertiary
    }
    drawLine(
      color = barColor,
      start = start,
      end = end,
      strokeWidth = r * 0.042f * thickness,
      cap = StrokeCap.Round,
    )
  }
}

private fun DrawScope.drawLiquidMercury(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
  path: Path,
) {
  val segs = 72
  path.reset()
  for (i in 0..segs) {
    val theta = (i.toFloat() / segs) * TWO_PI
    val h1 = sin(theta * 3f + phase * TWO_PI) * r * 0.055f * intensity
    val h2 = cos(theta * 5f - phase * TWO_PI * 2f) * r * 0.035f * intensity
    val rad = r * 1.09f + h1 + h2
    val x = center.x + cos(theta) * rad
    val y = center.y + sin(theta) * rad
    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
  }
  path.close()

  rotate(degrees = phase * 360f, pivot = center) {
    drawPath(
      path = path,
      brush = Brush.sweepGradient(listOf(primary, secondary, tertiary, primary), center),
      style = Stroke(width = r * 0.085f * thickness),
    )
  }
  drawPath(
    path = path,
    color = Color.White.copy(alpha = 0.45f),
    style = Stroke(width = r * 0.02f * thickness),
  )
}

private fun DrawScope.drawMeteorShower(
  phase: Float,
  r: Float,
  primary: Color,
  secondary: Color,
  tertiary: Color,
  intensity: Float,
  thickness: Float,
) {
  drawCircle(
    brush = Brush.sweepGradient(listOf(primary, tertiary, primary), center),
    radius = r * 1.06f,
    style = Stroke(width = r * 0.045f * thickness),
  )

  // 4 diagonal streaking comets
  for (m in 0 until 4) {
    val t = (phase * 1.5f + m * 0.25f) % 1f
    val laneOffset = (m - 1.5f) * r * 0.58f
    val travel = (t - 0.5f) * r * 2.5f
    val head = Offset(center.x + travel + laneOffset * 0.4f, center.y + travel - laneOffset * 0.4f)
    val tail = Offset(head.x - r * 0.42f * intensity, head.y - r * 0.42f * intensity)
    val alpha = sin(t * Math.PI.toFloat()).coerceIn(0f, 1f)

    drawLine(
      brush = Brush.linearGradient(
        colors = listOf(Color.Transparent, (if (m % 2 == 0) primary else tertiary).copy(alpha = alpha), secondary.copy(alpha = alpha)),
        start = tail,
        end = head,
      ),
      start = tail,
      end = head,
      strokeWidth = r * 0.038f * thickness,
      cap = StrokeCap.Round,
    )
    drawCircle(color = Color.White.copy(alpha = alpha), radius = r * 0.032f * intensity, center = head)
  }
}
