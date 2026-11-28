package com.paytmbank.walletnew;

import android.content.Context;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZQB7k implements H8UuVVi {
    public static ZQB7k aXYSYCVY;
    public final Context eszJ2B0a;

    public ZQB7k(Context context) {
        this.eszJ2B0a = context;
    }

    public static synchronized ZQB7k wtGiK9b(Context context, Fragment fragment) {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new ZQB7k(context);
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

    @Override // com.paytmbank.walletnew.H8UuVVi
    public void aXYSYCVY(DuP75 duP75, String str) {
    }

    @Override // com.paytmbank.walletnew.H8UuVVi
    public void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3) {
    }
}
