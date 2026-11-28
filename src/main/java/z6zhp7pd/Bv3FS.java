package z6zhp7pd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS {
    public static final Bv3FS qLLw0g = qLLw0g(AAnYcst.eLbhX59K, (float) ((((double) AAnYcst.oZ7qYn(50.0f)) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);
    public final float aXYSYCVY;
    public final float[] dUI84;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float ivfTYNl;
    public final float oZ7qYn;
    public final float osx7Pl0E;
    public final float rjljd6i;
    public final float zDWsfFRp;
    public final float zPJpxWz;

    public Bv3FS(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18) {
        this.osx7Pl0E = f10;
        this.eszJ2B0a = f11;
        this.aXYSYCVY = f12;
        this.eLbhX59K = f13;
        this.zDWsfFRp = f14;
        this.ivfTYNl = f15;
        this.dUI84 = fArr;
        this.oZ7qYn = f16;
        this.rjljd6i = f17;
        this.zPJpxWz = f18;
    }

    public static Bv3FS qLLw0g(float[] fArr, float f10, float f11, float f12, boolean z10) {
        float[][] fArr2 = AAnYcst.eszJ2B0a;
        float f13 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f14 = fArr3[0] * f13;
        float f15 = fArr[1];
        float f16 = f14 + (fArr3[1] * f15);
        float f17 = fArr[2];
        float f18 = f16 + (fArr3[2] * f17);
        float[] fArr4 = fArr2[1];
        float f19 = (fArr4[0] * f13) + (fArr4[1] * f15) + (fArr4[2] * f17);
        float[] fArr5 = fArr2[2];
        float f20 = (f13 * fArr5[0]) + (f15 * fArr5[1]) + (f17 * fArr5[2]);
        float f21 = (f12 / 10.0f) + 0.8f;
        float fZDWsfFRp = ((double) f21) >= 0.9d ? AAnYcst.zDWsfFRp(0.59f, 0.69f, (f21 - 0.9f) * 10.0f) : AAnYcst.zDWsfFRp(0.525f, 0.59f, (f21 - 0.8f) * 10.0f);
        float fExp = z10 ? 1.0f : (1.0f - (((float) Math.exp(((-f10) - 42.0f) / 92.0f)) * 0.2777778f)) * f21;
        double d10 = fExp;
        if (d10 > 1.0d) {
            fExp = 1.0f;
        } else if (d10 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f18) * fExp) + 1.0f) - fExp, (((100.0f / f19) * fExp) + 1.0f) - fExp, (((100.0f / f20) * fExp) + 1.0f) - fExp};
        float f22 = 1.0f / ((5.0f * f10) + 1.0f);
        float f23 = f22 * f22 * f22 * f22;
        float f24 = 1.0f - f23;
        float fCbrt = (f23 * f10) + (0.1f * f24 * f24 * ((float) Math.cbrt(((double) f10) * 5.0d)));
        float fOZ7qYn = AAnYcst.oZ7qYn(f11) / fArr[1];
        double d11 = fOZ7qYn;
        float fSqrt = ((float) Math.sqrt(d11)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d11, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f18)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f19)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f20)) / 100.0d, 0.42d)};
        float f25 = fArr7[0];
        float f26 = (f25 * 400.0f) / (f25 + 27.13f);
        float f27 = fArr7[1];
        float f28 = (f27 * 400.0f) / (f27 + 27.13f);
        float f29 = fArr7[2];
        float[] fArr8 = {f26, f28, (400.0f * f29) / (f29 + 27.13f)};
        return new Bv3FS(fOZ7qYn, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fZDWsfFRp, f21, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public float aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public float dUI84() {
        return this.ivfTYNl;
    }

    public float eLbhX59K() {
        return this.oZ7qYn;
    }

    public float eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public float ivfTYNl() {
        return this.osx7Pl0E;
    }

    public float oZ7qYn() {
        return this.eLbhX59K;
    }

    public float osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public float[] rjljd6i() {
        return this.dUI84;
    }

    public float zDWsfFRp() {
        return this.rjljd6i;
    }

    public float zPJpxWz() {
        return this.zPJpxWz;
    }
}
