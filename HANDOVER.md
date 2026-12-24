# KHALIFA World 3.0 — Engineering Handover

## 1. Repository & Product Identity
- **Source Repository Imported**: `tgpu-digital-ecosystem/khalifah-kecil` (originally a static web/Express/Three.js app)
- **Target Platform**: Native Android (Kotlin + Jetpack Compose + Material 3 + Gradle Kotlin DSL)
- **App Name**: `Khalifa World` (proposed store title: `KHALIFA World: Build & Learn`)
- **Tagline**: `Build a Better World.` / `Play. Create. Explore. Grow with Faith.`
- **Android Namespace**: `com.example` (kept to match template directory/R class)
- **Temporary `applicationId`**: `com.aistudio.khalifaworld.khtgpu`
  - **Reconciliation Required**: No existing Android package name or Play signing identity was present in the imported static web repository. Before any Google Play upload, reconcile `applicationId` and release keystore against TGPU's existing Google Play Console records.
- **Version**: `3.0.0-p0` (`versionCode = 1`)
- **Target Audience**: Ages **6–10** (profile setup accepts ages 4–12)
- **Supported Locales (P0)**: English (`en`), Bahasa Melayu (`ms`), Arabic (`ar` with full RTL + bundled `Noto Kufi Arabic`)
- **Prepared Future Locale Codes**: `id`, `tr`, `ur`, `fr`, `de`, `bn`

## 2. Governance & Accounts (Preserved From Brief)
- **Founder Super-Admin**: `moesaffin@gmail.com`
- **Corporate Operating Account**: `mamduh@tgpu.my`
- **Existing Notion Links (Inaccessible from build container)**:
  - Master Control: `https://app.notion.com/p/3f8f7c2e3c0e81bc8bbed4f50a916253`
  - Android Release Register: `https://app.notion.com/p/439f7c2e3c0e81b1ac64d41f99c17b43`
- **Additional Spend**: RM0 (zero paid SDKs, cloud backends, or API keys configured)

## 3. Signing & Build Configuration
- **Signing Key (Debug Preview)**: Pre-existing project `debug.keystore` (unmodified, used via `debugConfig` in `app/build.gradle.kts`).
- **Release Signing**: Not yet configured for Play production. Must use TGPU's verified Play App Signing / upload key before store submission.
- **Backend / Cloud**: None in P0 (100% offline-first atomic JSON file `khalifa_world_state_v3.json` stored in `context.filesDir`). No Firebase/Supabase config existed in the imported repo.
- **Permissions**: Zero dangerous permissions (`CAMERA`, `RECORD_AUDIO`, `ACCESS_FINE_LOCATION`, `READ_MEDIA_*`, `INTERNET`, and advertising IDs are NOT declared). System sharing uses `Intent.ACTION_SEND`.

## 4. What Was Implemented (P0 Vertical Slice)
- **Onboarding & Language Switcher**: Instant EN / BM / AR (RTL) switching, nickname/age setup, offline-ready badge.
- **My KHALIFA Village**: Interactive 2.5D isometric 4×4 village Canvas (place, recolor, clear/refund, sky theme toggle), 4 garden farming plots, 3 village animals to care for, resource HUD.
- **Character Creator**: Original Canvas explorer avatar with skin tone, hair, expression, modest/cultural outfit styles, hijab/kufi/sun hat, backpack, and accessories (zero photos/biometrics).
- **Three Playable Mini-Games**:
  1. *Garden Guardian* — planting, watering, river litter recycling, village cat care.
  2. *Honest Shopkeeper* — whole-number order math, exact change, honest overpay return dilemma.
  3. *Arabic Treasure Hunt* — 10 village treasure chests, `Noto Kufi Arabic` word cards, key letter highlights, transliteration, gentle retry hints.
- **World Map & 20 Missions**: 5 playable regions (`My KHALIFA Village`, `Garden of Amanah`, `Souq of Honesty`, `City of Knowledge`, `Journey of Faith`) preserving all 5 original Khalifah Kecil RealWorld missions + 15 new missions, plus P1/P2 preview cards (`Ramadan Village`, `World of Cultures`).
- **Life Skills Passport & Little Inventor Lab**: Private local growth log, quick goal note, earned badges, `Intent.ACTION_SEND` summary share, touch drawing sketchpad, and 3-idea invention log.
- **Parent & Guardian Workspace**: Multiplication math parental gate, multi-child profiles, playtime break reminder slider (10–90 min), independent SFX/ambient/narration/reduced-motion toggles, chime tester, adult observation notes, offline family activity suggestions, Content Review Register summary, local consent toggle, JSON backup export, and two-step delete all local data.

