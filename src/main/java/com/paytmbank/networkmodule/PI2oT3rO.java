package com.paytmbank.networkmodule;

import com.android.volley.Request;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class PI2oT3rO {
    public static final /* synthetic */ int[] eszJ2B0a;

    static {
        int[] iArr = new int[Request.Priority.values().length];
        try {
            iArr[Request.Priority.LOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Request.Priority.NORMAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Request.Priority.HIGH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[Request.Priority.IMMEDIATE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        eszJ2B0a = iArr;
    }
}
