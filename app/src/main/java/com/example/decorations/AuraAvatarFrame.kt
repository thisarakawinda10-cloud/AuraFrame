package com.example.decorations

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun AuraAvatarFrame(
  preset: AuraPreset,
  modifier: Modifier = Modifier,
  avatarSize: Dp = 88.dp,
  config: AuraConfig = AuraConfig(),
  presenceStatus: PresenceStatus? = null,
  statusCutoutColor: Color = MaterialTheme.colorScheme.surface,
  isPlaying: Boolean = true,
  avatarContent: @Composable BoxScope.() -> Unit,
) {
  val durationMs = (3200f / config.speedMultiplier.coerceIn(0.3f, 3.0f)).toInt().coerceAtLeast(800)
  val infiniteTransition = rememberInfiniteTransition(label = "aura_${preset.style.name}")
  val animatedPhase by
    infiniteTransition.animateFloat(
      initialValue = 0f,
      targetValue = 1f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(durationMillis = durationMs, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "phase",
    )

  val phase = if (isPlaying) animatedPhase else 0.18f
  val scratchPath = remember { Path() }
  val primary = config.accentOverride ?: preset.primaryColor
  val secondary =
    if (config.accentOverride != null) config.accentOverride.copy(alpha = 0.85f)
    else preset.secondaryColor
  val tertiary = preset.tertiaryColor

  // Total outer frame leaves ~36% breathing space for particles & flares
  val outerSize = avatarSize * 1.42f

  Box(
    modifier = modifier.size(outerSize),
    contentAlignment = Alignment.Center,
  ) {
    Box(
      modifier = Modifier.size(avatarSize).clip(CircleShape),
      contentAlignment = Alignment.Center,
      content = avatarContent,
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
      val avatarRadius = (avatarSize.toPx() * 0.5f)
      when (preset.style) {
        AuraStyle.PRISM_HALO,
        AuraStyle.CYBER_CIRCUIT,
        AuraStyle.SAKURA_DRIFT,
        AuraStyle.SOLAR_FLARE,
        AuraStyle.FROSTBITE_CRYSTAL,
        AuraStyle.NEON_GLITCH,
        AuraStyle.GALAXY_VORTEX,
        AuraStyle.LIGHTNING_SURGE,
        AuraStyle.PIXEL_ARCADE,
        AuraStyle.EMERALD_MATRIX ->
          renderAuraGroupA(
            style = preset.style,
            phase = phase,
            avatarRadius = avatarRadius,
            primary = primary,
            secondary = secondary,
            tertiary = tertiary,
            intensity = config.intensity,
            thickness = config.ringThicknessMultiplier,
            scratchPath = scratchPath,
          )
        else ->
          renderAuraGroupB(
            style = preset.style,
            phase = phase,
            avatarRadius = avatarRadius,
            primary = primary,
            secondary = secondary,
            tertiary = tertiary,
            intensity = config.intensity,
            thickness = config.ringThicknessMultiplier,
            scratchPath = scratchPath,
          )
      }
    }

    if (presenceStatus != null) {
      val dotSize = (avatarSize * 0.24f).coerceIn(14.dp, 26.dp)
      val offset = avatarSize * 0.34f
      Box(
        modifier =
          Modifier.align(Alignment.Center)
            .padding(start = offset * 1.95f, top = offset * 1.95f)
            .size(dotSize)
            .clip(CircleShape)
            .background(statusCutoutColor)
            .padding(2.5.dp)
            .clip(CircleShape)
            .background(presenceStatus.dotColor),
      )
    }
  }
}

@Composable
fun AvatarImageContent(
  avatarSource: AvatarSource,
  modifier: Modifier = Modifier,
) {
  val desc = stringResource(R.string.cd_avatar_preview)
  when (avatarSource) {
    is AvatarSource.BuiltIn ->
      Image(
        painter = painterResource(id = avatarSource.resId),
        contentDescription = desc,
        modifier = modifier.fillMaxSize(),
        contentScale = ContentScale.Crop,
      )
    is AvatarSource.CustomUri ->
      AsyncImage(
        model = avatarSource.uri,
        contentDescription = desc,
        modifier = modifier.fillMaxSize(),
        contentScale = ContentScale.Crop,
      )
  }
}

@Composable
fun ProfileBannerAura(
  preset: AuraPreset,
  config: AuraConfig,
  isPlaying: Boolean,
  modifier: Modifier = Modifier,
) {
  val infiniteTransition = rememberInfiniteTransition(label = "banner_${preset.style.name}")
  val animPhase by
    infiniteTransition.animateFloat(
      initialValue = 0f,
      targetValue = 1f,
      animationSpec =
        infiniteRepeatable(
          animation = tween(durationMillis = 5600, easing = LinearEasing),
          repeatMode = RepeatMode.Restart,
        ),
      label = "banner_phase",
    )
  val phase = if (isPlaying) animPhase else 0.25f
  val primary = config.accentOverride ?: preset.primaryColor
  val secondary = preset.secondaryColor
  val tertiary = preset.tertiaryColor

  Canvas(modifier = modifier) {
    drawRect(
      brush =
        Brush.linearGradient(
          colors =
            listOf(
              primary.copy(alpha = 0.42f),
              secondary.copy(alpha = 0.28f),
              tertiary.copy(alpha = 0.22f),
            ),
          start = Offset.Zero,
          end = Offset(size.width, size.height),
        ),
    )
    if (config.showBannerAura) {
      for (i in 0 until 12) {
        val t = (phase + i * 0.083f) % 1f
        val x = ((i * 0.19f + phase * 0.35f) % 1.1f) * size.width
        val y = size.height * (0.2f + 0.6f * ((sin(t * TWO_PI + i) + 1f) * 0.5f))
        val rad = size.minDimension * (0.04f + 0.03f * cos(t * TWO_PI))
        drawCircle(
          color = (if (i % 2 == 0) secondary else primary).copy(alpha = 0.32f * (1f - t * 0.4f)),
          radius = rad,
          center = Offset(x, y),
        )
      }
    }
  }
}