## 5. Known Limitations & Release Blockers
1. **No Emulator / ADB Verification in Container**: Build compilation is verified via Gradle (`compile_applet`), but runtime UI/touch/audio/RTL visual QA must be performed on a real Android device or emulator (e.g., Honor Pad 10 / Pixel AVD). See `TEST_EVIDENCE.md`.
2. **Formal Scholar Review Pending**: All 4 `Journey of Faith` missions carry `ReviewStatus.SCHOLAR_REVIEW_REQUIRED`. Do not ship them publicly as scholar-endorsed until signed off by qualified reviewers.
3. **Play Package & Release Key Reconciliation**: Reconcile `com.aistudio.khalifaworld.khtgpu` with TGPU's existing Play Console app listing and upload keystore.
4. **Notion & Google Drive Inaccessible**: Documentation is committed directly inside this repository as markdown files.
5. **CI Workflows**: Legacy web workflows under `.github/workflows/` target the previous static web app and should be updated or replaced with Android Gradle CI after merging.
6. **iOS**: Native Android Kotlin/Compose project only; iOS is not built in this container.


---

## Amendment Status — Character Realism & Living Village
- **Stage A Delivered**: Reusable articulated human character (`CharacterRig.kt`), live animation preview in `CharacterCreatorScreen.kt` (`Idle`, `Walk`, `Wave`, `Water`, `Celebrate`, Facing Flip), genuine tap-to-move walking inside `VillageScreen.kt` with painter's-order depth sorting, interactive watering/care/emote triggers, and animal companion interaction.
- **Stage B Preview Delivered**: Walkable courtyard stone pathways, swaying olive trees, drifting clouds, rippling stream, evening crescent moon + glowing home windows/lanterns, two scripted localized NPCs (*Baker Hakim* & *Auntie Aminah*), and animated village kitten.
- **Child Safety Audit Fix**: `PassportScreen.kt` **Share Summary** (`Intent.ACTION_SEND`) is now gated behind a randomized multiplication parental authorization dialog before leaving the app.
- **Legacy Web Baseline Audit Note**: The imported repository baseline (`0091db077080bbe3f3e074d26910445371ea1a77`) originally hosted a static web/Express/Three.js app. In this local build workspace, web files were retired after the Android build compiled; the GitHub repository history itself was **not modified or pushed** from this container (no Git push credentials). Separate the native Android branch/folder from the legacy web deployment before merging CI workflows so existing web deployments are never disrupted.
- **Remaining Blockers**:
  1. Runtime emulator / Honor Pad 10 gameplay acceptance & screen recording (unavailable in cloud container).
  2. Formal scholar review sign-off for `Journey of Faith` (`SCHOLAR_REVIEW_REQUIRED`).
  3. Play Console `applicationId` & production release keystore reconciliation.
  4. Replace/split legacy web GitHub Actions workflows without breaking web hosting.
  5. Additional expenditure: **RM0**.


---

## Master Mandate Audit & Verified Release Evidence (Latest Build)

### Accounts & Ownership
- **Development Account**: `Maadyjack` (continues development; zero forced workspace transfers).
- **Canonical Google Play Console Account**: `moesaffin@gmail.com` (required only for Play publishing, Play App Signing, and approved production administration).
- **Corporate Operating Account**: `mamduh@tgpu.my`.
- **Ownership Changes**: **None.**
- **Additional Expenditure**: **RM0.**

