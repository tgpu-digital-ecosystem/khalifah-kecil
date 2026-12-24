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
