package com.paytm.android.ebd.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public final boolean aXYSYCVY;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;

    public RFQ3AA8(boolean z10, boolean z11, String displayDate) {
        Intrinsics.checkNotNullParameter(displayDate, "displayDate");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = displayDate;
    }

    public final boolean aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }
}
