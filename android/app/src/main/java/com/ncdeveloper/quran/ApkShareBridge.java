package com.ncdeveloper.quran;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ApkShareBridge {
    private final Activity activity;

    public ApkShareBridge(Activity activity) {
        this.activity = activity;
    }

    @JavascriptInterface
    public void shareApk() {
        activity.runOnUiThread(() -> {
            try {
                ApplicationInfo appInfo = activity.getApplicationInfo();
                File sourceApk = new File(appInfo.sourceDir);
                File cacheDir = new File(activity.getCacheDir(), "shared_apk");
                if (!cacheDir.exists()) {
                    cacheDir.mkdirs();
                }

                File destApk = new File(cacheDir, "AlQuran-Hafalan-V13.apk");
                try (FileInputStream in = new FileInputStream(sourceApk);
                     FileOutputStream out = new FileOutputStream(destApk)) {
                    byte[] buf = new byte[8192];
                    int len;
                    while ((len = in.read(buf)) > 0) {
                        out.write(buf, 0, len);
                    }
                }

                Uri apkUri = FileProvider.getUriForFile(
                    activity,
                    activity.getPackageName() + ".fileprovider",
                    destApk
                );

                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("application/vnd.android.package-archive");
                intent.putExtra(Intent.EXTRA_STREAM, apkUri);
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                activity.startActivity(Intent.createChooser(intent, "Bagikan APK"));
            } catch (Exception e) {
                Toast.makeText(activity, "Gagal share APK: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
