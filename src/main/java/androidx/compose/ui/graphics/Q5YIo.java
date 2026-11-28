package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Q5YIo {
    public static final long aXYSYCVY(float f10, float f11, float f12, float f13, float[] fArr, int i10) {
        float f14 = (f11 - f10) * 3.0f;
        float f15 = (f12 - f11) * 3.0f;
        float f16 = (f13 - f12) * 3.0f;
        int iOsx7Pl0E = osx7Pl0E(f14, f15, f16, fArr, i10);
        float f17 = (f15 - f14) * 2.0f;
        int iDUI84 = iOsx7Pl0E + dUI84((-f17) / (((f16 - f15) * 2.0f) - f17), fArr, i10 + iOsx7Pl0E);
        float fMin = Math.min(f10, f13);
        float fMax = Math.max(f10, f13);
        for (int i11 = 0; i11 < iDUI84; i11++) {
            float fZDWsfFRp = zDWsfFRp(f10, f11, f12, f13, fArr[i11]);
            fMin = Math.min(fMin, fZDWsfFRp);
            fMax = Math.max(fMax, fZDWsfFRp);
        }
        return androidx.collection.W7Cnq5.eszJ2B0a(fMin, fMax);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d A[PHI: r0
  0x000d: PHI (r0v2 float) = (r0v1 float), (r0v0 float) binds: [B:11:0x001c, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public static final int dUI84(float f10, float[] fArr, int i10) {
        float f11 = 0.0f;
        if (f10 >= 0.0f) {
            f11 = 1.0f;
            if (f10 > 1.0f) {
                if (f10 <= 1.0000008f) {
                    f10 = f11;
                } else {
                    f10 = Float.NaN;
                }
            }
        } else if (f10 >= -8.34465E-7f) {
            f10 = f11;
        } else {
            f10 = Float.NaN;
        }
        fArr[i10] = f10;
        return !Float.isNaN(f10) ? 1 : 0;
    }

    public static final float eLbhX59K(float f10, float f11, float f12) {
        return ((((((f10 - f11) + 0.33333334f) * f12) + (f11 - (2.0f * f10))) * f12) + f10) * 3.0f * f12;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x018a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:62:0x0110  */
    /* JADX WARN: Code duplicated, block: B:76:0x013d  */
    public static final float ivfTYNl(float f10, float f11, float f12, float f13) {
        double d10 = f10;
        double d11 = ((d10 - (((double) f11) * 2.0d)) + ((double) f12)) * 3.0d;
        double d12 = ((double) (f11 - f10)) * 3.0d;
        double d13 = ((double) (-f10)) + (((double) (f11 - f12)) * 3.0d) + ((double) f13);
        if (Math.abs(d13 - 0.0d) < 1.0E-7d) {
            if (Math.abs(d11 - 0.0d) < 1.0E-7d) {
                if (Math.abs(d12 - 0.0d) < 1.0E-7d) {
                    return Float.NaN;
                }
                float f14 = (float) ((-d10) / d12);
                if (f14 < 0.0f) {
                    return f14 >= -8.34465E-7f ? 0.0f : Float.NaN;
                }
                if (f14 > 1.0f) {
                    return f14 <= 1.0000008f ? 1.0f : Float.NaN;
                }
                return f14;
            }
            double dSqrt = Math.sqrt((d12 * d12) - ((4.0d * d11) * d10));
            double d14 = d11 * 2.0d;
            float f15 = (float) ((dSqrt - d12) / d14);
            if (f15 < 0.0f) {
                if (f15 >= -8.34465E-7f) {
                    f15 = 0.0f;
                } else {
                    f15 = Float.NaN;
                }
            } else if (f15 > 1.0f) {
                if (f15 <= 1.0000008f) {
                    f15 = 1.0f;
                } else {
                    f15 = Float.NaN;
                }
            }
            if (!Float.isNaN(f15)) {
                return f15;
            }
            float f16 = (float) (((-d12) - dSqrt) / d14);
            if (f16 < 0.0f) {
                return f16 >= -8.34465E-7f ? 0.0f : Float.NaN;
            }
            if (f16 > 1.0f) {
                return f16 <= 1.0000008f ? 1.0f : Float.NaN;
            }
            return f16;
        }
        double d15 = d11 / d13;
        double d16 = d12 / d13;
        double d17 = d10 / d13;
        double d18 = ((d16 * 3.0d) - (d15 * d15)) / 9.0d;
        double d19 = (((((2.0d * d15) * d15) * d15) - ((9.0d * d15) * d16)) + (d17 * 27.0d)) / 54.0d;
        double d20 = d18 * d18 * d18;
        double d21 = (d19 * d19) + d20;
        double d22 = d15 / 3.0d;
        if (d21 >= 0.0d) {
            if (d21 != 0.0d) {
                double dSqrt2 = Math.sqrt(d21);
                float fEszJ2B0a = (float) (((double) (bz1me5.AAnYcst.eszJ2B0a((float) ((-d19) + dSqrt2)) - bz1me5.AAnYcst.eszJ2B0a((float) (d19 + dSqrt2)))) - d22);
                if (fEszJ2B0a < 0.0f) {
                    return fEszJ2B0a >= -8.34465E-7f ? 0.0f : Float.NaN;
                }
                if (fEszJ2B0a > 1.0f) {
                    return fEszJ2B0a <= 1.0000008f ? 1.0f : Float.NaN;
                }
                return fEszJ2B0a;
            }
            float f17 = -bz1me5.AAnYcst.eszJ2B0a((float) d19);
            float f18 = (float) d22;
            float f19 = (2.0f * f17) - f18;
            if (f19 < 0.0f) {
                if (f19 >= -8.34465E-7f) {
                    f19 = 0.0f;
                } else {
                    f19 = Float.NaN;
                }
            } else if (f19 > 1.0f) {
                if (f19 <= 1.0000008f) {
                    f19 = 1.0f;
                } else {
                    f19 = Float.NaN;
                }
            }
            if (!Float.isNaN(f19)) {
                return f19;
            }
            float f20 = (-f17) - f18;
            if (f20 < 0.0f) {
                return f20 >= -8.34465E-7f ? 0.0f : Float.NaN;
            }
            if (f20 > 1.0f) {
                return f20 <= 1.0000008f ? 1.0f : Float.NaN;
            }
            return f20;
        }
        double dSqrt3 = Math.sqrt(-d20);
        double d23 = (-d19) / dSqrt3;
        if (d23 < -1.0d) {
            d23 = -1.0d;
        }
        if (d23 > 1.0d) {
            d23 = 1.0d;
        }
        double dAcos = Math.acos(d23);
        double dEszJ2B0a = bz1me5.AAnYcst.eszJ2B0a((float) dSqrt3) * 2.0f;
        float fCos = (float) ((Math.cos(dAcos / 3.0d) * dEszJ2B0a) - d22);
        if (fCos < 0.0f) {
            if (fCos >= -8.34465E-7f) {
                fCos = 0.0f;
            } else {
                fCos = Float.NaN;
            }
        } else if (fCos > 1.0f) {
            if (fCos <= 1.0000008f) {
                fCos = 1.0f;
            } else {
                fCos = Float.NaN;
            }
        }
        if (!Float.isNaN(fCos)) {
            return fCos;
        }
        float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dEszJ2B0a) - d22);
        if (fCos2 < 0.0f) {
            if (fCos2 >= -8.34465E-7f) {
                fCos2 = 0.0f;
            } else {
                fCos2 = Float.NaN;
            }
        } else if (fCos2 > 1.0f) {
            if (fCos2 <= 1.0000008f) {
                fCos2 = 1.0f;
            } else {
                fCos2 = Float.NaN;
            }
        }
        if (!Float.isNaN(fCos2)) {
            return fCos2;
        }
        float fCos3 = (float) ((dEszJ2B0a * Math.cos((dAcos + 12.566370614359172d) / 3.0d)) - d22);
        if (fCos3 < 0.0f) {
            return fCos3 >= -8.34465E-7f ? 0.0f : Float.NaN;
        }
        if (fCos3 > 1.0f) {
            return fCos3 <= 1.0000008f ? 1.0f : Float.NaN;
        }
        return fCos3;
    }

    public static final int osx7Pl0E(float f10, float f11, float f12, float[] fArr, int i10) {
        double d10 = f10;
        double d11 = f11;
        double d12 = f12;
        double d13 = d11 * 2.0d;
        double d14 = (d10 - d13) + d12;
        if (d14 == 0.0d) {
            if (d11 == d12) {
                return 0;
            }
            return dUI84((float) ((d13 - d12) / (d13 - (d12 * 2.0d))), fArr, i10);
        }
        double d15 = -Math.sqrt((d11 * d11) - (d12 * d10));
        double d16 = (-d10) + d11;
        int iDUI84 = dUI84((float) ((-(d15 + d16)) / d14), fArr, i10);
        int iDUI85 = iDUI84 + dUI84((float) ((d15 - d16) / d14), fArr, i10 + iDUI84);
        if (iDUI85 <= 1) {
            return iDUI85;
        }
        float f13 = fArr[i10];
        int i11 = i10 + 1;
        float f14 = fArr[i11];
        if (f13 <= f14) {
            return f13 == f14 ? iDUI85 - 1 : iDUI85;
        }
        fArr[i10] = f14;
        fArr[i11] = f13;
        return iDUI85;
    }

    public static final float zDWsfFRp(float f10, float f11, float f12, float f13, float f14) {
        float f15 = (f13 + ((f11 - f12) * 3.0f)) - f10;
        return (((((f15 * f14) + (((f12 - (2.0f * f11)) + f10) * 3.0f)) * f14) + ((f11 - f10) * 3.0f)) * f14) + f10;
    }
}
