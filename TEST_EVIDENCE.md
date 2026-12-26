# KHALIFA World 3.0 — Verification & Test Evidence

## Environment Disclosure
- **Container Limitation**: No Android Emulator, physical device, or `adb` is available inside this cloud build environment.
- **Screenshots / Video**: **Not generated** inside the container because no runtime emulator is accessible.
- **Verification Scope Executed**:
  1. Gradle Kotlin DSL compilation & resource packaging via `compile_applet`: **PASSED** (`app/build/outputs/apk/debug/app-debug.apk`, `22 MB`).
  2. Debug APK SHA-256 checksum: `c342c07dc52a4173489539dd11eba5f9708ab907e05016c1dc8361b9d95f0664`.

## Manual Device / Emulator QA Checklist (To Execute on Honor Pad 10 / Pixel AVD)
- [ ] **First Launch & Onboarding**: App launches cleanly edge-to-edge; switching EN → BM → AR immediately switches typography (`Noto Kufi Arabic`) and mirrors layout to **RTL**.
- [ ] **My KHALIFA Village**: Place building on empty tile (deducts coins/wood), tap existing tile to recolor, clear non-home building (50% refund), Home cannot be removed, cycle sky theme, plant/water/harvest all 4 garden plots, care for all 3 animals.
- [ ] **Character Creator**: Change skin tone, hair, expression, outfit style (modest robe/kurta/vest), hijab/kufi/sun hat, backpack, accessory; save and verify avatar updates in Village HUD and Passport.
- [ ] **Garden Guardian Mini-Game**: Plant & water soil tiles to bloom, recycle 3 river litter items, give water to Miso; confirm reward adds once and Play Again resets cleanly.
- [ ] **Honest Shopkeeper Mini-Game**: Calculate total, tap `+1/+2/+5/+10` coin buttons, verify gentle hint on wrong amount, confirm extra bonus on honest overpay return round.
- [ ] **Arabic Treasure Hunt**: Open treasure chests, verify large `Noto Kufi Arabic` script + key letter highlight + transliteration, verify gentle retry hint and reward on match.
- [ ] **World Map & 20 Missions**: Browse all 5 playable regions (4 missions each = 20) + 2 locked P1/P2 previews; verify `Journey of Faith` shows `Pending scholar review` badge; complete a mission and confirm reflection + badge appear in Passport.
- [ ] **Life Skills Passport & Inventor Lab**: Save quick goal note, tap Share Summary (verifies `ACTION_SEND` chooser), draw on Inventor sketchpad with finger, change color, clear sketch, save 3-idea invention.
- [ ] **Parent & Guardian Workspace**: Confirm math gate blocks wrong answer and unlocks on correct multiplication; add/switch sibling profile; adjust playtime slider; toggle SFX/ambient/reduced motion; test chime; save adult observation; trigger JSON export; test two-step Delete All Local Data reset.
- [ ] **Persistence & Cold Restart**: Force-close app and reopen; verify language, child profile, village buildings, crops, completed missions, and inventions persist intact offline.
- [ ] **Accessibility**: Verify all touch targets >= 48dp, TalkBack reads key icons/buttons, font scaling at 130% does not clip primary text, adaptive `NavigationRail` renders on tablet landscape (>= 680dp width).


---

## Amendment QA Additions (Character Realism & Living Village)
- [ ] **Articulated Character Rig**: Verify stylized 1:3.6 proportions, soft shading, blinking, eyes, shoes, backpack straps, modest robe/kurta/vest, hijab/kufi/sun hat in HUD, Creator, Passport, and Village.
- [ ] **Creator Live Animation Preview**: Test `Idle`, `Walk`, `Wave`, `Water`, `Cheer`, and Facing Flip chips on `CharacterCreatorScreen`.
- [ ] **Walkable Village Tap-to-Move**: Confirm default `Walk` mode moves avatar smoothly with `WALK` limb swing, ripple ring, automatic facing flip, and painter's-order depth sorting behind/in front of buildings.
- [ ] **Scripted NPCs & Critter**: Tap *Baker Hakim* and *Auntie Aminah* to trigger localized non-AI speech bubbles (EN/BM/AR); tap strolling kitten to walk over and care for it.
- [ ] **Emotes & Evening Glow**: Tap `Wave`, `Water`, `Cheer` emote buttons; cycle sky light to Evening mode and verify glowing home window & lantern arch halo.
- [ ] **Passport Parental Share Gate**: Confirm tapping `Share Summary` opens parental math gate dialog, rejects wrong answer, and launches `Intent.ACTION_SEND` only after correct multiplication.
- [ ] **Reduced Motion**: Enable Reduced Motion in Parent Space and confirm character bobbing, cloud drift, tree sway, and walking loop oscillations pause smoothly.


---

