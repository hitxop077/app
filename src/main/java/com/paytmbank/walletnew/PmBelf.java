package com.paytmbank.walletnew;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.paytm.network.CJRVolley;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class PmBelf implements EcP69 {
    public static PmBelf eLbhX59K;
    public final Fragment aXYSYCVY;
    public final Context eszJ2B0a;

    public PmBelf(Context context, Fragment fragment) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = fragment;
    }

    public static synchronized PmBelf wtGiK9b(Context context, Fragment fragment) {
        try {
            if (eLbhX59K == null) {
                eLbhX59K = new PmBelf(context, fragment);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String str) {
        CJRVolley.getRequestQueue(this.eszJ2B0a).cancelAll(str);
        eLbhX59K = null;
    }

    @Override // com.paytmbank.walletnew.EcP69
    public void sMxPLer(DuP75 duP75, String str) {
        YPuLKyXn.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY).eLbhX59K(duP75, str);
    }
}
