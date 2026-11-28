package com.google.firebase.perf.util;

import android.content.Context;
import android.content.res.Resources;
import java.net.URI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Bv3FS {
    public static String[] eszJ2B0a;

    public static boolean eszJ2B0a(URI uri, Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("firebase_performance_whitelisted_domains", "array", context.getPackageName());
        if (identifier == 0) {
            return true;
        }
        p094d0.MY3jR.ivfTYNl().eszJ2B0a("Detected domain allowlist, only allowlisted domains will be measured.");
        if (eszJ2B0a == null) {
            eszJ2B0a = resources.getStringArray(identifier);
        }
        String host = uri.getHost();
        if (host == null) {
            return true;
        }
        for (String str : eszJ2B0a) {
            if (host.contains(str)) {
                return true;
            }
        }
        return false;
    }
}
