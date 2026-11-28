package gyka8qtx;

import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Bv3FS extends RFQ3AA8 {
    public W7Cnq5 zDWsfFRp;

    public Bv3FS(String str) {
        this.eszJ2B0a = str;
        double[] dArr = new double[str.length() / 2];
        int iIndexOf = str.indexOf(40) + 1;
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        int i10 = 0;
        while (iIndexOf2 != -1) {
            dArr[i10] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(44, iIndexOf);
            i10++;
        }
        dArr[i10] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
        this.zDWsfFRp = zDWsfFRp(Arrays.copyOf(dArr, i10 + 1));
    }

    public static W7Cnq5 zDWsfFRp(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d10 = 1.0d / ((double) length2);
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i10 = 0; i10 < dArr.length; i10++) {
            double d11 = dArr[i10];
            int i11 = i10 + length2;
            dArr2[i11][0] = d11;
            double d12 = ((double) i10) * d10;
            dArr3[i11] = d12;
            if (i10 > 0) {
                int i12 = (length2 * 2) + i10;
                dArr2[i12][0] = d11 + 1.0d;
                dArr3[i12] = d12 + 1.0d;
                int i13 = i10 - 1;
                dArr2[i13][0] = (d11 - 1.0d) - d10;
                dArr3[i13] = (d12 - 1.0d) - d10;
            }
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5(dArr3, dArr2);
        PrintStream printStream = System.out;
        w7Cnq5.eLbhX59K(0.0d, 0);
        printStream.getClass();
        PrintStream printStream2 = System.out;
        w7Cnq5.eLbhX59K(1.0d, 0);
        printStream2.getClass();
        return w7Cnq5;
    }

    @Override // gyka8qtx.RFQ3AA8
    public double aXYSYCVY(double d10) {
        return this.zDWsfFRp.osx7Pl0E(d10, 0);
    }

    @Override // gyka8qtx.RFQ3AA8
    public double eszJ2B0a(double d10) {
        return this.zDWsfFRp.eLbhX59K(d10, 0);
    }
}
