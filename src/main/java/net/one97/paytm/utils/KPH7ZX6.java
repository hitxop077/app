package net.one97.paytm.utils;

import android.content.Intent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class KPH7ZX6 {
    public static String aXYSYCVY() {
        return "http://m.p-y.tm";
    }

    public static boolean eLbhX59K(Intent intent) {
        return intent.getData() != null || zDWsfFRp(intent);
    }

    public static boolean eszJ2B0a(String str, String str2, Object obj) {
        return str != null && str.startsWith("http");
    }

    public static boolean ivfTYNl(Intent intent) {
        return ("android.intent.action.VIEW".equals(intent.getAction()) && intent.getData() != null) || zDWsfFRp(intent);
    }

    public static boolean zDWsfFRp(Intent intent) {
        String stringExtra = intent.getStringExtra("urlToCheck");
        if (intent.getBooleanExtra(p497q7.SFMiYa.IS_FROM_NOTIFICATION, false)) {
            return true;
        }
        return (stringExtra == null || stringExtra.length() == 0) ? false : true;
    }
}
