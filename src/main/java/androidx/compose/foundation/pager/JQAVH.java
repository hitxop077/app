package androidx.compose.foundation.pager;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JQAVH implements androidx.compose.foundation.gestures.HicDZW {
    public final AliKj1I aXYSYCVY;
    public final androidx.compose.foundation.gestures.HicDZW eLbhX59K;
    public final androidx.compose.animation.core.HicDZW zDWsfFRp;

    public JQAVH(AliKj1I aliKj1I, androidx.compose.foundation.gestures.HicDZW hicDZW) {
        this.aXYSYCVY = aliKj1I;
        this.eLbhX59K = hicDZW;
        this.zDWsfFRp = hicDZW.eszJ2B0a();
    }

    @Override // androidx.compose.foundation.gestures.HicDZW
    public float aXYSYCVY(float f10, float f11, float f12) {
        float fAXYSYCVY = this.eLbhX59K.aXYSYCVY(f10, f11, f12);
        if (fAXYSYCVY != 0.0f) {
            return eLbhX59K(fAXYSYCVY);
        }
        if (this.aXYSYCVY.mK94T() == 0) {
            return 0.0f;
        }
        float fMK94T = this.aXYSYCVY.mK94T() * (-1.0f);
        if (this.aXYSYCVY.nyeBEo()) {
            fMK94T += this.aXYSYCVY.egsKh();
        }
        return RangesKt.coerceIn(fMK94T, -f12, f12);
    }

    public final float eLbhX59K(float f10) {
        float fMK94T = this.aXYSYCVY.mK94T() * (-1);
        while (f10 > 0.0f && fMK94T < f10) {
            fMK94T += this.aXYSYCVY.egsKh();
        }
        while (f10 < 0.0f && fMK94T > f10) {
            fMK94T -= this.aXYSYCVY.egsKh();
        }
        return fMK94T;
    }

    @Override // androidx.compose.foundation.gestures.HicDZW
    public androidx.compose.animation.core.HicDZW eszJ2B0a() {
        return this.zDWsfFRp;
    }
}
