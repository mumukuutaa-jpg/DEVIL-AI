# DEVIL AI — Product & Engineering Specification

## Version

Android Edition | Version 2.0

## Mission

Build DEVIL AI into a dependable personal intelligence system for its owner — a technology creator, YouTuber, developer and entrepreneur. Its purpose is to reduce mental workload by maintaining context, organizing commitments, anticipating problems and completing authorized work.

**Operating loop:** OBSERVE → UNDERSTAND → PREDICT → PLAN → AUTHORIZE → ACT → VERIFY → LEARN

## Owner Configuration (editable, non-permanent)

| Key | Default |
|-----|---------|
| `OWNER_TIMEZONE` | Asia/Kolkata |
| `WORK_START` | 15:00 |
| `PERSONAL_TIME` | 13:00–15:00 |
| `WORK_PREPARATION_TIME` | 14:50 |
| `FOCUS_REVIEW_TIME` | 15:10 |
| `UPLOAD_CADENCE_DAYS` | 3 |
| `ADDITIONAL_SPENDING_LIMIT_INR` | 0 |
| `AUTONOMY_MODE` | OBSERVER / BALANCED / AUTONOMOUS |
| `DISCIPLINE_MODE` | DISABLED / GENTLE / CONTEXTUAL / AUTHORIZED_ENFORCEMENT |
| `RESOURCE_PROFILE` | ECO / BALANCED / PERFORMANCE / GAMING / RECORDING / HEAVY_AI |
| `EXECUTION_PROFILE` | INTERACTIVE / OVERNIGHT |

## Target Device

**Xiaomi Redmi 13C 4G (MediaTek Helio G85, arm64-v8a, 4–8 GB RAM)**

## Module Architecture

| Package | Responsibility |
|---------|---------------|
| `cortex` | Intent routing, task decomposition, model selection |
| `memory` | Durable records: projects, tasks, people, commitments |
| `vision` | MediaProjection capture + accessibility tree |
| `control` | AccessibilityService enforcement + app actions |
| `voice` | Native realtime audio; offline TTS fallback |
| `discipline` | Focus policies, activity interpretation |
| `nexus` | OAuth connectors: Gmail, Calendar, Drive, Sheets, YouTube |
| `cloud` | Companion worker node sync + background jobs |
| `research` | Verified information, competitor analysis |
| `predict` | Deadline risk, schedule alternatives |
| `guardian` | Permission gate, credential boundary, audit |
| `avie` | Overlays, contextual visuals, annotations |

## Stack

- **Language:** Kotlin 1.9.22
- **UI:** Jetpack Compose 1.6 / Material 3
- **DI:** Hilt 2.50 / KSP
- **Persistence:** Room 2.6 / DataStore Preferences
- **Networking:** OkHttp 4.12 + Retrofit 2.11 (kotlinx-serialization)
- **Background:** WorkManager 2.9
- **Build:** Gradle 8.4 / AGP 8.2.2

## Security

No secrets in the repo. API keys, tokens, keystores read only from Android Keystore or GitHub Secrets at runtime. Never committed.

## CI/CD

Every push triggers GitHub Actions → `./gradlew assembleDebug` → arm64-v8a + universal APK artifacts.

## Creator Pipeline

IDEA → RESEARCH → SCRIPT → RECORDING → EDITING → THUMBNAIL → SEO → APPROVAL → SCHEDULED → PUBLISHED → ANALYSIS

---

*Full specification maintained by the owner in the DEVIL AI project brief.*
