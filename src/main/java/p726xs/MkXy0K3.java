package p726xs;

import Cs.AAnYcst;
import Cs.SFMiYa;
import Cs.VVpVRy;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MkXy0K3 {
    public static final long[] eszJ2B0a = {3161836309350906777L, -7642453882179322845L, -3821226941089661423L, 7312758566309945096L, -556661012383879292L, 8945041530681231562L, -4750851271514160027L, 6847946401097695794L, 541669439031730457L};

    public static void aXYSYCVY(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i10 = 0; i10 < 9; i10++) {
            jArr3[i10] = jArr[i10] ^ jArr2[i10];
        }
    }

    public static void bsO5Vo(long[] jArr, long[] jArr2) {
        long[] jArrELbhX59K = VVpVRy.eLbhX59K();
        long[] jArrELbhX59K2 = VVpVRy.eLbhX59K();
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = i10 + 1;
            long jOZ7qYn = AAnYcst.oZ7qYn(jArr[i10]);
            i10 += 2;
            long jOZ7qYn2 = AAnYcst.oZ7qYn(jArr[i12]);
            jArrELbhX59K[i11] = (4294967295L & jOZ7qYn) | (jOZ7qYn2 << 32);
            jArrELbhX59K2[i11] = (jOZ7qYn >>> 32) | ((-4294967296L) & jOZ7qYn2);
        }
        long jOZ7qYn3 = AAnYcst.oZ7qYn(jArr[i10]);
        jArrELbhX59K[4] = 4294967295L & jOZ7qYn3;
        jArrELbhX59K2[4] = jOZ7qYn3 >>> 32;
        yxejkub(jArrELbhX59K2, eszJ2B0a, jArr2);
        aXYSYCVY(jArr2, jArrELbhX59K, jArr2);
    }

    public static void c1pvtY(long[] jArr, long[] jArr2) {
        long[] jArrZDWsfFRp = VVpVRy.zDWsfFRp();
        uTIfLNK0(jArr, jArrZDWsfFRp);
        ivfTYNl(jArr2, jArrZDWsfFRp, jArr2);
    }

    public static void dUI84(long[] jArr, long[] jArr2) {
        for (int i10 = 0; i10 < 9; i10++) {
            jArr2[i10] = jArr2[i10] ^ jArr[i10];
        }
    }

    public static void eImdmIyv(long[] jArr, int i10, long[] jArr2) {
        long[] jArrZDWsfFRp = VVpVRy.zDWsfFRp();
        uTIfLNK0(jArr, jArrZDWsfFRp);
        while (true) {
            oyaOvpOs(jArrZDWsfFRp, jArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                uTIfLNK0(jArr2, jArrZDWsfFRp);
            }
        }
    }

    public static void eLbhX59K(long[] jArr, int i10, long[] jArr2, int i11, long[] jArr3, int i12) {
        for (int i13 = 0; i13 < 9; i13++) {
            int i14 = i12 + i13;
            jArr3[i14] = jArr3[i14] ^ (jArr[i10 + i13] ^ jArr2[i11 + i13]);
        }
    }

    public static void eszJ2B0a(long[] jArr, int i10, long[] jArr2, int i11, long[] jArr3, int i12) {
        for (int i13 = 0; i13 < 9; i13++) {
            jArr3[i12 + i13] = jArr[i10 + i13] ^ jArr2[i11 + i13];
        }
    }

    public static void ivfTYNl(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i10 = 0; i10 < 18; i10++) {
            jArr3[i10] = jArr[i10] ^ jArr2[i10];
        }
    }

    public static void jAM6dcNA(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrZDWsfFRp = VVpVRy.zDWsfFRp();
        qLLw0g(jArr, jArr2, jArrZDWsfFRp);
        ivfTYNl(jArr3, jArrZDWsfFRp, jArr3);
    }

    public static int mK94T(long[] jArr) {
        long j10 = jArr[0];
        long j11 = jArr[8];
        return ((int) ((j10 ^ (j11 >>> 49)) ^ (j11 >>> 57))) & 1;
    }

    public static void mTWLV(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrZDWsfFRp = VVpVRy.zDWsfFRp();
        zPJpxWz(jArr, jArr2, jArrZDWsfFRp);
        ivfTYNl(jArr3, jArrZDWsfFRp, jArr3);
    }

    public static void n84TFkA9(long[] jArr, int i10) {
        int i11 = i10 + 8;
        long j10 = jArr[i11];
        long j11 = j10 >>> 59;
        jArr[i10] = ((j11 << 10) ^ (((j11 << 2) ^ j11) ^ (j11 << 5))) ^ jArr[i10];
        jArr[i11] = j10 & 576460752303423487L;
    }

    public static long[] oZ7qYn(BigInteger bigInteger) {
        return SFMiYa.jAM6dcNA(571, bigInteger);
    }

    public static void osx7Pl0E(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        for (int i10 = 1; i10 < 9; i10++) {
            jArr2[i10] = jArr[i10];
        }
    }

    public static void oyaOvpOs(long[] jArr, long[] jArr2) {
        long j10 = jArr[9];
        long j11 = jArr[17];
        long j12 = (((j10 ^ (j11 >>> 59)) ^ (j11 >>> 57)) ^ (j11 >>> 54)) ^ (j11 >>> 49);
        long j13 = (j11 << 15) ^ (((jArr[8] ^ (j11 << 5)) ^ (j11 << 7)) ^ (j11 << 10));
        for (int i10 = 16; i10 >= 10; i10--) {
            long j14 = jArr[i10];
            jArr2[i10 - 8] = (((j13 ^ (j14 >>> 59)) ^ (j14 >>> 57)) ^ (j14 >>> 54)) ^ (j14 >>> 49);
            j13 = (((jArr[i10 - 9] ^ (j14 << 5)) ^ (j14 << 7)) ^ (j14 << 10)) ^ (j14 << 15);
        }
        jArr2[1] = (((j13 ^ (j12 >>> 59)) ^ (j12 >>> 57)) ^ (j12 >>> 54)) ^ (j12 >>> 49);
        long j15 = (j12 << 15) ^ (((jArr[0] ^ (j12 << 5)) ^ (j12 << 7)) ^ (j12 << 10));
        long j16 = jArr2[8];
        long j17 = j16 >>> 59;
        jArr2[0] = (((j15 ^ j17) ^ (j17 << 2)) ^ (j17 << 5)) ^ (j17 << 10);
        jArr2[8] = 576460752303423487L & j16;
    }

    public static void q1ORKN(long[] jArr, long j10, long j11, long[] jArr2, int i10) {
        long j12 = j10;
        jArr[1] = j11;
        for (int i11 = 2; i11 < 16; i11 += 2) {
            long j13 = jArr[i11 >>> 1] << 1;
            jArr[i11] = j13;
            jArr[i11 + 1] = j13 ^ j11;
        }
        int i12 = (int) j12;
        long j14 = jArr[i12 & 15] ^ (jArr[(i12 >>> 4) & 15] << 4);
        long j15 = 0;
        int i13 = 56;
        do {
            int i14 = (int) (j12 >>> i13);
            long j16 = jArr[i14 & 15] ^ (jArr[(i14 >>> 4) & 15] << 4);
            j14 ^= j16 << i13;
            j15 ^= j16 >>> (-i13);
            i13 -= 8;
        } while (i13 > 0);
        for (int i15 = 0; i15 < 7; i15++) {
            j12 = (j12 & (-72340172838076674L)) >>> 1;
            j15 ^= ((j11 << i15) >> 63) & j12;
        }
        jArr2[i10] = jArr2[i10] ^ j14;
        int i16 = i10 + 1;
        jArr2[i16] = jArr2[i16] ^ j15;
    }

    public static void qLLw0g(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i10 = 56; i10 >= 0; i10 -= 8) {
            for (int i11 = 1; i11 < 9; i11 += 2) {
                int i12 = (int) (jArr[i11] >>> i10);
                eLbhX59K(jArr2, (i12 & 15) * 9, jArr2, (((i12 >>> 4) & 15) + 16) * 9, jArr3, i11 - 1);
            }
            SFMiYa.sVizei(16, jArr3, 0, 8, 0L);
        }
        for (int i13 = 56; i13 >= 0; i13 -= 8) {
            int i14 = 0;
            while (i14 < 9) {
                int i15 = (int) (jArr[i14] >>> i13);
                int i16 = i14;
                eLbhX59K(jArr2, (i15 & 15) * 9, jArr2, (((i15 >>> 4) & 15) + 16) * 9, jArr3, i16);
                i14 = i16 + 2;
            }
            if (i13 > 0) {
                SFMiYa.sVizei(18, jArr3, 0, 8, 0L);
            }
        }
    }

    public static void rJCQt16(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrZDWsfFRp = VVpVRy.zDWsfFRp();
        qLLw0g(jArr, jArr2, jArrZDWsfFRp);
        oyaOvpOs(jArrZDWsfFRp, jArr3);
    }

    public static void rjljd6i(long[] jArr, long[] jArr2) {
        long[] jArrZDWsfFRp = VVpVRy.zDWsfFRp();
        VVpVRy.aXYSYCVY(jArr, jArr2);
        for (int i10 = 1; i10 < 571; i10 += 2) {
            uTIfLNK0(jArr2, jArrZDWsfFRp);
            oyaOvpOs(jArrZDWsfFRp, jArr2);
            uTIfLNK0(jArr2, jArrZDWsfFRp);
            oyaOvpOs(jArrZDWsfFRp, jArr2);
            dUI84(jArr, jArr2);
        }
    }

    public static long[] rtsRj(long[] jArr) {
        long[] jArr2 = new long[CJRConstants.REQUEST_CODE_UPI_REGISTRATION];
        System.arraycopy(jArr, 0, jArr2, 9, 9);
        int i10 = 7;
        int i11 = 0;
        while (i10 > 0) {
            int i12 = i11 + 18;
            SFMiYa.ydGaB1bU(9, jArr2, i12 >>> 1, 0L, jArr2, i12);
            n84TFkA9(jArr2, i12);
            long[] jArr3 = jArr2;
            eszJ2B0a(jArr3, 9, jArr3, i12, jArr3, i11 + 27);
            jArr2 = jArr3;
            i10--;
            i11 = i12;
        }
        SFMiYa.m7KrVcu(144, jArr2, 0, 4, 0L, jArr2, 144);
        return jArr2;
    }

    public static void sMxPLer(long[] jArr, long[] jArr2) {
        long[] jArrZDWsfFRp = VVpVRy.zDWsfFRp();
        uTIfLNK0(jArr, jArrZDWsfFRp);
        oyaOvpOs(jArrZDWsfFRp, jArr2);
    }

    public static void uTIfLNK0(long[] jArr, long[] jArr2) {
        AAnYcst.zDWsfFRp(jArr, 0, 9, jArr2, 0);
    }

    public static void uYRSwDm(long[] jArr, long[] jArr2) {
        if (VVpVRy.dUI84(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrELbhX59K = VVpVRy.eLbhX59K();
        long[] jArrELbhX59K2 = VVpVRy.eLbhX59K();
        long[] jArrELbhX59K3 = VVpVRy.eLbhX59K();
        sMxPLer(jArr, jArrELbhX59K3);
        sMxPLer(jArrELbhX59K3, jArrELbhX59K);
        sMxPLer(jArrELbhX59K, jArrELbhX59K2);
        yxejkub(jArrELbhX59K, jArrELbhX59K2, jArrELbhX59K);
        eImdmIyv(jArrELbhX59K, 2, jArrELbhX59K2);
        yxejkub(jArrELbhX59K, jArrELbhX59K2, jArrELbhX59K);
        yxejkub(jArrELbhX59K, jArrELbhX59K3, jArrELbhX59K);
        eImdmIyv(jArrELbhX59K, 5, jArrELbhX59K2);
        yxejkub(jArrELbhX59K, jArrELbhX59K2, jArrELbhX59K);
        eImdmIyv(jArrELbhX59K2, 5, jArrELbhX59K2);
        yxejkub(jArrELbhX59K, jArrELbhX59K2, jArrELbhX59K);
        eImdmIyv(jArrELbhX59K, 15, jArrELbhX59K2);
        yxejkub(jArrELbhX59K, jArrELbhX59K2, jArrELbhX59K3);
        eImdmIyv(jArrELbhX59K3, 30, jArrELbhX59K);
        eImdmIyv(jArrELbhX59K, 30, jArrELbhX59K2);
        yxejkub(jArrELbhX59K, jArrELbhX59K2, jArrELbhX59K);
        eImdmIyv(jArrELbhX59K, 60, jArrELbhX59K2);
        yxejkub(jArrELbhX59K, jArrELbhX59K2, jArrELbhX59K);
        eImdmIyv(jArrELbhX59K2, 60, jArrELbhX59K2);
        yxejkub(jArrELbhX59K, jArrELbhX59K2, jArrELbhX59K);
        eImdmIyv(jArrELbhX59K, 180, jArrELbhX59K2);
        yxejkub(jArrELbhX59K, jArrELbhX59K2, jArrELbhX59K);
        eImdmIyv(jArrELbhX59K2, 180, jArrELbhX59K2);
        yxejkub(jArrELbhX59K, jArrELbhX59K2, jArrELbhX59K);
        yxejkub(jArrELbhX59K, jArrELbhX59K3, jArr2);
    }

    public static void yxejkub(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrZDWsfFRp = VVpVRy.zDWsfFRp();
        zPJpxWz(jArr, jArr2, jArrZDWsfFRp);
        oyaOvpOs(jArrZDWsfFRp, jArr3);
    }

    public static void zDWsfFRp(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i10 = 0; i10 < 9; i10++) {
            jArr3[i10] = jArr3[i10] ^ (jArr[i10] ^ jArr2[i10]);
        }
    }

    public static void zPJpxWz(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[16];
        for (int i10 = 0; i10 < 9; i10++) {
            q1ORKN(jArr4, jArr[i10], jArr2[i10], jArr3, i10 << 1);
        }
        long j10 = jArr3[0];
        long j11 = jArr3[1];
        long j12 = jArr3[2] ^ j10;
        long j13 = j12 ^ j11;
        jArr3[1] = j13;
        long j14 = j11 ^ jArr3[3];
        long j15 = j12 ^ jArr3[4];
        long j16 = j15 ^ j14;
        jArr3[2] = j16;
        long j17 = j14 ^ jArr3[5];
        long j18 = j15 ^ jArr3[6];
        long j19 = j18 ^ j17;
        jArr3[3] = j19;
        long j20 = j17 ^ jArr3[7];
        long j21 = j18 ^ jArr3[8];
        long j22 = j21 ^ j20;
        jArr3[4] = j22;
        long j23 = j20 ^ jArr3[9];
        long j24 = j21 ^ jArr3[10];
        long j25 = j24 ^ j23;
        jArr3[5] = j25;
        long j26 = j23 ^ jArr3[11];
        long j27 = j24 ^ jArr3[12];
        long j28 = j27 ^ j26;
        jArr3[6] = j28;
        long j29 = j26 ^ jArr3[13];
        long j30 = j27 ^ jArr3[14];
        long j31 = j30 ^ j29;
        jArr3[7] = j31;
        long j32 = j29 ^ jArr3[15];
        long j33 = j30 ^ jArr3[16];
        long j34 = j33 ^ j32;
        jArr3[8] = j34;
        long j35 = (j32 ^ jArr3[17]) ^ j33;
        jArr3[9] = j10 ^ j35;
        jArr3[10] = j13 ^ j35;
        jArr3[11] = j16 ^ j35;
        jArr3[12] = j19 ^ j35;
        jArr3[13] = j22 ^ j35;
        jArr3[14] = j25 ^ j35;
        jArr3[15] = j28 ^ j35;
        jArr3[16] = j31 ^ j35;
        jArr3[17] = j34 ^ j35;
        q1ORKN(jArr4, jArr[0] ^ jArr[1], jArr2[0] ^ jArr2[1], jArr3, 1);
        q1ORKN(jArr4, jArr[0] ^ jArr[2], jArr2[0] ^ jArr2[2], jArr3, 2);
        q1ORKN(jArr4, jArr[0] ^ jArr[3], jArr2[0] ^ jArr2[3], jArr3, 3);
        q1ORKN(jArr4, jArr[1] ^ jArr[2], jArr2[1] ^ jArr2[2], jArr3, 3);
        q1ORKN(jArr4, jArr[0] ^ jArr[4], jArr2[0] ^ jArr2[4], jArr3, 4);
        q1ORKN(jArr4, jArr[1] ^ jArr[3], jArr2[1] ^ jArr2[3], jArr3, 4);
        q1ORKN(jArr4, jArr[0] ^ jArr[5], jArr2[0] ^ jArr2[5], jArr3, 5);
        q1ORKN(jArr4, jArr[1] ^ jArr[4], jArr2[1] ^ jArr2[4], jArr3, 5);
        q1ORKN(jArr4, jArr[2] ^ jArr[3], jArr2[2] ^ jArr2[3], jArr3, 5);
        q1ORKN(jArr4, jArr[0] ^ jArr[6], jArr2[0] ^ jArr2[6], jArr3, 6);
        q1ORKN(jArr4, jArr[1] ^ jArr[5], jArr2[1] ^ jArr2[5], jArr3, 6);
        q1ORKN(jArr4, jArr[2] ^ jArr[4], jArr2[2] ^ jArr2[4], jArr3, 6);
        q1ORKN(jArr4, jArr[0] ^ jArr[7], jArr2[0] ^ jArr2[7], jArr3, 7);
        q1ORKN(jArr4, jArr[1] ^ jArr[6], jArr2[1] ^ jArr2[6], jArr3, 7);
        q1ORKN(jArr4, jArr[2] ^ jArr[5], jArr2[2] ^ jArr2[5], jArr3, 7);
        q1ORKN(jArr4, jArr[3] ^ jArr[4], jArr2[3] ^ jArr2[4], jArr3, 7);
        q1ORKN(jArr4, jArr[0] ^ jArr[8], jArr2[0] ^ jArr2[8], jArr3, 8);
        q1ORKN(jArr4, jArr[1] ^ jArr[7], jArr2[1] ^ jArr2[7], jArr3, 8);
        q1ORKN(jArr4, jArr[2] ^ jArr[6], jArr2[2] ^ jArr2[6], jArr3, 8);
        q1ORKN(jArr4, jArr[3] ^ jArr[5], jArr2[3] ^ jArr2[5], jArr3, 8);
        q1ORKN(jArr4, jArr[1] ^ jArr[8], jArr2[1] ^ jArr2[8], jArr3, 9);
        q1ORKN(jArr4, jArr[2] ^ jArr[7], jArr2[2] ^ jArr2[7], jArr3, 9);
        q1ORKN(jArr4, jArr[3] ^ jArr[6], jArr2[3] ^ jArr2[6], jArr3, 9);
        q1ORKN(jArr4, jArr[4] ^ jArr[5], jArr2[4] ^ jArr2[5], jArr3, 9);
        q1ORKN(jArr4, jArr[2] ^ jArr[8], jArr2[2] ^ jArr2[8], jArr3, 10);
        q1ORKN(jArr4, jArr[3] ^ jArr[7], jArr2[3] ^ jArr2[7], jArr3, 10);
        q1ORKN(jArr4, jArr[4] ^ jArr[6], jArr2[4] ^ jArr2[6], jArr3, 10);
        q1ORKN(jArr4, jArr[3] ^ jArr[8], jArr2[3] ^ jArr2[8], jArr3, 11);
        q1ORKN(jArr4, jArr[4] ^ jArr[7], jArr2[4] ^ jArr2[7], jArr3, 11);
        q1ORKN(jArr4, jArr[5] ^ jArr[6], jArr2[5] ^ jArr2[6], jArr3, 11);
        q1ORKN(jArr4, jArr[4] ^ jArr[8], jArr2[4] ^ jArr2[8], jArr3, 12);
        q1ORKN(jArr4, jArr[5] ^ jArr[7], jArr2[5] ^ jArr2[7], jArr3, 12);
        q1ORKN(jArr4, jArr[5] ^ jArr[8], jArr2[5] ^ jArr2[8], jArr3, 13);
        q1ORKN(jArr4, jArr[6] ^ jArr[7], jArr2[6] ^ jArr2[7], jArr3, 13);
        q1ORKN(jArr4, jArr[6] ^ jArr[8], jArr2[6] ^ jArr2[8], jArr3, 14);
        q1ORKN(jArr4, jArr[7] ^ jArr[8], jArr2[7] ^ jArr2[8], jArr3, 15);
    }
}
