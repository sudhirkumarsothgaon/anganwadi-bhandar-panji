# आँगनवाड़ी खाद्यान्न भंडार एवं वितरण पंजी (ICDS - 100% Offline)

समेकित बाल विकास सेवा (ICDS) आँगनवाड़ी केन्द्र के लिए **100% Offline** खाद्यान्न भंडार एवं वितरण पंजी — Android **APK**, Play Store **AAB**, और **PWA (Web App)**।

## Direct Links

- **Short Android APK Download (Latest v1.6.0, 70 KB):**
  https://sudhirkumarsothgaon.github.io/anganwadi-bhandar-panji/app.apk
- **Android APK Download (v1.6.0, 70 KB):**
  https://sudhirkumarsothgaon.github.io/anganwadi-bhandar-panji/Anganwadi_Bhandar_Panji_v1.6.0.apk
- **Backup APK Download (GitHub Raw):**
  https://github.com/sudhirkumarsothgaon/anganwadi-bhandar-panji/raw/main/app.apk
- **Live PWA App (Browser / Install App):**
  https://sudhirkumarsothgaon.github.io/anganwadi-bhandar-panji/
- **Privacy Policy (Google Play / App Stores):**
  https://sudhirkumarsothgaon.github.io/anganwadi-bhandar-panji/privacy-policy.html
- **Google Play Store App Bundle (`.aab`, v1.6.0, Android 16 / API 36):**
  https://sudhirkumarsothgaon.github.io/anganwadi-bhandar-panji/Anganwadi_Bhandar_Panji_v1.6.0.aab
- **Store Listing Text & Data Safety Guide:** [PLAY_STORE_LISTING.md](PLAY_STORE_LISTING.md)
- **Store Graphics (`512×512` icon, `1024×500` feature graphic, screenshots):** [store-assets/](store-assets/)

## Android Phone par APK Install Kaise Karein

1. Upar diye gaye **Android APK Download** link par tap karein.
2. Download hone ke baad `Anganwadi_Bhandar_Panji_v1.6.0.apk` (ya `app.apk`) file par tap karein.
   - *(Note: `v1.6.0` same `v1.4.0` / `v1.5.0` key se signed hai, isliye un par seedha update ho jayega. Agar phone par `v1.3.0` ya usse purana version hai, to pehle Excel/CSV backup karke purana uninstall karein, phir `v1.6.0` install karein.)*
3. Agar Android **"Install unknown apps"** / **"Allow from this source"** pooche, to **Settings** mein **Allow** karein.
4. **"Install"** par tap karein (agar Play Protect warning dikhe, to **"More details" → "Install anyway"** dabayein).
5. Home screen par **आँगनवाड़ी भंडार पंजी** kholein — bina internet ke chalega!

## PWA Install (Chrome / Safari)

- **Android (Chrome):** Live PWA link kholein → **3 dots (⋮)** → **"Install app"** / **"Add to Home screen"**.
- **iPhone (Safari):** Live PWA link kholein → **Share** → **"Add to Home Screen"**.
- **Laptop (Chrome/Edge):** Address bar ke right side mein **Install** icon click karein.

## Disclaimer

This app is an **independent, unofficial helper tool** for personal record-keeping and is **not** affiliated with or endorsed by any government agency or ICDS.

## Fixes Included

- Fixed misplaced service worker `<script>` registration inside `exportToExcel()` in `index.html` and moved it before `</body>`.
- Fixed misaligned `प्राप्त:` and `कुल योग:` table headers in Tab 2 (`rowspan="3"` on `बच्चे 3 वर्ष से छोटे`).
- Bumped service worker cache to `bhandar-panji-v2`.
- Built offline Android WebView APK and Play-compliant AAB (`versionCode 7`, `v1.6.0`, `targetSdk 36` / Android 16, `minSdk 24`, no `INTERNET` permission) with native `Downloads` export (`AndroidAPI.saveFile`) and Print / Save-PDF support.
- **v1.1.0:** Cleared hardcoded sample center details (`name`, `code`, `project`, `district`, `monthYear`, dates), removed sample June 2024 entries and sample-loader button, set all opening (`पूर्व अवशेष`) and received stock/beneficiaries to `0`, bumped `STORAGE_KEY` to `v2`, and bumped service worker cache to `bhandar-panji-v3`.
- **v1.2.0:** Replaced `चना दाल` with `मसूर दाल`.
- **v1.3.0:** Removed `मसूर दाल` and restored original 17 items (`चना दाल` only, zero `avshesh` & blank center); bumped service worker cache to `bhandar-panji-v5`.
- **v1.4.0 (`versionCode 5`):** Added Ration Auto-Calculator (Tab 1 auto-fill + Tab 5A editable gram rates), Monthly Requirement & Shortage Calculator (Tab 5B), In-App Quick Math Calculator (`+`, `−`, `×`, `÷`, `%`, `g ↔ kg`), and live row calculations in Tab 3 (`खाद्यान्न स्टॉक`); removed Cost/Bill Calculator (`₹`); bumped service worker cache to `bhandar-panji-v7`; rebuilt signed `Anganwadi_Bhandar_Panji_v1.4.0.apk` / `app.apk` and `Anganwadi_Bhandar_Panji_v1.4.0.aab`.
- **v1.5.0 (`versionCode 6`):** Added **A4 Print View & Page Setup** modal with live scaled preview (`A4`/`A3`/`Legal`, `Landscape`/`Portrait`, margins, cell padding, font size `4.5–12pt`, first-column width, `Auto A4 Fit`), column chooser (attendance & 17 items individually, `Part 1 (1–9)` / `Part 2 (10–17)` / `Active Only`, `Spent + Balance` / `Spent Only` / `Balance Only`), optional header/stock/total/signature blocks, stock & monthly print views, dedicated `#printRoot` print layout, and Android native `printPageWithSetup()` orientation/size bridge; bumped service worker cache to `bhandar-panji-v8`; signed with the same `v1.4.0` key (`SHA-256: 30:25:FF:53:...5B:0F:F1`).
- **v1.6.0 (`versionCode 7`):** Added **Poshan Tracker Quick-Launch & Offline Helper** — header button (`📲 पोषण ट्रैकर`) launching official `com.poshantracker` (Play Store fallback via `<queries>`, zero `INTERNET` permission) + web portal shortcut (`poshantracker.in`), and **Tab 6 (`6. पोषण ट्रैकर`)** with unofficial disclaimer, Tab 1 attendance pull, daily tracking checklist (`AWC Open`, `Morning Snacks`, `HCM`, `THR`, `Home Visits`, `Growth Monitoring`, `SAM/MAM`, `ECCE`, `VHSND/CBE`), copy-ready summary box, saved history KPIs/table, and UTF-8 CSV export; bumped service worker cache to `bhandar-panji-v9`; signed with the same `v1.4.0` / `v1.5.0` key.
