package androidx.compose.animation.core;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I1KGSb0S implements Qq2TyU2J {
    public final int aXYSYCVY;
    public final ItX6BnZf eLbhX59K;
    public final int eszJ2B0a;
    public final long ivfTYNl;
    public final long zDWsfFRp;

    public I1KGSb0S(int i10, int i11, ItX6BnZf itX6BnZf) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = itX6BnZf;
        this.zDWsfFRp = ((long) i10) * 1000000;
        this.ivfTYNl = ((long) i11) * 1000000;
    }

    @Override // androidx.compose.animation.core.Qq2TyU2J
    public float aXYSYCVY(long j10, float f10, float f11, float f12) {
        long jOsx7Pl0E = osx7Pl0E(j10);
        if (jOsx7Pl0E < 0) {
            return 0.0f;
        }
        if (jOsx7Pl0E == 0) {
            return f12;
        }
        return (ivfTYNl(jOsx7Pl0E, f10, f11, f12) - ivfTYNl(jOsx7Pl0E - 1000000, f10, f11, f12)) * 1000.0f;
    }

    @Override // androidx.compose.animation.core.Qq2TyU2J
    public long eLbhX59K(float f10, float f11, float f12) {
        return ((long) (this.aXYSYCVY + this.eszJ2B0a)) * 1000000;
    }

    @Override // androidx.compose.animation.core.Qq2TyU2J
    public float ivfTYNl(long j10, float f10, float f11, float f12) {
        float fOsx7Pl0E = this.eszJ2B0a == 0 ? 1.0f : osx7Pl0E(j10) / this.zDWsfFRp;
        ItX6BnZf itX6BnZf = this.eLbhX59K;
        if (fOsx7Pl0E < 0.0f) {
            fOsx7Pl0E = 0.0f;
        }
        return FjjWA4N.qLLw0g(f10, f11, itX6BnZf.eszJ2B0a(fOsx7Pl0E <= 1.0f ? fOsx7Pl0E : 1.0f));
    }

    public final long osx7Pl0E(long j10) {
        return RangesKt.coerceIn(j10 - this.ivfTYNl, 0L, this.zDWsfFRp);
    }
}
