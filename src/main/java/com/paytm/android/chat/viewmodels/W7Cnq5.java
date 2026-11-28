package com.paytm.android.chat.viewmodels;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 {
    public final com.paytm.android.chat.utils.UjGBKKw aXYSYCVY;
    public final String eszJ2B0a;

    public W7Cnq5(String message, com.paytm.android.chat.utils.UjGBKKw snackBarVariant) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(snackBarVariant, "snackBarVariant");
        this.eszJ2B0a = message;
        this.aXYSYCVY = snackBarVariant;
    }

    public final com.paytm.android.chat.utils.UjGBKKw aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ W7Cnq5(String str, com.paytm.android.chat.utils.UjGBKKw ujGBKKw, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? com.paytm.android.chat.utils.UjGBKKw.ERROR : ujGBKKw);
    }
}
