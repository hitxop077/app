package com.google.android.material.internal;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW {
    public static boolean aXYSYCVY() {
        return eLbhX59K() || ivfTYNl();
    }

    public static boolean eLbhX59K() {
        return eszJ2B0a().equals("lge");
    }

    public static String eszJ2B0a() {
        String str = Build.MANUFACTURER;
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    public static boolean ivfTYNl() {
        return eszJ2B0a().equals("samsung");
    }

    public static boolean zDWsfFRp() {
        return eszJ2B0a().equals("meizu");
    }
}
