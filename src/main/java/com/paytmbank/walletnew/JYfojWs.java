package com.paytmbank.walletnew;

import android.content.Context;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class JYfojWs implements EcP69 {
    public static JYfojWs aXYSYCVY;
    public final Context eszJ2B0a;

    public JYfojWs(Context context, Fragment fragment) {
        this.eszJ2B0a = context;
    }

    public static synchronized JYfojWs wtGiK9b(Context context, Fragment fragment) {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new JYfojWs(context, fragment);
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

    @Override // com.paytmbank.walletnew.EcP69
    public void sMxPLer(DuP75 duP75, String str) {
    }
}