### Latest Verified Local Build & Signing Identity
- **Package Name (temporary)**: `com.aistudio.khalifaworld.khtgpu` (`namespace = "com.example"`)
- **Version**: `3.0.0-p0` (`versionCode = 1`)
- **APK File**: `app/build/outputs/apk/debug/app-debug.apk` (`22,411,957` bytes)
- **APK SHA-256**: `5398115f4d4a47809d4bee13beb33e452766bf0af16d6cf8854e00ac04683c0c`
- **Signing Key Type**: Development debug key (`debug.keystore`) — **NOT** a Google Play release upload key.
  - DN: `CN=Android Debug, O=Android, C=US`
  - Cert SHA-256: `e9c1a535bbdeb2b9e070d2cb0c9f657077b3fe5ce95067677c505d40880c8b25`
  - Cert SHA-1: `363bde4f662783e5faae55d0fec9669163a5aaf2`
  - Cert MD5: `9d189a75217a9c61d150a61b78699939`
- **Local Git State**: Build workspace is not a Git repository (`.git` absent); exact commit push and live GitHub Actions execution must be performed by Dot/founder from the synced repo.

### GitHub CI Conflict Resolution (Ready in `.github/workflows/`)
- Root cause of failed run `51634661012`: `azure-static-web-apps.yml` ran unconditionally on `push` to `main` expecting `index.html` at `/`.
- **Fix applied locally** (zero-cost):
  - `.github/workflows/azure-static-web-apps.yml`: Added legacy web `paths:` filter + step-level `test -f index.html` guard before deploy.
  - `.github/workflows/verify-family-navigation.yml`: Added legacy web `paths:` filter + step-level `test -f index.html` guard on both steps.
  - `.github/workflows/android-ci.yml`: Added native Android Gradle CI (JDK 17, child-safety forbidden-permissions check, `./gradlew :app:assembleDebug`, SHA-256 checksum, 14-day artifact upload).

### Public Repository & IP Exposure Audit
- Note: `debug.keystore.base64` exists in the template root (standard debug preview key only). **Never commit a production release upload keystore or signing passwords to a public repository.**
- Recommend keeping unreleased character source/design docs protected via a private GitHub branch/repo before public expansion; do not change repository visibility without founder approval.
- Keep `khalifah.tgpu.my` legacy web hosting intact from its working historical commit until separately retired.


---

## Final Polish, Stabilization & Mandatory Arabic Typography Standard (Latest Build)

### Critical Typography Fix — Genuine Google Fonts `Noto Kufi Arabic`
- **Root Cause Found**: The previously bundled `app/src/main/res/font/noto_kufi_arabic.ttf` (20,948 bytes, 211 glyphs) contained **zero** Arabic codepoints (`U+0600–U+06FF = 0`) and only Regular 400 weight, causing Arabic text to silently fall back to the system font.
- **Note on Attached ZIP**: No `Noto_Kufi_Arabic` ZIP attachment was present in this container workspace; the genuine variable TTF was downloaded directly from the official Google Fonts repository URL specified by the founder:
  - Source: `https://raw.githubusercontent.com/google/fonts/main/ofl/notokufiarabic/NotoKufiArabic%5Bwght%5D.ttf`
  - Bundled at: `app/src/main/res/font/noto_kufi_arabic_variable.ttf` (`434,204` bytes, SHA-256 `494f6b61469d7a02a2d63f0fc4930bb007388d8cfe551de5eb98354e100889f3`, `1,706` glyphs, `wght` axis `100.0..900.0`, `arabic_06xx=256`, `arabic_ext=144`, `latin=58`, `digits=10`, `GDEF/GPOS/GSUB=True`).
- **API 24–25 Static Fallbacks** (since variable font `FontVariation` requires API 26+): Official `notofonts/noto-fonts` static TTFs (`regular` 400, `medium` 500, `semibold` 600, `bold` 700; 849 glyphs each; `GDEF/GPOS/GSUB=True`) bundled alongside in `app/src/main/res/font/`.
- **Old Broken Subset Removed**: Deleted the 20 KB Latin-only `noto_kufi_arabic.ttf`.
- **SIL OFL 1.1 License**: Official `OFL.txt` (`4,382` bytes) from `google/fonts/ofl/notokufiarabic/OFL.txt` bundled inside the APK at `app/src/main/assets/fonts/OFL.txt` and placed at repo root `OFL.txt`.
- **Compose Typography Hierarchy (`Type.kt`)**:
  - Uses `NotoKufiArabicFamily` exclusively across every typography slot when Arabic is active (menus, navigation, headings, buttons, forms, dialogs, mini-games, notifications), binding weights **100–900** via `FontVariation.Settings(FontVariation.weight(...))` on API 26+.
  - Hierarchy: Body text `Regular 400`, Buttons & labels `Medium 500`, Section headings `SemiBold 600`, Main headings `Bold 700`.
  - Zero letter-spacing on Arabic (`0.sp`) to preserve connected shaping; generous Arabic `lineHeight` (`1.45×–1.65×`), `includeFontPadding = true`, and `lineHeight = 68.sp` on the `44.sp` Arabic Treasure Hunt word card to prevent diacritic clipping.
  - Preserves `FredokaDisplayFamily` for English & Bahasa Melayu display titles.
  - **100% offline**: Zero `ui-text-google-fonts`, zero `INTERNET` permission, zero external font requests.

