package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class KFGW4MXH extends U29Z6dm {
    public final boolean aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;

    public /* synthetic */ KFGW4MXH(String str, boolean z10, int i10, SSPc851 sSPc851) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = z10;
        this.eLbhX59K = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.U29Z6dm
    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.U29Z6dm
    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof U29Z6dm) {
            U29Z6dm u29Z6dm = (U29Z6dm) obj;
            if (this.eszJ2B0a.equals(u29Z6dm.aXYSYCVY()) && this.aXYSYCVY == u29Z6dm.eLbhX59K() && this.eLbhX59K == u29Z6dm.eszJ2B0a()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.U29Z6dm
    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ (true != this.aXYSYCVY ? 1237 : 1231)) * 1000003) ^ this.eLbhX59K;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.eszJ2B0a + ", enableFirelog=" + this.aXYSYCVY + ", firelogEventType=" + this.eLbhX59K + "}";
    }
}
