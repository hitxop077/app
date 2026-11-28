package com.paytmbank.walletnew;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class YTT5ppK implements ITZxuzlB {
    public static YTT5ppK aXYSYCVY;
    public final Context eszJ2B0a;

    public YTT5ppK(Context context) {
        this.eszJ2B0a = context;
    }

    public static synchronized YTT5ppK wtGiK9b(Context context) {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new YTT5ppK(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aXYSYCVY;
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String str) {
        aXYSYCVY = null;
    }
}