## Latest Build & Static Verification Record
- **Compile Result**: `compile_applet` **PASSED** (incremental build succeeded in ~21s).
- **APK Path**: `app/build/outputs/apk/debug/app-debug.apk`
- **APK Size**: `22,411,957` bytes
- **APK SHA-256**: `5398115f4d4a47809d4bee13beb33e452766bf0af16d6cf8854e00ac04683c0c`
- **apksigner Verification**: `CN=Android Debug, O=Android, C=US` (`SHA-256: e9c1a535bbdeb2b9e070d2cb0c9f657077b3fe5ce95067677c505d40880c8b25`, `SHA-1: 363bde4f662783e5faae55d0fec9669163a5aaf2`)
- **Manifest Permission Audit**: `PERMISSION_AUDIT_PASS` (0 dangerous/network/advertising permissions).
- **Village Visual & Link Polish**: Viewport elevated to `408.dp` with rolling pastel hills + direct building-to-minigame jump shortcuts (`BAKERY_STALL` → *Honest Shopkeeper*, `GARDEN_BED`/`FLOWER_PATCH` → *Garden Guardian*, `LIBRARY_NOOK`/`LANTERN_ARCH` → *Arabic Treasure Hunt*).
- **Runtime / Virtual-Device Testing**: Still **NOT executed** in this container (no emulator, AVD, or `adb` available). No screenshots, screen recordings, or FPS measurements are claimed.


---

## Final Polish, Stabilization & Genuine `Noto Kufi Arabic` Verification Record
- **Compile Result**: `compile_applet` **PASSED** (clean build after adding `@file:OptIn(ExperimentalTextApi::class)` for Compose `FontVariation`).
- **Unit Test Task**: `./gradlew :app:testDebugUnitTest --no-daemon` → `BUILD SUCCESSFUL` (**`NO-SOURCE`**: 0 unit test files exist yet; no test passes are fabricated).
- **APK Path**: `app/build/outputs/apk/debug/app-debug.apk`
- **APK Size**: `22,854,809` bytes
- **APK SHA-256**: `2a44aea0453d4899a19e4c46bd3294c0928cc1fc1432ea2a5c94fe440ced08a2`
- **Manifest Safety Audit**: `Forbidden permissions found: []`, `allowBackup=false`, `supportsRtl=true`.
- **Packaged Font & License Audit (Verified Directly Inside APK ZIP)**:
  - `res/font/noto_kufi_arabic_variable.ttf`: `434,204` bytes, SHA-256 `494f6b61469d7a02...` (full `494f6b61469d7a02a2d63f0fc4930bb007388d8cfe551de5eb98354e100889f3`), `1,706` glyphs, `wght` `100.0..900.0`, `arabic_06xx=256`, `arabic_ext=144`, `latin=58`, `digits=10`, `GDEF/GPOS/GSUB=True`.
  - `res/font/noto_kufi_arabic_regular.ttf` (400): `198,872` bytes (`sha256=3866bf19fb27fcea...`).
  - `res/font/noto_kufi_arabic_medium.ttf` (500): `201,592` bytes (`sha256=f76b19aae6f62abd...`).
  - `res/font/noto_kufi_arabic_semibold.ttf` (600): `204,296` bytes (`sha256=aa30cd2663f1eb1c...`).
  - `res/font/noto_kufi_arabic_bold.ttf` (700): `203,640` bytes (`sha256=adf2db4764c81494...`).
  - `res/font/fredoka.ttf`: `35,724` bytes (EN/BM display titles only).
  - `assets/fonts/OFL.txt`: SIL Open Font License 1.1 (`4,382` bytes).
- **CI Run `#51636123322`**: Logs inaccessible from container; `.github/workflows/android-ci.yml` proactively patched to decode `debug.keystore.base64` (or generate CI debug keystore) before `assembleDebug`.
- **Runtime / Visual Rendering Disclosure**: Because no Android Emulator or physical device is available in this container, **visual font rendering on screen has NOT been screenshot-verified inside this environment**. Dot/ChatGPT must complete the checklist below on AVD / device:
  - [ ] Switch to Arabic (`ar`) and visually confirm **Noto Kufi Arabic** glyphs (NOT system fallback) across welcome, navigation bar/rail, village dialogue/badges, forms, mini-games, Arabic Treasure Hunt (`44.sp` / `68.sp` line height with unclipped harakat), Passport, dialogs, and Parent Workspace.
  - [ ] Confirm visible weight hierarchy in Arabic: Body `400`, Buttons/labels `500`, Section headings `600`, Main headings `700`.
  - [ ] Confirm EN/BM retain `Fredoka` display headings and crisp Latin body text with RTL disabled.
  - [ ] Verify mobile portrait/landscape and tablet portrait/landscape layouts for zero clipping or overlap.
  - [ ] Confirm airplane-mode offline rendering with zero network errors.


