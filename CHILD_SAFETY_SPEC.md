# KHALIFA World 3.0 — Child Safety & Privacy Specification

## Core Architecture Guarantees (P0)
- **Zero Dangerous Permissions**: `AndroidManifest.xml` declares **no** `CAMERA`, `RECORD_AUDIO`, `ACCESS_FINE_LOCATION`, `READ_MEDIA_IMAGES`, `READ_MEDIA_VIDEO`, `INTERNET`, or `AD_ID` permissions.
- **100% Local-Only Storage**: Progress is stored exclusively on-device using atomic JSON file writes (`khalifa_world_state_v3.json` in internal `filesDir`). `android:allowBackup="false"` prevents silent cloud backups.
- **Zero Third-Party Tracking or Ads**: No analytics SDKs, advertising SDKs, crash telemetry beacons, or cross-app identifiers are included.
- **Zero Social Risks**: No public profiles, no user-to-user chat, no leaderboards, no external hyperlinks inside the child play loop, and no open-ended AI chatbots.
- **Zero Monetization Traps**: No in-app purchases, loot boxes, gacha, or fear-of-missing-out streak penalties. All game coins/wood/seeds are explicitly labelled as fictional play tokens.

## Regional Compliance Checklist (Pre-Release Verification)
| Framework | P0 Design Alignment | Remaining Pre-Release Legal Check |
| --- | --- | --- |
| **Google Play Families Policy** | Zero ads, zero tracking, math parental gate before exports/settings/deletion | Confirm Privacy Policy URL & Play Console Data Safety form |
| **COPPA (US)** | No personal data transmitted off-device; nickname only; parent consent toggle & full delete | Legal review before US distribution |
| **GDPR / UK Children's Code** | Privacy by default, zero profiling, data export (JSON), full local erasure, gentle break reminders | Publish DPO/contact details & plain-language privacy notice |
| **Malaysia PDPA** | Local-only storage, clear consent toggle, EN/BM languages | Reconcile corporate entity details (`mamduh@tgpu.my`) in notice |
| **GCC Regional Expectations** | Modest cultural character defaults, RTL Arabic, scholar-review flagging | Complete formal scholar sign-off on `Journey of Faith` |

## Parental Controls Implemented
- Randomized multiplication **Parental Math Gate** (`a × b`) protecting Parent & Guardian Workspace.
- **Multi-child nickname profiles** (zero photos or biometric capture).
- **Playtime Limit Slider (10–90 min)** + respectful **Real-World Break Reminder** dialog.
- Independent **SFX**, **Ambient (default OFF)**, **Narration**, and **Reduced Motion** toggles.
- **JSON Backup Export** via Android system share sheet (`Intent.ACTION_SEND`).
- **Two-Step Confirmed Full Local Data Deletion**.


---

## Parental Gate Assessment & Permission Verification Audit
- **Permission Audit Executed (`PERMISSION_AUDIT_PASS`)**: Verified `app/src/main/AndroidManifest.xml` contains zero occurrences of `CAMERA`, `RECORD_AUDIO`, `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`, `READ_MEDIA_IMAGES`, `READ_MEDIA_VIDEO`, `AD_ID`, or `INTERNET`.
- **Passport External Share Gate**: `PassportScreen.kt` **Share Summary** (`Intent.ACTION_SEND`) is gated behind a randomized multiplication check (`4..9 × 3..7`).
- **Honest Gate Limitation**: A multiplication prompt is a **basic child-barrier** suitable for blocking accidental taps by younger children (6–8). It does **NOT** verify adult identity and may be solved by older children (9–10+). Do not claim legal/cryptographic adult identity verification based on this gate alone.
- **Recommended P1 Hardening** (if external sharing or cloud sync is ever approved): Parent-set PIN stored locally (hashed with Android Keystore / salt) or device biometric prompt strictly for the parent (`BiometricPrompt`) without collecting any child biometrics.
