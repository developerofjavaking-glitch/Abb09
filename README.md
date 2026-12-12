<div align="center">

<img src="docs/assets/prankbox_banner.gif" alt="PrankBox Studio Animated Banner" width="100%" />

<br/><br/>

[![Typing SVG](https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=600&size=20&pause=1000&color=D4AF37&center=true&vCenter=true&width=640&lines=Classic+Obsidian+%26+Gold+Android+Prank+Studio;100%25+Offline+Safe+%E2%80%A2+Zero+External+APIs;Jetpack+Compose+%2B+Canvas+%2B+Coil+GIF+Animations;Live+No-Internet+Radar+Detection)](https://git.io/typing-svg)

<p>
  <img src="https://img.shields.io/badge/Kotlin-2.2-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Min%20SDK-24%20%7C%20Target-36-10B981?style=for-the-badge&logo=android&logoColor=white" alt="Android SDK" />
  <img src="https://img.shields.io/badge/Mode-100%25%20Offline%20Safe-D4AF37?style=for-the-badge" alt="Offline Safe" />
</p>

</div>

---

## Overview

**PrankBox** is a **classic-yet-premium offline Android prank simulator** built with **Kotlin** and **Jetpack Compose (Material 3)**. Designed around an obsidian charcoal, champagne gold, and emerald aesthetic, it delivers smooth Canvas animations, bundled animated GIFs, synthesized classic ringtones, haptic feedback, and a live `ConnectivityManager` **No-Internet Radar Animation**—while remaining **100% local and harmless** with zero external SMS/call APIs.

---

## Animated Showcase

<div align="center">
<table>
  <tr>
    <td align="center" width="50%">
      <strong>3 Classic Offline Prank Modules</strong><br/><br/>
      <img src="docs/assets/prank_modes_demo.gif" alt="Prank Modes Demo GIF" width="100%" />
    </td>
    <td align="center" width="50%">
      <strong>Live No-Internet Radar Animation</strong><br/><br/>
      <img src="docs/assets/no_internet_demo.gif" alt="No Internet Animation Demo GIF" width="100%" />
    </td>
  </tr>
  <tr>
    <td align="center">
      <img src="app/src/main/assets/prank_pulse.gif" alt="Classic Pulse Emblem GIF" width="96" /><br/>
      <sub>In-App Animated Pulse Emblem (<code>prank_pulse.gif</code>)</sub>
    </td>
    <td align="center">
      <img src="app/src/main/assets/offline_signal.gif" alt="Offline Radar Sweep GIF" width="96" /><br/>
      <sub>In-App Offline Sweep Badge (<code>offline_signal.gif</code>)</sub>
    </td>
  </tr>
</table>
</div>

---

## Features

| Module | Description | Tech Highlights |
| :--- | :--- | :--- |
| **01 · Fake Incoming Call** | Realistic VIP caller screen with preset personas (*Executive Director*, *Midnight Express Pizza*, *Cipher Dispatch*, *Home Calling*), custom caller editor, delay countdown timer, live call duration counter, and mute/speaker toggles. | Infinite pulse rings (`Canvas`), `ToneGenerator` classic ringtone, `Vibrator` haptics |
| **02 · Classic Alert Pop-up** | Theatrical on-device alert card (*Battery 1%*, *Golden Ticket*, *Turbo Boost*, or custom text) that transitions into a playful **"Gotcha! Just a Prank"** reveal screen. | Pulsing border animation, multi-color `Canvas` confetti particles |
| **03 · Retro Matrix Scan** | Harmless retro cyber-terminal visual prank with falling golden/emerald particles, live progress bar, and animated step logs. | `Canvas` matrix rain, `JetBrains Mono` terminal typography |
| **No-Internet Radar Guard** | Automatically triggers when connectivity drops (or anytime via the **Preview Offline** pill), showing a floating satellite illustration, dual radar rings, GIF sweep badge, **Retry Connection**, and **Continue Offline Mode**. | `ConnectivityManager.NetworkCallback`, `Coil` GIF decoder, spring animations |
| **Prank History & Preferences** | Persists prank session logs, sound preference, and haptic preference locally across app restarts. | `DataStore Preferences` + `kotlinx.serialization` |

---

## Classic-Premium Design System

- **Palette:** Obsidian Midnight (`#0B0F17`), Deep Slate (`#121826`), Champagne Gold (`#D4AF37`), Classic Emerald (`#10B981`), Sky Terminal (`#38BDF8`)
- **Bundled Typography (`res/font/`):**
  - Display: **Playfair Display** (`playfair_display.ttf`)
  - Body / UI: **Plus Jakarta Sans** (`plus_jakarta_sans.ttf`)
  - Terminal / Labels: **JetBrains Mono** (`jetbrains_mono.ttf`)
- **Adaptive Layout:** Edge-to-edge `WindowInsets.safeDrawing`, bottom `NavigationBar` on compact screens, and side `NavigationRail` on expanded screens.

---

## Project File Structure

```text
PrankBox/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── assets/
│       │   ├── offline_signal.gif
│       │   └── prank_pulse.gif
│       ├── java/com/example/
│       │   ├── MainActivity.kt
│       │   ├── data/
│       │   │   ├── PrankModels.kt
│       │   │   └── PrankRepository.kt
│       │   ├── network/
│       │   │   └── NetworkConnectivityMonitor.kt
│       │   └── ui/
│       │       ├── PrankViewModel.kt
│       │       ├── components/
│       │       │   ├── AnimatedGifImage.kt
│       │       │   └── NoInternetOverlay.kt
│       │       ├── screens/
│       │       │   ├── AlertPopupScreen.kt
│       │       │   ├── FakeCallScreen.kt
│       │       │   ├── HistoryAndAboutScreens.kt
│       │       │   ├── MatrixScanScreen.kt
│       │       │   └── StudioHomeScreen.kt
│       │       └── theme/
│       │           ├── Color.kt
│       │           ├── Theme.kt
│       │           └── Type.kt
│       └── res/
│           ├── drawable/
│           │   ├── ic_launcher_background.xml
│           │   ├── ic_launcher_foreground.xml
│           │   ├── ic_prankbox_logo.jpg
│           │   ├── img_caller_avatar.jpg
│           │   ├── img_hero_banner.jpg
│           │   └── img_offline_illustration.jpg
│           ├── font/
│           │   ├── jetbrains_mono.ttf
│           │   ├── playfair_display.ttf
│           │   └── plus_jakarta_sans.ttf
│           ├── mipmap-*/ (ic_launcher.png, ic_launcher_round.png, adaptive XMLs)
│           └── values/
│               ├── strings.xml
│               └── themes.xml
├── docs/assets/
│   ├── no_internet_demo.gif
│   ├── prank_modes_demo.gif
│   └── prankbox_banner.gif
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/gradle-wrapper.properties
├── build.gradle.kts
└── settings.gradle.kts
```

---

## Setup & Build Instructions

### Prerequisites
- **Android Studio** (Ladybug or newer) or **Gradle 9.3+**
- **JDK 21**
- **Android SDK 36** (Min SDK 24)

### Build from Terminal

```bash
# 1. Clone the repository
git clone https://github.com/<your-username>/PrankBox.git
cd PrankBox

# 2. Build the Debug APK
./gradlew assembleDebug

# 3. Output APK path
# app/build/outputs/apk/debug/app-debug.apk
```

### Installing on Device

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

---

## Safety & Permissions

- **Zero External Network Calls:** PrankBox never sends real SMS messages, real phone calls, or API requests.
- **Minimal Normal Permissions Only:**
  - `ACCESS_NETWORK_STATE` — powers the live `ConnectivityManager` No-Internet animation.
  - `VIBRATE` — powers local haptic feedback for fake call ring pulses and UI taps.

---

<div align="center">
  <sub>Built for harmless on-device fun with Kotlin & Jetpack Compose.</sub>
</div>
