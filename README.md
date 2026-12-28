# आँगनवाड़ी खाद्यान्न भंडार एवं वितरण पंजी (ICDS - 100% Offline)

समेकित बाल विकास सेवा (ICDS) आँगनवाड़ी केन्द्र के लिए **100% Offline** खाद्यान्न भंडार एवं वितरण पंजी — Android **APK** और **PWA (Web App)** दोनों रूप में उपलब्ध।

## Direct Links

- **Android APK Download (v1.0.0):**
  [Anganwadi_Bhandar_Panji_v1.0.0.apk](https://github.com/sudhirkumarsothgaon/anganwadi-bhandar-panji/releases/download/v1.0.0/Anganwadi_Bhandar_Panji_v1.0.0.apk)
- **Live PWA App (Browser / Install App):**
  https://sudhirkumarsothgaon.github.io/anganwadi-bhandar-panji/
- **Releases Page:**
  https://github.com/sudhirkumarsothgaon/anganwadi-bhandar-panji/releases/latest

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

## Fixes Included

- Fixed misplaced service worker `<script>` registration inside `exportToExcel()` in `index.html` and moved it before `</body>`.
- Fixed misaligned `प्राप्त:` and `कुल योग:` table headers in Tab 2 (`rowspan="3"` on `बच्चे 3 वर्ष से छोटे`).
- Bumped service worker cache to `bhandar-panji-v2`.
- Wrapped in an offline Android WebView APK (`in.icds.anganwadi.bhandarpanji`, API 24–35) with native `Downloads` export (`AndroidAPI.saveFile`) and native Print / Save-PDF support, requiring no internet permission.
