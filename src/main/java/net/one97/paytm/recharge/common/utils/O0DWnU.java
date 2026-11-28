package net.one97.paytm.recharge.common.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class O0DWnU extends RFQ3AA8 {
    private final boolean isFrontEndError;

    public O0DWnU() {
        this(false, 1, null);
    }

    public final boolean isFrontEndError() {
        return this.isFrontEndError;
    }

    public O0DWnU(boolean z10) {
        this.isFrontEndError = z10;
    }

    public /* synthetic */ O0DWnU(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
