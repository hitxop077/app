package com.paytm.android.chat.utils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class HicDZW {
    public static boolean aXYSYCVY(String str) {
        int length = str.length();
        int i10 = 0;
        boolean zELbhX59K = false;
        for (int i11 = 0; i11 < length; i11++) {
            zELbhX59K = eLbhX59K(str.charAt(i11));
            if (zELbhX59K) {
                i10++;
            }
        }
        if (i10 < length || i10 > 10) {
            return false;
        }
        return zELbhX59K;
    }

    public static boolean eLbhX59K(char c10) {
        if (c10 == 0 || c10 == '\t' || c10 == '\n' || c10 == '\r') {
            return false;
        }
        if (c10 < ' ' || c10 > 55295) {
            return c10 < 57344 || c10 > 65533;
        }
        return false;
    }

    public static boolean eszJ2B0a(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (eLbhX59K(str.charAt(i10))) {
                return true;
            }
        }
        return false;
    }
}
