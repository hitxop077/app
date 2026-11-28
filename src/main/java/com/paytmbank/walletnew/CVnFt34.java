package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CVnFt34 implements KFGW4MXH {
    public static CVnFt34 eLbhX59K;
    public final Activity aXYSYCVY;
    public final Context eszJ2B0a;

    public CVnFt34(Context context, Activity activity) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = activity;
    }

    public static synchronized CVnFt34 wtGiK9b(Context context, Activity activity) {
        try {
            if (eLbhX59K == null) {
                eLbhX59K = new CVnFt34(context, activity);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eLbhX59K;
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String str) {
        eLbhX59K = null;
    }

    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void mK94T(DuP75 duP75, String str) {
    }

    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void yxejkub(DuP75 duP75, String str, String str2) {
    }

    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void uTIfLNK0(DuP75 duP75, String str, String str2, boolean z10) {
    }

    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void q1ORKN(DuP75 duP75, String str, double d10, String str2, boolean z10) {
    }
}
