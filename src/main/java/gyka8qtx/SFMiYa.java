package gyka8qtx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SFMiYa implements VVpVRy {
    public float aXYSYCVY;
    public float dUI84;
    public float eLbhX59K;
    public float eszJ2B0a;
    public float ivfTYNl;
    public float oZ7qYn;
    public float osx7Pl0E;
    public String qLLw0g;
    public float rjljd6i;
    public float uTIfLNK0;
    public float uYRSwDm;
    public float zDWsfFRp;
    public int zPJpxWz;
    public boolean q1ORKN = false;
    public boolean yxejkub = false;

    @Override // gyka8qtx.VVpVRy
    public boolean aXYSYCVY() {
        return eszJ2B0a() < 1.0E-5f && Math.abs(this.rjljd6i - this.uYRSwDm) < 1.0E-5f;
    }

    public final float eLbhX59K(float f10) {
        this.yxejkub = false;
        float f11 = this.zDWsfFRp;
        if (f10 <= f11) {
            float f12 = this.eszJ2B0a;
            return (f12 * f10) + ((((this.aXYSYCVY - f12) * f10) * f10) / (f11 * 2.0f));
        }
        int i10 = this.zPJpxWz;
        if (i10 == 1) {
            return this.dUI84;
        }
        float f13 = f10 - f11;
        float f14 = this.ivfTYNl;
        if (f13 < f14) {
            float f15 = this.dUI84;
            float f16 = this.aXYSYCVY;
            return f15 + (f16 * f13) + ((((this.eLbhX59K - f16) * f13) * f13) / (f14 * 2.0f));
        }
        if (i10 == 2) {
            return this.oZ7qYn;
        }
        float f17 = f13 - f14;
        float f18 = this.osx7Pl0E;
        if (f17 > f18) {
            this.yxejkub = true;
            return this.rjljd6i;
        }
        float f19 = this.oZ7qYn;
        float f20 = this.eLbhX59K;
        return (f19 + (f20 * f17)) - (((f20 * f17) * f17) / (f18 * 2.0f));
    }

    @Override // gyka8qtx.VVpVRy
    public float eszJ2B0a() {
        return this.q1ORKN ? -ivfTYNl(this.uYRSwDm) : ivfTYNl(this.uYRSwDm);
    }

    @Override // gyka8qtx.VVpVRy
    public float getInterpolation(float f10) {
        float fELbhX59K = eLbhX59K(f10);
        this.uYRSwDm = f10;
        return this.q1ORKN ? this.uTIfLNK0 - fELbhX59K : this.uTIfLNK0 + fELbhX59K;
    }

    public float ivfTYNl(float f10) {
        float f11 = this.zDWsfFRp;
        if (f10 <= f11) {
            float f12 = this.eszJ2B0a;
            return f12 + (((this.aXYSYCVY - f12) * f10) / f11);
        }
        int i10 = this.zPJpxWz;
        if (i10 == 1) {
            return 0.0f;
        }
        float f13 = f10 - f11;
        float f14 = this.ivfTYNl;
        if (f13 < f14) {
            float f15 = this.aXYSYCVY;
            return f15 + (((this.eLbhX59K - f15) * f13) / f14);
        }
        if (i10 == 2) {
            return this.oZ7qYn;
        }
        float f16 = f13 - f14;
        float f17 = this.osx7Pl0E;
        if (f16 >= f17) {
            return this.rjljd6i;
        }
        float f18 = this.eLbhX59K;
        return f18 - ((f16 * f18) / f17);
    }

    public final void osx7Pl0E(float f10, float f11, float f12, float f13, float f14) {
        this.yxejkub = false;
        if (f10 == 0.0f) {
            f10 = 1.0E-4f;
        }
        this.eszJ2B0a = f10;
        float f15 = f10 / f12;
        float f16 = (f15 * f10) / 2.0f;
        if (f10 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f11 - ((((-f10) / f12) * f10) / 2.0f)) * f12);
            if (fSqrt < f13) {
                this.qLLw0g = "backward accelerate, decelerate";
                this.zPJpxWz = 2;
                this.eszJ2B0a = f10;
                this.aXYSYCVY = fSqrt;
                this.eLbhX59K = 0.0f;
                float f17 = (fSqrt - f10) / f12;
                this.zDWsfFRp = f17;
                this.ivfTYNl = fSqrt / f12;
                this.dUI84 = ((f10 + fSqrt) * f17) / 2.0f;
                this.oZ7qYn = f11;
                this.rjljd6i = f11;
                return;
            }
            this.qLLw0g = "backward accelerate cruse decelerate";
            this.zPJpxWz = 3;
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f13;
            this.eLbhX59K = f13;
            float f18 = (f13 - f10) / f12;
            this.zDWsfFRp = f18;
            float f19 = f13 / f12;
            this.osx7Pl0E = f19;
            float f20 = ((f10 + f13) * f18) / 2.0f;
            float f21 = (f19 * f13) / 2.0f;
            this.ivfTYNl = ((f11 - f20) - f21) / f13;
            this.dUI84 = f20;
            this.oZ7qYn = f11 - f21;
            this.rjljd6i = f11;
            return;
        }
        if (f16 >= f11) {
            this.qLLw0g = "hard stop";
            this.zPJpxWz = 1;
            this.eszJ2B0a = f10;
            this.aXYSYCVY = 0.0f;
            this.dUI84 = f11;
            this.zDWsfFRp = (2.0f * f11) / f10;
            return;
        }
        float f22 = f11 - f16;
        float f23 = f22 / f10;
        if (f23 + f15 < f14) {
            this.qLLw0g = "cruse decelerate";
            this.zPJpxWz = 2;
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f10;
            this.eLbhX59K = 0.0f;
            this.dUI84 = f22;
            this.oZ7qYn = f11;
            this.zDWsfFRp = f23;
            this.ivfTYNl = f15;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f12 * f11) + ((f10 * f10) / 2.0f));
        float f24 = (fSqrt2 - f10) / f12;
        this.zDWsfFRp = f24;
        float f25 = fSqrt2 / f12;
        this.ivfTYNl = f25;
        if (fSqrt2 < f13) {
            this.qLLw0g = "accelerate decelerate";
            this.zPJpxWz = 2;
            this.eszJ2B0a = f10;
            this.aXYSYCVY = fSqrt2;
            this.eLbhX59K = 0.0f;
            this.zDWsfFRp = f24;
            this.ivfTYNl = f25;
            this.dUI84 = ((f10 + fSqrt2) * f24) / 2.0f;
            this.oZ7qYn = f11;
            return;
        }
        this.qLLw0g = "accelerate cruse decelerate";
        this.zPJpxWz = 3;
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f13;
        this.eLbhX59K = f13;
        float f26 = (f13 - f10) / f12;
        this.zDWsfFRp = f26;
        float f27 = f13 / f12;
        this.osx7Pl0E = f27;
        float f28 = ((f10 + f13) * f26) / 2.0f;
        float f29 = (f27 * f13) / 2.0f;
        this.ivfTYNl = ((f11 - f28) - f29) / f13;
        this.dUI84 = f28;
        this.oZ7qYn = f11 - f29;
        this.rjljd6i = f11;
    }

    public void zDWsfFRp(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.yxejkub = false;
        this.uTIfLNK0 = f10;
        boolean z10 = f10 > f11;
        this.q1ORKN = z10;
        if (z10) {
            osx7Pl0E(-f12, f10 - f11, f14, f15, f13);
        } else {
            osx7Pl0E(f12, f11 - f10, f14, f15, f13);
        }
    }
}
