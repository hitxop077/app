package com.paytm.android.chat.utils;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class RNKsLmd {
    public static volatile RNKsLmd aXYSYCVY;
    public List eszJ2B0a;

    public static RNKsLmd aXYSYCVY() {
        if (aXYSYCVY == null) {
            synchronized (RNKsLmd.class) {
                try {
                    if (aXYSYCVY == null) {
                        aXYSYCVY = new RNKsLmd();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return aXYSYCVY;
    }

    public void eLbhX59K(List list) {
        this.eszJ2B0a = list;
    }

    public List eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
