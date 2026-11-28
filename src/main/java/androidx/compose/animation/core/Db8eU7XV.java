package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Db8eU7XV {
    public static final long aXYSYCVY(float f10, float f11, float f12, float f13, float f14) {
        if (f11 == 0.0f) {
            return 9223372036854L;
        }
        return eszJ2B0a(f10, f11, f12, f13, f14);
    }

    public static final double dUI84(Jg4Z0Io9 jg4Z0Io9, double d10, double d11, double d12) {
        double dOsx7Pl0E = jg4Z0Io9.osx7Pl0E();
        double dIvfTYNl = (d11 - (dOsx7Pl0E * d10)) / jg4Z0Io9.ivfTYNl();
        return Math.log(d12 / Math.sqrt((d10 * d10) + (dIvfTYNl * dIvfTYNl))) / dOsx7Pl0E;
    }

    public static final double eLbhX59K(Jg4Z0Io9 jg4Z0Io9, double d10, double d11, double d12) {
        double d13 = d12;
        double dOsx7Pl0E = jg4Z0Io9.osx7Pl0E();
        double d14 = dOsx7Pl0E * d10;
        double d15 = d11 - d14;
        double dLog = Math.log(Math.abs(d13 / d10)) / dOsx7Pl0E;
        double dLog2 = Math.log(Math.abs(d13 / d15));
        double dLog3 = dLog2;
        for (int i10 = 0; i10 < 6; i10++) {
            dLog3 = dLog2 - Math.log(Math.abs(dLog3 / dOsx7Pl0E));
        }
        double d16 = dLog3 / dOsx7Pl0E;
        if (!((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true)) {
            dLog = d16;
        } else if ((Double.isInfinite(d16) || Double.isNaN(d16)) ? false : true) {
            dLog = Math.max(dLog, d16);
        }
        double d17 = (-(d14 + d15)) / (dOsx7Pl0E * d15);
        double d18 = dOsx7Pl0E * d17;
        double dExp = (Math.exp(d18) * d10) + (d15 * d17 * Math.exp(d18));
        if (Double.isNaN(d17) || d17 <= 0.0d) {
            d13 = -d13;
        } else if (d17 <= 0.0d || (-dExp) >= d13) {
            dLog = (-(2.0d / dOsx7Pl0E)) - (d10 / d15);
        } else {
            if (d15 < 0.0d && d10 > 0.0d) {
                dLog = 0.0d;
            }
            d13 = -d13;
        }
        double dAbs = Double.MAX_VALUE;
        int i11 = 0;
        while (dAbs > 0.001d && i11 < 100) {
            i11++;
            double d19 = dOsx7Pl0E * dLog;
            double d20 = d13;
            double dExp2 = dLog - ((((d10 + (d15 * dLog)) * Math.exp(d19)) + d13) / ((((((double) 1) + d19) * d15) + d14) * Math.exp(d19)));
            dAbs = Math.abs(dLog - dExp2);
            dLog = dExp2;
            d13 = d20;
        }
        return dLog;
    }

    public static final long eszJ2B0a(double d10, double d11, double d12, double d13, double d14) {
        double dSqrt = 2.0d * d11 * Math.sqrt(d10);
        double d15 = (dSqrt * dSqrt) - (d10 * 4.0d);
        double d16 = -dSqrt;
        Jg4Z0Io9 jg4Z0Io9EszJ2B0a = XR9Xco.eszJ2B0a(d15);
        jg4Z0Io9EszJ2B0a.eszJ2B0a += d16;
        jg4Z0Io9EszJ2B0a.eszJ2B0a *= 0.5d;
        jg4Z0Io9EszJ2B0a.aXYSYCVY *= 0.5d;
        Jg4Z0Io9 jg4Z0Io9EszJ2B0a2 = XR9Xco.eszJ2B0a(d15);
        double d17 = -1;
        jg4Z0Io9EszJ2B0a2.eszJ2B0a *= d17;
        jg4Z0Io9EszJ2B0a2.aXYSYCVY *= d17;
        jg4Z0Io9EszJ2B0a2.eszJ2B0a += d16;
        jg4Z0Io9EszJ2B0a2.eszJ2B0a *= 0.5d;
        jg4Z0Io9EszJ2B0a2.aXYSYCVY *= 0.5d;
        return zDWsfFRp(jg4Z0Io9EszJ2B0a, jg4Z0Io9EszJ2B0a2, d11, d12, d13, d14);
    }

    public static final double ivfTYNl(Jg4Z0Io9 jg4Z0Io9, Jg4Z0Io9 jg4Z0Io10, double d10, double d11, double d12) {
        double d13 = d12;
        double dOsx7Pl0E = jg4Z0Io9.osx7Pl0E();
        double dOsx7Pl0E2 = jg4Z0Io10.osx7Pl0E();
        double d14 = dOsx7Pl0E - dOsx7Pl0E2;
        double d15 = ((dOsx7Pl0E * d10) - d11) / d14;
        double d16 = d10 - d15;
        double dLog = Math.log(Math.abs(d13 / d16)) / dOsx7Pl0E;
        double dLog2 = Math.log(Math.abs(d13 / d15)) / dOsx7Pl0E2;
        if ((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true) {
            if ((Double.isInfinite(dLog2) || Double.isNaN(dLog2)) ? false : true) {
                dLog = Math.max(dLog, dLog2);
            }
            dLog2 = dLog;
        }
        double d17 = d16 * dOsx7Pl0E;
        double dLog3 = Math.log(d17 / ((-d15) * dOsx7Pl0E2)) / (dOsx7Pl0E2 - dOsx7Pl0E);
        if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
            d13 = -d13;
        } else if (dLog3 <= 0.0d || (-osx7Pl0E(d16, dOsx7Pl0E, dLog3, d15, dOsx7Pl0E2)) >= d13) {
            dLog2 = Math.log((-((d15 * dOsx7Pl0E2) * dOsx7Pl0E2)) / (d17 * dOsx7Pl0E)) / d14;
        } else {
            if (d15 > 0.0d && d16 < 0.0d) {
                dLog2 = 0.0d;
            }
            d13 = -d13;
        }
        double d18 = d15 * dOsx7Pl0E2;
        if (Math.abs((Math.exp(dOsx7Pl0E * dLog2) * d17) + (Math.exp(dOsx7Pl0E2 * dLog2) * d18)) < 1.0E-4d) {
            return dLog2;
        }
        double d19 = Double.MAX_VALUE;
        double d20 = d13;
        int i10 = 0;
        while (d19 > 0.001d && i10 < 100) {
            i10++;
            double d21 = dOsx7Pl0E * dLog2;
            double d22 = dOsx7Pl0E2 * dLog2;
            double dExp = dLog2 - ((((Math.exp(d21) * d16) + (Math.exp(d22) * d15)) + d20) / ((Math.exp(d21) * d17) + (Math.exp(d22) * d18)));
            double dAbs = Math.abs(dLog2 - dExp);
            dLog2 = dExp;
            d19 = dAbs;
        }
        return dLog2;
    }

    public static final double osx7Pl0E(double d10, double d11, double d12, double d13, double d14) {
        return (d10 * Math.exp(d11 * d12)) + (d13 * Math.exp(d14 * d12));
    }

    public static final long zDWsfFRp(Jg4Z0Io9 jg4Z0Io9, Jg4Z0Io9 jg4Z0Io10, double d10, double d11, double d12, double d13) {
        double dDUI84;
        if (d12 == 0.0d && d11 == 0.0d) {
            return 0L;
        }
        if (d12 < 0.0d) {
            d11 = -d11;
        }
        double d14 = d11;
        double dAbs = Math.abs(d12);
        if (d10 > 1.0d) {
            dDUI84 = ivfTYNl(jg4Z0Io9, jg4Z0Io10, dAbs, d14, d13);
        } else {
            dDUI84 = d10 < 1.0d ? dUI84(jg4Z0Io9, dAbs, d14, d13) : eLbhX59K(jg4Z0Io9, dAbs, d14, d13);
        }
        return (long) (dDUI84 * 1000.0d);
    }
}
