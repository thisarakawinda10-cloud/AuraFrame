package com.example.decorations

import android.net.Uri
import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.R

enum class AuraCategory(val label: String) {
  ALL("All (20)"),
  COSMIC("Cosmic"),
  CYBER("Cyber"),
  ELEMENTAL("Elemental"),
  NATURE("Nature"),
  ARCADE("Arcade"),
  AURA("Aura"),
}

enum class AuraStyle {
  PRISM_HALO,
  CYBER_CIRCUIT,
  SAKURA_DRIFT,
  SOLAR_FLARE,
  FROSTBITE_CRYSTAL,
  NEON_GLITCH,
  GALAXY_VORTEX,
  LIGHTNING_SURGE,
  PIXEL_ARCADE,
  EMERALD_MATRIX,
  GOLDEN_LAUREL,
  BUBBLEGUM_POP,
  VOID_ECLIPSE,
  AURORA_RIBBON,
  HEARTWAVE_PULSE,
  SYNTHWAVE_HORIZON,
  FIREFLY_MEADOW,
  AUDIO_EQUALIZER,
  LIQUID_MERCURY,
  METEOR_SHOWER,
}

enum class PresenceStatus(val label: String, val dotColor: Color) {
  ONLINE("Online", Color(0xFF23A55A)),
  IDLE("Idle", Color(0xFFF0B232)),
  DND("Do Not Disturb", Color(0xFFF23F43)),
  STREAMING("Streaming", Color(0xFF8B5CF6)),
}

sealed interface AvatarSource {
  data class BuiltIn(@DrawableRes val resId: Int, val label: String) : AvatarSource
  data class CustomUri(val uri: Uri) : AvatarSource
}

data class AuraConfig(
  val speedMultiplier: Float = 1f,
  val intensity: Float = 1f,
  val ringThicknessMultiplier: Float = 1f,
  val accentOverride: Color? = null,
  val showBannerAura: Boolean = true,
)

data class AuraPreset(
  val id: Int,
  val style: AuraStyle,
  val name: String,
  val category: AuraCategory,
  val tagline: String,
  val description: String,
  val primaryColor: Color,
  val secondaryColor: Color,
  val tertiaryColor: Color,
) {
  fun composeUsageCode(config: AuraConfig = AuraConfig()): String {
    val speedFormatted = String.format(java.util.Locale.US, "%.1ff", config.speedMultiplier)
    val intensityFormatted = String.format(java.util.Locale.US, "%.1ff", config.intensity)
    val thicknessFormatted =
      String.format(java.util.Locale.US, "%.1ff", config.ringThicknessMultiplier)
    return """
      AuraAvatarFrame(
          preset = AuraCatalog.byStyle(AuraStyle.${style.name}),
          avatarSize = 96.dp,
          presenceStatus = PresenceStatus.ONLINE,
          config = AuraConfig(
              speedMultiplier = $speedFormatted,
              intensity = $intensityFormatted,
              ringThicknessMultiplier = $thicknessFormatted,
          )
      ) {
          // Your avatar Image(...) here
      }
    """.trimIndent()
  }
}

object AuraCatalog {
  val builtInAvatars =
    listOf(
      AvatarSource.BuiltIn(R.drawable.img_avatar_cyber, "Cyber Fox"),
      AvatarSource.BuiltIn(R.drawable.img_avatar_cosmic, "Cosmic Cat"),
      AvatarSource.BuiltIn(R.drawable.img_avatar_botanical, "Spirit Deer"),
    )

  val accentSwatches =
    listOf(
      null to "Preset",
      Color(0xFF38BDF8) to "Cyan",
      Color(0xFF818CF8) to "Indigo",
      Color(0xFFF472B6) to "Sakura",
      Color(0xFF34D399) to "Emerald",
      Color(0xFFFBBF24) to "Solar",
      Color(0xFFF87171) to "Crimson",
      Color(0xFFC084FC) to "Violet",
    )

