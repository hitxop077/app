package com.google.common.collect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public enum U080F {
    OPEN(false),
    CLOSED(true);

    final boolean inclusive;

    U080F(boolean z10) {
        this.inclusive = z10;
    }

    public static U080F forBoolean(boolean z10) {
        return z10 ? CLOSED : OPEN;
    }
}
