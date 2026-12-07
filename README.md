# GPT File Bridge — 0.1.0-alpha

Android 8+ / API 26–35 build configuration. Read-only file bridge. No INTERNET permission, no cloud sync, no API keys. Select local folders in Android's picker, or open a single file. Persisted read permissions can be revoked. English UI; Ukrainian on Ukrainian/Russian system locales.

## Build
JDK 17, Gradle 8.9, Android SDK 35. Run `gradle :app:assembleDebug` or open in Android Studio. GitHub Actions builds the debug APK and runs lint on push or manual dispatch. APK is in Actions artifacts. Debug build, not a stable release.

## Usage and constraints
- Choose on-device documents in Android's picker. Cloud-provider pickers may fetch remote files. Android 11+ restricts root grants, Downloads root and Android/data; select a subfolder or individual file.
- File-name search across at most 2,500 supported files, up to 200 displayed. On-demand content search across first 100 sorted files. Refresh to rescan.
- Plain UTF-8 text, source code, JSON/XML/HTML (raw), PDF (text layer, first 100 pages), DOCX (main body), EPUB (archive order), ZIP (entry names). No OCR, XLSX, local AI, direct ChatGPT connector, API integration, or original-file editing yet.
- Input <=16 MiB; preview <=100,000 characters; ZIP <=300 entries, 2 MiB per expanded entry, 16 MiB total. Review and select up to 24,000 characters before Android share chooser. If ChatGPT is not a share target, copy and paste. Receiving services may upload the text.
- Temporary preview edits are not saved. Original files are not modified.
- Test on device: grant/revoke access, restart, local search in airplane mode, share cancellation, rotation, font scaling, corrupt and oversized archives.
- Source license: Apache-2.0 (https://www.apache.org/licenses/LICENSE-2.0). PDFBox-Android is Apache-2.0 licensed.
