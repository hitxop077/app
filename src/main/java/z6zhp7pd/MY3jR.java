package z6zhp7pd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MY3jR {
    public final float aXYSYCVY;
    public final float dUI84;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float ivfTYNl;
    public final float oZ7qYn;
    public final float osx7Pl0E;
    public final float rjljd6i;
    public final float zDWsfFRp;

    public MY3jR(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
        this.ivfTYNl = f14;
        this.osx7Pl0E = f15;
        this.dUI84 = f16;
        this.oZ7qYn = f17;
        this.rjljd6i = f18;
    }

    public static MY3jR aXYSYCVY(float f10, float f11, float f12) {
        float f13 = 100.0f;
        float f14 = 1000.0f;
        float f15 = 0.0f;
        MY3jR mY3jR = null;
        float f16 = 1000.0f;
        while (Math.abs(f15 - f13) > 0.01f) {
            float f17 = ((f13 - f15) / 2.0f) + f15;
            int iMTWLV = ivfTYNl(f17, f11, f10).mTWLV();
            float fAXYSYCVY = AAnYcst.aXYSYCVY(iMTWLV);
            float fAbs = Math.abs(f12 - fAXYSYCVY);
            if (fAbs < 0.2f) {
                MY3jR mY3jRELbhX59K = eLbhX59K(iMTWLV);
                float fEszJ2B0a = mY3jRELbhX59K.eszJ2B0a(ivfTYNl(mY3jRELbhX59K.qLLw0g(), mY3jRELbhX59K.rjljd6i(), f10));
                if (fEszJ2B0a <= 1.0f) {
                    mY3jR = mY3jRELbhX59K;
                    f14 = fAbs;
                    f16 = fEszJ2B0a;
                }
            }
            if (f14 == 0.0f && f16 == 0.0f) {
                return mY3jR;
            }
            if (fAXYSYCVY < f12) {
                f15 = f17;
            } else {
                f13 = f17;
            }
        }
        return mY3jR;
    }

    public static MY3jR eLbhX59K(int i10) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        zDWsfFRp(i10, Bv3FS.qLLw0g, fArr, fArr2);
        return new MY3jR(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    public static MY3jR ivfTYNl(float f10, float f11, float f12) {
        return osx7Pl0E(f10, f11, f12, Bv3FS.qLLw0g);
    }

    public static MY3jR osx7Pl0E(float f10, float f11, float f12, Bv3FS bv3FS) {
        double d10 = ((double) f10) / 100.0d;
        float fAXYSYCVY = (4.0f / bv3FS.aXYSYCVY()) * ((float) Math.sqrt(d10)) * (bv3FS.eszJ2B0a() + 4.0f) * bv3FS.zDWsfFRp();
        float fZDWsfFRp = bv3FS.zDWsfFRp() * f11;
        float fSqrt = ((float) Math.sqrt(((f11 / ((float) Math.sqrt(d10))) * bv3FS.aXYSYCVY()) / (bv3FS.eszJ2B0a() + 4.0f))) * 50.0f;
        float f13 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float fLog = ((float) Math.log((((double) fZDWsfFRp) * 0.0228d) + 1.0d)) * 43.85965f;
        double d11 = (3.1415927f * f12) / 180.0f;
        return new MY3jR(f12, f11, f10, fAXYSYCVY, fZDWsfFRp, fSqrt, f13, ((float) Math.cos(d11)) * fLog, fLog * ((float) Math.sin(d11)));
    }

    public static int uTIfLNK0(float f10, float f11, float f12) {
        return uYRSwDm(f10, f11, f12, Bv3FS.qLLw0g);
    }

    public static int uYRSwDm(float f10, float f11, float f12, Bv3FS bv3FS) {
        if (f11 < 1.0d || Math.round(f12) <= 0.0d || Math.round(f12) >= 100.0d) {
            return AAnYcst.eszJ2B0a(f12);
        }
        float fMin = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
        MY3jR mY3jR = null;
        boolean z10 = true;
        float f13 = 0.0f;
        float f14 = f11;
        while (Math.abs(f13 - f11) >= 0.4f) {
            MY3jR mY3jRAXYSYCVY = aXYSYCVY(fMin, f14, f12);
            if (!z10) {
                if (mY3jRAXYSYCVY == null) {
                    f11 = f14;
                } else {
                    f13 = f14;
                    mY3jR = mY3jRAXYSYCVY;
                }
                f14 = ((f11 - f13) / 2.0f) + f13;
            } else {
                if (mY3jRAXYSYCVY != null) {
                    return mY3jRAXYSYCVY.yxejkub(bv3FS);
                }
                f14 = ((f11 - f13) / 2.0f) + f13;
                z10 = false;
            }
        }
        return mY3jR == null ? AAnYcst.eszJ2B0a(f12) : mY3jR.yxejkub(bv3FS);
    }

    public static void zDWsfFRp(int i10, Bv3FS bv3FS, float[] fArr, float[] fArr2) {
        AAnYcst.osx7Pl0E(i10, fArr2);
        float[][] fArr3 = AAnYcst.eszJ2B0a;
        float f10 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f11 = fArr4[0] * f10;
        float f12 = fArr2[1];
        float f13 = f11 + (fArr4[1] * f12);
        float f14 = fArr2[2];
        float f15 = f13 + (fArr4[2] * f14);
        float[] fArr5 = fArr3[1];
        float f16 = (fArr5[0] * f10) + (fArr5[1] * f12) + (fArr5[2] * f14);
        float[] fArr6 = fArr3[2];
        float f17 = (f10 * fArr6[0]) + (f12 * fArr6[1]) + (f14 * fArr6[2]);
        float f18 = bv3FS.rjljd6i()[0] * f15;
        float f19 = bv3FS.rjljd6i()[1] * f16;
        float f20 = bv3FS.rjljd6i()[2] * f17;
        float fPow = (float) Math.pow(((double) (bv3FS.eLbhX59K() * Math.abs(f18))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (bv3FS.eLbhX59K() * Math.abs(f19))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (bv3FS.eLbhX59K() * Math.abs(f20))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f18) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f19) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f20) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d10 = fSignum3;
        float f21 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d10)) / 11.0f;
        float f22 = ((float) (((double) (fSignum + fSignum2)) - (d10 * 2.0d))) / 9.0f;
        float f23 = fSignum2 * 20.0f;
        float f24 = (((fSignum * 20.0f) + f23) + (21.0f * fSignum3)) / 20.0f;
        float f25 = (((fSignum * 40.0f) + f23) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f22, f21)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f26 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f25 * bv3FS.osx7Pl0E()) / bv3FS.eszJ2B0a(), bv3FS.aXYSYCVY() * bv3FS.zPJpxWz())) * 100.0f;
        float fAXYSYCVY = (4.0f / bv3FS.aXYSYCVY()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (bv3FS.eszJ2B0a() + 4.0f) * bv3FS.zDWsfFRp();
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, bv3FS.ivfTYNl()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * bv3FS.dUI84()) * bv3FS.oZ7qYn()) * ((float) Math.sqrt((f21 * f21) + (f22 * f22)))) / (f24 + 0.305f), 0.9d));
        float fSqrt = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * fPow5;
        float fZDWsfFRp = bv3FS.zDWsfFRp() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((fPow5 * bv3FS.aXYSYCVY()) / (bv3FS.eszJ2B0a() + 4.0f))) * 50.0f;
        float f27 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fZDWsfFRp) + 1.0f)) * 43.85965f;
        double d11 = f26;
        float fCos = ((float) Math.cos(d11)) * fLog;
        float fSin = fLog * ((float) Math.sin(d11));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fAXYSYCVY;
            fArr[2] = fZDWsfFRp;
            fArr[3] = fSqrt2;
            fArr[4] = f27;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    public float dUI84() {
        return this.oZ7qYn;
    }

    public float eszJ2B0a(MY3jR mY3jR) {
        float fQ1ORKN = q1ORKN() - mY3jR.q1ORKN();
        float fDUI84 = dUI84() - mY3jR.dUI84();
        float fOZ7qYn = oZ7qYn() - mY3jR.oZ7qYn();
        return (float) (Math.pow(Math.sqrt((fQ1ORKN * fQ1ORKN) + (fDUI84 * fDUI84) + (fOZ7qYn * fOZ7qYn)), 0.63d) * 1.41d);
    }

    public int mTWLV() {
        return yxejkub(Bv3FS.qLLw0g);
    }

    public float oZ7qYn() {
        return this.rjljd6i;
    }

    public float q1ORKN() {
        return this.dUI84;
    }

    public float qLLw0g() {
        return this.eLbhX59K;
    }

    public float rjljd6i() {
        return this.aXYSYCVY;
    }

    public int yxejkub(Bv3FS bv3FS) {
        float fPow = (float) Math.pow(((double) ((((double) rjljd6i()) == 0.0d || ((double) qLLw0g()) == 0.0d) ? 0.0f : rjljd6i() / ((float) Math.sqrt(((double) qLLw0g()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, bv3FS.ivfTYNl()), 0.73d), 1.1111111111111112d);
        double dZPJpxWz = (zPJpxWz() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dZPJpxWz) + 3.8d)) * 0.25f;
        float fEszJ2B0a = bv3FS.eszJ2B0a() * ((float) Math.pow(((double) qLLw0g()) / 100.0d, (1.0d / ((double) bv3FS.aXYSYCVY())) / ((double) bv3FS.zPJpxWz())));
        float fDUI84 = fCos * 3846.1538f * bv3FS.dUI84() * bv3FS.oZ7qYn();
        float fOsx7Pl0E = fEszJ2B0a / bv3FS.osx7Pl0E();
        float fSin = (float) Math.sin(dZPJpxWz);
        float fCos2 = (float) Math.cos(dZPJpxWz);
        float f10 = (((0.305f + fOsx7Pl0E) * 23.0f) * fPow) / (((fDUI84 * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f11 = fCos2 * f10;
        float f12 = f10 * fSin;
        float f13 = fOsx7Pl0E * 460.0f;
        float f14 = (((451.0f * f11) + f13) + (288.0f * f12)) / 1403.0f;
        float f15 = ((f13 - (891.0f * f11)) - (261.0f * f12)) / 1403.0f;
        float f16 = ((f13 - (f11 * 220.0f)) - (f12 * 6300.0f)) / 1403.0f;
        float fSignum = Math.signum(f14) * (100.0f / bv3FS.eLbhX59K()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f14)) * 27.13d) / (400.0d - ((double) Math.abs(f14)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f15) * (100.0f / bv3FS.eLbhX59K()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f15)) * 27.13d) / (400.0d - ((double) Math.abs(f15)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f16) * (100.0f / bv3FS.eLbhX59K()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f16)) * 27.13d) / (400.0d - ((double) Math.abs(f16)))), 2.380952380952381d));
        float f17 = fSignum / bv3FS.rjljd6i()[0];
        float f18 = fSignum2 / bv3FS.rjljd6i()[1];
        float f19 = fSignum3 / bv3FS.rjljd6i()[2];
        float[][] fArr = AAnYcst.aXYSYCVY;
        float[] fArr2 = fArr[0];
        float f20 = (fArr2[0] * f17) + (fArr2[1] * f18) + (fArr2[2] * f19);
        float[] fArr3 = fArr[1];
        float f21 = (fArr3[0] * f17) + (fArr3[1] * f18) + (fArr3[2] * f19);
        float[] fArr4 = fArr[2];
        return xg1i86h.LNd998w.eLbhX59K(f20, f21, (f17 * fArr4[0]) + (f18 * fArr4[1]) + (f19 * fArr4[2]));
    }

    public float zPJpxWz() {
        return this.eszJ2B0a;
    }
}
