package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LksRT6 implements MCUSO {
    @Override // com.google.android.gms.internal.icing.MCUSO
    public final /* bridge */ /* synthetic */ MCUSO aB0u11(HUwff hUwff) {
        if (osx7Pl0E().getClass().isInstance(hUwff)) {
            return eszJ2B0a((RkdvoZ) hUwff);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    public abstract LksRT6 eszJ2B0a(RkdvoZ rkdvoZ);
}
