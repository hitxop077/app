package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QnMESw extends H4Rr41 {
    public final int aXYSYCVY;
    public final float dUI84;
    public final int eLbhX59K;
    public final float ivfTYNl;
    public final float oZ7qYn;
    public final boolean osx7Pl0E;
    public final float q1ORKN;
    public final boolean qLLw0g;
    public final long rjljd6i;
    public final float uTIfLNK0;
    public final float zDWsfFRp;
    public final long zPJpxWz;

    public /* synthetic */ QnMESw(int i10, int i11, float f10, float f11, boolean z10, float f12, float f13, long j10, long j11, boolean z11, float f14, float f15, Ie0aog2 ie0aog2) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = f10;
        this.ivfTYNl = f11;
        this.osx7Pl0E = z10;
        this.dUI84 = f12;
        this.oZ7qYn = f13;
        this.rjljd6i = j10;
        this.zPJpxWz = j11;
        this.qLLw0g = z11;
        this.q1ORKN = f14;
        this.uTIfLNK0 = f15;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final float aXYSYCVY() {
        return this.dUI84;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final int dUI84() {
        return this.eLbhX59K;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final float eLbhX59K() {
        return this.ivfTYNl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof H4Rr41) {
            H4Rr41 h4Rr41 = (H4Rr41) obj;
            if (this.aXYSYCVY == h4Rr41.oZ7qYn() && this.eLbhX59K == h4Rr41.dUI84() && Float.floatToIntBits(this.zDWsfFRp) == Float.floatToIntBits(h4Rr41.zDWsfFRp()) && Float.floatToIntBits(this.ivfTYNl) == Float.floatToIntBits(h4Rr41.eLbhX59K()) && this.osx7Pl0E == h4Rr41.q1ORKN() && Float.floatToIntBits(this.dUI84) == Float.floatToIntBits(h4Rr41.aXYSYCVY()) && Float.floatToIntBits(this.oZ7qYn) == Float.floatToIntBits(h4Rr41.eszJ2B0a()) && this.rjljd6i == h4Rr41.zPJpxWz() && this.zPJpxWz == h4Rr41.rjljd6i() && this.qLLw0g == h4Rr41.qLLw0g() && Float.floatToIntBits(this.q1ORKN) == Float.floatToIntBits(h4Rr41.ivfTYNl()) && Float.floatToIntBits(this.uTIfLNK0) == Float.floatToIntBits(h4Rr41.osx7Pl0E())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final float eszJ2B0a() {
        return this.oZ7qYn;
    }

    public final int hashCode() {
        return ((((((((((((((((((((((this.aXYSYCVY ^ 1000003) * 1000003) ^ this.eLbhX59K) * 1000003) ^ Float.floatToIntBits(this.zDWsfFRp)) * 1000003) ^ Float.floatToIntBits(this.ivfTYNl)) * 1000003) ^ (true != this.osx7Pl0E ? 1237 : 1231)) * 1000003) ^ Float.floatToIntBits(this.dUI84)) * 1000003) ^ Float.floatToIntBits(this.oZ7qYn)) * 1000003) ^ ((int) this.rjljd6i)) * 1000003) ^ ((int) this.zPJpxWz)) * 1000003) ^ (true != this.qLLw0g ? 1237 : 1231)) * 1000003) ^ Float.floatToIntBits(this.q1ORKN)) * 1000003) ^ Float.floatToIntBits(this.uTIfLNK0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final float ivfTYNl() {
        return this.q1ORKN;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final int oZ7qYn() {
        return this.aXYSYCVY;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final float osx7Pl0E() {
        return this.uTIfLNK0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final boolean q1ORKN() {
        return this.osx7Pl0E;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final boolean qLLw0g() {
        return this.qLLw0g;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final long rjljd6i() {
        return this.zPJpxWz;
    }

    public final String toString() {
        return "AutoZoomOptions{recentFramesToCheck=" + this.aXYSYCVY + ", recentFramesContainingPredictedArea=" + this.eLbhX59K + ", recentFramesIou=" + this.zDWsfFRp + ", maxCoverage=" + this.ivfTYNl + ", useConfidenceScore=" + this.osx7Pl0E + ", lowerConfidenceScore=" + this.dUI84 + ", higherConfidenceScore=" + this.oZ7qYn + ", zoomIntervalInMillis=" + this.rjljd6i + ", resetIntervalInMillis=" + this.zPJpxWz + ", enableZoomThreshold=" + this.qLLw0g + ", zoomInThreshold=" + this.q1ORKN + ", zoomOutThreshold=" + this.uTIfLNK0 + "}";
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final float zDWsfFRp() {
        return this.zDWsfFRp;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.H4Rr41
    public final long zPJpxWz() {
        return this.rjljd6i;
    }
}
