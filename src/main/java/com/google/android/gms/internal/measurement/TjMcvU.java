package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class TjMcvU {
    public static final androidx.collection.MY3jR eszJ2B0a = new androidx.collection.MY3jR();

    public static String aXYSYCVY(Context context, String str) {
        if (str.contains("#")) {
            throw new IllegalArgumentException("The passed in package cannot already have a subpackage: " + str);
        }
        return str + "#" + context.getPackageName();
    }

    public static boolean eLbhX59K(String str, String str2) {
        if (str.equals("eng") || str.equals("userdebug")) {
            return str2.contains("dev-keys") || str2.contains("test-keys");
        }
        return false;
    }

    public static synchronized Uri eszJ2B0a(String str) {
        Uri uri;
        androidx.collection.MY3jR mY3jR = eszJ2B0a;
        uri = (Uri) mY3jR.get(str);
        if (uri == null) {
            uri = Uri.parse("content://com.google.android.gms.phenotype/" + Uri.encode(str));
            mY3jR.put(str, uri);
        }
        return uri;
    }
}