### Final Polish & Stabilization Changes
- **Character Quality (`CharacterRig.kt`)**: Vertical foot lift during `WALK`, gold hijab side pin with specular gleam, robe/tunic hem embroidery, fringed scarf sway, shoe highlights, enhanced 4 facial expressions (dynamic blush, brow lift, iris size, smile highlights), and real heart/4-point sparkle `Path` particles.
- **Playable Village Quality & Space (`VillageScreen.kt`)**: Dominant `448.dp` village canvas, tighter chrome spacing, translucent `48.dp` emote buttons tucked inside bottom-end corner, NPC walk-to + wave interaction, placement-gated celebration, Walk-mode selected tile highlight, narrow/RTL top-bar overflow fix, harmonized palette/details with mini-game banners (geometric courtyard inlay, rounded cobbles, wildflowers, birds, footbridge, lotus, striped bakery awning, olive fruits, hanging lantern arch, tabby kitten).
- **Accessibility, Navigation & Safety**:
  - Fixed double-navigation on save in `CharacterCreatorScreen.kt`.
  - Enforced `48.dp` touch targets on `LanguageSwitcherRow` (`SharedComponents.kt`), `ModePill` (`VillageScreen.kt`), and `InventorLabScreen.kt` brush swatches.
  - Wrapped `Intent.createChooser` `ACTION_SEND` launches in `runCatching` (`PassportScreen.kt`, `ParentWorkspaceScreen.kt`).
- **CI Workflow (`.github/workflows/android-ci.yml`)**: Added `debug.keystore` bootstrap step (decodes `debug.keystore.base64` if present, otherwise generates an ephemeral CI debug keystore) before `./gradlew :app:assembleDebug --no-daemon`.
  - **CI Run `#51636123322` Disclosure**: Live GitHub Actions logs for run `#51636123322` are **not accessible** from this container (and no public indexed log exists), so we do not claim a confirmed remote log cause. Missing `debug.keystore` is a verified local CI gap fixed proactively.

### Latest Verified Build & Checksum
- **Package ID (unchanged)**: `com.aistudio.khalifaworld.khtgpu` (`namespace = "com.example"`, `3.0.0-p0`, `versionCode = 1`)
- **APK File**: `app/build/outputs/apk/debug/app-debug.apk`
- **APK Size**: `22,854,809` bytes
- **APK SHA-256**: `2a44aea0453d4899a19e4c46bd3294c0928cc1fc1432ea2a5c94fe440ced08a2`
- **Git Commit SHA**: Not available in container (`.git` absent); push and tag from synced GitHub workspace.
- **Unit Test Suite**: `./gradlew :app:testDebugUnitTest --no-daemon` succeeded with `NO-SOURCE` (0 unit tests exist yet).
- **Additional Expenditure**: **RM0.**

### Remaining Blockers (Development Paused for Independent Verification)
1. **Runtime Rendering & Gameplay QA (Dot / ChatGPT / Device)**: No emulator, AVD, or `adb` exists in this container. Visually verify rendered `Noto Kufi Arabic` weights (400/500/600/700), connected Arabic shaping, harakat clearance, and portrait/landscape phone + tablet RTL layouts on a real device/AVD.
2. **GitHub Push & CI Run `#51636123322`**: Push changes from the synced Git repository and verify live Android CI passes.
3. **Formal Scholar Review**: `Journey of Faith` missions remain `SCHOLAR_REVIEW_REQUIRED`.
4. **Play Console Reconciliation**: Reconcile `applicationId` and production release upload keystore on `moesaffin@gmail.com` before any Google Play upload.
5. **Web Asset Note**: This workspace is the native Android project only; legacy web assets (`khalifah.tgpu.my`) remain preserved separately in the original GitHub commit baseline.


