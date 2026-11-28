package com.paytmbank.walletnew;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.paytm.network.CJRVolley;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MNBnd implements H8UuVVi {
    public static MNBnd eLbhX59K;
    public final Fragment aXYSYCVY;
    public final Context eszJ2B0a;

    public MNBnd(Context context, Fragment fragment) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = fragment;
    }

    public static synchronized MNBnd wtGiK9b(Context context, Fragment fragment) {
        try {
            if (eLbhX59K == null) {
                eLbhX59K = new MNBnd(context, fragment);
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

    @Override // com.paytmbank.walletnew.H8UuVVi
    public void aXYSYCVY(DuP75 duP75, String str) {
        new com.paytmbank.walletnew.utilitycommon.MY3jR(this.eszJ2B0a, this.aXYSYCVY).aXYSYCVY(duP75, str);
    }

    @Override // com.paytmbank.walletnew.H8UuVVi
    public void eszJ2B0a(DuP75 duP75, String str, String str2, int i10, String str3) {
        new com.paytmbank.walletnew.utilitycommon.MY3jR(this.eszJ2B0a, this.aXYSYCVY).eLbhX59K(duP75, str, str2, i10, str3);
    }
}
