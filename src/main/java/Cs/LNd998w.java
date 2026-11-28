package Cs;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LNd998w {
    public static int aXYSYCVY(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L);
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L);
        iArr3[3] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int bsO5Vo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L));
        iArr3[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L));
        iArr3[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L));
        iArr3[3] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static BigInteger c1pvtY(int[] iArr) {
        byte[] bArr = new byte[16];
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                wt.SFMiYa.dUI84(i11, bArr, (3 - i10) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static long[] dUI84() {
        return new long[2];
    }

    public static BigInteger eImdmIyv(long[] jArr) {
        byte[] bArr = new byte[16];
        for (int i10 = 0; i10 < 2; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                wt.SFMiYa.oyaOvpOs(j10, bArr, (1 - i10) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void eLbhX59K(int[] iArr, int i10, int[] iArr2, int i11) {
        iArr2[i11] = iArr[i10];
        iArr2[i11 + 1] = iArr[i10 + 1];
        iArr2[i11 + 2] = iArr[i10 + 2];
        iArr2[i11 + 3] = iArr[i10 + 3];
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
        return (int) (j13 >>> 32);
    }

    public static void ivfTYNl(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
    }

    public static boolean jAM6dcNA(long[] jArr) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean mTWLV(long[] jArr) {
        return jArr[0] == 1 && jArr[1] == 0;
    }

    public static void n84TFkA9(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[0]) & 4294967295L;
        int i10 = 8;
        int i11 = 0;
        int i12 = 3;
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
                long j28 = (j23 & 4294967295L) + (j10 * j25);
                int i16 = (int) j28;
                iArr2[3] = (i16 << 1) | (i15 >>> 31);
                long j29 = (j24 & 4294967295L) + (j28 >>> 32) + (j15 * j25);
                long j30 = (j26 & 4294967295L) + (j29 >>> 32) + (j25 * j19);
                long j31 = j27 + (j30 >>> 32);
                int i17 = (int) j29;
                iArr2[4] = (i17 << 1) | (i16 >>> 31);
                int i18 = (int) (j30 & 4294967295L);
                iArr2[5] = (i18 << 1) | (i17 >>> 31);
                int i19 = (int) j31;
                iArr2[6] = (i18 >>> 31) | (i19 << 1);
                iArr2[7] = (i19 >>> 31) | ((iArr2[7] + ((int) (j31 >>> 32))) << 1);
                return;
            }
            i12 = i13;
        }
    }

    public static int[] oZ7qYn() {
        return new int[8];
    }

    public static int[] osx7Pl0E() {
        return new int[4];
    }

    public static int oyaOvpOs(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = 0;
        long j10 = 4294967295L;
        long j11 = ((long) iArr2[0]) & 4294967295L;
        long j12 = ((long) iArr2[1]) & 4294967295L;
        long j13 = ((long) iArr2[2]) & 4294967295L;
        long j14 = ((long) iArr2[3]) & 4294967295L;
        long j15 = 0;
        while (i10 < 4) {
            long j16 = ((long) iArr[i10]) & j10;
            long j17 = j10;
            long j18 = (((long) iArr3[i10]) & j17) + (j16 * j11);
            iArr3[i10] = (int) j18;
            int i11 = i10 + 1;
            int i12 = i10;
            long j19 = (j18 >>> 32) + (j16 * j12) + (((long) iArr3[i11]) & j17);
            iArr3[i11] = (int) j19;
            int i13 = i12 + 2;
            long j20 = (j19 >>> 32) + (j16 * j13) + (((long) iArr3[i13]) & j17);
            iArr3[i13] = (int) j20;
            int i14 = i12 + 3;
            long j21 = (j20 >>> 32) + (j16 * j14) + (((long) iArr3[i14]) & j17);
            iArr3[i14] = (int) j21;
            int i15 = i12 + 4;
            long j22 = j15 + (j21 >>> 32) + (((long) iArr3[i15]) & j17);
            iArr3[i15] = (int) j22;
            j15 = j22 >>> 32;
            i10 = i11;
            j10 = j17;
            j11 = j11;
        }
        return (int) j15;
    }

    public static int[] q1ORKN(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 128) {
            throw new IllegalArgumentException();
        }
        int[] iArrOsx7Pl0E = osx7Pl0E();
        for (int i10 = 0; i10 < 4; i10++) {
            iArrOsx7Pl0E[i10] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrOsx7Pl0E;
    }

    public static boolean qLLw0g(long[] jArr, long[] jArr2) {
        for (int i10 = 1; i10 >= 0; i10--) {
            if (jArr[i10] != jArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static boolean rJCQt16(int[] iArr) {
        for (int i10 = 0; i10 < 4; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static long[] rjljd6i() {
        return new long[4];
    }

    public static void rtsRj(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = 4294967295L;
        long j11 = ((long) iArr2[0]) & 4294967295L;
        int i10 = 1;
        long j12 = ((long) iArr2[1]) & 4294967295L;
        long j13 = ((long) iArr2[2]) & 4294967295L;
        long j14 = ((long) iArr2[3]) & 4294967295L;
        long j15 = ((long) iArr[0]) & 4294967295L;
        long j16 = j15 * j11;
        iArr3[0] = (int) j16;
        long j17 = (j16 >>> 32) + (j15 * j12);
        iArr3[1] = (int) j17;
        long j18 = (j17 >>> 32) + (j15 * j13);
        iArr3[2] = (int) j18;
        long j19 = (j18 >>> 32) + (j15 * j14);
        iArr3[3] = (int) j19;
        iArr3[4] = (int) (j19 >>> 32);
        for (int i11 = 4; i10 < i11; i11 = 4) {
            long j20 = ((long) iArr[i10]) & j10;
            long j21 = (j20 * j11) + (((long) iArr3[i10]) & j10);
            iArr3[i10] = (int) j21;
            int i12 = i10 + 1;
            long j22 = j10;
            long j23 = (j21 >>> 32) + (j20 * j12) + (((long) iArr3[i12]) & j22);
            iArr3[i12] = (int) j23;
            int i13 = i10 + 2;
            long j24 = (j23 >>> 32) + (j20 * j13) + (((long) iArr3[i13]) & j22);
            iArr3[i13] = (int) j24;
            int i14 = i10 + 3;
            long j25 = (j24 >>> 32) + (j20 * j14) + (((long) iArr3[i14]) & j22);
            iArr3[i14] = (int) j25;
            iArr3[i10 + 4] = (int) (j25 >>> 32);
            i10 = i12;
            j10 = j22;
        }
    }

    public static int sMxPLer(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L));
        iArr2[1] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L));
        iArr2[2] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr2[3]) & 4294967295L) - (4294967295L & ((long) iArr[3])));
        iArr2[3] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int uTIfLNK0(int[] iArr, int i10) {
        int i11;
        if (i10 == 0) {
            i11 = iArr[0];
        } else {
            int i12 = i10 >> 5;
            if (i12 < 0 || i12 >= 4) {
                return 0;
            }
            i11 = iArr[i12] >>> (i10 & 31);
        }
        return i11 & 1;
    }

    public static boolean uYRSwDm(int[] iArr, int[] iArr2) {
        for (int i10 = 3; i10 >= 0; i10--) {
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

    public static boolean yxejkub(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < 4; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void zDWsfFRp(long[] jArr, int i10, long[] jArr2, int i11) {
        jArr2[i11] = jArr[i10];
        jArr2[i11 + 1] = jArr[i10 + 1];
    }

    public static boolean zPJpxWz(int[] iArr, int[] iArr2) {
        for (int i10 = 3; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }
}