---

## Official Brand Identity & Asset Consolidation Verification Record
- **Compile Result**: `compile_applet` **PASSED** (`BUILD SUCCESSFUL`).
- **Unit Test Task**: `./gradlew :app:testDebugUnitTest --no-daemon` → `BUILD SUCCESSFUL` (**`NO-SOURCE`**: 0 unit test files exist yet).
- **APK Path**: `app/build/outputs/apk/debug/app-debug.apk`
- **APK Size**: `22,855,923` bytes
- **APK SHA-256**: `ff6b47774c4f235dc7aaaf3e95dccb66cc8e5c86fb7b44bf6cc167da0664d2f7`
- **Manifest Safety Audit**: `Forbidden permissions: []`, `allowBackup=false`, `supportsRtl=true`.
- **Verified Inside Compiled APK ZIP (`[OK]` 12/12)**:
  - `res/drawable/ic_launcher_monochrome.xml`
  - `res/drawable/ic_splash_logo.xml`
  - `res/drawable/ic_launcher_foreground.xml` (`88dp` safe-zone sizing)
  - `res/drawable/ic_launcher_background.xml` (`#0B4B3A` exact match)
  - `res/drawable/img_tgpu_khalifah_logo.png` (approved heritage crest)
  - `res/drawable/ic_khalifa_icon_art.jpg` (`1024×1024`)
  - `res/mipmap-anydpi-v26/ic_launcher.xml` & `ic_launcher_round.xml` (adaptive + `<monochrome>`)
  - `res/mipmap-xxxhdpi-v4/ic_launcher.png` & `ic_launcher_round.png` (visually inspected round icon: clean margin, zero clipping)
  - `res/font/noto_kufi_arabic_variable.ttf` (`434,204` B, `wght` 100–900, 1,706 glyphs)
  - `assets/fonts/OFL.txt` (SIL OFL 1.1)
- **Visual Inspection Done Inside Container (Design Assets Only)**:
  - Inspected `brand/play_store/ic_google_play_512.png`, `brand/play_store/feature_graphic_1024x500.png`, `brand/logos/khalifa_kecil_symbol_only.png`, `brand/logos/khalifa_world_logo_light.png`, `brand/logos/khalifa_world_logo_dark.png`, and `app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.png` (caught & fixed round-icon corner breathing room from `76%` → `66%`).
- **Promotional Illustrations vs. Genuine Screenshots (Explicit Disclosure)**:
  - **Promotional Illustrations**: `brand/play_store/feature_graphic_1024x500.png`, `promo_village_hero_1376x768.jpg`, `promo_souq_honesty_1376x768.jpg`, `promo_city_knowledge_1376x768.jpg`.
  - **Genuine Runtime Android Screenshots**: **NOT generated inside this container** (no emulator / AVD / `adb`). Dot & ChatGPT must capture real device/AVD screenshots of the launcher icon, themed monochrome icon, Android 12+ splash screen, Welcome/EN/BM/AR, Character Creator, Village, 3 mini-games, Passport, and Parent Workspace + About card.


---

## KHALIFA WORLD 4.0 — Transformation QA, Performance Benchmarks & Evidence

