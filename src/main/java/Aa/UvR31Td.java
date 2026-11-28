package Aa;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class UvR31Td {
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final int[] q1ORKN;
    public final int[] qLLw0g;
    public final int rjljd6i;
    public final int zDWsfFRp;
    public final int[] zPJpxWz;

    public UvR31Td(int i10, int i11, int i12, int i13) {
        char c10 = 5;
        int i14 = 0;
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) Short.TYPE, (PGzD6265.uYRSwDm(i12) - 5) << 2, 7);
        int i15 = 0;
        int i16 = 0;
        int iUYRSwDm = 0;
        while (i15 < 4) {
            short[] sArrOsx7Pl0E = osx7Pl0E(i16, 4, 4, i15, i11);
            sArr[i16] = sArrOsx7Pl0E;
            iUYRSwDm = uYRSwDm(sArrOsx7Pl0E, i13);
            i15++;
            i16++;
        }
        int i17 = 6;
        int i18 = 4;
        while (iUYRSwDm < i12) {
            int i19 = 1;
            while (i19 <= 4 && iUYRSwDm < i12) {
                short[] sArrOsx7Pl0E2 = osx7Pl0E(i16, i17, i18, i19, i11);
                sArr[i16] = sArrOsx7Pl0E2;
                iUYRSwDm = uYRSwDm(sArrOsx7Pl0E2, i13);
                i19++;
                i16++;
            }
            i17++;
            i18++;
        }
        int i20 = 0;
        int iUYRSwDm2 = 0;
        int i21 = 0;
        int i22 = 0;
        while (i14 < i16) {
            short[] sArr2 = sArr[i14];
            char c11 = c10;
            i21 = sArr2[4] == 1 ? i21 + 1 : i21;
            if (sArr2[c11] == 1) {
                i22++;
                i20 = i14;
            }
            if (sArr2[6] != 0) {
                iUYRSwDm2 = uYRSwDm(sArr2, i13);
            }
            i14++;
            c10 = c11;
        }
        this.rjljd6i = i20;
        this.oZ7qYn = iUYRSwDm2;
        this.dUI84 = i21;
        this.osx7Pl0E = i22;
        this.ivfTYNl = i16;
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
        this.qLLw0g = eLbhX59K(sArr, i16, i13);
        this.zPJpxWz = zDWsfFRp(sArr, i16, i21, i13);
        this.q1ORKN = ivfTYNl(iUYRSwDm2, sArr);
    }

    public static int aXYSYCVY(int i10, int i11, int i12) {
        return (1 << i10) + (i11 << i12);
    }

    public static int[] eLbhX59K(short[][] sArr, int i10, int i11) {
        int[] iArr = new int[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            iArr[i12] = uYRSwDm(sArr[i12], i11);
        }
        return iArr;
    }

    public static int eszJ2B0a(int i10, int i11) {
        int i12;
        return (i11 > 0 && (i12 = (i11 + (-1)) & i10) != 0) ? (i10 + i11) - i12 : i10;
    }

    public static int[] ivfTYNl(int i10, short[][] sArr) {
        int[] iArr = new int[i10 >> 4];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 <= i10) {
            int i14 = 1 << (sArr[i12][2] - 4);
            while (i11 <= i10) {
                int i15 = i14 - 1;
                if (i14 <= 0) {
                    break;
                }
                int i16 = i13 + 1;
                iArr[i13] = i12;
                int i17 = (i13 + 2) << 4;
                i13 = i16;
                i11 = i17;
                i14 = i15;
            }
            i12++;
        }
        return iArr;
    }

    public static int oZ7qYn(int i10) {
        int iUYRSwDm = PGzD6265.uYRSwDm((i10 << 1) - 1);
        int i11 = (1 << (iUYRSwDm < 7 ? 4 : iUYRSwDm - 3)) - 1;
        return (i10 + i11) & (~i11);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005  */
    public static short[] osx7Pl0E(int i10, int i11, int i12, int i13, int i14) {
        short s10;
        if (i12 >= i14) {
            s10 = 1;
        } else {
            int i15 = 1 << i14;
            int iAXYSYCVY = aXYSYCVY(i11, i13, i12);
            if (iAXYSYCVY == (iAXYSYCVY / i15) * i15) {
                s10 = 1;
            } else {
                s10 = 0;
            }
        }
        int iUYRSwDm = i13 == 0 ? 0 : PGzD6265.uYRSwDm(i13);
        boolean z10 = (1 << iUYRSwDm) < i13;
        int i16 = iUYRSwDm + i12 == i11 ? i11 + 1 : i11;
        if (i16 == i11) {
            z10 = true;
        }
        return new short[]{(short) i10, (short) i11, (short) i12, (short) i13, s10, i16 < i14 + 2 ? (short) 1 : (short) 0, (short) ((i16 < 12 || (i16 == 12 && !z10)) ? i12 : 0)};
    }

    public static int uYRSwDm(short[] sArr, int i10) {
        return eszJ2B0a(aXYSYCVY(sArr[1], sArr[3], sArr[2]), i10);
    }

    public static int[] zDWsfFRp(short[][] sArr, int i10, int i11, int i12) {
        int[] iArr = new int[i11];
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            short[] sArr2 = sArr[i14];
            if (sArr2[4] == 1) {
                iArr[i13] = uYRSwDm(sArr2, i12);
                i13++;
            }
        }
        return iArr;
    }

    public int dUI84(int i10) {
        if (i10 == 0) {
            return this.qLLw0g[0];
        }
        int iEszJ2B0a = eszJ2B0a(i10, this.zDWsfFRp);
        return iEszJ2B0a <= this.oZ7qYn ? this.qLLw0g[this.q1ORKN[(iEszJ2B0a - 1) >> 4]] : oZ7qYn(iEszJ2B0a);
    }

    public int q1ORKN(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 > this.eLbhX59K) {
            return this.ivfTYNl;
        }
        int iEszJ2B0a = eszJ2B0a(i10, this.zDWsfFRp);
        if (iEszJ2B0a <= this.oZ7qYn) {
            return this.q1ORKN[(iEszJ2B0a - 1) >> 4];
        }
        int iUYRSwDm = PGzD6265.uYRSwDm((iEszJ2B0a << 1) - 1);
        return ((iUYRSwDm >= 7 ? iUYRSwDm - 6 : 0) << 2) + (((iEszJ2B0a - 1) >> (iUYRSwDm >= 7 ? iUYRSwDm - 3 : 4)) & 3);
    }

    public int qLLw0g(int i10) {
        return zPJpxWz(i10, true);
    }

    public int rjljd6i(int i10) {
        return zPJpxWz(i10, false);
    }

    public int uTIfLNK0(int i10) {
        return this.qLLw0g[i10];
    }

    public final int zPJpxWz(int i10, boolean z10) {
        int i11 = i10 << this.aXYSYCVY;
        if (i11 > this.eLbhX59K) {
            return this.dUI84;
        }
        int iUYRSwDm = PGzD6265.uYRSwDm((i11 << 1) - 1);
        int i12 = this.aXYSYCVY;
        int i13 = ((iUYRSwDm < i12 + 2 ? 0 : iUYRSwDm - (i12 + 2)) << 2) + (((i11 - 1) >> (iUYRSwDm < i12 + 3 ? i12 : iUYRSwDm - 3)) & 3);
        return (!z10 || this.zPJpxWz[i13] <= (i10 << i12)) ? i13 : i13 - 1;
    }
}
