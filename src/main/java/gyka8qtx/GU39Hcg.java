package gyka8qtx;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg {
    public double[] eLbhX59K;
    public W7Cnq5 ivfTYNl;
    public int osx7Pl0E;
    public String zDWsfFRp;
    public float[] eszJ2B0a = new float[0];
    public double[] aXYSYCVY = new double[0];
    public double dUI84 = 6.283185307179586d;
    public boolean oZ7qYn = false;

    public double aXYSYCVY(double d10) {
        if (d10 <= 0.0d) {
            d10 = 1.0E-5d;
        } else if (d10 >= 1.0d) {
            d10 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.aXYSYCVY, d10);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return 0.0d;
        }
        int i10 = -iBinarySearch;
        int i11 = i10 - 1;
        float[] fArr = this.eszJ2B0a;
        float f10 = fArr[i11];
        int i12 = i10 - 2;
        float f11 = fArr[i12];
        double[] dArr = this.aXYSYCVY;
        double d11 = dArr[i11];
        double d12 = dArr[i12];
        double d13 = ((double) (f10 - f11)) / (d11 - d12);
        return (d10 * d13) + (((double) f11) - (d13 * d12));
    }

    public void dUI84(int i10, String str) {
        this.osx7Pl0E = i10;
        this.zDWsfFRp = str;
        if (str != null) {
            this.ivfTYNl = W7Cnq5.rjljd6i(str);
        }
    }

    public double eLbhX59K(double d10) {
        if (d10 < 0.0d) {
            d10 = 0.0d;
        } else if (d10 > 1.0d) {
            d10 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.aXYSYCVY, d10);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i10 = -iBinarySearch;
        int i11 = i10 - 1;
        float[] fArr = this.eszJ2B0a;
        float f10 = fArr[i11];
        int i12 = i10 - 2;
        float f11 = fArr[i12];
        double[] dArr = this.aXYSYCVY;
        double d11 = dArr[i11];
        double d12 = dArr[i12];
        double d13 = ((double) (f10 - f11)) / (d11 - d12);
        return this.eLbhX59K[i12] + ((((double) f11) - (d13 * d12)) * (d10 - d12)) + ((d13 * ((d10 * d10) - (d12 * d12))) / 2.0d);
    }

    public void eszJ2B0a(double d10, float f10) {
        int length = this.eszJ2B0a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.aXYSYCVY, d10);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.aXYSYCVY = Arrays.copyOf(this.aXYSYCVY, length);
        this.eszJ2B0a = Arrays.copyOf(this.eszJ2B0a, length);
        this.eLbhX59K = new double[length];
        double[] dArr = this.aXYSYCVY;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.aXYSYCVY[iBinarySearch] = d10;
        this.eszJ2B0a[iBinarySearch] = f10;
        this.oZ7qYn = false;
    }

    public double ivfTYNl(double d10, double d11) {
        double dAbs;
        double dELbhX59K = eLbhX59K(d10) + d11;
        switch (this.osx7Pl0E) {
            case 1:
                return Math.signum(0.5d - (dELbhX59K % 1.0d));
            case 2:
                dAbs = Math.abs((((dELbhX59K * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((dELbhX59K * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((dELbhX59K * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.dUI84 * (d11 + dELbhX59K));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((dELbhX59K * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            case 7:
                return this.ivfTYNl.eLbhX59K(dELbhX59K % 1.0d, 0);
            default:
                return Math.sin(this.dUI84 * dELbhX59K);
        }
        return 1.0d - dAbs;
    }

    public void osx7Pl0E() {
        double d10 = 0.0d;
        int i10 = 0;
        while (true) {
            float[] fArr = this.eszJ2B0a;
            if (i10 >= fArr.length) {
                break;
            }
            d10 += (double) fArr[i10];
            i10++;
        }
        double d11 = 0.0d;
        int i11 = 1;
        while (true) {
            float[] fArr2 = this.eszJ2B0a;
            if (i11 >= fArr2.length) {
                break;
            }
            int i12 = i11 - 1;
            float f10 = (fArr2[i12] + fArr2[i11]) / 2.0f;
            double[] dArr = this.aXYSYCVY;
            d11 += (dArr[i11] - dArr[i12]) * ((double) f10);
            i11++;
        }
        int i13 = 0;
        while (true) {
            float[] fArr3 = this.eszJ2B0a;
            if (i13 >= fArr3.length) {
                break;
            }
            fArr3[i13] = (float) (((double) fArr3[i13]) * (d10 / d11));
            i13++;
        }
        this.eLbhX59K[0] = 0.0d;
        int i14 = 1;
        while (true) {
            float[] fArr4 = this.eszJ2B0a;
            if (i14 >= fArr4.length) {
                this.oZ7qYn = true;
                return;
            }
            int i15 = i14 - 1;
            float f11 = (fArr4[i15] + fArr4[i14]) / 2.0f;
            double[] dArr2 = this.aXYSYCVY;
            double d12 = dArr2[i14] - dArr2[i15];
            double[] dArr3 = this.eLbhX59K;
            dArr3[i14] = dArr3[i15] + (d12 * ((double) f11));
            i14++;
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.aXYSYCVY) + " period=" + Arrays.toString(this.eszJ2B0a);
    }

    public double zDWsfFRp(double d10, double d11, double d12) {
        double dELbhX59K = d11 + eLbhX59K(d10);
        double dAXYSYCVY = aXYSYCVY(d10) + d12;
        switch (this.osx7Pl0E) {
            case 1:
                return 0.0d;
            case 2:
                return dAXYSYCVY * 4.0d * Math.signum((((dELbhX59K * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return dAXYSYCVY * 2.0d;
            case 4:
                return (-dAXYSYCVY) * 2.0d;
            case 5:
                double d13 = this.dUI84;
                return (-d13) * dAXYSYCVY * Math.sin(d13 * dELbhX59K);
            case 6:
                return dAXYSYCVY * 4.0d * ((((dELbhX59K * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            case 7:
                return this.ivfTYNl.osx7Pl0E(dELbhX59K % 1.0d, 0);
            default:
                double d14 = this.dUI84;
                return dAXYSYCVY * d14 * Math.cos(d14 * dELbhX59K);
        }
    }
}
