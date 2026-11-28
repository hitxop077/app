package Cs;

import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RFQ3AA8 {
    public static void aXYSYCVY(int[] iArr, int[] iArr2, int[] iArr3) {
        if (uYRSwDm(iArr, iArr2, iArr3) == 0) {
            throw new ArithmeticException("Inverse does not exist.");
        }
    }

    public static void dUI84(int i10, int[] iArr, int[] iArr2) {
        int i11 = 0;
        long j10 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 > 0) {
            if (i11 < Math.min(30, i10)) {
                j10 |= (((long) iArr[i12]) & 4294967295L) << i11;
                i11 += 32;
                i12++;
            }
            iArr2[i13] = ((int) j10) & 1073741823;
            j10 >>>= 30;
            i11 -= 30;
            i10 -= 30;
            i13++;
        }
    }

    public static void eLbhX59K(int i10, int i11, int[] iArr) {
        int i12 = i10 - 1;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = i13 + ((iArr[i14] ^ i11) - i11);
            iArr[i14] = 1073741823 & i15;
            i13 = i15 >> 30;
        }
        iArr[i12] = i13 + ((iArr[i12] ^ i11) - i11);
    }

    public static int eszJ2B0a(int i10, int[] iArr, int[] iArr2) {
        int i11 = i10 - 1;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i12 + iArr[i13] + iArr2[i13];
            iArr[i13] = 1073741823 & i14;
            i12 = i14 >> 30;
        }
        int i15 = i12 + iArr[i11] + iArr2[i11];
        iArr[i11] = i15;
        return i15 >> 30;
    }

    public static void ivfTYNl(int i10, int[] iArr, int[] iArr2) {
        int i11 = 0;
        long j10 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 > 0) {
            while (i11 < Math.min(32, i10)) {
                j10 |= ((long) iArr[i12]) << i11;
                i11 += 30;
                i12++;
            }
            iArr2[i13] = (int) j10;
            j10 >>>= 32;
            i11 -= 32;
            i10 -= 32;
            i13++;
        }
    }

    public static int[] jAM6dcNA(int[] iArr) {
        int length = iArr.length;
        Random random = new Random();
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(length);
        int i10 = length - 1;
        int i11 = iArr[i10];
        int i12 = i11 | (i11 >>> 1);
        int i13 = i12 | (i12 >>> 2);
        int i14 = i13 | (i13 >>> 4);
        int i15 = i14 | (i14 >>> 8);
        int i16 = i15 | (i15 >>> 16);
        do {
            for (int i17 = 0; i17 != length; i17++) {
                iArrQ1ORKN[i17] = random.nextInt();
            }
            iArrQ1ORKN[i10] = iArrQ1ORKN[i10] & i16;
        } while (SFMiYa.n84TFkA9(length, iArrQ1ORKN, iArr));
        return iArrQ1ORKN;
    }

    public static boolean mTWLV(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int iEszJ2B0a = (length << 5) - wt.HicDZW.eszJ2B0a(iArr[length - 1]);
        int iRtsRj = (iEszJ2B0a + 29) / 30;
        int iOyaOvpOs = iEszJ2B0a - SFMiYa.oyaOvpOs(length, iArr2);
        int[] iArr3 = new int[4];
        int[] iArr4 = new int[iRtsRj];
        int[] iArr5 = new int[iRtsRj];
        int[] iArr6 = new int[iRtsRj];
        dUI84(iEszJ2B0a, iArr2, iArr5);
        dUI84(iEszJ2B0a, iArr, iArr6);
        System.arraycopy(iArr6, 0, iArr4, 0, iRtsRj);
        int iOsx7Pl0E = -iOyaOvpOs;
        int iZPJpxWz = zPJpxWz(iEszJ2B0a);
        while (!rjljd6i(iRtsRj, iArr5, 0)) {
            if (iOyaOvpOs >= iZPJpxWz) {
                return false;
            }
            iOyaOvpOs += 30;
            iOsx7Pl0E = osx7Pl0E(iOsx7Pl0E, iArr4[0], iArr5[0], iArr3);
            n84TFkA9(iRtsRj, iArr4, iArr5, iArr3);
            iRtsRj = rtsRj(iRtsRj, iArr4, iArr5);
        }
        if ((iArr4[iRtsRj - 1] >> 31) < 0) {
            rJCQt16(iRtsRj, iArr4);
        }
        return rjljd6i(iRtsRj, iArr4, 1);
    }

    public static void n84TFkA9(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
        int i11 = iArr3[0];
        boolean z10 = true;
        int i12 = iArr3[1];
        int i13 = iArr3[2];
        int i14 = iArr3[3];
        long j10 = i11;
        long j11 = iArr[0];
        long j12 = i12;
        long j13 = iArr2[0];
        long j14 = (j10 * j11) + (j12 * j13);
        long j15 = i13;
        long j16 = i14;
        long j17 = (j11 * j15) + (j13 * j16);
        char c10 = 30;
        long j18 = j14 >> 30;
        long j19 = j17 >> 30;
        int i15 = 1;
        while (i15 < i10) {
            char c11 = c10;
            long j20 = iArr[i15];
            long j21 = j10 * j20;
            long j22 = iArr2[i15];
            long j23 = j18 + j21 + (j12 * j22);
            long j24 = j19 + (j15 * j20) + (j22 * j16);
            int i16 = i15 - 1;
            iArr[i16] = ((int) j23) & 1073741823;
            j18 = j23 >> c11;
            iArr2[i16] = ((int) j24) & 1073741823;
            j19 = j24 >> c11;
            i15++;
            c10 = c11;
            z10 = z10;
        }
        int i17 = i10 - 1;
        iArr[i17] = (int) j18;
        iArr2[i17] = (int) j19;
    }

    public static int oZ7qYn(int i10, int[] iArr, int i11) {
        int i12 = i11 ^ iArr[0];
        for (int i13 = 1; i13 < i10; i13++) {
            i12 |= iArr[i13];
        }
        return (((i12 >>> 1) | (i12 & 1)) - 1) >> 31;
    }

    public static int osx7Pl0E(int i10, int i11, int i12, int[] iArr) {
        int i13;
        int i14 = 30;
        int i15 = 1;
        int i16 = 1;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int iAXYSYCVY = wt.HicDZW.aXYSYCVY(((-1) << i14) | i12);
            int i19 = i12 >> iAXYSYCVY;
            i15 <<= iAXYSYCVY;
            i17 <<= iAXYSYCVY;
            i10 -= iAXYSYCVY;
            i14 -= iAXYSYCVY;
            if (i14 <= 0) {
                iArr[0] = i15;
                iArr[1] = i17;
                iArr[2] = i18;
                iArr[3] = i16;
                return i10;
            }
            if (i10 <= 0) {
                i10 = 2 - i10;
                int i20 = -i11;
                int i21 = -i15;
                int i22 = -i17;
                i13 = ((-1) >>> (32 - (i10 > i14 ? i14 : i10))) & 63 & (i19 * i20 * ((i19 * i19) - 2));
                i19 = i20;
                i11 = i19;
                int i23 = i18;
                i18 = i21;
                i15 = i23;
                int i24 = i16;
                i16 = i22;
                i17 = i24;
            } else {
                i13 = ((-1) >>> (32 - (i10 > i14 ? i14 : i10))) & 15 & (((((i11 + 1) & 4) << 1) + i11) * (-i19));
            }
            i12 = i19 + (i11 * i13);
            i18 += i15 * i13;
            i16 += i13 * i17;
        }
    }

    public static void oyaOvpOs(int i10, int[] iArr, int[] iArr2, int[] iArr3, int i11, int[] iArr4) {
        int i12 = i10;
        int i13 = iArr3[0];
        int i14 = iArr3[1];
        int i15 = iArr3[2];
        int i16 = iArr3[3];
        int i17 = i12 - 1;
        int i18 = iArr[i17] >> 31;
        int i19 = iArr2[i17] >> 31;
        int i20 = (i13 & i18) + (i14 & i19);
        int i21 = (i18 & i15) + (i19 & i16);
        int i22 = iArr4[0];
        long j10 = i13;
        long j11 = iArr[0];
        long j12 = i14;
        long j13 = iArr2[0];
        long j14 = (j10 * j11) + (j12 * j13);
        long j15 = i15;
        long j16 = i16;
        long j17 = (j11 * j15) + (j16 * j13);
        int i23 = i20 - (((((int) j14) * i11) + i20) & 1073741823);
        long j18 = i22;
        long j19 = i23;
        long j20 = j14 + (j18 * j19);
        long j21 = i21 - (((((int) j17) * i11) + i21) & 1073741823);
        long j22 = (j17 + (j18 * j21)) >> 30;
        int i24 = 1;
        long j23 = j20 >> 30;
        while (i24 < i12) {
            int i25 = iArr4[i24];
            long j24 = j21;
            long j25 = j15;
            long j26 = iArr[i24];
            long j27 = iArr2[i24];
            long j28 = (j10 * j26) + (j12 * j27);
            long j29 = i25;
            long j30 = j23 + j28 + (j29 * j19);
            long j31 = j22 + (j25 * j26) + (j16 * j27) + (j29 * j24);
            int i26 = i24 - 1;
            iArr[i26] = ((int) j30) & 1073741823;
            j23 = j30 >> 30;
            iArr2[i26] = ((int) j31) & 1073741823;
            j22 = j31 >> 30;
            i24++;
            i12 = i10;
            j21 = j24;
            j15 = j25;
        }
        iArr[i17] = (int) j23;
        iArr2[i17] = (int) j22;
    }

    public static int q1ORKN(int i10, int i11, int i12, int[] iArr) {
        int i13 = 1073741824;
        int i14 = 1073741824;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < 30; i17++) {
            int i18 = i10 >> 31;
            int i19 = -(i12 & 1);
            int i20 = i12 - ((i11 ^ i18) & i19);
            int i21 = i16 - ((i13 ^ i18) & i19);
            int i22 = i14 - ((i15 ^ i18) & i19);
            int i23 = (~i18) & i19;
            i10 = (i10 ^ i23) + 1;
            i11 += i20 & i23;
            i13 += i21 & i23;
            i15 += i23 & i22;
            i12 = i20 >> 1;
            i16 = i21 >> 1;
            i14 = i22 >> 1;
        }
        iArr[0] = i13;
        iArr[1] = i15;
        iArr[2] = i16;
        iArr[3] = i14;
        return i10;
    }

    public static int qLLw0g(int i10) {
        return (int) (((((long) i10) * 150964) + 99243) >>> 16);
    }

    public static int rJCQt16(int i10, int[] iArr) {
        int i11 = i10 - 1;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = i12 - iArr[i13];
            iArr[i13] = 1073741823 & i14;
            i12 = i14 >> 30;
        }
        int i15 = i12 - iArr[i11];
        iArr[i11] = i15;
        return i15 >> 30;
    }

    public static boolean rjljd6i(int i10, int[] iArr, int i11) {
        int i12 = i11 ^ iArr[0];
        if (i12 != 0) {
            return false;
        }
        for (int i13 = 1; i13 < i10; i13++) {
            i12 |= iArr[i13];
        }
        return i12 == 0;
    }

    public static int rtsRj(int i10, int[] iArr, int[] iArr2) {
        int i11 = i10 - 1;
        int i12 = iArr[i11];
        int i13 = iArr2[i11];
        int i14 = i10 - 2;
        if (((i14 >> 31) | ((i12 >> 31) ^ i12) | ((i13 >> 31) ^ i13)) != 0) {
            return i10;
        }
        iArr[i14] = (i12 << 30) | iArr[i14];
        iArr2[i14] = iArr2[i14] | (i13 << 30);
        return i10 - 1;
    }

    public static int uTIfLNK0(int i10) {
        int i11 = (2 - (i10 * i10)) * i10;
        int i12 = i11 * (2 - (i10 * i11));
        int i13 = i12 * (2 - (i10 * i12));
        return i13 * (2 - (i10 * i13));
    }

    public static int uYRSwDm(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        int iEszJ2B0a = (length << 5) - wt.HicDZW.eszJ2B0a(iArr[length - 1]);
        int i10 = (iEszJ2B0a + 29) / 30;
        int[] iArr4 = new int[4];
        int[] iArr5 = new int[i10];
        int[] iArr6 = new int[i10];
        int[] iArr7 = new int[i10];
        int[] iArr8 = new int[i10];
        int[] iArr9 = new int[i10];
        iArr6[0] = 1;
        dUI84(iEszJ2B0a, iArr2, iArr8);
        dUI84(iEszJ2B0a, iArr, iArr9);
        System.arraycopy(iArr9, 0, iArr7, 0, i10);
        int iUTIfLNK0 = uTIfLNK0(iArr9[0]);
        int iQLLw0g = qLLw0g(iEszJ2B0a);
        int iQ1ORKN = 0;
        for (int i11 = 0; i11 < iQLLw0g; i11 += 30) {
            iQ1ORKN = q1ORKN(iQ1ORKN, iArr7[0], iArr8[0], iArr4);
            oyaOvpOs(i10, iArr5, iArr6, iArr4, iUTIfLNK0, iArr9);
            n84TFkA9(i10, iArr7, iArr8, iArr4);
        }
        int i12 = iArr7[i10 - 1] >> 31;
        eLbhX59K(i10, i12, iArr7);
        zDWsfFRp(i10, i12, iArr5, iArr9);
        ivfTYNl(iEszJ2B0a, iArr5, iArr3);
        return oZ7qYn(i10, iArr7, 1) & oZ7qYn(i10, iArr8, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    public static boolean yxejkub(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        int iEszJ2B0a = (length << 5) - wt.HicDZW.eszJ2B0a(iArr[length - 1]);
        int i10 = (iEszJ2B0a + 29) / 30;
        int iOyaOvpOs = iEszJ2B0a - SFMiYa.oyaOvpOs(length, iArr2);
        int[] iArr4 = new int[4];
        int[] iArr5 = new int[i10];
        int[] iArr6 = new int[i10];
        int[] iArr7 = new int[i10];
        int[] iArr8 = new int[i10];
        int[] iArr9 = new int[i10];
        ?? r12 = 0;
        iArr6[0] = 1;
        dUI84(iEszJ2B0a, iArr2, iArr8);
        dUI84(iEszJ2B0a, iArr, iArr9);
        System.arraycopy(iArr9, 0, iArr7, 0, i10);
        int iOsx7Pl0E = -iOyaOvpOs;
        int iUTIfLNK0 = uTIfLNK0(iArr9[0]);
        int iZPJpxWz = zPJpxWz(iEszJ2B0a);
        int iRtsRj = i10;
        while (!rjljd6i(iRtsRj, iArr8, r12)) {
            if (iOyaOvpOs >= iZPJpxWz) {
                return r12;
            }
            iOyaOvpOs += 30;
            ?? r16 = r12;
            iOsx7Pl0E = osx7Pl0E(iOsx7Pl0E, iArr7[r12], iArr8[r16 == true ? 1 : 0], iArr4);
            oyaOvpOs(i10, iArr5, iArr6, iArr4, iUTIfLNK0, iArr9);
            n84TFkA9(iRtsRj, iArr7, iArr8, iArr4);
            iRtsRj = rtsRj(iRtsRj, iArr7, iArr8);
            r12 = r16 == true ? 1 : 0;
        }
        ?? r17 = r12;
        int i11 = iArr7[iRtsRj - 1] >> 31;
        int iRJCQt16 = iArr5[i10 - 1] >> 31;
        if (iRJCQt16 < 0) {
            iRJCQt16 = eszJ2B0a(i10, iArr5, iArr9);
        }
        if (i11 < 0) {
            iRJCQt16 = rJCQt16(i10, iArr5);
            rJCQt16(iRtsRj, iArr7);
        }
        if (!rjljd6i(iRtsRj, iArr7, 1)) {
            return r17;
        }
        if (iRJCQt16 < 0) {
            eszJ2B0a(i10, iArr5, iArr9);
        }
        ivfTYNl(iEszJ2B0a, iArr5, iArr3);
        return true;
    }

    public static void zDWsfFRp(int i10, int i11, int[] iArr, int[] iArr2) {
        int i12 = i10 - 1;
        int i13 = iArr[i12] >> 31;
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            int i16 = i14 + (((iArr[i15] + (iArr2[i15] & i13)) ^ i11) - i11);
            iArr[i15] = 1073741823 & i16;
            i14 = i16 >> 30;
        }
        int i17 = i14 + (((iArr[i12] + (i13 & iArr2[i12])) ^ i11) - i11);
        iArr[i12] = i17;
        int i18 = i17 >> 31;
        int i19 = 0;
        for (int i20 = 0; i20 < i12; i20++) {
            int i21 = i19 + iArr[i20] + (iArr2[i20] & i18);
            iArr[i20] = i21 & 1073741823;
            i19 = i21 >> 30;
        }
        iArr[i12] = i19 + iArr[i12] + (i18 & iArr2[i12]);
    }

    public static int zPJpxWz(int i10) {
        return (int) (((((long) i10) * 188898) + ((long) (i10 < 46 ? 308405 : 181188))) >>> 16);
    }
}
