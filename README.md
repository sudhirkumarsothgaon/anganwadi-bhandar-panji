# आँगनवाड़ी खाद्यान्न भंडार एवं वितरण पंजी (ICDS - 100% Offline)

समेकित बाल विकास सेवा (ICDS) आँगनवाड़ी केन्द्र के लिए **100% Offline** खाद्यान्न भंडार एवं वितरण पंजी — Android **APK**, Play Store **AAB**, और **PWA (Web App)**।

## Direct Links

- **Android APK Download (1-Click, v1.0.0, 46 KB):**
  https://sudhirkumarsothgaon.github.io/anganwadi-bhandar-panji/Anganwadi_Bhandar_Panji_v1.0.0.apk
- **Backup APK Download (GitHub Raw):**
  https://github.com/sudhirkumarsothgaon/anganwadi-bhandar-panji/raw/main/Anganwadi_Bhandar_Panji_v1.0.0.apk
- **Live PWA App (Browser / Install App):**
  https://sudhirkumarsothgaon.github.io/anganwadi-bhandar-panji/
- **Privacy Policy (Google Play / App Stores):**
  https://sudhirkumarsothgaon.github.io/anganwadi-bhandar-panji/privacy-policy.html
- **Google Play Store App Bundle (`.aab`, Android 16 / API 36):**
  https://sudhirkumarsothgaon.github.io/anganwadi-bhandar-panji/Anganwadi_Bhandar_Panji_v1.0.0.aab
- **Store Listing Text & Data Safety Guide:** [PLAY_STORE_LISTING.md](PLAY_STORE_LISTING.md)
- **Store Graphics (`512×512` icon, `1024×500` feature graphic, screenshots):** [store-assets/](store-assets/)

## Android Phone par APK Install Kaise Karein

1. Upar diye gaye **Android APK Download** link par tap karein.
2. Download hone ke baad `Anganwadi_Bhandar_Panji_v1.0.0.apk` file par tap karein.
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
- Built offline Android WebView APK (`targetSdk 35`) and Play-compliant AAB (`targetSdk 36` / Android 16, `minSdk 24`, no `INTERNET` permission) with native `Downloads` export (`AndroidAPI.saveFile`) and Print / Save-PDF support.
