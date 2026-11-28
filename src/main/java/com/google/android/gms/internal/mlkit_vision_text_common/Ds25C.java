package com.google.android.gms.internal.mlkit_vision_text_common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ds25C extends W7ePUN {
    public final boolean aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;

    public /* synthetic */ Ds25C(String str, boolean z10, int i10, ILk3jY iLk3jY) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = z10;
        this.eLbhX59K = i10;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.W7ePUN
    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.W7ePUN
    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof W7ePUN) {
            W7ePUN w7ePUN = (W7ePUN) obj;
            if (this.eszJ2B0a.equals(w7ePUN.aXYSYCVY()) && this.aXYSYCVY == w7ePUN.eLbhX59K() && this.eLbhX59K == w7ePUN.eszJ2B0a()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.W7ePUN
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
