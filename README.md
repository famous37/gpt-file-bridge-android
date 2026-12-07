# GPT File Bridge — 0.2.0-alpha

Read-only Android file bridge (Android 8+). No INTERNET permission, no cloud sync, no API keys. Select on-device folders or individual documents. English UI; Ukrainian on Ukrainian/Russian system locales.

Build: JDK 17, Gradle 8.9, Android SDK 35. Run gradle :app:assembleDebug. GitHub Actions runs lint and assembles a debug APK for testing; see Actions artifacts.

Library scan and content search have no fixed file-count cap. Results use recycled list rows; scan/search show progress and can be cancelled between files or provider operations. Content search is sequential and uses extracted previews, not full-document indexing. Limits: 16 MiB input, 100,000 preview characters, PDF first 100 pages, ZIP 300 entries / 2 MiB per entry / 16 MiB total. DOCX main body; EPUB archive order; ZIP entry names; plain UTF-8 text and source. No OCR, XLSX, persistent text index, direct ChatGPT connector, API or local AI yet. Share up to 24,000 selected characters via Android chooser, or copy the selection using the explicit clipboard action and paste manually. Receiving services may upload text. No original files are modified. Cloud document providers may fetch files independently; choose on-device storage.

Android 11+ limits root folder grants including Downloads root and Android/data. Select a subfolder or individual file. Test permissions, airplane mode, restart, rotation, corrupt and oversized files on a device before stable release.

Source license: Apache-2.0 (https://www.apache.org/licenses/LICENSE-2.0). PDFBox-Android is Apache-2.0 licensed.

Debug APKs built on different GitHub-hosted runners may have different signing certificates. Android cannot update an installed APK signed by a different key. A stable signing configuration is required for reliable in-place updates; uninstalling clears app data and folder grants.
