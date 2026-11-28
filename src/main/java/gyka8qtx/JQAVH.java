package gyka8qtx;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {
    public int[] aXYSYCVY = new int[10];
    public float[] eLbhX59K = new float[10];
    public AAnYcst eszJ2B0a;
    public String ivfTYNl;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static int aXYSYCVY(int[] iArr, float[] fArr, int i10, int i11) {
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

        public static void eLbhX59K(int[] iArr, float[] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float f10 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = f10;
        }

        public static void eszJ2B0a(int[] iArr, float[] fArr, int i10, int i11) {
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

    public float aXYSYCVY(float f10) {
        return (float) this.eszJ2B0a.osx7Pl0E(f10, 0);
    }

    public void eLbhX59K(int i10, float f10) {
        int[] iArr = this.aXYSYCVY;
        if (iArr.length < this.zDWsfFRp + 1) {
            this.aXYSYCVY = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.eLbhX59K;
            this.eLbhX59K = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.aXYSYCVY;
        int i11 = this.zDWsfFRp;
        iArr2[i11] = i10;
        this.eLbhX59K[i11] = f10;
        this.zDWsfFRp = i11 + 1;
    }

    public float eszJ2B0a(float f10) {
        return (float) this.eszJ2B0a.eLbhX59K(f10, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    public void ivfTYNl(int i10) {
        int i11 = this.zDWsfFRp;
        if (i11 == 0) {
            return;
        }
        MY3jR.eszJ2B0a(this.aXYSYCVY, this.eLbhX59K, 0, i11 - 1);
        int i12 = 1;
        for (int i13 = 1; i13 < this.zDWsfFRp; i13++) {
            int[] iArr = this.aXYSYCVY;
            if (iArr[i13 - 1] != iArr[i13]) {
                i12++;
            }
        }
        double[] dArr = new double[i12];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i12, 1);
        int i14 = 0;
        for (int i15 = 0; i15 < this.zDWsfFRp; i15++) {
            if (i15 > 0) {
                int[] iArr2 = this.aXYSYCVY;
                if (iArr2[i15] != iArr2[i15 - 1]) {
                    dArr[i14] = ((double) this.aXYSYCVY[i15]) * 0.01d;
                    dArr2[i14][0] = this.eLbhX59K[i15];
                    i14++;
                }
            } else {
                dArr[i14] = ((double) this.aXYSYCVY[i15]) * 0.01d;
                dArr2[i14][0] = this.eLbhX59K[i15];
                i14++;
            }
        }
        this.eszJ2B0a = AAnYcst.eszJ2B0a(i10, dArr, dArr2);
    }

    public String toString() {
        String str = this.ivfTYNl;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.zDWsfFRp; i10++) {
            str = str + "[" + this.aXYSYCVY[i10] + " , " + decimalFormat.format(this.eLbhX59K[i10]) + "] ";
        }
        return str;
    }

    public void zDWsfFRp(String str) {
        this.ivfTYNl = str;
    }
}
