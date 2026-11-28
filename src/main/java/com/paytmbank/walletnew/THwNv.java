package com.paytmbank.walletnew;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class THwNv implements LY3N1znH {
    public static THwNv aXYSYCVY;
    public final Context eszJ2B0a;

    public THwNv(Context context) {
        this.eszJ2B0a = context;
    }

    public static synchronized THwNv wtGiK9b(Context context) {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new THwNv(context);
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

    @Override // com.paytmbank.walletnew.LY3N1znH
    public void oyaOvpOs(String str, String str2, String str3, String str4, DuP75 duP75) {
    }
}
