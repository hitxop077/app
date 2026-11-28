package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CpUzy {
    public final int aXYSYCVY;
    public final Object eszJ2B0a;

    public CpUzy(Object obj, int i10) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CpUzy)) {
            return false;
        }
        CpUzy cpUzy = (CpUzy) obj;
        return this.eszJ2B0a == cpUzy.eszJ2B0a && this.aXYSYCVY == cpUzy.aXYSYCVY;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.eszJ2B0a) * 65535) + this.aXYSYCVY;
    }
}
