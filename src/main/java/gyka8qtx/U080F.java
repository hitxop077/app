package gyka8qtx;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F {
    public static float qLLw0g = 6.2831855f;
    public AAnYcst eszJ2B0a;
    public int ivfTYNl;
    public String osx7Pl0E;
    public long rjljd6i;
    public int aXYSYCVY = 0;
    public int[] eLbhX59K = new int[10];
    public float[][] zDWsfFRp = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);
    public float[] dUI84 = new float[3];
    public boolean oZ7qYn = false;
    public float zPJpxWz = Float.NaN;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static int aXYSYCVY(int[] iArr, float[][] fArr, int i10, int i11) {
            int i12 = iArr[i11];
            int i13 = i10;
            while (i10 < i11) {
                if (iArr[i10] <= i12) {
                    eLbhX59K(iArr, fArr, i13, i10);
                    i13++;
                }
                i10++;
            }
            eLbhX59K(iArr, fArr, i13, i11);
            return i13;
        }

        public static void eLbhX59K(int[] iArr, float[][] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float[] fArr2 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = fArr2;
        }

        public static void eszJ2B0a(int[] iArr, float[][] fArr, int i10, int i11) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i11;
            iArr2[1] = i10;
            int i12 = 2;
            while (i12 > 0) {
                int i13 = iArr2[i12 - 1];
                int i14 = i12 - 2;
                int i15 = iArr2[i14];
                if (i13 < i15) {
                    int iAXYSYCVY = aXYSYCVY(iArr, fArr, i13, i15);
                    iArr2[i14] = iAXYSYCVY - 1;
                    iArr2[i12 - 1] = i13;
                    int i16 = i12 + 1;
                    iArr2[i12] = i15;
                    i12 += 2;
                    iArr2[i16] = iAXYSYCVY + 1;
                } else {
                    i12 = i14;
                }
            }
        }
    }

    public void aXYSYCVY(long j10) {
        this.rjljd6i = j10;
    }

    public void eLbhX59K(String str) {
        this.osx7Pl0E = str;
    }

    public float eszJ2B0a(float f10) {
        float fAbs;
        switch (this.aXYSYCVY) {
            case 1:
                return Math.signum(f10 * qLLw0g);
            case 2:
                fAbs = Math.abs(f10);
                break;
            case 3:
                return (((f10 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f10 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f10 * qLLw0g);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f10 * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f10 * qLLw0g);
        }
        return 1.0f - fAbs;
    }

    public String toString() {
        String str = this.osx7Pl0E;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.ivfTYNl; i10++) {
            str = str + "[" + this.eLbhX59K[i10] + " , " + decimalFormat.format(this.zDWsfFRp[i10]) + "] ";
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    public void zDWsfFRp(int i10) {
        int i11 = this.ivfTYNl;
        if (i11 == 0) {
            System.err.getClass();
            return;
        }
        MY3jR.eszJ2B0a(this.eLbhX59K, this.zDWsfFRp, 0, i11 - 1);
        int i12 = 1;
        int i13 = 0;
        while (true) {
            int[] iArr = this.eLbhX59K;
            if (i12 >= iArr.length) {
                break;
            }
            if (iArr[i12] != iArr[i12 - 1]) {
                i13++;
            }
            i12++;
        }
        if (i13 == 0) {
            i13 = 1;
        }
        double[] dArr = new double[i13];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i13, 3);
        int i14 = 0;
        for (int i15 = 0; i15 < this.ivfTYNl; i15++) {
            if (i15 > 0) {
                int[] iArr2 = this.eLbhX59K;
                if (iArr2[i15] != iArr2[i15 - 1]) {
                    dArr[i14] = ((double) this.eLbhX59K[i15]) * 0.01d;
                    double[] dArr3 = dArr2[i14];
                    float[] fArr = this.zDWsfFRp[i15];
                    dArr3[0] = fArr[0];
                    dArr3[1] = fArr[1];
                    dArr3[2] = fArr[2];
                    i14++;
                }
            } else {
                dArr[i14] = ((double) this.eLbhX59K[i15]) * 0.01d;
                double[] dArr4 = dArr2[i14];
                float[] fArr2 = this.zDWsfFRp[i15];
                dArr4[0] = fArr2[0];
                dArr4[1] = fArr2[1];
                dArr4[2] = fArr2[2];
                i14++;
            }
        }
        this.eszJ2B0a = AAnYcst.eszJ2B0a(i10, dArr, dArr2);
    }
}
