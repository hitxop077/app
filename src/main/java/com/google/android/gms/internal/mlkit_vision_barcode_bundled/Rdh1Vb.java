package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Rdh1Vb extends JYfojWs {
    public Rdh1Vb(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.JYfojWs
    public final float aXYSYCVY(Object obj, long j10) {
        return Float.intBitsToFloat(this.eszJ2B0a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.JYfojWs
    public final boolean dUI84(Object obj, long j10) {
        return NkLCk.oZ7qYn ? NkLCk.eImdmIyv(obj, j10) : NkLCk.mK94T(obj, j10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.JYfojWs
    public final void eLbhX59K(Object obj, long j10, boolean z10) {
        if (NkLCk.oZ7qYn) {
            NkLCk.zDWsfFRp(obj, j10, z10 ? (byte) 1 : (byte) 0);
        } else {
            NkLCk.ivfTYNl(obj, j10, z10 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.JYfojWs
    public final double eszJ2B0a(Object obj, long j10) {
        return Double.longBitsToDouble(this.eszJ2B0a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.JYfojWs
    public final void ivfTYNl(Object obj, long j10, double d10) {
        this.eszJ2B0a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.JYfojWs
    public final void osx7Pl0E(Object obj, long j10, float f10) {
        this.eszJ2B0a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.JYfojWs
    public final void zDWsfFRp(Object obj, long j10, byte b10) {
        if (NkLCk.oZ7qYn) {
            NkLCk.zDWsfFRp(obj, j10, b10);
        } else {
            NkLCk.ivfTYNl(obj, j10, b10);
        }
    }
}
