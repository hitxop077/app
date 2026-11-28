package Lr;

import wt.JQAVH;
import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LNd998w {
    public static void aXYSYCVY(long[] jArr, byte[] bArr) {
        SFMiYa.n84TFkA9(jArr, 0, 2, bArr, 0);
    }

    public static void dUI84(long[] jArr, long[] jArr2) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = j10 >> 63;
        jArr2[0] = ((j10 ^ ((-2233785415175766016L) & j12)) << 1) | (j11 >>> 63);
        jArr2[1] = (j11 << 1) | (-j12);
    }

    public static void eLbhX59K(byte[] bArr, long[] jArr) {
        SFMiYa.ivfTYNl(bArr, 0, jArr, 0, 2);
    }

    public static byte eszJ2B0a(byte[] bArr, byte[] bArr2) {
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            i10 |= bArr[i11] ^ bArr2[i11];
        }
        return (byte) ((((i10 >>> 1) | (i10 & 1)) - 1) >> 31);
    }

    public static void ivfTYNl(byte[] bArr, byte[] bArr2) {
        for (int i10 = 0; i10 < 16; i10++) {
            bArr2[i10] = bArr[i10];
        }
    }

    public static void jAM6dcNA(byte[] bArr, byte[] bArr2, int i10, int i11) {
        while (true) {
            i11--;
            if (i11 < 0) {
                return;
            } else {
                bArr[i11] = (byte) (bArr[i11] ^ bArr2[i10 + i11]);
            }
        }
    }

    public static void mTWLV(byte[] bArr, byte[] bArr2) {
        int i10 = 0;
        do {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
            int i11 = i10 + 1;
            bArr[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
            int i12 = i10 + 2;
            bArr[i12] = (byte) (bArr[i12] ^ bArr2[i12]);
            int i13 = i10 + 3;
            bArr[i13] = (byte) (bArr[i13] ^ bArr2[i13]);
            i10 += 4;
        } while (i10 < 16);
    }

    public static long oZ7qYn(long j10, long j11) {
        long j12 = j10 & 1229782938247303441L;
        long j13 = j10 & 2459565876494606882L;
        long j14 = j10 & 4919131752989213764L;
        long j15 = j10 & (-8608480567731124088L);
        long j16 = j11 & 1229782938247303441L;
        long j17 = j11 & 2459565876494606882L;
        long j18 = j11 & 4919131752989213764L;
        long j19 = j11 & (-8608480567731124088L);
        long j20 = (((j12 * j16) ^ (j13 * j19)) ^ (j14 * j18)) ^ (j15 * j17);
        long j21 = (((j12 * j17) ^ (j13 * j16)) ^ (j14 * j19)) ^ (j15 * j18);
        long j22 = (((j12 * j18) ^ (j13 * j17)) ^ (j14 * j16)) ^ (j15 * j19);
        return (j20 & 1229782938247303441L) | (j21 & 2459565876494606882L) | (j22 & 4919131752989213764L) | (((((j12 * j19) ^ (j13 * j18)) ^ (j14 * j17)) ^ (j15 * j16)) & (-8608480567731124088L));
    }

    public static void osx7Pl0E(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
    }

    public static long[] q1ORKN() {
        return new long[]{Long.MIN_VALUE, 0};
    }

    public static void qLLw0g(long[] jArr, long[] jArr2) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = j11 << 57;
        jArr2[0] = (j12 >>> 7) ^ ((((j10 >>> 7) ^ j12) ^ (j12 >>> 1)) ^ (j12 >>> 2));
        jArr2[1] = (j10 << 57) | (j11 >>> 7);
    }

    public static void rJCQt16(byte[] bArr, byte[] bArr2, int i10) {
        int i11 = 0;
        do {
            bArr[i11] = (byte) (bArr[i11] ^ bArr2[i10 + i11]);
            int i12 = i11 + 1;
            bArr[i12] = (byte) (bArr[i12] ^ bArr2[i10 + i12]);
            int i13 = i11 + 2;
            bArr[i13] = (byte) (bArr[i13] ^ bArr2[i10 + i13]);
            int i14 = i11 + 3;
            bArr[i14] = (byte) (bArr[i14] ^ bArr2[i10 + i14]);
            i11 += 4;
        } while (i11 < 16);
    }

    public static void rjljd6i(byte[] bArr, byte[] bArr2) {
        long[] jArrZDWsfFRp = zDWsfFRp(bArr);
        zPJpxWz(jArrZDWsfFRp, zDWsfFRp(bArr2));
        aXYSYCVY(jArrZDWsfFRp, bArr);
    }

    public static void rtsRj(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr2[1] ^ jArr[1];
    }

    public static void uTIfLNK0(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[4];
        Cs.AAnYcst.ivfTYNl(jArr[0], jArr3, 0);
        Cs.AAnYcst.ivfTYNl(jArr[1], jArr3, 2);
        long j10 = jArr3[0];
        long j11 = jArr3[1];
        long j12 = jArr3[2];
        long j13 = jArr3[3];
        long j14 = j12 ^ ((j13 << 57) ^ ((j13 << 63) ^ (j13 << 62)));
        jArr2[0] = j10 ^ ((((j14 >>> 1) ^ j14) ^ (j14 >>> 2)) ^ (j14 >>> 7));
        jArr2[1] = (j11 ^ ((((j13 >>> 1) ^ j13) ^ (j13 >>> 2)) ^ (j13 >>> 7))) ^ ((j14 << 57) ^ ((j14 << 63) ^ (j14 << 62)));
    }

    public static void uYRSwDm(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        while (true) {
            i12--;
            if (i12 < 0) {
                return;
            }
            int i13 = i10 + i12;
            bArr[i13] = (byte) (bArr[i13] ^ bArr2[i11 + i12]);
        }
    }

    public static void yxejkub(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        int i13 = 0;
        do {
            bArr3[i12 + i13] = (byte) (bArr[i10 + i13] ^ bArr2[i11 + i13]);
            int i14 = i13 + 1;
            bArr3[i12 + i14] = (byte) (bArr2[i14 + i11] ^ bArr[i10 + i14]);
            int i15 = i13 + 2;
            bArr3[i12 + i15] = (byte) (bArr2[i15 + i11] ^ bArr[i10 + i15]);
            int i16 = i13 + 3;
            bArr3[i12 + i16] = (byte) (bArr2[i16 + i11] ^ bArr[i10 + i16]);
            i13 += 4;
        } while (i13 < 16);
    }

    public static long[] zDWsfFRp(byte[] bArr) {
        long[] jArr = new long[2];
        SFMiYa.ivfTYNl(bArr, 0, jArr, 0, 2);
        return jArr;
    }

    public static void zPJpxWz(long[] jArr, long[] jArr2) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr2[0];
        long j13 = jArr2[1];
        long jAXYSYCVY = JQAVH.aXYSYCVY(j10);
        long jAXYSYCVY2 = JQAVH.aXYSYCVY(j11);
        long jAXYSYCVY3 = JQAVH.aXYSYCVY(j12);
        long jAXYSYCVY4 = JQAVH.aXYSYCVY(j13);
        long jAXYSYCVY5 = JQAVH.aXYSYCVY(oZ7qYn(jAXYSYCVY, jAXYSYCVY3));
        long jOZ7qYn = oZ7qYn(j10, j12) << 1;
        long jAXYSYCVY6 = JQAVH.aXYSYCVY(oZ7qYn(jAXYSYCVY2, jAXYSYCVY4));
        long jOZ7qYn2 = oZ7qYn(j11, j13);
        long j14 = jOZ7qYn2 << 1;
        long jAXYSYCVY7 = JQAVH.aXYSYCVY(oZ7qYn(jAXYSYCVY ^ jAXYSYCVY2, jAXYSYCVY3 ^ jAXYSYCVY4));
        long jOZ7qYn3 = ((oZ7qYn(j10 ^ j11, j12 ^ j13) << 1) ^ ((jAXYSYCVY6 ^ jOZ7qYn) ^ j14)) ^ ((jOZ7qYn2 << 63) ^ (jOZ7qYn2 << 58));
        jArr[0] = jAXYSYCVY5 ^ ((jOZ7qYn3 >>> 7) ^ (((jOZ7qYn3 >>> 1) ^ jOZ7qYn3) ^ (jOZ7qYn3 >>> 2)));
        jArr[1] = ((jOZ7qYn3 << 57) ^ ((jOZ7qYn3 << 63) ^ (jOZ7qYn3 << 62))) ^ ((jAXYSYCVY7 ^ ((jOZ7qYn ^ jAXYSYCVY5) ^ jAXYSYCVY6)) ^ (((j14 ^ (j14 >>> 1)) ^ (j14 >>> 2)) ^ (j14 >>> 7)));
    }
}
