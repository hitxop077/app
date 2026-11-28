package com.paytmbank.networkmodule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class LzHtV {
    public static volatile int aXYSYCVY = 1;
    public static boolean eLbhX59K = true;
    public static volatile int eszJ2B0a;

    public static synchronized String aXYSYCVY() {
        try {
            if (eszJ2B0a < 4095) {
                eszJ2B0a++;
            } else {
                eszJ2B0a = 0;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return Integer.toHexString(eszJ2B0a);
    }

    public static synchronized String eszJ2B0a() {
        try {
            if (aXYSYCVY >= 255) {
                aXYSYCVY = 0;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return Integer.toHexString(aXYSYCVY);
    }
}
