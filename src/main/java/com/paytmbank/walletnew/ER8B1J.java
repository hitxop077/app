package com.paytmbank.walletnew;

import android.content.Context;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ER8B1J implements TjMcvU {
    public static ER8B1J aXYSYCVY;
    public final Context eszJ2B0a;

    public ER8B1J(Context context) {
        this.eszJ2B0a = context;
    }

    public static synchronized ER8B1J wtGiK9b(Context context, Fragment fragment) {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new ER8B1J(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aXYSYCVY;
    }

    @Override // com.paytmbank.walletnew.TjMcvU
    public void aXYSYCVY(DuP75 duP75, String str) {
    }

    @Override // com.paytmbank.walletnew.TjMcvU
    public void zPJpxWz(String str, DuP75 duP75, String str2) {
    }

    @Override // com.paytmbank.walletnew.TjMcvU
    public void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3) {
    }
}