---

## Official Brand Identity & Asset Consolidation (Final Branding Build)
- **Prior Reviewed Baseline (founder-cited)**: Commit `0e13ff7d55dba4e9da071735aa2ba0295fbbb213`, Android CI `#51640390625` passed.
- **Local Git Status**: `.git` is absent inside this build container — no new commit SHA was generated or pushed here. Push from the synced Git repository for Dot & ChatGPT acceptance testing.
- **Approved Master Logo Preserved**: Kept `khalifah-kecil-logo.png` (`1312×1199` RGBA) and `app/src/main/res/drawable/img_tgpu_khalifah_logo.png` intact (zero replacement concepts needed because the official approved emblem already exists).
- **Official Colour System Consolidated**: Added `app/src/main/res/values/colors.xml` matching `Color.kt` (`#0F4C3A`, `#156E55`, `#219690`, `#FBF7EE`, `#D79B2A`) plus exact corner sample `#0B4B3A` for seamless adaptive icon edges.
- **Android Icon & Native Splash Consolidation**:
  - `ic_launcher_foreground.xml`: Sized to `88dp` (`~56.7dp` cottage emblem inside `66dp` circular safe zone — zero clipped corners).
  - `ic_launcher_background.xml`: Exact `#0B4B3A` match.
  - `ic_launcher_monochrome.xml`: Added Android 13+ single-color themed icon silhouette, wired in `mipmap-anydpi-v26/ic_launcher.xml` & `ic_launcher_round.xml`.
  - Legacy mipmaps (`mdpi`–`xxxhdpi`): Regenerated crisp square (`76%` cottage) & true inscribed-circle transparent round (`66%` cottage) RGBA PNGs.
  - Native Android 12+ splash screen (`values-v31/themes.xml` + `ic_splash_logo.xml`): Warm cream `#FBF7EE` + centered approved emblem, zero artificial delay.
- **In-App Brand Consistency (`KhalifaBrandBadge`)**: Applied across Welcome/Onboarding, Character Creator header, Parental Math Gate, and a new **About Khalifa World** card inside Parent Workspace (with version `3.0.0-p0`, TGPU credit, offline privacy note, and `Noto Kufi Arabic` SIL OFL 1.1 attribution).
- **Official Marketing & Brand Kit (`brand/`)**: See `brand/BRAND_GUIDELINES.md` for complete inventory, dimensions, origins, and licenses:
  - `brand/logos/`: approved master PNG, symbol-only PNG, transparent & emerald `1024×1024` icon masters, vector `khalifa_world_mark.svg` & `khalifa_world_monochrome.svg`, light/dark horizontal lockup PNGs (`Fredoka`) + bilingual RTL lockup SVGs (`Fredoka` + `Noto Kufi Arabic`).
  - `brand/play_store/`: `ic_google_play_512.png` (`512×512`), `feature_graphic_1024x500.png` (`1024×500`, composited from real `img_village_hero.jpg` + cottage emblem + `Fredoka`), and promotional banner copies.
- **Latest Verified Build**:
  - **APK Path**: `app/build/outputs/apk/debug/app-debug.apk`
  - **APK Size**: `22,855,923` bytes
  - **APK SHA-256**: `ff6b47774c4f235dc7aaaf3e95dccb66cc8e5c86fb7b44bf6cc167da0664d2f7`
  - **Package ID (unchanged)**: `com.aistudio.khalifaworld.khtgpu` (`3.0.0-p0`, `versionCode = 1`)
  - **Unit Test Task**: `./gradlew :app:testDebugUnitTest --no-daemon` → `BUILD SUCCESSFUL` (`NO-SOURCE`).
  - **Permissions**: Zero forbidden/dangerous/network/ad permissions.
- **Not Uploaded / RM0**: No Google Play upload, no production deployment, no ownership transfer, no Firebase/paid services, **Additional expenditure: RM0.**
- **Stopped for Independent Verification**: Ready for Dot & ChatGPT AVD screenshot capture (launcher, splash, onboarding, village, games, parent workspace + About) and acceptance testing.


