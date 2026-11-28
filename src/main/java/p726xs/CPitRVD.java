package p726xs;

import Cs.AAnYcst;
import Cs.GU39Hcg;
import Cs.SFMiYa;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CPitRVD {
    public static void aXYSYCVY(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr2[6] ^ jArr[6];
    }

    public static void dUI84(long[] jArr) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = jArr[4];
        long j15 = jArr[5];
        long j16 = jArr[6];
        long j17 = jArr[7];
        jArr[0] = j10 ^ (j11 << 49);
        jArr[1] = (j11 >>> 15) ^ (j12 << 34);
        jArr[2] = (j12 >>> 30) ^ (j13 << 19);
        jArr[3] = ((j13 >>> 45) ^ (j14 << 4)) ^ (j15 << 53);
        jArr[4] = ((j14 >>> 60) ^ (j16 << 38)) ^ (j15 >>> 11);
        jArr[5] = (j16 >>> 26) ^ (j17 << 23);
        jArr[6] = j17 >>> 41;
        jArr[7] = 0;
    }

    public static void eLbhX59K(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static void eszJ2B0a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static long[] ivfTYNl(BigInteger bigInteger) {
        return SFMiYa.jAM6dcNA(193, bigInteger);
    }

    public static void jAM6dcNA(long[] jArr, long[] jArr2) {
        long[] jArrQ1ORKN = GU39Hcg.q1ORKN();
        qLLw0g(jArr, jArrQ1ORKN);
        aXYSYCVY(jArr2, jArrQ1ORKN, jArr2);
    }

    public static void mTWLV(long[] jArr, long[] jArr2) {
        long jOZ7qYn = AAnYcst.oZ7qYn(jArr[0]);
        long jOZ7qYn2 = AAnYcst.oZ7qYn(jArr[1]);
        long j10 = (jOZ7qYn & 4294967295L) | (jOZ7qYn2 << 32);
        long j11 = (jOZ7qYn >>> 32) | (jOZ7qYn2 & (-4294967296L));
        long jOZ7qYn3 = AAnYcst.oZ7qYn(jArr[2]);
        long j12 = (jOZ7qYn3 & 4294967295L) ^ (jArr[3] << 32);
        long j13 = jOZ7qYn3 >>> 32;
        jArr2[0] = j10 ^ (j11 << 8);
        jArr2[1] = ((j12 ^ (j13 << 8)) ^ (j11 >>> 56)) ^ (j11 << 33);
        jArr2[2] = (j11 >>> 31) ^ (j13 << 33);
        jArr2[3] = jOZ7qYn3 >>> 63;
    }

    public static void oZ7qYn(long[] jArr, long[] jArr2) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        jArr2[0] = j10 & 562949953421311L;
        jArr2[1] = ((j10 >>> 49) ^ (j11 << 15)) & 562949953421311L;
        jArr2[2] = ((j11 >>> 34) ^ (j12 << 30)) & 562949953421311L;
        jArr2[3] = (j12 >>> 19) ^ (j13 << 45);
    }

    public static void osx7Pl0E(long[] jArr, long[] jArr2) {
        long[] jArrQ1ORKN = GU39Hcg.q1ORKN();
        GU39Hcg.oZ7qYn(jArr, jArr2);
        for (int i10 = 1; i10 < 193; i10 += 2) {
            qLLw0g(jArr2, jArrQ1ORKN);
            yxejkub(jArrQ1ORKN, jArr2);
            qLLw0g(jArr2, jArrQ1ORKN);
            yxejkub(jArrQ1ORKN, jArr2);
            zDWsfFRp(jArr, jArr2);
        }
    }

    public static int oyaOvpOs(long[] jArr) {
        return ((int) jArr[0]) & 1;
    }

    public static void q1ORKN(long[] jArr, long[] jArr2) {
        if (GU39Hcg.sMxPLer(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        long[] jArrZPJpxWz2 = GU39Hcg.zPJpxWz();
        rJCQt16(jArr, jArrZPJpxWz);
        rtsRj(jArrZPJpxWz, 1, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz, jArrZPJpxWz2, jArrZPJpxWz);
        rtsRj(jArrZPJpxWz2, 1, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz, jArrZPJpxWz2, jArrZPJpxWz);
        rtsRj(jArrZPJpxWz, 3, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz, jArrZPJpxWz2, jArrZPJpxWz);
        rtsRj(jArrZPJpxWz, 6, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz, jArrZPJpxWz2, jArrZPJpxWz);
        rtsRj(jArrZPJpxWz, 12, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz, jArrZPJpxWz2, jArrZPJpxWz);
        rtsRj(jArrZPJpxWz, 24, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz, jArrZPJpxWz2, jArrZPJpxWz);
        rtsRj(jArrZPJpxWz, 48, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz, jArrZPJpxWz2, jArrZPJpxWz);
        rtsRj(jArrZPJpxWz, 96, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz, jArrZPJpxWz2, jArr2);
    }

    public static void qLLw0g(long[] jArr, long[] jArr2) {
        AAnYcst.zDWsfFRp(jArr, 0, 3, jArr2, 0);
        jArr2[6] = jArr[3] & 1;
    }

    public static void rJCQt16(long[] jArr, long[] jArr2) {
        long[] jArrQ1ORKN = GU39Hcg.q1ORKN();
        qLLw0g(jArr, jArrQ1ORKN);
        yxejkub(jArrQ1ORKN, jArr2);
    }

    public static void rjljd6i(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        oZ7qYn(jArr, jArr4);
        oZ7qYn(jArr2, jArr5);
        long[] jArr6 = new long[8];
        zPJpxWz(jArr6, jArr4[0], jArr5[0], jArr3, 0);
        zPJpxWz(jArr6, jArr4[1], jArr5[1], jArr3, 1);
        zPJpxWz(jArr6, jArr4[2], jArr5[2], jArr3, 2);
        zPJpxWz(jArr6, jArr4[3], jArr5[3], jArr3, 3);
        for (int i10 = 5; i10 > 0; i10--) {
            jArr3[i10] = jArr3[i10] ^ jArr3[i10 - 1];
        }
        zPJpxWz(jArr6, jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        zPJpxWz(jArr6, jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 3);
        for (int i11 = 7; i11 > 1; i11--) {
            jArr3[i11] = jArr3[i11] ^ jArr3[i11 - 2];
        }
        long j10 = jArr4[0] ^ jArr4[2];
        long j11 = jArr4[1] ^ jArr4[3];
        long j12 = jArr5[0] ^ jArr5[2];
        long j13 = jArr5[3] ^ jArr5[1];
        zPJpxWz(jArr6, j10 ^ j11, j12 ^ j13, jArr3, 3);
        long[] jArr7 = new long[3];
        zPJpxWz(jArr6, j10, j12, jArr7, 0);
        zPJpxWz(jArr6, j11, j13, jArr7, 1);
        long j14 = jArr7[0];
        long j15 = jArr7[1];
        long j16 = jArr7[2];
        jArr3[2] = jArr3[2] ^ j14;
        jArr3[3] = (j14 ^ j15) ^ jArr3[3];
        jArr3[4] = jArr3[4] ^ (j15 ^ j16);
        jArr3[5] = jArr3[5] ^ j16;
        dUI84(jArr3);
    }

    public static void rtsRj(long[] jArr, int i10, long[] jArr2) {
        long[] jArrQ1ORKN = GU39Hcg.q1ORKN();
        qLLw0g(jArr, jArrQ1ORKN);
        while (true) {
            yxejkub(jArrQ1ORKN, jArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                qLLw0g(jArr2, jArrQ1ORKN);
            }
        }
    }

    public static void uTIfLNK0(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrQ1ORKN = GU39Hcg.q1ORKN();
        rjljd6i(jArr, jArr2, jArrQ1ORKN);
        yxejkub(jArrQ1ORKN, jArr3);
    }

    public static void uYRSwDm(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrQ1ORKN = GU39Hcg.q1ORKN();
        rjljd6i(jArr, jArr2, jArrQ1ORKN);
        aXYSYCVY(jArr3, jArrQ1ORKN, jArr3);
    }

    public static void yxejkub(long[] jArr, long[] jArr2) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = jArr[4];
        long j15 = jArr[5];
        long j16 = jArr[6];
        long j17 = j14 ^ (j16 >>> 50);
        long j18 = (j13 ^ ((j16 >>> 1) ^ (j16 << 14))) ^ (j15 >>> 50);
        long j19 = j10 ^ (j17 << 63);
        long j20 = (j11 ^ (j15 << 63)) ^ ((j17 >>> 1) ^ (j17 << 14));
        long j21 = ((j12 ^ (j16 << 63)) ^ ((j15 >>> 1) ^ (j15 << 14))) ^ (j17 >>> 50);
        long j22 = j18 >>> 1;
        jArr2[0] = (j19 ^ j22) ^ (j22 << 15);
        jArr2[1] = (j18 >>> 50) ^ j20;
        jArr2[2] = j21;
        jArr2[3] = 1 & j18;
    }

    public static void zDWsfFRp(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr2[0] ^ jArr[0];
        jArr2[1] = jArr2[1] ^ jArr[1];
        jArr2[2] = jArr2[2] ^ jArr[2];
        jArr2[3] = jArr2[3] ^ jArr[3];
    }

    public static void zPJpxWz(long[] jArr, long j10, long j11, long[] jArr2, int i10) {
        jArr[1] = j11;
        long j12 = j11 << 1;
        jArr[2] = j12;
        long j13 = j12 ^ j11;
        jArr[3] = j13;
        long j14 = j11 << 2;
        jArr[4] = j14;
        jArr[5] = j14 ^ j11;
        long j15 = j13 << 1;
        jArr[6] = j15;
        jArr[7] = j15 ^ j11;
        int i11 = (int) j10;
        long j16 = (jArr[(i11 >>> 3) & 7] << 3) ^ jArr[i11 & 7];
        long j17 = 0;
        int i12 = 36;
        do {
            int i13 = (int) (j10 >>> i12);
            long j18 = (((jArr[i13 & 7] ^ (jArr[(i13 >>> 3) & 7] << 3)) ^ (jArr[(i13 >>> 6) & 7] << 6)) ^ (jArr[(i13 >>> 9) & 7] << 9)) ^ (jArr[(i13 >>> 12) & 7] << 12);
            j16 ^= j18 << i12;
            j17 ^= j18 >>> (-i12);
            i12 -= 15;
        } while (i12 > 0);
        jArr2[i10] = jArr2[i10] ^ (562949953421311L & j16);
        int i14 = i10 + 1;
        jArr2[i14] = jArr2[i14] ^ ((j16 >>> 49) ^ (j17 << 15));
    }
}
