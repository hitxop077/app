package p726xs;

import Cs.AAnYcst;
import Cs.LNd998w;
import Cs.SFMiYa;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Kuh1mAB7 {
    public static void aXYSYCVY(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void dUI84(long[] jArr, long[] jArr2, long[] jArr3) {
        long j10 = jArr[0];
        long j11 = ((jArr[1] << 7) ^ (j10 >>> 57)) & 144115188075855871L;
        long j12 = j10 & 144115188075855871L;
        long j13 = jArr2[0];
        long j14 = ((j13 >>> 57) ^ (jArr2[1] << 7)) & 144115188075855871L;
        long j15 = j13 & 144115188075855871L;
        long[] jArr4 = new long[6];
        oZ7qYn(jArr3, j12, j15, jArr4, 0);
        oZ7qYn(jArr3, j11, j14, jArr4, 2);
        oZ7qYn(jArr3, j12 ^ j11, j15 ^ j14, jArr4, 4);
        long j16 = jArr4[1] ^ jArr4[2];
        long j17 = jArr4[0];
        long j18 = jArr4[3];
        long j19 = (jArr4[4] ^ j17) ^ j16;
        long j20 = j16 ^ (jArr4[5] ^ j18);
        jArr3[0] = j17 ^ (j19 << 57);
        jArr3[1] = (j19 >>> 7) ^ (j20 << 50);
        jArr3[2] = (j20 >>> 14) ^ (j18 << 43);
        jArr3[3] = j18 >>> 21;
    }

    public static void eLbhX59K(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
    }

    public static void eszJ2B0a(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr2[1] ^ jArr[1];
    }

    public static long[] ivfTYNl(BigInteger bigInteger) {
        return SFMiYa.jAM6dcNA(113, bigInteger);
    }

    public static int jAM6dcNA(long[] jArr) {
        return ((int) jArr[0]) & 1;
    }

    public static void mTWLV(long[] jArr, long[] jArr2) {
        long[] jArrRjljd6i = LNd998w.rjljd6i();
        rjljd6i(jArr, jArrRjljd6i);
        aXYSYCVY(jArr2, jArrRjljd6i, jArr2);
    }

    public static void oZ7qYn(long[] jArr, long j10, long j11, long[] jArr2, int i10) {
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
        long j16 = jArr[((int) j10) & 7];
        long j17 = 0;
        int i11 = 48;
        do {
            int i12 = (int) (j10 >>> i11);
            long j18 = (jArr[i12 & 7] ^ (jArr[(i12 >>> 3) & 7] << 3)) ^ (jArr[(i12 >>> 6) & 7] << 6);
            j16 ^= j18 << i11;
            j17 ^= j18 >>> (-i11);
            i11 -= 9;
        } while (i11 > 0);
        jArr2[i10] = 144115188075855871L & j16;
        jArr2[i10 + 1] = (((((j10 & 72198606942111744L) & ((j11 << 7) >> 63)) >>> 8) ^ j17) << 7) ^ (j16 >>> 57);
    }

    public static void osx7Pl0E(long[] jArr, long[] jArr2) {
        long[] jArrRjljd6i = LNd998w.rjljd6i();
        LNd998w.ivfTYNl(jArr, jArr2);
        for (int i10 = 1; i10 < 113; i10 += 2) {
            rjljd6i(jArr2, jArrRjljd6i);
            uTIfLNK0(jArrRjljd6i, jArr2);
            rjljd6i(jArr2, jArrRjljd6i);
            uTIfLNK0(jArrRjljd6i, jArr2);
            zDWsfFRp(jArr, jArr2);
        }
    }

    public static void q1ORKN(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        dUI84(jArr, jArr2, jArr4);
        aXYSYCVY(jArr3, jArr4, jArr3);
    }

    public static void qLLw0g(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        dUI84(jArr, jArr2, jArr4);
        uTIfLNK0(jArr4, jArr3);
    }

    public static void rJCQt16(long[] jArr, int i10, long[] jArr2) {
        long[] jArrRjljd6i = LNd998w.rjljd6i();
        rjljd6i(jArr, jArrRjljd6i);
        while (true) {
            uTIfLNK0(jArrRjljd6i, jArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                rjljd6i(jArr2, jArrRjljd6i);
            }
        }
    }

    public static void rjljd6i(long[] jArr, long[] jArr2) {
        AAnYcst.zDWsfFRp(jArr, 0, 2, jArr2, 0);
    }

    public static void uTIfLNK0(long[] jArr, long[] jArr2) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = j12 ^ ((j13 >>> 40) ^ (j13 >>> 49));
        long j15 = j10 ^ ((j14 << 15) ^ (j14 << 24));
        long j16 = (j11 ^ ((j13 << 15) ^ (j13 << 24))) ^ ((j14 >>> 40) ^ (j14 >>> 49));
        long j17 = j16 >>> 49;
        jArr2[0] = (j15 ^ j17) ^ (j17 << 9);
        jArr2[1] = 562949953421311L & j16;
    }

    public static void uYRSwDm(long[] jArr, long[] jArr2) {
        long jOZ7qYn = AAnYcst.oZ7qYn(jArr[0]);
        long jOZ7qYn2 = AAnYcst.oZ7qYn(jArr[1]);
        long j10 = (4294967295L & jOZ7qYn) | (jOZ7qYn2 << 32);
        long j11 = (jOZ7qYn >>> 32) | (jOZ7qYn2 & (-4294967296L));
        jArr2[0] = ((j11 << 57) ^ j10) ^ (j11 << 5);
        jArr2[1] = (j11 >>> 59) ^ (j11 >>> 7);
    }

    public static void yxejkub(long[] jArr, long[] jArr2) {
        long[] jArrRjljd6i = LNd998w.rjljd6i();
        rjljd6i(jArr, jArrRjljd6i);
        uTIfLNK0(jArrRjljd6i, jArr2);
    }

    public static void zDWsfFRp(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr2[0] ^ jArr[0];
        jArr2[1] = jArr2[1] ^ jArr[1];
    }

    public static void zPJpxWz(long[] jArr, long[] jArr2) {
        if (LNd998w.jAM6dcNA(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrDUI84 = LNd998w.dUI84();
        long[] jArrDUI85 = LNd998w.dUI84();
        yxejkub(jArr, jArrDUI84);
        qLLw0g(jArrDUI84, jArr, jArrDUI84);
        yxejkub(jArrDUI84, jArrDUI84);
        qLLw0g(jArrDUI84, jArr, jArrDUI84);
        rJCQt16(jArrDUI84, 3, jArrDUI85);
        qLLw0g(jArrDUI85, jArrDUI84, jArrDUI85);
        yxejkub(jArrDUI85, jArrDUI85);
        qLLw0g(jArrDUI85, jArr, jArrDUI85);
        rJCQt16(jArrDUI85, 7, jArrDUI84);
        qLLw0g(jArrDUI84, jArrDUI85, jArrDUI84);
        rJCQt16(jArrDUI84, 14, jArrDUI85);
        qLLw0g(jArrDUI85, jArrDUI84, jArrDUI85);
        rJCQt16(jArrDUI85, 28, jArrDUI84);
        qLLw0g(jArrDUI84, jArrDUI85, jArrDUI84);
        rJCQt16(jArrDUI84, 56, jArrDUI85);
        qLLw0g(jArrDUI85, jArrDUI84, jArrDUI85);
        yxejkub(jArrDUI85, jArr2);
    }
}
