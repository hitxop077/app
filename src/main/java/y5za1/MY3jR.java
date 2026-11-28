package y5za1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public float aXYSYCVY;
    public final int dUI84;
    public int eLbhX59K;
    public final int eszJ2B0a;
    public float ivfTYNl;
    public final float oZ7qYn;
    public float osx7Pl0E;
    public int zDWsfFRp;

    public MY3jR(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = znp7wap.MY3jR.aXYSYCVY(f10, f11, f12);
        this.eLbhX59K = i11;
        this.ivfTYNl = f13;
        this.zDWsfFRp = i12;
        this.osx7Pl0E = f14;
        this.dUI84 = i13;
        zDWsfFRp(f15, f11, f12, f14);
        this.oZ7qYn = aXYSYCVY(f14);
    }

    public static MY3jR eLbhX59K(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        MY3jR mY3jR = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = length;
                    int i16 = i12;
                    int i17 = i10;
                    int i18 = length2;
                    int i19 = i14;
                    MY3jR mY3jR2 = new MY3jR(i17, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    if (mY3jR == null || mY3jR2.oZ7qYn < mY3jR.oZ7qYn) {
                        if (mY3jR2.oZ7qYn == 0.0f) {
                            return mY3jR2;
                        }
                        mY3jR = mY3jR2;
                    }
                    int i20 = i17 + 1;
                    i14 = i19 + 1;
                    i12 = i16;
                    i10 = i20;
                    length = i15;
                    length2 = i18;
                }
                i12++;
                i10 = i10;
                length = length;
            }
        }
        return mY3jR;
    }

    public final float aXYSYCVY(float f10) {
        if (dUI84()) {
            return Math.abs(f10 - this.osx7Pl0E) * this.eszJ2B0a;
        }
        return Float.MAX_VALUE;
    }

    public final boolean dUI84() {
        int i10 = this.dUI84;
        if (i10 <= 0 || this.eLbhX59K <= 0 || this.zDWsfFRp <= 0) {
            return i10 <= 0 || this.eLbhX59K <= 0 || this.osx7Pl0E > this.aXYSYCVY;
        }
        float f10 = this.osx7Pl0E;
        float f11 = this.ivfTYNl;
        return f10 > f11 && f11 > this.aXYSYCVY;
    }

    public final float eszJ2B0a(float f10, int i10, float f11, int i11, int i12) {
        if (i10 <= 0) {
            f11 = 0.0f;
        }
        float f12 = i11 / 2.0f;
        return (f10 - ((i10 + f12) * f11)) / (i12 + f12);
    }

    public int ivfTYNl() {
        return this.eLbhX59K + this.zDWsfFRp + this.dUI84;
    }

    public final float osx7Pl0E() {
        return (this.osx7Pl0E * this.dUI84) + (this.ivfTYNl * this.zDWsfFRp) + (this.aXYSYCVY * this.eLbhX59K);
    }

    public String toString() {
        return "Arrangement [priority=" + this.eszJ2B0a + ", smallCount=" + this.eLbhX59K + ", smallSize=" + this.aXYSYCVY + ", mediumCount=" + this.zDWsfFRp + ", mediumSize=" + this.ivfTYNl + ", largeCount=" + this.dUI84 + ", largeSize=" + this.osx7Pl0E + ", cost=" + this.oZ7qYn + "]";
    }

    public final void zDWsfFRp(float f10, float f11, float f12, float f13) {
        float fOsx7Pl0E = f10 - osx7Pl0E();
        int i10 = this.eLbhX59K;
        if (i10 > 0 && fOsx7Pl0E > 0.0f) {
            float f14 = this.aXYSYCVY;
            this.aXYSYCVY = f14 + Math.min(fOsx7Pl0E / i10, f12 - f14);
        } else if (i10 > 0 && fOsx7Pl0E < 0.0f) {
            float f15 = this.aXYSYCVY;
            this.aXYSYCVY = f15 + Math.max(fOsx7Pl0E / i10, f11 - f15);
        }
        int i11 = this.eLbhX59K;
        float f16 = i11 > 0 ? this.aXYSYCVY : 0.0f;
        this.aXYSYCVY = f16;
        float fEszJ2B0a = eszJ2B0a(f10, i11, f16, this.zDWsfFRp, this.dUI84);
        this.osx7Pl0E = fEszJ2B0a;
        float f17 = (this.aXYSYCVY + fEszJ2B0a) / 2.0f;
        this.ivfTYNl = f17;
        int i12 = this.zDWsfFRp;
        if (i12 <= 0 || fEszJ2B0a == f13) {
            return;
        }
        float f18 = (f13 - fEszJ2B0a) * this.dUI84;
        float fMin = Math.min(Math.abs(f18), f17 * 0.1f * i12);
        if (f18 > 0.0f) {
            this.ivfTYNl -= fMin / this.zDWsfFRp;
            this.osx7Pl0E += fMin / this.dUI84;
        } else {
            this.ivfTYNl += fMin / this.zDWsfFRp;
            this.osx7Pl0E -= fMin / this.dUI84;
        }
    }
}
