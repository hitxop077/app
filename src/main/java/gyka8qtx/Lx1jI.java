package gyka8qtx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Lx1jI implements VVpVRy {
    public float dUI84;
    public double eLbhX59K;
    public double ivfTYNl;
    public float oZ7qYn;
    public float osx7Pl0E;
    public float rjljd6i;
    public double zDWsfFRp;
    public float zPJpxWz;
    public double eszJ2B0a = 0.5d;
    public boolean aXYSYCVY = false;
    public int qLLw0g = 0;

    @Override // gyka8qtx.VVpVRy
    public boolean aXYSYCVY() {
        double d10 = ((double) this.dUI84) - this.zDWsfFRp;
        double d11 = this.eLbhX59K;
        double d12 = this.oZ7qYn;
        return Math.sqrt((((d12 * d12) * ((double) this.rjljd6i)) + ((d11 * d10) * d10)) / d11) <= ((double) this.zPJpxWz);
    }

    public final void eLbhX59K(double d10) {
        double d11 = this.eLbhX59K;
        double d12 = this.eszJ2B0a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d11 / ((double) this.rjljd6i)) * d10) * 4.0d)) + 1.0d);
        double d13 = d10 / ((double) iSqrt);
        int i10 = 0;
        while (i10 < iSqrt) {
            float f10 = this.dUI84;
            double d14 = this.zDWsfFRp;
            float f11 = this.oZ7qYn;
            double d15 = d11;
            double d16 = ((-d11) * (((double) f10) - d14)) - (((double) f11) * d12);
            float f12 = this.rjljd6i;
            double d17 = d12;
            double d18 = ((double) f11) + (((d16 / ((double) f12)) * d13) / 2.0d);
            double d19 = ((((-((((double) f10) + ((d13 * d18) / 2.0d)) - d14)) * d15) - (d18 * d17)) / ((double) f12)) * d13;
            float f13 = (float) (((double) f11) + d19);
            this.oZ7qYn = f13;
            float f14 = (float) (((double) f10) + ((((double) f11) + (d19 / 2.0d)) * d13));
            this.dUI84 = f14;
            int i11 = this.qLLw0g;
            if (i11 > 0) {
                if (f14 < 0.0f && (i11 & 1) == 1) {
                    this.dUI84 = -f14;
                    this.oZ7qYn = -f13;
                }
                float f15 = this.dUI84;
                if (f15 > 1.0f && (i11 & 2) == 2) {
                    this.dUI84 = 2.0f - f15;
                    this.oZ7qYn = -this.oZ7qYn;
                }
            }
            i10++;
            d11 = d15;
            d12 = d17;
        }
    }

    @Override // gyka8qtx.VVpVRy
    public float eszJ2B0a() {
        return 0.0f;
    }

    @Override // gyka8qtx.VVpVRy
    public float getInterpolation(float f10) {
        eLbhX59K(f10 - this.osx7Pl0E);
        this.osx7Pl0E = f10;
        return this.dUI84;
    }

    public void zDWsfFRp(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        this.zDWsfFRp = f11;
        this.eszJ2B0a = f15;
        this.aXYSYCVY = false;
        this.dUI84 = f10;
        this.ivfTYNl = f12;
        this.eLbhX59K = f14;
        this.rjljd6i = f13;
        this.zPJpxWz = f16;
        this.qLLw0g = i10;
        this.osx7Pl0E = 0.0f;
    }
}
