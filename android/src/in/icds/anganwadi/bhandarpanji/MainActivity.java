package in.icds.anganwadi.bhandarpanji;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Insets;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.provider.MediaStore;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends Activity {
    private static final int REQ_STORAGE = 1001;
    private static final String START_URL = "file:///android_asset/www/index.html";

    private WebView webView;
    private String pendingFileName;
    private String pendingContent;

    @SuppressLint({"SetJavaScriptEnabled", "JavascriptInterface"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(Color.parseColor("#9a3412"));
            window.setNavigationBarColor(Color.WHITE);
        }

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.parseColor("#9a3412"));
        root.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));

        // Handle system bar & keyboard insets cleanly on Android 15/16 edge-to-edge and older versions.
        root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @Override
            public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                int left, top, right, bottom;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    Insets bars = insets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.ime());
                    left = bars.left;
                    top = bars.top;
                    right = bars.right;
                    bottom = bars.bottom;
                } else {
                    left = insets.getSystemWindowInsetLeft();
                    top = insets.getSystemWindowInsetTop();
                    right = insets.getSystemWindowInsetRight();
                    bottom = insets.getSystemWindowInsetBottom();
                }
                v.setPadding(left, top, right, bottom);
                return insets;
            }
        });

        webView = new WebView(this);
        webView.setBackgroundColor(Color.parseColor("#f4f6f9"));
        webView.setLayoutParams(new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
        ));

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setTextZoom(100);
        settings.setSupportMultipleWindows(false);

        webView.addJavascriptInterface(new AndroidBridge(), "AndroidAPI");

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String url = request.getUrl() != null ? request.getUrl().toString() : "";
                return !url.startsWith("file:///android_asset/");
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                // Bridge window.print() to Android's native Print / Save-as-PDF manager.
                view.evaluateJavascript(
                        "window.print = function(){ if (window.AndroidAPI && window.AndroidAPI.printPage) { window.AndroidAPI.printPage(); } };",
                        null
                );
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onJsAlert(WebView view, String url, String message, final JsResult result) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle(R.string.app_name)
                        .setMessage(message)
                        .setPositiveButton(android.R.string.ok, (d, w) -> result.confirm())
                        .setOnCancelListener(d -> result.cancel())
                        .show();
                return true;
            }

            @Override
            public boolean onJsConfirm(WebView view, String url, String message, final JsResult result) {
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle(R.string.app_name)
                        .setMessage(message)
                        .setPositiveButton(android.R.string.ok, (d, w) -> result.confirm())
                        .setNegativeButton(android.R.string.cancel, (d, w) -> result.cancel())
                        .setOnCancelListener(d -> result.cancel())
                        .show();
                return true;
            }
        });

        root.addView(webView);
        setContentView(root);
        root.requestApplyInsets();

        if (savedInstanceState != null) {
            webView.restoreState(savedInstanceState);
        } else {
            webView.loadUrl(START_URL);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (webView != null) {
            webView.saveState(outState);
        }
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQ_STORAGE && pendingFileName != null && pendingContent != null) {
            String fName = pendingFileName;
            String body = pendingContent;
            pendingFileName = null;
            pendingContent = null;
            saveLegacy(fName, body, grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED);
        }
    }

    private String sanitizeFileName(String rawName) {
        if (rawName == null || rawName.trim().isEmpty()) {
            return "Anganwadi_Bhandar_Panji.xls";
        }
        String cleaned = rawName.trim().replaceAll("[\\\\/:*?\"<>|\\r\\n]+", "_");
        return cleaned.isEmpty() ? "Anganwadi_Bhandar_Panji.xls" : cleaned;
    }

    private String detectMimeType(String fileName) {
        String lower = fileName.toLowerCase();
        if (lower.endsWith(".csv")) return "text/csv";
        if (lower.endsWith(".xls")) return "application/vnd.ms-excel";
        if (lower.endsWith(".html") || lower.endsWith(".htm")) return "text/html";
        return "application/octet-stream";
    }

    private byte[] withUtf8Bom(String content) {
        String safe = content == null ? "" : content;
        if (!safe.startsWith("\uFEFF")) {
            safe = "\uFEFF" + safe;
        }
        return safe.getBytes(StandardCharsets.UTF_8);
    }

    private void showToast(final String message) {
        runOnUiThread(() -> Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show());
    }

    private void saveViaMediaStore(String fileName, String content) {
        try {
            ContentValues values = new ContentValues();
            values.put(MediaStore.Downloads.DISPLAY_NAME, fileName);
            values.put(MediaStore.Downloads.MIME_TYPE, detectMimeType(fileName));
            values.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
            values.put(MediaStore.Downloads.IS_PENDING, 1);

            ContentResolver resolver = getContentResolver();
            Uri uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);
            if (uri == null) {
                throw new IllegalStateException("MediaStore insert failed");
            }
            try (OutputStream out = resolver.openOutputStream(uri)) {
                if (out == null) {
                    throw new IllegalStateException("Cannot open output stream");
                }
                out.write(withUtf8Bom(content));
                out.flush();
            }
            values.clear();
            values.put(MediaStore.Downloads.IS_PENDING, 0);
            resolver.update(uri, values, null, null);
            showToast("Downloads में सेव हो गया: " + fileName);
        } catch (Exception e) {
            showToast("फ़ाइल सेव नहीं हो सकी: " + e.getMessage());
        }
    }

    @SuppressWarnings("deprecation")
    private void saveLegacy(String fileName, String content, boolean usePublicDownloads) {
        try {
            File dir = usePublicDownloads
                    ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                    : getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
            if (dir == null) {
                dir = getFilesDir();
            }
            if (!dir.exists() && !dir.mkdirs()) {
                throw new IllegalStateException("Cannot create Downloads directory");
            }
            File target = new File(dir, fileName);
            try (FileOutputStream fos = new FileOutputStream(target)) {
                fos.write(withUtf8Bom(content));
                fos.flush();
            }
            showToast("सेव हो गया: " + target.getAbsolutePath());
        } catch (Exception e) {
            showToast("फ़ाइल सेव नहीं हो सकी: " + e.getMessage());
        }
    }

    private final class AndroidBridge {
        @JavascriptInterface
        public void saveFile(String fileName, String content) {
            final String safeName = sanitizeFileName(fileName);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                saveViaMediaStore(safeName, content);
            } else if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    == PackageManager.PERMISSION_GRANTED) {
                saveLegacy(safeName, content, true);
            } else {
                pendingFileName = safeName;
                pendingContent = content;
                runOnUiThread(() -> requestPermissions(
                        new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                        REQ_STORAGE
                ));
            }
        }

        @JavascriptInterface
        public void printPage() {
            printPageWithSetup("A4", true);
        }

        @JavascriptInterface
        public void printPageWithSetup(String paperSize, boolean landscape) {
            runOnUiThread(() -> {
                if (webView == null) return;
                PrintManager pm = (PrintManager) getSystemService(Context.PRINT_SERVICE);
                if (pm == null) {
                    showToast("प्रिंट सेवा उपलब्ध नहीं है");
                    return;
                }
                PrintAttributes.MediaSize baseSize = PrintAttributes.MediaSize.ISO_A4;
                if ("A3".equalsIgnoreCase(paperSize)) {
                    baseSize = PrintAttributes.MediaSize.ISO_A3;
                } else if ("Legal".equalsIgnoreCase(paperSize)) {
                    baseSize = PrintAttributes.MediaSize.NA_LEGAL;
                }
                PrintAttributes.MediaSize oriented = landscape
                        ? baseSize.asLandscape()
                        : baseSize.asPortrait();

                String jobName = "Anganwadi_Bhandar_Panji";
                PrintDocumentAdapter adapter = webView.createPrintDocumentAdapter(jobName);
                PrintAttributes attrs = new PrintAttributes.Builder()
                        .setMediaSize(oriented)
                        .setMinMargins(PrintAttributes.Margins.NO_MARGINS)
                        .build();
                pm.print(jobName, adapter, attrs);
            });
        }

        @JavascriptInterface
        public void openPoshanTracker() {
            runOnUiThread(() -> {
                final String pkg = "com.poshantracker";
                try {
                    Intent launch = getPackageManager().getLaunchIntentForPackage(pkg);
                    if (launch != null) {
                        launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(launch);
                        return;
                    }
                } catch (Exception ignored) {
                    // Fall through to Play Store
                }
                try {
                    Intent market = new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + pkg));
                    market.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(market);
                    showToast("Poshan Tracker इंस्टॉल नहीं है — Play Store खुल रहा है");
                } catch (ActivityNotFoundException e) {
                    try {
                        Intent web = new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + pkg));
                        web.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(web);
                    } catch (Exception ex) {
                        showToast("Poshan Tracker ऐप फ़ोन में नहीं मिला");
                    }
                }
            });
        }

        @JavascriptInterface
        public void openPoshanWeb() {
            runOnUiThread(() -> {
                try {
                    Intent web = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.poshantracker.in/"));
                    web.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(web);
                } catch (Exception e) {
                    showToast("वेब पोर्टल खोलने के लिए ब्राउज़र नहीं मिला");
                }
            });
        }
    }
}
