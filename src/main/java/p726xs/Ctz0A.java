package p726xs;

import Cs.AAnYcst;
import Cs.GU39Hcg;
import Cs.SFMiYa;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Ctz0A {
    public static void aXYSYCVY(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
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
        jArr[0] = j10 ^ (j11 << 59);
        jArr[1] = (j11 >>> 5) ^ (j12 << 54);
        jArr[2] = (j12 >>> 10) ^ (j13 << 49);
        jArr[3] = (j13 >>> 15) ^ (j14 << 44);
        jArr[4] = (j14 >>> 20) ^ (j15 << 39);
        jArr[5] = (j15 >>> 25) ^ (j16 << 34);
        jArr[6] = (j16 >>> 30) ^ (j17 << 29);
        jArr[7] = j17 >>> 35;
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
        return SFMiYa.jAM6dcNA(233, bigInteger);
    }

    public static void jAM6dcNA(long[] jArr, long[] jArr2) {
        long[] jArrQ1ORKN = GU39Hcg.q1ORKN();
        qLLw0g(jArr, jArrQ1ORKN);
        aXYSYCVY(jArr2, jArrQ1ORKN, jArr2);
    }

    public static void mTWLV(long[] jArr, long[] jArr2) {
        long jOZ7qYn = AAnYcst.oZ7qYn(jArr[0]);
        boolean z10 = true;
        long jOZ7qYn2 = AAnYcst.oZ7qYn(jArr[1]);
        long j10 = (jOZ7qYn & 4294967295L) | (jOZ7qYn2 << 32);
        long j11 = (jOZ7qYn >>> 32) | (jOZ7qYn2 & (-4294967296L));
        long jOZ7qYn3 = AAnYcst.oZ7qYn(jArr[2]);
        long jOZ7qYn4 = AAnYcst.oZ7qYn(jArr[3]);
        long j12 = (4294967295L & jOZ7qYn3) | (jOZ7qYn4 << 32);
        long j13 = (jOZ7qYn3 >>> 32) | ((-4294967296L) & jOZ7qYn4);
        long j14 = j13 >>> 27;
        long j15 = j13 ^ ((j11 >>> 27) | (j13 << 37));
        long j16 = j11 ^ (j11 << 37);
        long[] jArrQ1ORKN = GU39Hcg.q1ORKN();
        int[] iArr = {32, 117, 191};
        int i10 = 0;
        while (i10 < 3) {
            int i11 = iArr[i10];
            int i12 = i11 >>> 6;
            int i13 = i11 & 63;
            jArrQ1ORKN[i12] = jArrQ1ORKN[i12] ^ (j16 << i13);
            int i14 = i12 + 1;
            boolean z11 = z10;
            int i15 = -i13;
            jArrQ1ORKN[i14] = jArrQ1ORKN[i14] ^ ((j15 << i13) | (j16 >>> i15));
            int i16 = i12 + 2;
            jArrQ1ORKN[i16] = jArrQ1ORKN[i16] ^ ((j14 << i13) | (j15 >>> i15));
            int i17 = i12 + 3;
            jArrQ1ORKN[i17] = jArrQ1ORKN[i17] ^ (j14 >>> i15);
            i10++;
            z10 = z11;
        }
        boolean z12 = z10;
        yxejkub(jArrQ1ORKN, jArr2);
        jArr2[0] = jArr2[0] ^ j10;
        jArr2[z12 ? 1 : 0] = jArr2[z12 ? 1 : 0] ^ j12;
    }

    public static void oZ7qYn(long[] jArr, long[] jArr2) {
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        jArr2[0] = j10 & 576460752303423487L;
        jArr2[1] = ((j10 >>> 59) ^ (j11 << 5)) & 576460752303423487L;
        jArr2[2] = ((j11 >>> 54) ^ (j12 << 10)) & 576460752303423487L;
        jArr2[3] = (j12 >>> 49) ^ (j13 << 15);
    }

    public static void osx7Pl0E(long[] jArr, long[] jArr2) {
        long[] jArrQ1ORKN = GU39Hcg.q1ORKN();
        GU39Hcg.oZ7qYn(jArr, jArr2);
        for (int i10 = 1; i10 < 233; i10 += 2) {
            qLLw0g(jArr2, jArrQ1ORKN);
            yxejkub(jArrQ1ORKN, jArr2);
            qLLw0g(jArr2, jArrQ1ORKN);
            yxejkub(jArrQ1ORKN, jArr2);
            zDWsfFRp(jArr, jArr2);
        }
    }

    public static int oyaOvpOs(long[] jArr) {
        return ((int) (jArr[0] ^ (jArr[2] >>> 31))) & 1;
    }

    public static void q1ORKN(long[] jArr, long[] jArr2) {
        if (GU39Hcg.sMxPLer(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        long[] jArrZPJpxWz2 = GU39Hcg.zPJpxWz();
        rJCQt16(jArr, jArrZPJpxWz);
        uTIfLNK0(jArrZPJpxWz, jArr, jArrZPJpxWz);
        rJCQt16(jArrZPJpxWz, jArrZPJpxWz);
        uTIfLNK0(jArrZPJpxWz, jArr, jArrZPJpxWz);
        rtsRj(jArrZPJpxWz, 3, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz2, jArrZPJpxWz, jArrZPJpxWz2);
        rJCQt16(jArrZPJpxWz2, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz2, jArr, jArrZPJpxWz2);
        rtsRj(jArrZPJpxWz2, 7, jArrZPJpxWz);
        uTIfLNK0(jArrZPJpxWz, jArrZPJpxWz2, jArrZPJpxWz);
        rtsRj(jArrZPJpxWz, 14, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz2, jArrZPJpxWz, jArrZPJpxWz2);
        rJCQt16(jArrZPJpxWz2, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz2, jArr, jArrZPJpxWz2);
        rtsRj(jArrZPJpxWz2, 29, jArrZPJpxWz);
        uTIfLNK0(jArrZPJpxWz, jArrZPJpxWz2, jArrZPJpxWz);
        rtsRj(jArrZPJpxWz, 58, jArrZPJpxWz2);
        uTIfLNK0(jArrZPJpxWz2, jArrZPJpxWz, jArrZPJpxWz2);
        rtsRj(jArrZPJpxWz2, 116, jArrZPJpxWz);
        uTIfLNK0(jArrZPJpxWz, jArrZPJpxWz2, jArrZPJpxWz);
        rJCQt16(jArrZPJpxWz, jArr2);
    }

    public static void qLLw0g(long[] jArr, long[] jArr2) {
        AAnYcst.zDWsfFRp(jArr, 0, 4, jArr2, 0);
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
        long j17 = jArr[7];
        long j18 = j15 ^ (j17 >>> 31);
        long j19 = (j14 ^ ((j17 >>> 41) ^ (j17 << 33))) ^ (j16 >>> 31);
        long j20 = ((j13 ^ (j17 << 23)) ^ ((j16 >>> 41) ^ (j16 << 33))) ^ (j18 >>> 31);
        long j21 = j10 ^ (j19 << 23);
        long j22 = (j11 ^ (j18 << 23)) ^ ((j19 >>> 41) ^ (j19 << 33));
        long j23 = ((j12 ^ (j16 << 23)) ^ ((j18 >>> 41) ^ (j18 << 33))) ^ (j19 >>> 31);
        long j24 = j20 >>> 41;
        jArr2[0] = j21 ^ j24;
        jArr2[1] = (j24 << 10) ^ j22;
        jArr2[2] = j23;
        jArr2[3] = 2199023255551L & j20;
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
        int i12 = 54;
        do {
            int i13 = (int) (j10 >>> i12);
            long j18 = jArr[i13 & 7] ^ (jArr[(i13 >>> 3) & 7] << 3);
            j16 ^= j18 << i12;
            j17 ^= j18 >>> (-i12);
            i12 -= 6;
        } while (i12 > 0);
        jArr2[i10] = jArr2[i10] ^ (576460752303423487L & j16);
        int i14 = i10 + 1;
        jArr2[i14] = jArr2[i14] ^ ((j16 >>> 59) ^ (j17 << 5));
    }
}
