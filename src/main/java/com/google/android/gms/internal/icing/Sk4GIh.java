package com.google.android.gms.internal.icing;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Sk4GIh extends UhFXwfhx {
    public Sk4GIh(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.icing.UhFXwfhx
    public final void aXYSYCVY(Object obj, long j10, boolean z10) {
        if (OTtpwH.rjljd6i) {
            OTtpwH.zDWsfFRp(obj, j10, z10 ? (byte) 1 : (byte) 0);
        } else {
            OTtpwH.ivfTYNl(obj, j10, z10 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.icing.UhFXwfhx
    public final float eLbhX59K(Object obj, long j10) {
        return Float.intBitsToFloat(zPJpxWz(obj, j10));
    }

    @Override // com.google.android.gms.internal.icing.UhFXwfhx
    public final boolean eszJ2B0a(Object obj, long j10) {
        return OTtpwH.rjljd6i ? OTtpwH.c1pvtY(obj, j10) : OTtpwH.eImdmIyv(obj, j10);
    }

    @Override // com.google.android.gms.internal.icing.UhFXwfhx
    public final double ivfTYNl(Object obj, long j10) {
        return Double.longBitsToDouble(q1ORKN(obj, j10));
    }

    @Override // com.google.android.gms.internal.icing.UhFXwfhx
    public final void osx7Pl0E(Object obj, long j10, double d10) {
        uTIfLNK0(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.icing.UhFXwfhx
    public final void zDWsfFRp(Object obj, long j10, float f10) {
        qLLw0g(obj, j10, Float.floatToIntBits(f10));
    }
}
