package com.paytm.android.chat.utils;

import android.content.res.Resources;
import android.util.TypedValue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class O5Z56VT6 {
    public static int aXYSYCVY(float f10) {
        return (int) TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics());
    }

    public static int eszJ2B0a(float f10) {
        return (int) ((f10 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }
}
