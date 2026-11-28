package com.paytmbank.bankmt;

import android.content.res.Resources;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class IMpOqqn {
    public static int eszJ2B0a(float f10) {
        try {
            return (int) (f10 * Resources.getSystem().getDisplayMetrics().density);
        } catch (Exception unused) {
            return 0;
        }
    }
}
