package wt;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SFMiYa {
    public static void aXYSYCVY(byte[] bArr, int i10, int[] iArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            iArr[i11 + i13] = eszJ2B0a(bArr, i10);
            i10 += 4;
        }
    }

    public static void bsO5Vo(long[] jArr, byte[] bArr, int i10) {
        for (long j10 : jArr) {
            oyaOvpOs(j10, bArr, i10);
            i10 += 8;
        }
    }

    public static void c1pvtY(long j10, byte[] bArr, int i10) {
        zPJpxWz((int) (4294967295L & j10), bArr, i10);
        zPJpxWz((int) (j10 >>> 32), bArr, i10 + 4);
    }

    public static void dUI84(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >>> 24);
        bArr[i11 + 1] = (byte) (i10 >>> 16);
        bArr[i11 + 2] = (byte) (i10 >>> 8);
        bArr[i11 + 3] = (byte) i10;
    }

    public static void eImdmIyv(long[] jArr, int i10, int i11, byte[] bArr, int i12) {
        for (int i13 = 0; i13 < i11; i13++) {
            c1pvtY(jArr[i10 + i13], bArr, i12);
            i12 += 8;
        }
    }

    public static long eLbhX59K(byte[] bArr, int i10) {
        int iEszJ2B0a = eszJ2B0a(bArr, i10);
        return (((long) eszJ2B0a(bArr, i10 + 4)) & 4294967295L) | ((((long) iEszJ2B0a) & 4294967295L) << 32);
    }

    public static byte[] eTQUrp(long j10) {
        byte[] bArr = new byte[8];
        c1pvtY(j10, bArr, 0);
        return bArr;
    }

    public static int eszJ2B0a(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & UByte.MAX_VALUE) | (bArr[i10] << 24) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 8);
    }

    public static void ivfTYNl(byte[] bArr, int i10, long[] jArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            jArr[i11 + i13] = eLbhX59K(bArr, i10);
            i10 += 8;
        }
    }

    public static void jAM6dcNA(byte[] bArr, int i10, long[] jArr) {
        for (int i11 = 0; i11 < jArr.length; i11++) {
            jArr[i11] = rJCQt16(bArr, i10);
            i10 += 8;
        }
    }

    public static void jdF33N(short s10, byte[] bArr, int i10) {
        bArr[i10] = (byte) s10;
        bArr[i10 + 1] = (byte) (s10 >>> 8);
    }

    public static void mK94T(long[] jArr, byte[] bArr, int i10) {
        for (long j10 : jArr) {
            c1pvtY(j10, bArr, i10);
            i10 += 8;
        }
    }

    public static int[] mTWLV(byte[] bArr, int i10, int i11) {
        int[] iArr = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr[i12] = uTIfLNK0(bArr, i10);
            i10 += 4;
        }
        return iArr;
    }

    public static void n84TFkA9(long[] jArr, int i10, int i11, byte[] bArr, int i12) {
        for (int i13 = 0; i13 < i11; i13++) {
            oyaOvpOs(jArr[i10 + i13], bArr, i12);
            i12 += 8;
        }
    }

    public static byte[] nyeBEo(long[] jArr) {
        byte[] bArr = new byte[jArr.length * 8];
        mK94T(jArr, bArr, 0);
        return bArr;
    }

    public static void oZ7qYn(int[] iArr, byte[] bArr, int i10) {
        for (int i11 : iArr) {
            dUI84(i11, bArr, i10);
            i10 += 4;
        }
    }

    public static short osx7Pl0E(byte[] bArr, int i10) {
        return (short) ((bArr[i10 + 1] & UByte.MAX_VALUE) | ((bArr[i10] & UByte.MAX_VALUE) << 8));
    }

    public static void oyaOvpOs(long j10, byte[] bArr, int i10) {
        dUI84((int) (j10 >>> 32), bArr, i10);
        dUI84((int) (j10 & 4294967295L), bArr, i10 + 4);
    }

    public static void q1ORKN(int[] iArr, byte[] bArr, int i10) {
        for (int i11 : iArr) {
            zPJpxWz(i11, bArr, i10);
            i10 += 4;
        }
    }

    public static void qLLw0g(int[] iArr, int i10, int i11, byte[] bArr, int i12) {
        for (int i13 = 0; i13 < i11; i13++) {
            zPJpxWz(iArr[i10 + i13], bArr, i12);
            i12 += 4;
        }
    }

    public static long rJCQt16(byte[] bArr, int i10) {
        return ((((long) uTIfLNK0(bArr, i10 + 4)) & 4294967295L) << 32) | (((long) uTIfLNK0(bArr, i10)) & 4294967295L);
    }

    public static byte[] rjljd6i(int i10) {
        byte[] bArr = new byte[4];
        dUI84(i10, bArr, 0);
        return bArr;
    }

    public static short rtsRj(byte[] bArr, int i10) {
        return (short) (((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | (bArr[i10] & UByte.MAX_VALUE));
    }

    public static byte[] sMxPLer(long j10) {
        byte[] bArr = new byte[8];
        oyaOvpOs(j10, bArr, 0);
        return bArr;
    }

    public static int uTIfLNK0(byte[] bArr, int i10) {
        return (bArr[i10 + 3] << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
    }

    public static void uYRSwDm(byte[] bArr, int i10, int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            iArr[i11] = uTIfLNK0(bArr, i10);
            i10 += 4;
        }
    }

    public static void wtGiK9b(short s10, byte[] bArr, int i10) {
        bArr[i10] = (byte) (s10 >>> 8);
        bArr[i10 + 1] = (byte) s10;
    }

    public static void yxejkub(byte[] bArr, int i10, int[] iArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            iArr[i11 + i13] = uTIfLNK0(bArr, i10);
            i10 += 4;
        }
    }

    public static void zDWsfFRp(byte[] bArr, int i10, long[] jArr) {
        for (int i11 = 0; i11 < jArr.length; i11++) {
            jArr[i11] = eLbhX59K(bArr, i10);
            i10 += 8;
        }
    }

    public static void zPJpxWz(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }
}