### 1. Explicit Verification Scope Disclosure
- **Native Android Codebase (`app/`) — GitHub Actions Android CI PASSED**:
  - **Workflow Run**: [Android CI (Khalifa World 4.0) #51907829170](https://github.com/tgpu-digital-ecosystem/khalifah-kecil/actions/runs/51907829170) on branch `feat/khalifa-world-4.0` (commit `a92838e`).
  - **Security & Brand Gate**: **PASSED** (`0` dangerous/network/advertising permissions; approved heritage emblem `ic_heritage_emblem_foreground.png` verified, zero cottage substitution).
  - **JVM Unit Tests (`./gradlew :app:testDebugUnitTest`)**: **PASSED** (7/7 tests in `KhalifaWorld4UnitTests.kt` covering explorer XP/level progression, Tier 1–3 upgrade scaling, 24h Day–Night atmosphere & lantern glow, 6×6 collision steering, particle quality caps, story quests/achievements, and 20-mission `SCHOLAR_REVIEW_REQUIRED` / ambient-OFF safety invariants).
  - **Debug APK Compilation (`./gradlew :app:assembleDebug`)**: **PASSED**. Uploaded CI artifact `khalifa-world-4-debug-apk` (ID `17896680802`, `22,104,731` bytes, ZIP SHA-256 `c8706d882b40c06229fc669c23636253796f0e64442c0a4137eb6cd4e6a2f46c`).
  - **Runtime Disclosure**: No physical Android device or emulator exists inside this cloud container; live runtime screenshots/video/FPS benchmarks below were captured on the **Playable Khalifa World 4.0 HTML5 Vertical Slice** (`preview/khalifa-world-4-preview.html`), while physical Android device acceptance on Honor Pad 10 remains required before any Play Console release.
- **Playable Khalifa World 4.0 Vertical Slice (`preview/khalifa-world-4-preview.html`)**: Executed end-to-end inside real headless Chromium via Playwright across **Honor Pad 10 Landscape (`1280×800`)** and **Mobile Portrait Touch (`390×844`)** viewports with real frame-time telemetry, JS heap profiling, screenshot capture, and WebM gameplay video recording.

### 2. Measured Performance Benchmarks (Playable 4.0 Vertical Slice)

| Profile / Target Device Class | Viewport | Quality Mode | Measured FPS | Avg Frame Time | JS Heap | Initial Load |
| --- | --- | --- | --- | --- | --- | --- |
| **Honor Pad 10 / Desktop Landscape** | `1280×800` | High FX (40 particles + glow) | **58 FPS** | `19.44 ms` | `9.54 MB` | `258.1 ms` |
| **Honor Pad 10 / Battery Saver** | `1280×800` | Smooth Mode (14 particles) | **60 FPS** | `17.78 ms` | `9.54 MB` | `258.1 ms` |
| **iPhone / Mid-Range Android Portrait** | `390×844` | High FX (Touch Enabled) | **60 FPS** | `17.55 ms` | `9.54 MB` | `< 300 ms` |

### 3. Automated End-to-End QA Results (`qa_evidence/qa_results.json` — 10/10 PASS)
1. **Game startup & cinematic welcome portal**: PASS (`258.1 ms`)
2. **Building Tier 1 → Tier 2 upgrade & Quest Chapter 1**: PASS (Cozy Home upgraded to Tier 2, `+35 XP` + Chapter 1 `+40 XP`)
3. **Interactive branching NPC choice & rewards**: PASS (Baker Hakim dialogue choice awarded Dinars + XP)
4. **Dynamic Day–Night cycle & lantern glow**: PASS (Dawn → Sunlit Day → Golden Dusk → Starlit Night with moon, stars, fireflies, glowing windows)
5. **Interactive World Atlas & mission completion**: PASS (Island click + mission saved cleanly)
6. **Honest Shopkeeper balance scale & fair trade**: PASS (Dynamic scale balanced on exact change + reward applied)
7. **Arabic RTL layout & Treasure Hunt**: PASS (`dir="rtl"` mirrored layout, crisp harakat `بَيْتٌ`)
8. **Save & Resume offline persistence across reload**: PASS (Restored profile `Hana`, Lv.3, 5 buildings, missions intact)
9. **Mobile portrait touch layout (`390×844`)**: PASS (`60 FPS`, zero overlap)
10. **Zero runtime JS/console errors**: PASS (`0` errors)

### 4. Captured Visual & Video Evidence
- **Gameplay Video**: `qa_evidence/video/khalifa_world_4_gameplay.webm`
- **Before vs After Heritage Launcher Icon**: `qa_evidence/screenshots/00_before_after_launcher_icon.png`
- **Screenshots (`qa_evidence/screenshots/`)**: `01_welcome_portal.png`, `02_oasis_day_6x6.png`, `03_oasis_golden_dusk_npc.png`, `04_oasis_starlit_night.png`, `05_interactive_world_atlas.png`, `06_honest_shopkeeper_scale.png`, `07_arabic_treasure_rtl.png`, `08_mobile_portrait_touch.png`.

### 5. Android Build Readiness & Remaining Development Requirements
- **Preserved Infrastructure**: Package ID `com.aistudio.khalifaworld.khtgpu`, namespace `com.example`, `minSdk = 24`, `targetSdk = 36`, zero dangerous/network/ad permissions, `khalifa_world_state_v3.json` 100% backward-compatible local persistence, `RM0` additional spend.
- **Remaining Before Google Play Production Release (Founder Approval Required)**:
  1. Physical device acceptance pass on **Honor Pad 10** and mid-range Android phone (launcher icon visual check, native `AudioTrack` nature breeze volume check, Arabic `Noto Kufi Arabic` RTL check).
  2. Formal independent scholar sign-off for the 4 `Journey of Faith` missions (`SCHOLAR_REVIEW_REQUIRED`).
  3. Reconcile Play Console app listing (`com.aistudio.khalifaworld.khtgpu`) and generate/store dedicated non-debug Play upload keystore under `moesaffin@gmail.com`.
  4. Reconcile/merge child-privacy device-credential guardian gate from branch `fix/khalifa-child-privacy` if founder requires external share removal prior to Internal Testing.
  5. Optional Phase P1/P2 content: Ramadan Village seasonal module, World of Cultures module, and recorded EN/BM/AR human voice narration clips.



