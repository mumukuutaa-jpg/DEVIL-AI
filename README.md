# DEVIL AI

Autonomous Personal Intelligence System — Android Edition

A modular personal intelligence app for Android, built with Kotlin + Jetpack Compose + Hilt.

## Architecture

| Module | Responsibility |
|--------|---------------|
| CORTEX | Intent routing, task decomposition, model selection |
| MEMORY | Durable records: projects, tasks, people, commitments |
| VISION | Screen capture (MediaProjection) + accessibility tree |
| CONTROL | AccessibilityService enforcement + app actions |
| VOICE | Native realtime audio; offline TTS fallback |
| DISCIPLINE | Focus policies, activity interpretation |
| NEXUS | OAuth connectors: Gmail, Calendar, Drive, Sheets, YouTube |
| CLOUD | Companion worker node sync + background jobs |
| RESEARCH | Verified information, competitor analysis |
| PREDICT | Deadline risk, schedule alternatives |
| GUARDIAN | Permission gate, credential boundary, audit |

## Build

```bash
./gradlew assembleDebug
```

The debug APK is output to `app/build/outputs/apk/debug/`.

## CI/CD

Every push to `main` triggers a GitHub Actions build. Artifacts are available at:
`https://github.com/mumukuutaa-jpg/DEVIL-AI/actions`

## Security

- **No secrets committed.** API keys, tokens and credentials are read at runtime from Android Keystore / GitHub Secrets only.
- Public repository: never commit `*.keystore`, `.env`, `*credentials*`, tokens or personal data.
- See [SPEC.md](./SPEC.md) for the full product specification.

## License

Private / All rights reserved.
