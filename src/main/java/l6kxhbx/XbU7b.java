package l6kxhbx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public double aXYSYCVY;
    public double dUI84;
    public boolean eLbhX59K;
    public double eszJ2B0a;
    public double ivfTYNl;
    public double oZ7qYn;
    public double osx7Pl0E;
    public double rjljd6i;
    public double zDWsfFRp;
    public final AAnYcst.VI3TfJlk zPJpxWz;

    public XbU7b() {
        this.eszJ2B0a = Math.sqrt(1500.0d);
        this.aXYSYCVY = 0.5d;
        this.eLbhX59K = false;
        this.rjljd6i = Double.MAX_VALUE;
        this.zPJpxWz = new AAnYcst.VI3TfJlk();
    }

    public final void aXYSYCVY() {
        if (this.eLbhX59K) {
            return;
        }
        if (this.rjljd6i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d10 = this.aXYSYCVY;
        if (d10 > 1.0d) {
            double d11 = this.eszJ2B0a;
            this.osx7Pl0E = ((-d10) * d11) + (d11 * Math.sqrt((d10 * d10) - 1.0d));
            double d12 = this.aXYSYCVY;
            double d13 = this.eszJ2B0a;
            this.dUI84 = ((-d12) * d13) - (d13 * Math.sqrt((d12 * d12) - 1.0d));
        } else if (d10 >= 0.0d && d10 < 1.0d) {
            this.oZ7qYn = this.eszJ2B0a * Math.sqrt(1.0d - (d10 * d10));
        }
        this.eLbhX59K = true;
    }

    public void dUI84(double d10) {
        double dAbs = Math.abs(d10);
        this.zDWsfFRp = dAbs;
        this.ivfTYNl = dAbs * 62.5d;
    }

    public boolean eLbhX59K(float f10, float f11) {
        return ((double) Math.abs(f11)) < this.ivfTYNl && ((double) Math.abs(f10 - eszJ2B0a())) < this.zDWsfFRp;
    }

    public float eszJ2B0a() {
        return (float) this.rjljd6i;
    }

    public XbU7b ivfTYNl(float f10) {
        this.rjljd6i = f10;
        return this;
    }

    public AAnYcst.VI3TfJlk oZ7qYn(double d10, double d11, long j10) {
        double dPow;
        double dCos;
        aXYSYCVY();
        double d12 = j10 / 1000.0d;
        double d13 = d10 - this.rjljd6i;
        double d14 = this.aXYSYCVY;
        if (d14 > 1.0d) {
            double d15 = this.dUI84;
            double d16 = this.osx7Pl0E;
            double d17 = d13 - (((d15 * d13) - d11) / (d15 - d16));
            double d18 = ((d13 * d15) - d11) / (d15 - d16);
            dPow = (Math.pow(2.718281828459045d, d15 * d12) * d17) + (Math.pow(2.718281828459045d, this.osx7Pl0E * d12) * d18);
            double d19 = this.dUI84;
            double dPow2 = d17 * d19 * Math.pow(2.718281828459045d, d19 * d12);
            double d20 = this.osx7Pl0E;
            dCos = dPow2 + (d18 * d20 * Math.pow(2.718281828459045d, d20 * d12));
        } else if (d14 == 1.0d) {
            double d21 = this.eszJ2B0a;
            double d22 = d11 + (d21 * d13);
            double d23 = d13 + (d22 * d12);
            dPow = Math.pow(2.718281828459045d, (-d21) * d12) * d23;
            double dPow3 = d23 * Math.pow(2.718281828459045d, (-this.eszJ2B0a) * d12);
            double d24 = this.eszJ2B0a;
            dCos = (d22 * Math.pow(2.718281828459045d, (-d24) * d12)) + (dPow3 * (-d24));
        } else {
            double d25 = 1.0d / this.oZ7qYn;
            double d26 = this.eszJ2B0a;
            double d27 = d25 * ((d14 * d26 * d13) + d11);
            dPow = Math.pow(2.718281828459045d, (-d14) * d26 * d12) * ((Math.cos(this.oZ7qYn * d12) * d13) + (Math.sin(this.oZ7qYn * d12) * d27));
            double d28 = this.eszJ2B0a;
            double d29 = this.aXYSYCVY;
            double dPow4 = Math.pow(2.718281828459045d, (-d29) * d28 * d12);
            double d30 = this.oZ7qYn;
            double dSin = (-d30) * d13 * Math.sin(d30 * d12);
            double d31 = this.oZ7qYn;
            dCos = ((-d28) * dPow * d29) + (dPow4 * (dSin + (d27 * d31 * Math.cos(d31 * d12))));
        }
        AAnYcst.VI3TfJlk vI3TfJlk = this.zPJpxWz;
        vI3TfJlk.eszJ2B0a = (float) (dPow + this.rjljd6i);
        vI3TfJlk.aXYSYCVY = (float) dCos;
        return vI3TfJlk;
    }

    public XbU7b osx7Pl0E(float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.eszJ2B0a = Math.sqrt(f10);
        this.eLbhX59K = false;
        return this;
    }

    public XbU7b zDWsfFRp(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.aXYSYCVY = f10;
        this.eLbhX59K = false;
        return this;
    }

    public XbU7b(float f10) {
        this.eszJ2B0a = Math.sqrt(1500.0d);
        this.aXYSYCVY = 0.5d;
        this.eLbhX59K = false;
        this.rjljd6i = Double.MAX_VALUE;
        this.zPJpxWz = new AAnYcst.VI3TfJlk();
        this.rjljd6i = f10;
    }
}
