# GPT File Bridge — 0.1.0-alpha

Read-only Android file bridge (Android 8+). No INTERNET permission, no cloud sync, no API keys. Select on-device folders or individual documents. English UI; Ukrainian on Ukrainian/Russian system locales.

Build: JDK 17, Gradle 8.9, Android SDK 35. Run gradle :app:assembleDebug. GitHub Actions runs lint and assembles a debug APK for testing; see Actions artifacts.

Limits: 2,500 supported files, 200 visible results, first 100 sorted files for content search, 16 MiB input, 100,000 preview characters, PDF first 100 pages, ZIP 300 entries / 2 MiB per entry / 16 MiB total. DOCX main body; EPUB archive order; ZIP entry names; plain UTF-8 text and source. No OCR, XLSX, persistent text index, direct ChatGPT connector, API or local AI yet. Share up to 24,000 selected characters via Android chooser, or copy and paste manually. Receiving services may upload text. No original files are modified. Cloud document providers may fetch files independently; choose on-device storage.

Android 11+ limits root folder grants including Downloads root and Android/data. Select a subfolder or individual file. Test permissions, airplane mode, restart, rotation, corrupt and oversized files on a device before stable release.

Source license: Apache-2.0 (https://www.apache.org/licenses/LICENSE-2.0). PDFBox-Android is Apache-2.0 licensed.
