package p581t1;

import java.lang.reflect.Array;
import p551s1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HicDZW {
    public static final float[][] eszJ2B0a = (float[][]) Array.newInstance((Class<?>) Float.TYPE, MY3jR.aXYSYCVY.length, 8);

    static {
        int i10;
        int i11 = 0;
        while (true) {
            int[] iArr = MY3jR.aXYSYCVY;
            if (i11 >= iArr.length) {
                return;
            }
            int i12 = iArr[i11];
            int i13 = i12 & 1;
            int i14 = 0;
            while (i14 < 8) {
                float f10 = 0.0f;
                while (true) {
                    i10 = i12 & 1;
                    if (i10 == i13) {
                        f10 += 1.0f;
                        i12 >>= 1;
                    }
                }
                eszJ2B0a[i11][7 - i14] = f10 / 17.0f;
                i14++;
                i13 = i10;
            }
            i11++;
        }
    }

    public static int aXYSYCVY(int[] iArr) {
        int iZDWsfFRp = p124e1.MY3jR.zDWsfFRp(iArr);
        float[] fArr = new float[8];
        if (iZDWsfFRp > 1) {
            for (int i10 = 0; i10 < 8; i10++) {
                fArr[i10] = iArr[i10] / iZDWsfFRp;
            }
        }
        float f10 = Float.MAX_VALUE;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            float[][] fArr2 = eszJ2B0a;
            if (i12 >= fArr2.length) {
                return i11;
            }
            float[] fArr3 = fArr2[i12];
            float f11 = 0.0f;
            for (int i13 = 0; i13 < 8; i13++) {
                float f12 = fArr3[i13] - fArr[i13];
                f11 += f12 * f12;
                if (f11 >= f10) {
                    break;
                }
            }
            if (f11 < f10) {
                i11 = MY3jR.aXYSYCVY[i12];
                f10 = f11;
            }
            i12++;
        }
    }

    public static int eLbhX59K(int[] iArr) {
        int iEszJ2B0a = eszJ2B0a(iArr);
        if (MY3jR.eszJ2B0a(iEszJ2B0a) == -1) {
            return -1;
        }
        return iEszJ2B0a;
    }

    public static int eszJ2B0a(int[] iArr) {
        long j10 = 0;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            for (int i11 = 0; i11 < iArr[i10]; i11++) {
                int i12 = 1;
                long j11 = j10 << 1;
                if (i10 % 2 != 0) {
                    i12 = 0;
                }
                j10 = j11 | ((long) i12);
            }
        }
        return (int) j10;
    }

    public static int[] ivfTYNl(int[] iArr) {
        float fZDWsfFRp = p124e1.MY3jR.zDWsfFRp(iArr);
        int[] iArr2 = new int[8];
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 17; i12++) {
            float f10 = (fZDWsfFRp / 34.0f) + ((i12 * fZDWsfFRp) / 17.0f);
            int i13 = iArr[i11];
            if (i10 + i13 <= f10) {
                i10 += i13;
                i11++;
            }
            iArr2[i11] = iArr2[i11] + 1;
        }
        return iArr2;
    }

    public static int zDWsfFRp(int[] iArr) {
        int iELbhX59K = eLbhX59K(ivfTYNl(iArr));
        return iELbhX59K != -1 ? iELbhX59K : aXYSYCVY(iArr);
    }
}
