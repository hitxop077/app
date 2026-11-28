package com.google.android.exoplayer2;

import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class OhhnIqrf {
    public static final HashSet eszJ2B0a = new HashSet();
    public static String aXYSYCVY = "goog.exo.core";

    public static synchronized String aXYSYCVY() {
        return aXYSYCVY;
    }

    public static synchronized void eszJ2B0a(String str) {
        if (eszJ2B0a.add(str)) {
            String str2 = aXYSYCVY;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 2 + String.valueOf(str).length());
            sb2.append(str2);
            sb2.append(", ");
            sb2.append(str);
            aXYSYCVY = sb2.toString();
        }
    }
}
