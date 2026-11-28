package Cs;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd {
    public static int aXYSYCVY(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L);
        iArr3[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (((long) iArr3[4]) & 4294967295L);
        iArr3[4] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int[] dUI84(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 160) {
            throw new IllegalArgumentException();
        }
        int[] iArrZDWsfFRp = zDWsfFRp();
        for (int i10 = 0; i10 < 5; i10++) {
            iArrZDWsfFRp[i10] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrZDWsfFRp;
    }

    public static void eLbhX59K(int[] iArr, int i10, int[] iArr2, int i11) {
        iArr2[i11] = iArr[i10];
        iArr2[i11 + 1] = iArr[i10 + 1];
        iArr2[i11 + 2] = iArr[i10 + 2];
        iArr2[i11 + 3] = iArr[i10 + 3];
        iArr2[i11 + 4] = iArr[i10 + 4];
    }

    public static int eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L);
        iArr3[3] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L);
        iArr3[4] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int[] ivfTYNl() {
        return new int[10];
    }

    public static void jAM6dcNA(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[0]) & 4294967295L;
        int i10 = 10;
        int i11 = 0;
        int i12 = 4;
        while (true) {
            int i13 = i12 - 1;
            long j11 = ((long) iArr[i12]) & 4294967295L;
            long j12 = j11 * j11;
            iArr2[i10 - 1] = (i11 << 31) | ((int) (j12 >>> 33));
            i10 -= 2;
            iArr2[i10] = (int) (j12 >>> 1);
            i11 = (int) j12;
            if (i13 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i11 << 31)) & 4294967295L);
                iArr2[0] = (int) j13;
                long j15 = ((long) iArr[1]) & 4294967295L;
                long j16 = ((long) iArr2[2]) & 4294967295L;
                long j17 = j14 + (j15 * j10);
                int i14 = (int) j17;
                iArr2[1] = (i14 << 1) | (((int) (j13 >>> 32)) & 1);
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[2]) & 4294967295L;
                long j20 = ((long) iArr2[3]) & 4294967295L;
                long j21 = ((long) iArr2[4]) & 4294967295L;
                long j22 = j18 + (j19 * j10);
                int i15 = (int) j22;
                iArr2[2] = (i15 << 1) | (i14 >>> 31);
                long j23 = j20 + (j22 >>> 32) + (j19 * j15);
                long j24 = j21 + (j23 >>> 32);
                long j25 = ((long) iArr[3]) & 4294967295L;
                long j26 = (((long) iArr2[5]) & 4294967295L) + (j24 >>> 32);
                long j27 = (((long) iArr2[6]) & 4294967295L) + (j26 >>> 32);
                long j28 = (j23 & 4294967295L) + (j25 * j10);
                int i16 = (int) j28;
                iArr2[3] = (i16 << 1) | (i15 >>> 31);
                int i17 = i16 >>> 31;
                long j29 = (j24 & 4294967295L) + (j28 >>> 32) + (j25 * j15);
                long j30 = (j26 & 4294967295L) + (j29 >>> 32) + (j25 * j19);
                long j31 = j29 & 4294967295L;
                long j32 = j27 + (j30 >>> 32);
                long j33 = j30 & 4294967295L;
                long j34 = ((long) iArr[4]) & 4294967295L;
                long j35 = (((long) iArr2[7]) & 4294967295L) + (j32 >>> 32);
                long j36 = (((long) iArr2[8]) & 4294967295L) + (j35 >>> 32);
                long j37 = j31 + (j10 * j34);
                int i18 = (int) j37;
                iArr2[4] = i17 | (i18 << 1);
                int i19 = i18 >>> 31;
                long j38 = j33 + (j37 >>> 32) + (j34 * j15);
                long j39 = (j32 & 4294967295L) + (j38 >>> 32) + (j34 * j19);
                long j40 = (j35 & 4294967295L) + (j39 >>> 32) + (j34 * j25);
                long j41 = j36 + (j40 >>> 32);
                int i20 = (int) j38;
                iArr2[5] = i19 | (i20 << 1);
                int i21 = i20 >>> 31;
                int i22 = (int) j39;
                iArr2[6] = i21 | (i22 << 1);
                int i23 = i22 >>> 31;
                int i24 = (int) j40;
                iArr2[7] = i23 | (i24 << 1);
                int i25 = i24 >>> 31;
                int i26 = (int) j41;
                iArr2[8] = i25 | (i26 << 1);
                iArr2[9] = (i26 >>> 31) | ((iArr2[9] + ((int) (j41 >>> 32))) << 1);
                return;
            }
            i12 = i13;
        }
    }

    public static int mTWLV(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = 0;
        long j10 = 4294967295L;
        long j11 = ((long) iArr2[0]) & 4294967295L;
        long j12 = ((long) iArr2[1]) & 4294967295L;
        long j13 = ((long) iArr2[2]) & 4294967295L;
        long j14 = ((long) iArr2[3]) & 4294967295L;
        long j15 = ((long) iArr2[4]) & 4294967295L;
        long j16 = 0;
        while (i10 < 5) {
            long j17 = j10;
            long j18 = ((long) iArr[i10]) & j17;
            int i11 = i10;
            long j19 = (j18 * j11) + (((long) iArr3[i10]) & j17);
            iArr3[i11] = (int) j19;
            int i12 = i11 + 1;
            long j20 = (j19 >>> 32) + (j18 * j12) + (((long) iArr3[i12]) & j17);
            iArr3[i12] = (int) j20;
            int i13 = i11 + 2;
            long j21 = (j20 >>> 32) + (j18 * j13) + (((long) iArr3[i13]) & j17);
            iArr3[i13] = (int) j21;
            int i14 = i11 + 3;
            long j22 = (j21 >>> 32) + (j18 * j14) + (((long) iArr3[i14]) & j17);
            iArr3[i14] = (int) j22;
            int i15 = i11 + 4;
            long j23 = (j22 >>> 32) + (j18 * j15) + (((long) iArr3[i15]) & j17);
            iArr3[i15] = (int) j23;
            int i16 = i11 + 5;
            long j24 = j16 + (j23 >>> 32) + (((long) iArr3[i16]) & j17);
            iArr3[i16] = (int) j24;
            j16 = j24 >>> 32;
            j10 = j17;
            j11 = j11;
            i10 = i12;
        }
        return (int) j16;
    }

    public static BigInteger n84TFkA9(int[] iArr) {
        byte[] bArr = new byte[20];
        for (int i10 = 0; i10 < 5; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                wt.SFMiYa.dUI84(i11, bArr, (4 - i10) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static int oZ7qYn(int[] iArr, int i10) {
        int i11;
        if (i10 == 0) {
            i11 = iArr[0];
        } else {
            int i12 = i10 >> 5;
            if (i12 < 0 || i12 >= 5) {
                return 0;
            }
            i11 = iArr[i12] >>> (i10 & 31);
        }
        return i11 & 1;
    }

    public static boolean osx7Pl0E(int[] iArr, int[] iArr2) {
        for (int i10 = 4; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int oyaOvpOs(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L));
        iArr2[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L));
        iArr2[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr2[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L));
        iArr2[3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr2[4]) & 4294967295L) - (4294967295L & ((long) iArr[4])));
        iArr2[4] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static void q1ORKN(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr2[0]) & 4294967295L;
        long j11 = ((long) iArr2[1]) & 4294967295L;
        long j12 = ((long) iArr2[2]) & 4294967295L;
        long j13 = ((long) iArr2[3]) & 4294967295L;
        long j14 = ((long) iArr2[4]) & 4294967295L;
        long j15 = ((long) iArr[0]) & 4294967295L;
        int i10 = 1;
        long j16 = j15 * j10;
        iArr3[0] = (int) j16;
        char c10 = ' ';
        long j17 = (j16 >>> 32) + (j15 * j11);
        iArr3[1] = (int) j17;
        long j18 = (j17 >>> 32) + (j15 * j12);
        iArr3[2] = (int) j18;
        long j19 = (j18 >>> 32) + (j15 * j13);
        iArr3[3] = (int) j19;
        long j20 = (j19 >>> 32) + (j15 * j14);
        iArr3[4] = (int) j20;
        int i11 = 5;
        iArr3[5] = (int) (j20 >>> 32);
        while (true) {
            int i12 = i10;
            if (i12 >= i11) {
                return;
            }
            long j21 = ((long) iArr[i12]) & 4294967295L;
            long j22 = (j21 * j10) + (((long) iArr3[i12]) & 4294967295L);
            iArr3[i12] = (int) j22;
            i10 = i12 + 1;
            char c11 = c10;
            long j23 = (j22 >>> c10) + (j21 * j11) + (((long) iArr3[i10]) & 4294967295L);
            iArr3[i10] = (int) j23;
            int i13 = i12 + 2;
            long j24 = j14;
            long j25 = (j23 >>> c11) + (j21 * j12) + (((long) iArr3[i13]) & 4294967295L);
            iArr3[i13] = (int) j25;
            int i14 = i12 + 3;
            long j26 = (j25 >>> c11) + (j21 * j13) + (((long) iArr3[i14]) & 4294967295L);
            iArr3[i14] = (int) j26;
            int i15 = i12 + 4;
            long j27 = (j26 >>> c11) + (j21 * j24) + (((long) iArr3[i15]) & 4294967295L);
            iArr3[i15] = (int) j27;
            iArr3[i12 + 5] = (int) (j27 >>> c11);
            c10 = c11;
            j14 = j24;
            i11 = 5;
        }
    }

    public static boolean qLLw0g(int[] iArr) {
        for (int i10 = 0; i10 < 5; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int rJCQt16(int i10, int i11, int[] iArr, int i12) {
        long j10 = ((((long) i11) & 4294967295L) * (((long) i10) & 4294967295L)) + (((long) iArr[i12]) & 4294967295L);
        iArr[i12] = (int) j10;
        int i13 = i12 + 1;
        long j11 = (j10 >>> 32) + (4294967295L & ((long) iArr[i13]));
        iArr[i13] = (int) j11;
        if ((j11 >>> 32) == 0) {
            return 0;
        }
        return SFMiYa.eImdmIyv(5, iArr, i12, 2);
    }

    public static boolean rjljd6i(int[] iArr, int[] iArr2) {
        for (int i10 = 4; i10 >= 0; i10--) {
            int i11 = iArr[i10] ^ Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE ^ iArr2[i10];
            if (i11 < i12) {
                return false;
            }
            if (i11 > i12) {
                return true;
            }
        }
        return true;
    }

    public static int rtsRj(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L));
        iArr3[3] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[4]) & 4294967295L) - (((long) iArr2[4]) & 4294967295L));
        iArr3[4] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static long uTIfLNK0(int i10, int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3, int i13) {
        long j10 = ((long) i10) & 4294967295L;
        long j11 = ((long) iArr[i11]) & 4294967295L;
        long j12 = (j10 * j11) + (((long) iArr2[i12]) & 4294967295L);
        iArr3[i13] = (int) j12;
        long j13 = ((long) iArr[i11 + 1]) & 4294967295L;
        long j14 = (j12 >>> 32) + (j10 * j13) + j11 + (((long) iArr2[i12 + 1]) & 4294967295L);
        iArr3[i13 + 1] = (int) j14;
        long j15 = j14 >>> 32;
        long j16 = ((long) iArr[i11 + 2]) & 4294967295L;
        long j17 = j15 + (j10 * j16) + j13 + (((long) iArr2[i12 + 2]) & 4294967295L);
        iArr3[i13 + 2] = (int) j17;
        long j18 = ((long) iArr[i11 + 3]) & 4294967295L;
        long j19 = (j17 >>> 32) + (j10 * j18) + j16 + (((long) iArr2[i12 + 3]) & 4294967295L);
        iArr3[i13 + 3] = (int) j19;
        long j20 = ((long) iArr[i11 + 4]) & 4294967295L;
        long j21 = (j19 >>> 32) + (j10 * j20) + j18 + (4294967295L & ((long) iArr2[i12 + 4]));
        iArr3[i13 + 4] = (int) j21;
        return (j21 >>> 32) + j20;
    }

    public static int uYRSwDm(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & 4294967295L;
        long j12 = j10 & 4294967295L;
        long j13 = (j11 * j12) + (((long) iArr[i11]) & 4294967295L);
        iArr[i11] = (int) j13;
        long j14 = j10 >>> 32;
        long j15 = (j11 * j14) + j12;
        int i12 = i11 + 1;
        long j16 = (j13 >>> 32) + j15 + (((long) iArr[i12]) & 4294967295L);
        iArr[i12] = (int) j16;
        int i13 = i11 + 2;
        long j17 = (j16 >>> 32) + j14 + (((long) iArr[i13]) & 4294967295L);
        iArr[i13] = (int) j17;
        long j18 = j17 >>> 32;
        int i14 = i11 + 3;
        long j19 = j18 + (((long) iArr[i14]) & 4294967295L);
        iArr[i14] = (int) j19;
        if ((j19 >>> 32) == 0) {
            return 0;
        }
        return SFMiYa.eImdmIyv(5, iArr, i11, 4);
    }

    public static int yxejkub(int i10, int i11, int[] iArr, int i12) {
        long j10 = ((long) i10) & 4294967295L;
        long j11 = ((long) i11) & 4294967295L;
        long j12 = (j10 * j11) + (((long) iArr[i12]) & 4294967295L);
        iArr[i12] = (int) j12;
        int i13 = i12 + 1;
        long j13 = (j12 >>> 32) + j11 + (((long) iArr[i13]) & 4294967295L);
        iArr[i13] = (int) j13;
        long j14 = j13 >>> 32;
        int i14 = i12 + 2;
        long j15 = j14 + (((long) iArr[i14]) & 4294967295L);
        iArr[i14] = (int) j15;
        if ((j15 >>> 32) == 0) {
            return 0;
        }
        return SFMiYa.eImdmIyv(5, iArr, i12, 3);
    }

    public static int[] zDWsfFRp() {
        return new int[5];
    }

    public static boolean zPJpxWz(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < 5; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }
}
