# Khalifa World 3.0 — Build a Better World (Android)

Native **Kotlin + Jetpack Compose + Material 3** Android rewrite of `tgpu-digital-ecosystem/khalifah-kecil`.

## Overview
- **Tagline**: *Build a Better World.* — *Play. Create. Explore. Grow with Faith.*
- **Audience**: Children aged **6–10** (supports 4–12 in profile setup).
- **Languages**: **English (`en`)**, **Bahasa Melayu (`ms`)**, **Arabic (`ar` with full RTL + bundled `Noto Kufi Arabic`)**.
- **Privacy**: 100% offline-first local storage (`khalifa_world_state_v3.json`), zero ads, zero tracking, zero chat, zero dangerous permissions.

## P0 Features
- Interactive 2.5D isometric village (`My KHALIFA Village`) with building placement, recoloring, removal/refund, sky theme toggle, 4 garden farming plots, and 3 village animals.
- Original customizable explorer avatar (modest/cultural outfits, hijab/kufi/sun hat, backpacks, accessories).
- Three playable mini-games: **Garden Guardian**, **Honest Shopkeeper**, **Arabic Treasure Hunt**.
- **20 curated educational missions** across 5 playable regions (preserving all 5 original Khalifah Kecil RealWorld missions + 15 new missions) plus P1/P2 region previews (`Ramadan Village`, `World of Cultures`).
- **Life Skills Passport** (private record, quick note, `Intent.ACTION_SEND` summary share) and **Little Inventor Lab** (touch sketchpad + 3-idea journal).
- **Protected Parent & Guardian Workspace** (math parental gate, multi-child profiles, playtime break reminder, independent audio/reduced-motion toggles, adult observation notes, offline family activity ideas, content review register summary, JSON export, two-step full data deletion).

## Project Identity & Build
- `namespace`: `com.example`
- Temporary `applicationId`: `com.aistudio.khalifaworld.khtgpu` (reconcile against TGPU Play Console before production release)
- Build system: Gradle Kotlin DSL (`compileSdk = 36`, `minSdk = 24`, `targetSdk = 36`)
- Debug build: `./gradlew :app:assembleDebug` (uses existing `debug.keystore`)

## Documentation
- `HANDOVER.md` — Repo, signing, governance, and release blockers
- `GAME_DESIGN_DOCUMENT.md` — Core loop, visual direction, and economy
- `PRODUCT_ROADMAP.md` — P0 / P1 / P2 / P3 milestones
- `CONTENT_REVIEW_REGISTER.md` — Review status for all 20 missions (`Journey of Faith` pending scholar sign-off)
- `CHILD_SAFETY_SPEC.md` — Privacy & compliance architecture checklist
- `COMPETITOR_RESEARCH.md` — Positioning notes and live-research follow-ups
- `TEST_EVIDENCE.md` — Build evidence, APK checksum, and manual QA checklist
