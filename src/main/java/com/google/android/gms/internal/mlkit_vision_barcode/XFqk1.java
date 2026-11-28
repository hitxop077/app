package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XFqk1 extends Mjg9EEu {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float zDWsfFRp;

    public XFqk1(float f10, float f11, float f12, float f13, float f14) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Mjg9EEu
    public final float aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Mjg9EEu
    public final float eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Mjg9EEu) {
            Mjg9EEu mjg9EEu = (Mjg9EEu) obj;
            if (Float.floatToIntBits(this.eszJ2B0a) == Float.floatToIntBits(mjg9EEu.eLbhX59K()) && Float.floatToIntBits(this.aXYSYCVY) == Float.floatToIntBits(mjg9EEu.ivfTYNl()) && Float.floatToIntBits(this.eLbhX59K) == Float.floatToIntBits(mjg9EEu.aXYSYCVY()) && Float.floatToIntBits(this.zDWsfFRp) == Float.floatToIntBits(mjg9EEu.zDWsfFRp())) {
                int iFloatToIntBits = Float.floatToIntBits(0.0f);
                mjg9EEu.eszJ2B0a();
                if (iFloatToIntBits == Float.floatToIntBits(0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Mjg9EEu
    public final float eszJ2B0a() {
        return 0.0f;
    }

    public final int hashCode() {
        return ((((((((Float.floatToIntBits(this.eszJ2B0a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.aXYSYCVY)) * 1000003) ^ Float.floatToIntBits(this.eLbhX59K)) * 1000003) ^ Float.floatToIntBits(this.zDWsfFRp)) * 1000003) ^ Float.floatToIntBits(0.0f);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Mjg9EEu
    public final float ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final String toString() {
        return "PredictedArea{xMin=" + this.eszJ2B0a + ", yMin=" + this.aXYSYCVY + ", xMax=" + this.eLbhX59K + ", yMax=" + this.zDWsfFRp + ", confidenceScore=0.0}";
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Mjg9EEu
    public final float zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
