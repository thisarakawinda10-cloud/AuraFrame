# AuraFrame — 20 Original Procedural Profile Animations for Jetpack Compose

[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.x-7F52FF.svg)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4.svg)](https://developer.android.com/jetpack/compose)
[![Buy Me A Coffee](https://img.shields.io/badge/Buy%20Me%20A%20Coffee-Support-FFDD00?logo=buy-me-a-coffee&logoColor=black)](https://buymeacoffee.com/thisarakavinda)

**AuraFrame** is a **100% original, copyright-free** collection of **20 animated chat profile avatar decorations and banner effects** (Discord-inspired) built purely with **Jetpack Compose `Canvas`**, trigonometry, and Material 3 shaders.

No proprietary sprites, no copyrighted assets, and no external Lottie/GIF files — every ring, petal, plasma arc, snowflake, lightning bolt, and equalizer bar is procedurally rendered at 60 FPS in pure Kotlin.

---

## Screenshots

| Live Profile Preview & #01–#02 | Animations #03–#10 | Animations #09–#16 |
| :---: | :---: | :---: |
| <img src="docs/screenshots/preview_1.png" width="250" alt="AuraFrame Live Profile Preview" /> | <img src="docs/screenshots/preview_2.png" width="250" alt="AuraFrame Animations 3 to 10" /> | <img src="docs/screenshots/preview_3.png" width="250" alt="AuraFrame Animations 9 to 16" /> |

---

## Features

- **20 Distinct Procedural Animations** across 6 categories (`Cosmic`, `Cyber`, `Elemental`, `Nature`, `Arcade`, `Aura`).
- **Live Interactive Profile Card Preview** with animated banner aura, presence indicator (`Online`, `Idle`, `Do Not Disturb`, `Streaming`), and custom bio.
- **Real-Time Customization Studio**:
  - Speed multiplier (`0.4x` – `2.4x`)
  - Glow & particle intensity (`50%` – `150%`)
  - Ring stroke thickness (`0.6x` – `1.6x`)
  - Primary color override swatches
  - Play / Pause frame inspection & Randomize button
- **Device Photo Picker Support** (`ActivityResultContracts.PickVisualMedia` — zero storage permissions required) plus 3 built-in original sample avatars.
- **One-Tap Compose Code Export** inside the app so you can copy or share any animation snippet directly into your own Compose app.
- **Adaptive Material 3 Layout** supporting phones, foldables, and tablets.

---

## The 20 Profile Animations

| # | Name | Category | Procedural Visual Effect |
| :-: | :--- | :--- | :--- |
| 01 | **Prism Halo** | Cosmic | Rotating multi-stop iridescent sweep ring with orbiting lens flares |
| 02 | **Cyber Circuit** | Cyber | Counter-rotating sci-fi HUD segmented arcs and traveling data nodes |
| 03 | **Sakura Drift** | Nature | Five-petal cherry blossoms drifting and spinning around a rose-gold halo |
| 04 | **Solar Flare** | Elemental | Turbulent harmonic plasma corona with rising glowing ember sparks |
| 05 | **Frostbite Crystal** | Elemental | Glacial cyan aura flanked by rotating six-pointed snowflake crystals |
| 06 | **Neon Glitch** | Cyber | RGB chromatic split rings with periodic horizontal scanline bursts |
| 07 | **Galaxy Vortex** | Cosmic | Swirling dual spiral nebula arms and twinkling starfield particles |
| 08 | **Lightning Surge** | Elemental | Jagged high-voltage electric arc bolts snapping around the perimeter |
| 09 | **Pixel Arcade** | Arcade | 8-bit stepped chaser blocks with retro pixel plus-sparkles |
| 10 | **Emerald Matrix** | Cyber | 36 radial binary tick marks swept by a phosphor cipher pulse |
| 11 | **Golden Laurel** | Aura | Champagne-gold shimmer ring flanked by symmetrical laurel leaf arcs |
| 12 | **Bubblegum Pop** | Arcade | Glossy translucent pastel spheres with bouncing specular highlights |
| 13 | **Void Eclipse** | Cosmic | Dark singularity rim emitting pulsing ultraviolet shockwaves |
| 14 | **Aurora Ribbon** | Nature | Three layered sinusoidal northern lights waves curving smoothly |
| 15 | **Heartwave Pulse** | Aura | Rhythmic cardio pulse rings radiating outward with floating hearts |
| 16 | **Synthwave Horizon** | Arcade | 80s neon sunset gradient ring with laser outrunners and scan bars |
| 17 | **Firefly Meadow** | Nature | Organic bioluminescent fireflies wandering along smooth Lissajous paths |
| 18 | **Audio Equalizer** | Arcade | 32-band radial spectrum analyzer bouncing dynamically around the rim |
| 19 | **Liquid Mercury** | Aura | Fluid multi-harmonic morphing chrome contour with gliding sheen |
| 20 | **Meteor Shower** | Cosmic | Diagonal streaking comets with luminous tapered tails & orbital track |

---

## Quick Usage in Jetpack Compose

Drop `decorations/` (`AuraModels.kt`, `AuraCanvasRenderersA.kt`, `AuraCanvasRenderersB.kt`, `AuraAvatarFrame.kt`) into your Compose project and wrap any avatar composable:

```kotlin
AuraAvatarFrame(
    preset = AuraCatalog.byStyle(AuraStyle.PRISM_HALO),
    avatarSize = 96.dp,
    presenceStatus = PresenceStatus.ONLINE,
    config = AuraConfig(
        speedMultiplier = 1.0f,
        intensity = 1.0f,
        ringThicknessMultiplier = 1.0f,
    )
) {
    Image(
        painter = painterResource(id = R.drawable.your_avatar),
        contentDescription = "User avatar",
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize()
    )
}
```

---

## Project Structure

```text
├── LICENSE                                  # MIT License (copyright-free open-source)
├── README.md                                # Project documentation & catalog
└── app/src/main/java/com/example/
    ├── MainActivity.kt                      # Edge-to-edge Compose entry point
    ├── decorations/
    │   ├── AuraModels.kt                    # 20 presets, categories, config & presence models
    │   ├── AuraCanvasRenderersA.kt          # Procedural Canvas renderers (#01 - #10)
    │   ├── AuraCanvasRenderersB.kt          # Procedural Canvas renderers (#11 - #20)
    │   └── AuraAvatarFrame.kt               # Reusable AuraAvatarFrame & ProfileBannerAura
    └── ui/
        ├── AuraViewModel.kt                 # StateFlow-backed Studio state management
        ├── AuraStudioScreen.kt              # Adaptive showcase & 20-animation gallery
        ├── components/
        │   ├── ProfilePreviewCard.kt        # Live Discord-style profile card preview
        │   ├── CustomizationSheet.kt        # Speed, intensity, color, avatar & status controls
        │   └── GitHubDocsSheet.kt           # Copy/share Compose snippet & MIT License viewer
        └── theme/                           # Material 3 Obsidian & Electric Prism theme
```

---

## Building

1. Clone the repository:
   ```bash
   git clone https://github.com/thisarakawinda10-cloud/AuraFrame.git
   ```
2. Open in **Android Studio** (or build via Gradle):
   ```bash
   ./gradlew assembleDebug
   ```
3. Run on Android 7.0+ (`minSdk = 24`, `targetSdk = 36`).

---

## Copyright & License

All code, math-driven animations, and bundled assets in this repository are **100% original** and released under the **MIT License** (`Copyright (c) 2026 thisarakawinda10-cloud`). See [LICENSE](LICENSE) for full details — you are free to use, modify, publish, and distribute them in personal or commercial GitHub projects without restriction.

---

## Support the Project

If you enjoy **AuraFrame** or use these animations in your own app, feel free to support my open-source work:

[![Buy Me A Coffee](https://img.shields.io/badge/Buy%20Me%20A%20Coffee-thisarakavinda-FFDD00?style=for-the-badge&logo=buy-me-a-coffee&logoColor=black)](https://buymeacoffee.com/thisarakavinda)

