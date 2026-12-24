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
