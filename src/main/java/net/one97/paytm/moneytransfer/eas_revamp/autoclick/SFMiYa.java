package net.one97.paytm.moneytransfer.eas_revamp.autoclick;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final float aXYSYCVY;
        public final float eLbhX59K;
        public final float eszJ2B0a;
        public final float zDWsfFRp;

        public MY3jR(float f10, float f11, float f12, float f13) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            this.eLbhX59K = f12;
            this.zDWsfFRp = f13;
        }

        public final float aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final float eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Float.compare(this.eszJ2B0a, mY3jR.eszJ2B0a) == 0 && Float.compare(this.aXYSYCVY, mY3jR.aXYSYCVY) == 0 && Float.compare(this.eLbhX59K, mY3jR.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, mY3jR.zDWsfFRp) == 0;
        }

        public final float eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "Geom(ctaRight=" + this.eszJ2B0a + ", stopLeft=" + this.aXYSYCVY + ", stopWidth=" + this.eLbhX59K + ", combinedRight=" + this.zDWsfFRp + ")";
        }

        public final float zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    public final float aXYSYCVY(float f10) {
        return qLLw0g(0.0f, 0.45f, RangesKt.coerceIn(f10, 0.0f, 1.0f));
    }

    public final float dUI84(float f10) {
        return qLLw0g(0.1f, 0.38f, RangesKt.coerceIn(f10, 0.0f, 1.0f));
    }

    public final boolean eLbhX59K(float f10) {
        return RangesKt.coerceIn(f10, 0.0f, 1.0f) > 0.19f;
    }

    public final float eszJ2B0a(float f10, float f11, float f12) {
        return oZ7qYn(f11, f11 - f12, qLLw0g(0.0f, 0.19f, f10));
    }

    public final boolean ivfTYNl(float f10, float f11) {
        return RangesKt.coerceIn(f10, 0.0f, 1.0f) > 0.19f && yxejkub(f10, f11) >= 2.0f;
    }

    public final float oZ7qYn(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public final boolean osx7Pl0E(float f10) {
        return RangesKt.coerceIn(f10, 0.0f, 1.0f) >= 0.57f;
    }

    public final float q1ORKN(float f10) {
        return qLLw0g(0.33f, 0.5f, RangesKt.coerceIn(f10, 0.0f, 1.0f));
    }

    public final float qLLw0g(float f10, float f11, float f12) {
        if (f11 <= f10) {
            return f12 >= f11 ? 1.0f : 0.0f;
        }
        float fCoerceIn = RangesKt.coerceIn((f12 - f10) / (f11 - f10), 0.0f, 1.0f);
        return fCoerceIn * fCoerceIn * (3.0f - (fCoerceIn * 2.0f));
    }

    public final float rjljd6i(float f10) {
        return 1.0f - qLLw0g(0.0f, 0.36f, RangesKt.coerceIn(f10, 0.0f, 1.0f));
    }

    public final float uTIfLNK0(float f10) {
        return qLLw0g(0.48f, 0.62f, RangesKt.coerceIn(f10, 0.0f, 1.0f));
    }

    public final float uYRSwDm(float f10) {
        return qLLw0g(0.57f, 0.82f, RangesKt.coerceIn(f10, 0.0f, 1.0f));
    }

    public final float yxejkub(float f10, float f11) {
        float fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f11, 1.0f);
        if (fCoerceIn <= 0.33f) {
            return fCoerceAtLeast;
        }
        if (fCoerceIn <= 0.38f) {
            return oZ7qYn(fCoerceAtLeast, 0.68f * fCoerceAtLeast, qLLw0g(0.33f, 0.38f, fCoerceIn));
        }
        if (fCoerceIn <= 0.43f) {
            return oZ7qYn(0.68f * fCoerceAtLeast, fCoerceAtLeast * 0.55f, qLLw0g(0.38f, 0.43f, fCoerceIn));
        }
        if (fCoerceIn <= 0.48f) {
            return oZ7qYn(0.55f * fCoerceAtLeast, fCoerceAtLeast * 0.4f, qLLw0g(0.43f, 0.48f, fCoerceIn));
        }
        if (fCoerceIn <= 0.52f) {
            return oZ7qYn(0.4f * fCoerceAtLeast, fCoerceAtLeast * 0.26f, qLLw0g(0.48f, 0.52f, fCoerceIn));
        }
        if (fCoerceIn <= 0.57f) {
            return oZ7qYn(fCoerceAtLeast * 0.26f, 0.0f, qLLw0g(0.52f, 0.57f, fCoerceIn));
        }
        return 0.0f;
    }

    public final MY3jR zDWsfFRp(float f10, float f11, float f12, float f13, float f14) {
        float fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
        float f15 = 0.58f * f12;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f13, f12);
        float f16 = f11 - fCoerceAtLeast;
        float fOZ7qYn = (f11 - f15) - fCoerceAtLeast;
        float fQLLw0g = qLLw0g(0.19f, 0.57f, fCoerceIn);
        if (fCoerceIn > 0.19f) {
            fOZ7qYn = oZ7qYn(fOZ7qYn, f16, fQLLw0g);
        }
        float fEszJ2B0a = fCoerceIn <= 0.19f ? eszJ2B0a(fCoerceIn, f11, f15) : RangesKt.coerceIn(fOZ7qYn - zPJpxWz(fCoerceIn, f12, f14), f12, fOZ7qYn);
        return new MY3jR(fEszJ2B0a, fOZ7qYn, fCoerceAtLeast, fCoerceIn <= 0.19f ? fEszJ2B0a : fOZ7qYn + fCoerceAtLeast);
    }

    public final float zPJpxWz(float f10, float f11, float f12) {
        float fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
        if (fCoerceIn <= 0.19f) {
            return 0.0f;
        }
        return fCoerceIn <= 0.57f ? oZ7qYn(0.0f, f12, qLLw0g(0.19f, 0.57f, fCoerceIn)) : f12;
    }
}