  val presets: List<AuraPreset> =
    listOf(
      AuraPreset(
        id = 1,
        style = AuraStyle.PRISM_HALO,
        name = "Prism Halo",
        category = AuraCategory.COSMIC,
        tagline = "Iridescent light dispersion ring",
        description =
          "Smooth multi-stop chromatic sweep rotating seamlessly with orbiting lens glints.",
        primaryColor = Color(0xFF38BDF8),
        secondaryColor = Color(0xFFC084FC),
        tertiaryColor = Color(0xFFF472B6),
      ),
      AuraPreset(
        id = 2,
        style = AuraStyle.CYBER_CIRCUIT,
        name = "Cyber Circuit",
        category = AuraCategory.CYBER,
        tagline = "Counter-rotating HUD telemetry arcs",
        description =
          "Precision sci-fi segmented rings with traveling data packets and corner reticles.",
        primaryColor = Color(0xFF00F0FF),
        secondaryColor = Color(0xFF6366F1),
        tertiaryColor = Color(0xFF22D3EE),
      ),
      AuraPreset(
        id = 3,
        style = AuraStyle.SAKURA_DRIFT,
        name = "Sakura Drift",
        category = AuraCategory.NATURE,
        tagline = "Floating blossom petals & rose mist",
        description =
          "Delicate procedural five-petal cherry blossoms drifting gently around a rose-gold halo.",
        primaryColor = Color(0xFFFF8FAB),
        secondaryColor = Color(0xFFFFC2D1),
        tertiaryColor = Color(0xFFFBBF24),
      ),
      AuraPreset(
        id = 4,
        style = AuraStyle.SOLAR_FLARE,
        name = "Solar Flare",
        category = AuraCategory.ELEMENTAL,
        tagline = "Turbulent plasma corona & embers",
        description =
          "Harmonic solar plasma waves erupting from the perimeter with rising glowing sparks.",
        primaryColor = Color(0xFFFF6B00),
        secondaryColor = Color(0xFFFFD000),
        tertiaryColor = Color(0xFFFF2A54),
      ),
      AuraPreset(
        id = 5,
        style = AuraStyle.FROSTBITE_CRYSTAL,
        name = "Frostbite Crystal",
        category = AuraCategory.ELEMENTAL,
        tagline = "Glacial shards & geometric snowflakes",
        description =
          "Rotating six-pointed frost crystals and crystalline diamond sparkles on an icy aura.",
        primaryColor = Color(0xFF7DD3FC),
        secondaryColor = Color(0xFFE0F2FE),
        tertiaryColor = Color(0xFF38BDF8),
      ),
      AuraPreset(
        id = 6,
        style = AuraStyle.NEON_GLITCH,
        name = "Neon Glitch",
        category = AuraCategory.CYBER,
        tagline = "RGB chromatic split & scanline jitter",
        description =
          "High-energy cyan/magenta offset rings with periodic digital scanline bursts.",
        primaryColor = Color(0xFF00F5D4),
        secondaryColor = Color(0xFFFF006E),
        tertiaryColor = Color(0xFF8338EC),
      ),
      AuraPreset(
        id = 7,
        style = AuraStyle.GALAXY_VORTEX,
        name = "Galaxy Vortex",
        category = AuraCategory.COSMIC,
        tagline = "Spiral nebula arms & twinkling starfield",
        description =
          "Deep astral spiral streams accompanied by orbital micro-stars pulsing in phase.",
        primaryColor = Color(0xFF8B5CF6),
        secondaryColor = Color(0xFFEC4899),
        tertiaryColor = Color(0xFF60A5FA),
      ),
      AuraPreset(
        id = 8,
        style = AuraStyle.LIGHTNING_SURGE,
        name = "Lightning Surge",
        category = AuraCategory.ELEMENTAL,
        tagline = "High-voltage jagged arc discharges",
        description =
          "Dynamic jagged plasma bolts snapping around the avatar border between energized nodes.",
        primaryColor = Color(0xFF60A5FA),
        secondaryColor = Color(0xFFE0F2FE),
        tertiaryColor = Color(0xFFA855F7),
      ),
      AuraPreset(
        id = 9,
        style = AuraStyle.PIXEL_ARCADE,
        name = "Pixel Arcade",
        category = AuraCategory.ARCADE,
        tagline = "8-bit stepped chaser & retro sparkles",
        description =
          "Crisp retro pixel blocks marching around a stepped frame with chiptune flare crosses.",
        primaryColor = Color(0xFF4ADE80),
        secondaryColor = Color(0xFFFACC15),
        tertiaryColor = Color(0xFF38BDF8),
      ),
      AuraPreset(
        id = 10,
        style = AuraStyle.EMERALD_MATRIX,
        name = "Emerald Matrix",
        category = AuraCategory.CYBER,
        tagline = "Digital cipher ticks & phosphor glow",
        description =
          "Rotating radial binary tick marks with cascading emerald phosphor rain particles.",
        primaryColor = Color(0xFF10B981),
        secondaryColor = Color(0xFF6EE7B7),
        tertiaryColor = Color(0xFF059669),
      ),
      AuraPreset(
        id = 11,
        style = AuraStyle.GOLDEN_LAUREL,
        name = "Golden Laurel",
        category = AuraCategory.AURA,
        tagline = "Regal gilded crest & floating gold dust",
        description =
          "Metallic champagne-gold shimmer ring flanked by symmetrical laurel leaf arcs.",
        primaryColor = Color(0xFFF59E0B),
        secondaryColor = Color(0xFFFDE68A),
        tertiaryColor = Color(0xFFD97706),
      ),
      AuraPreset(
        id = 12,
        style = AuraStyle.BUBBLEGUM_POP,
        name = "Bubblegum Pop",
        category = AuraCategory.ARCADE,
        tagline = "Glossy pastel spheres & bouncy rings",
        description =
          "Playful translucent candy bubbles rising and orbiting with crisp specular highlights.",
        primaryColor = Color(0xFFF472B6),
        secondaryColor = Color(0xFF67E8F9),
        tertiaryColor = Color(0xFFFDE047),
      ),
      AuraPreset(
        id = 13,
        style = AuraStyle.VOID_ECLIPSE,
        name = "Void Eclipse",
        category = AuraCategory.COSMIC,
        tagline = "Event horizon ring & gravitational ripples",
        description =
          "Dark singularity rim radiating ultraviolet accretion flares and pulsing shockwaves.",
        primaryColor = Color(0xFF9333EA),
        secondaryColor = Color(0xFF312E81),
        tertiaryColor = Color(0xFFE879F9),
      ),
      AuraPreset(
        id = 14,
        style = AuraStyle.AURORA_RIBBON,
        name = "Aurora Ribbon",
        category = AuraCategory.NATURE,
        tagline = "Polar sky curtains & boreal shimmer",
        description =
          "Flowing dual-harmonic northern lights ribbons undulating smoothly around the frame.",
        primaryColor = Color(0xFF2DD4BF),
        secondaryColor = Color(0xFF818CF8),
        tertiaryColor = Color(0xFF4ADE80),
      ),
      AuraPreset(
        id = 15,
        style = AuraStyle.HEARTWAVE_PULSE,
        name = "Heartwave Pulse",
        category = AuraCategory.AURA,
        tagline = "Rhythmic sonar pulse & floating hearts",
        description =
          "Double-beat cardio pulse rings radiating outward with gentle floating vector hearts.",
        primaryColor = Color(0xFFFF4D6D),
        secondaryColor = Color(0xFFFF8FA3),
        tertiaryColor = Color(0xFFFFCCD5),
      ),
      AuraPreset(
        id = 16,
        style = AuraStyle.SYNTHWAVE_HORIZON,
        name = "Synthwave Horizon",
        category = AuraCategory.ARCADE,
        tagline = "Retro sunset gradient & laser scan",
        description =
          "80s neon sunset halo sliced with rhythmic horizon scanlines and twin outrunner sparks.",
        primaryColor = Color(0xFFFF2A85),
        secondaryColor = Color(0xFFFF9E00),
        tertiaryColor = Color(0xFF00E5FF),
      ),
      AuraPreset(
        id = 17,
        style = AuraStyle.FIREFLY_MEADOW,
        name = "Firefly Meadow",
        category = AuraCategory.NATURE,
        tagline = "Wandering bioluminescent twilight glow",
        description =
          "Soft moss-jade aura surrounded by organic fireflies drifting on Lissajous paths.",
        primaryColor = Color(0xFFA3E635),
        secondaryColor = Color(0xFF34D399),
        tertiaryColor = Color(0xFFFEF08A),
      ),
      AuraPreset(
        id = 18,
        style = AuraStyle.AUDIO_EQUALIZER,
        name = "Audio Equalizer",
        category = AuraCategory.ARCADE,
        tagline = "32-band radial spectrum visualizer",
        description =
          "Rhythmic harmonic spectrum bars dancing dynamically around the circular avatar rim.",
        primaryColor = Color(0xFF38BDF8),
        secondaryColor = Color(0xFFA855F7),
        tertiaryColor = Color(0xFF22C55E),
      ),
      AuraPreset(
        id = 19,
        style = AuraStyle.LIQUID_MERCURY,
        name = "Liquid Mercury",
        category = AuraCategory.AURA,
        tagline = "Organic chrome wave & specular sheen",
        description =
          "Fluid multi-harmonic morphing liquid metal ring with gliding bright specular glints.",
        primaryColor = Color(0xFFE2E8F0),
        secondaryColor = Color(0xFF64748B),
        tertiaryColor = Color(0xFF38BDF8),
      ),
      AuraPreset(
        id = 20,
        style = AuraStyle.METEOR_SHOWER,
        name = "Meteor Shower",
        category = AuraCategory.COSMIC,
        tagline = "Streaking comets & astral orbital track",
        description =
          "Diagonal shooting stars with luminous tapered trails passing an indigo orbital ring.",
        primaryColor = Color(0xFF60A5FA),
        secondaryColor = Color(0xFFFDE047),
        tertiaryColor = Color(0xFFC084FC),
      ),
    )

  fun byStyle(style: AuraStyle): AuraPreset = presets.first { it.style == style }
}
