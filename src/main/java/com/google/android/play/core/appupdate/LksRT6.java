package com.google.android.play.core.appupdate;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LksRT6 {
    public final Context eszJ2B0a;

    public LksRT6(Context context) {
        this.eszJ2B0a = context;
    }

    public static long aXYSYCVY(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long jAXYSYCVY = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                jAXYSYCVY += aXYSYCVY(file2);
            }
        }
        return jAXYSYCVY;
    }

    public final long eszJ2B0a() {
        return aXYSYCVY(new File(this.eszJ2B0a.getFilesDir(), "assetpacks"));
    }
}
