package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class TPlO3 {
    public double aXYSYCVY = Math.sqrt(50.0d);
    public float dUI84 = 1.0f;
    public boolean eLbhX59K;
    public float eszJ2B0a;
    public double ivfTYNl;
    public double osx7Pl0E;
    public double zDWsfFRp;

    public TPlO3(float f10) {
        this.eszJ2B0a = f10;
    }

    public final float aXYSYCVY() {
        double d10 = this.aXYSYCVY;
        return (float) (d10 * d10);
    }

    public final long dUI84(float f10, float f11, long j10) {
        double dCos;
        double dExp;
        eLbhX59K();
        float f12 = f10 - this.eszJ2B0a;
        double d10 = j10 / 1000.0d;
        float f13 = this.dUI84;
        if (f13 > 1.0f) {
            double d11 = f12;
            double d12 = this.ivfTYNl;
            double d13 = f11;
            double d14 = this.zDWsfFRp;
            double d15 = d11 - (((d12 * d11) - d13) / (d12 - d14));
            double d16 = ((d11 * d12) - d13) / (d12 - d14);
            dExp = (Math.exp(d12 * d10) * d15) + (Math.exp(this.zDWsfFRp * d10) * d16);
            double d17 = this.ivfTYNl;
            double dExp2 = d15 * d17 * Math.exp(d17 * d10);
            double d18 = this.zDWsfFRp;
            dCos = dExp2 + (d16 * d18 * Math.exp(d18 * d10));
        } else if (f13 == 1.0f) {
            double d19 = this.aXYSYCVY;
            double d20 = f12;
            double d21 = ((double) f11) + (d19 * d20);
            double d22 = d20 + (d21 * d10);
            double dExp3 = Math.exp((-d19) * d10) * d22;
            double dExp4 = d22 * Math.exp((-this.aXYSYCVY) * d10);
            double d23 = this.aXYSYCVY;
            dCos = (dExp4 * (-d23)) + (d21 * Math.exp((-d23) * d10));
            dExp = dExp3;
        } else {
            double d24 = ((double) 1) / this.osx7Pl0E;
            double d25 = this.aXYSYCVY;
            double d26 = f12;
            double d27 = d24 * ((((double) f13) * d25 * d26) + ((double) f11));
            double dExp5 = Math.exp(((double) (-f13)) * d25 * d10) * ((Math.cos(this.osx7Pl0E * d10) * d26) + (Math.sin(this.osx7Pl0E * d10) * d27));
            double d28 = this.aXYSYCVY;
            float f14 = this.dUI84;
            double d29 = (-d28) * dExp5 * ((double) f14);
            double dExp6 = Math.exp(((double) (-f14)) * d28 * d10);
            double d30 = this.osx7Pl0E;
            double dSin = (-d30) * d26 * Math.sin(d30 * d10);
            double d31 = this.osx7Pl0E;
            dCos = d29 + (dExp6 * (dSin + (d27 * d31 * Math.cos(d31 * d10))));
            dExp = dExp5;
        }
        return Q5YIo.eszJ2B0a((float) (dExp + ((double) this.eszJ2B0a)), (float) dCos);
    }

    public final void eLbhX59K() {
        if (this.eLbhX59K) {
            return;
        }
        if (this.eszJ2B0a == Q5YIo.aXYSYCVY()) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        float f10 = this.dUI84;
        double d10 = ((double) f10) * ((double) f10);
        if (f10 > 1.0f) {
            double d11 = this.aXYSYCVY;
            double d12 = d10 - ((double) 1);
            this.zDWsfFRp = (((double) (-f10)) * d11) + (d11 * Math.sqrt(d12));
            double d13 = -this.dUI84;
            double d14 = this.aXYSYCVY;
            this.ivfTYNl = (d13 * d14) - (d14 * Math.sqrt(d12));
        } else if (f10 >= 0.0f && f10 < 1.0f) {
            this.osx7Pl0E = this.aXYSYCVY * Math.sqrt(((double) 1) - d10);
        }
        this.eLbhX59K = true;
    }

    public final float eszJ2B0a() {
        return this.dUI84;
    }

    public final void ivfTYNl(float f10) {
        this.eszJ2B0a = f10;
    }

    public final void osx7Pl0E(float f10) {
        if (aXYSYCVY() <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.aXYSYCVY = Math.sqrt(f10);
        this.eLbhX59K = false;
    }

    public final void zDWsfFRp(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.dUI84 = f10;
        this.eLbhX59K = false;
    }
}
