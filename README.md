<div align="center">

<a name="top"></a>

<img src="docs/assets/prankbox_banner.gif" alt="PrankBox Studio Animated Banner" width="100%" />

<br/><br/>

[![Typing SVG](https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=600&size=21&pause=1100&color=D4AF37&center=true&vCenter=true&width=680&lines=Classic+Obsidian+%26+Gold+Android+Prank+Studio;100%25+Offline+Safe+%E2%80%A2+Zero+External+APIs;Jetpack+Compose+%2B+Canvas+%2B+Coil+GIF+Animations;Live+No-Internet+Radar+Animation+Guard)](https://git.io/typing-svg)

<p>
  <img src="https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin 2.2" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/AGP-9.1.1%20%7C%20Gradle-9.3.1-02303A?style=for-the-badge&logo=gradle&logoColor=white" alt="AGP & Gradle" />
  <img src="https://img.shields.io/badge/Android%20SDK-24%E2%80%9336-10B981?style=for-the-badge&logo=android&logoColor=white" alt="SDK 24-36" />
  <img src="https://img.shields.io/badge/Offline%20Safe-100%25%20Local-D4AF37?style=for-the-badge" alt="100% Local" />
</p>

<p>
  <a href="#-overview">Overview</a> •
  <a href="#-animated-showcase">Animated Showcase</a> •
  <a href="#-visual-gallery">Visual Gallery</a> •
  <a href="#-features--modules">Features</a> •
  <a href="#-architecture">Architecture</a> •
  <a href="#-file-structure">File Structure</a> •
  <a href="#-setup--build">Setup &amp; Build</a>
</p>

</div>

---

## ✨ Overview

**PrankBox** is a **classic-yet-premium offline Android prank simulator** engineered with **Kotlin**, **Jetpack Compose**, and **Material Design 3**. Built around an **Obsidian Charcoal, Champagne Gold, and Emerald** visual identity, it pairs smooth Compose Canvas animations, bundled animated `.gif` assets, synthesized ringtones, and haptic feedback with a real-time `ConnectivityManager` **No-Internet Radar Animation**—while remaining **100% local and harmless** (zero external SMS/call APIs or third-party servers).

---

## 🎬 Animated Showcase

<div align="center">

<img src="docs/assets/classic_ui_preview.gif" alt="Classic UI Preview Cycle GIF" width="92%" />

<br/><br/>

<table>
  <tr>
    <td align="center" width="50%">
      <strong>⚡ 3 Offline Prank Simulators</strong><br/><br/>
      <img src="docs/assets/prank_modes_demo.gif" alt="Prank Modes Demo GIF" width="100%" />
    </td>
    <td align="center" width="50%">
      <strong>📡 Live No-Internet Radar Guard</strong><br/><br/>
      <img src="docs/assets/no_internet_demo.gif" alt="No Internet Animation Demo GIF" width="100%" />
    </td>
  </tr>
  <tr>
    <td align="center">
      <img src="app/src/main/assets/prank_pulse.gif" alt="In-App Pulse Emblem GIF" width="104" /><br/>
      <sub><b>In-App Crest Animation</b> (<code>prank_pulse.gif</code>)</sub>
    </td>
    <td align="center">
      <img src="app/src/main/assets/offline_signal.gif" alt="In-App Offline Sweep GIF" width="104" /><br/>
      <sub><b>In-App Radar Sweep</b> (<code>offline_signal.gif</code>)</sub>
    </td>
  </tr>
</table>

</div>

---

## 🎨 Visual Gallery

All custom artwork and launcher icons are bundled locally inside `app/src/main/res/drawable/`:

<div align="center">
<table>
  <tr>
    <td align="center" width="25%">
      <img src="app/src/main/res/drawable/ic_prankbox_logo.jpg" alt="App Emblem" width="120" /><br/>
      <sub><b>Adaptive App Icon</b><br/><code>ic_prankbox_logo.jpg</code></sub>
    </td>
    <td align="center" width="25%">
      <img src="app/src/main/res/drawable/img_hero_banner.jpg" alt="Studio Hero Banner" width="160" /><br/>
      <sub><b>Studio Hero Banner</b><br/><code>img_hero_banner.jpg</code></sub>
    </td>
    <td align="center" width="25%">
      <img src="app/src/main/res/drawable/img_caller_avatar.jpg" alt="VIP Caller Avatar" width="120" /><br/>
      <sub><b>VIP Caller Portrait</b><br/><code>img_caller_avatar.jpg</code></sub>
    </td>
    <td align="center" width="25%">
      <img src="app/src/main/res/drawable/img_offline_illustration.jpg" alt="Offline Satellite Art" width="120" /><br/>
      <sub><b>Offline Radar Art</b><br/><code>img_offline_illustration.jpg</code></sub>
    </td>
  </tr>
</table>
</div>

---

## 🧩 Features & Modules

| # | Module | Interactive Capabilities | Animation & Tech Stack |
| :-: | :--- | :--- | :--- |
| **01** | **Fake Incoming Call** | Caller presets (*Executive Director*, *Midnight Express Pizza*, *Cipher Dispatch*, *Home Calling*), custom caller editor, Instant / 5s / 10s delay timer, Answer & Decline actions, live call duration counter, Mute & Speaker toggles. | Dual infinite `Canvas` pulse rings, `ToneGenerator` ringtone, `Vibrator` haptics |
| **02** | **Classic Alert Pop-up** | Dramatic local alert presets (*Battery 1% Prank*, *Golden Ticket Pop-up*, *Turbo Boost Prank*, or custom copy) leading to an interactive **"Gotcha! Just a Prank"** celebration reveal. | Pulsing ruby border + 36-particle multi-color `Canvas` confetti animation |
| **03** | **Retro Matrix Scan** | Harmless retro terminal visual simulator with customizable label, live 8-step scan log, and completion confirmation. | Animated `Canvas` emerald/gold glyph rain + `JetBrains Mono` terminal feed |
| **04** | **No-Internet Radar Guard** | Automatically opens when internet drops (or anytime via the **Preview Offline** pill), offering **Retry Connection** and **Continue Offline Mode**. | `ConnectivityManager.NetworkCallback`, floating satellite art, rotating radar sweep + `offline_signal.gif` |
| **05** | **History & Preferences** | Persists prank session history, Sound toggle, and Haptics toggle across app restarts. | `DataStore Preferences` + `kotlinx.serialization` JSON persistence |

---

## 🏛 Architecture

<div align="center">
  <img src="docs/assets/architecture_flow.gif" alt="MVVM Architecture Flow GIF" width="90%" />
</div>

<details>
<summary><b>Click to expand Classic Design Tokens &amp; Typography System</b></summary>
<br/>

| Token | Hex / Font | Usage |
| :--- | :--- | :--- |
| `ObsidianBackground` | `#0B0F17` | Primary screen canvas & full-screen overlays |
| `SlateSurface` | `#121826` | Elevated cards, navigation bar, and terminal card |
| `ChampagneGold` | `#D4AF37` | Primary brand accent, borders, and headlines |
| `EmeraldAccent` | `#10B981` | Online badge, answer action, and terminal success |
| `SkyTerminal` | `#38BDF8` | Retro Matrix Scan highlights |
| `RubyAlert` | `#EF4444` | Offline alert badge, decline/end call actions |
| **Display Font** | `Playfair Display` (`playfair_display.ttf`) | Classic editorial titles & hero headers |
| **UI Body Font** | `Plus Jakarta Sans` (`plus_jakarta_sans.ttf`) | Clean readable descriptions & controls |
| **Mono Font** | `JetBrains Mono` (`jetbrains_mono.ttf`) | Terminal logs, status chips & counters |

</details>

---

## 📂 File Structure

```text
PrankBox/
├── app/
│   ├── build.gradle.kts                    # App dependencies, Compose, Coil GIF, debug signing
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml             # Minimal permissions (ACCESS_NETWORK_STATE, VIBRATE)
│       ├── assets/
│       │   ├── offline_signal.gif          # In-app animated offline radar badge
│       │   └── prank_pulse.gif             # In-app animated classic crest pulse
│       ├── java/com/example/
│       │   ├── MainActivity.kt             # Edge-to-edge host, type-safe Navigation Compose, offline overlay
│       │   ├── data/
│       │   │   ├── PrankModels.kt          # Serializable models & preset scenarios
│       │   │   └── PrankRepository.kt      # DataStore Preferences local persistence
│       │   ├── network/
│       │   │   └── NetworkConnectivityMonitor.kt  # Live ConnectivityManager StateFlow
│       │   └── ui/
│       │       ├── PrankViewModel.kt       # MVVM state, ToneGenerator & Vibrator helpers
│       │       ├── components/
│       │       │   ├── AnimatedGifImage.kt # Coil ImageDecoder/GifDecoder composable
│       │       │   └── NoInternetOverlay.kt# Full-screen animated offline radar screen
│       │       ├── screens/
│       │       │   ├── AlertPopupScreen.kt # Dramatic alert + Canvas confetti reveal
│       │       │   ├── FakeCallScreen.kt   # Fake incoming call simulator + live timer
│       │       │   ├── HistoryAndAboutScreens.kt
│       │       │   ├── MatrixScanScreen.kt # Harmless retro terminal visual scan
│       │       │   └── StudioHomeScreen.kt # Classic studio dashboard & quick toggles
│       │       └── theme/
│       │           ├── Color.kt
│       │           ├── Theme.kt
│       │           └── Type.kt
│       └── res/
│           ├── drawable/                   # Hero banner, caller avatar, offline art, adaptive icon XMLs
│           ├── font/                       # Local TTF Google Fonts (Playfair, Plus Jakarta, JetBrains Mono)
│           ├── mipmap-*/                   # Adaptive & circle-masked launcher icons (mdpi..xxxhdpi)
│           └── values/                     # strings.xml & themes.xml
├── docs/assets/                            # Animated GIFs & SVG wave for GitHub README
│   ├── architecture_flow.gif
│   ├── classic_ui_preview.gif
│   ├── footer_wave.svg
│   ├── no_internet_demo.gif
│   ├── prank_modes_demo.gif
│   └── prankbox_banner.gif
├── gradle/
│   ├── libs.versions.toml                  # Centralized Kotlin 2.2 / AGP 9.1.1 version catalog
│   └── wrapper/gradle-wrapper.properties   # Pinned Gradle 9.3.1
├── build.gradle.kts
├── gradle.properties
├── settings.gradle.kts
└── README.md
```

---

## 🛠 Setup & Build

### 1. Requirements
- **JDK 21**
- **Android Studio** (Ladybug+) or **Gradle 9.3.1**
- **Android SDK 36** (`minSdk 24` / `targetSdk 36`)

### 2. Build & Install APK

```bash
# Clone repository
git clone https://github.com/developerofjavaking-glitch/PrankBox.git
cd PrankBox

# Build Debug APK
./gradlew assembleDebug

# Install directly to connected Android device / emulator
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

<details>
<summary><b>3. Quick Commands to Push to GitHub</b></summary>
<br/>

```bash
git init
git add .
git commit -m "feat: PrankBox classic offline prank studio with animations and GIFs"
git branch -M main
git remote add origin https://github.com/<your-username>/<your-repo>.git
git push -u origin main
```

</details>

---

## 🔒 Safety & Permissions

- **Zero External Endpoints:** No SMS, call, or OTP APIs are ever contacted. All simulations stay 100% inside the device.
- **Least-Privilege Normal Permissions Only:**
  - `android.permission.ACCESS_NETWORK_STATE` — detects online/offline transitions for the **No-Internet Radar Animation**.
  - `android.permission.VIBRATE` — provides optional haptic pulses during Fake Call ring and button presses.

---

<div align="center">
  <img src="docs/assets/footer_wave.svg" alt="PrankBox Animated Footer" width="100%" />
  <br/><br/>
  <a href="#top">⬆ Back to Top</a>
</div>
