package p021ai.protectt.app.security.attestation.bouncycastle.math.raw;

import Fb.MY3jR;
import java.math.BigInteger;
import p021ai.protectt.app.security.attestation.bouncycastle.util.Pack;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Nat256 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f592M = 4294967295L;

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f592M) + (((long) iArr2[0]) & f592M);
        iArr3[0] = (int) j10;
        long j11 = (((long) iArr[1]) & f592M) + (((long) iArr2[1]) & f592M) + (j10 >>> 32);
        iArr3[1] = (int) j11;
        long j12 = (((long) iArr[2]) & f592M) + (((long) iArr2[2]) & f592M) + (j11 >>> 32);
        iArr3[2] = (int) j12;
        long j13 = (((long) iArr[3]) & f592M) + (((long) iArr2[3]) & f592M) + (j12 >>> 32);
        iArr3[3] = (int) j13;
        long j14 = (((long) iArr[4]) & f592M) + (((long) iArr2[4]) & f592M) + (j13 >>> 32);
        iArr3[4] = (int) j14;
        long j15 = (((long) iArr[5]) & f592M) + (((long) iArr2[5]) & f592M) + (j14 >>> 32);
        iArr3[5] = (int) j15;
        long j16 = (((long) iArr[6]) & f592M) + (((long) iArr2[6]) & f592M) + (j15 >>> 32);
        iArr3[6] = (int) j16;
        long j17 = (((long) iArr[7]) & f592M) + (((long) iArr2[7]) & f592M) + (j16 >>> 32);
        iArr3[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f592M) + (((long) iArr2[0]) & f592M) + (((long) iArr3[0]) & f592M);
        iArr3[0] = (int) j10;
        long j11 = (((long) iArr[1]) & f592M) + (((long) iArr2[1]) & f592M) + (((long) iArr3[1]) & f592M) + (j10 >>> 32);
        iArr3[1] = (int) j11;
        long j12 = (((long) iArr[2]) & f592M) + (((long) iArr2[2]) & f592M) + (((long) iArr3[2]) & f592M) + (j11 >>> 32);
        iArr3[2] = (int) j12;
        long j13 = (((long) iArr[3]) & f592M) + (((long) iArr2[3]) & f592M) + (((long) iArr3[3]) & f592M) + (j12 >>> 32);
        iArr3[3] = (int) j13;
        long j14 = (((long) iArr[4]) & f592M) + (((long) iArr2[4]) & f592M) + (((long) iArr3[4]) & f592M) + (j13 >>> 32);
        iArr3[4] = (int) j14;
        long j15 = (((long) iArr[5]) & f592M) + (((long) iArr2[5]) & f592M) + (((long) iArr3[5]) & f592M) + (j14 >>> 32);
        iArr3[5] = (int) j15;
        long j16 = (((long) iArr[6]) & f592M) + (((long) iArr2[6]) & f592M) + (((long) iArr3[6]) & f592M) + (j15 >>> 32);
        iArr3[6] = (int) j16;
        long j17 = (((long) iArr[7]) & f592M) + (((long) iArr2[7]) & f592M) + (((long) iArr3[7]) & f592M) + (j16 >>> 32);
        iArr3[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr[0]) & f592M) + (((long) iArr2[0]) & f592M);
        iArr2[0] = (int) j10;
        long j11 = (((long) iArr[1]) & f592M) + (((long) iArr2[1]) & f592M) + (j10 >>> 32);
        iArr2[1] = (int) j11;
        long j12 = (((long) iArr[2]) & f592M) + (((long) iArr2[2]) & f592M) + (j11 >>> 32);
        iArr2[2] = (int) j12;
        long j13 = (((long) iArr[3]) & f592M) + (((long) iArr2[3]) & f592M) + (j12 >>> 32);
        iArr2[3] = (int) j13;
        long j14 = (((long) iArr[4]) & f592M) + (((long) iArr2[4]) & f592M) + (j13 >>> 32);
        iArr2[4] = (int) j14;
        long j15 = (((long) iArr[5]) & f592M) + (((long) iArr2[5]) & f592M) + (j14 >>> 32);
        iArr2[5] = (int) j15;
        long j16 = (((long) iArr[6]) & f592M) + (((long) iArr2[6]) & f592M) + (j15 >>> 32);
        iArr2[6] = (int) j16;
        long j17 = (((long) iArr[7]) & f592M) + (f592M & ((long) iArr2[7])) + (j16 >>> 32);
        iArr2[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr[i10]) & f592M) + (((long) iArr2[i11]) & f592M);
        int i12 = (int) j10;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i10 + 1;
        int i14 = i11 + 1;
        long j11 = (((long) iArr[i13]) & f592M) + (((long) iArr2[i14]) & f592M) + (j10 >>> 32);
        int i15 = (int) j11;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i10 + 2;
        int i17 = i11 + 2;
        long j12 = (((long) iArr[i16]) & f592M) + (((long) iArr2[i17]) & f592M) + (j11 >>> 32);
        int i18 = (int) j12;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i10 + 3;
        int i20 = i11 + 3;
        long j13 = (((long) iArr[i19]) & f592M) + (((long) iArr2[i20]) & f592M) + (j12 >>> 32);
        int i21 = (int) j13;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        int i22 = i10 + 4;
        int i23 = i11 + 4;
        long j14 = (((long) iArr[i22]) & f592M) + (((long) iArr2[i23]) & f592M) + (j13 >>> 32);
        int i24 = (int) j14;
        iArr[i22] = i24;
        iArr2[i23] = i24;
        int i25 = i10 + 5;
        int i26 = i11 + 5;
        long j15 = (((long) iArr[i25]) & f592M) + (((long) iArr2[i26]) & f592M) + (j14 >>> 32);
        int i27 = (int) j15;
        iArr[i25] = i27;
        iArr2[i26] = i27;
        int i28 = i10 + 6;
        int i29 = i11 + 6;
        long j16 = (((long) iArr[i28]) & f592M) + (((long) iArr2[i29]) & f592M) + (j15 >>> 32);
        int i30 = (int) j16;
        iArr[i28] = i30;
        iArr2[i29] = i30;
        int i31 = i10 + 7;
        int i32 = i11 + 7;
        long j17 = (((long) iArr[i31]) & f592M) + (f592M & ((long) iArr2[i32])) + (j16 >>> 32);
        int i33 = (int) j17;
        iArr[i31] = i33;
        iArr2[i32] = i33;
        return (int) (j17 >>> 32);
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
        iArr2[7] = iArr[7];
    }

    public static void copy64(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static int[] create() {
        return new int[8];
    }

    public static long[] create64() {
        return new long[4];
    }

    public static int[] createExt() {
        return new int[16];
    }

    public static long[] createExt64() {
        return new long[8];
    }

    public static boolean diff(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        boolean zGte = gte(iArr, i10, iArr2, i11);
        if (zGte) {
            sub(iArr, i10, iArr2, i11, iArr3, i12);
            return zGte;
        }
        sub(iArr2, i11, iArr, i10, iArr3, i12);
        return zGte;
    }

    public static boolean eq(int[] iArr, int[] iArr2) {
        for (int i10 = 7; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static boolean eq64(long[] jArr, long[] jArr2) {
        for (int i10 = 3; i10 >= 0; i10--) {
            if (jArr[i10] != jArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new IllegalArgumentException();
        }
        int[] iArrCreate = create();
        for (int i10 = 0; i10 < 8; i10++) {
            iArrCreate[i10] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrCreate;
    }

    public static long[] fromBigInteger64(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new IllegalArgumentException();
        }
        long[] jArrCreate64 = create64();
        for (int i10 = 0; i10 < 4; i10++) {
            jArrCreate64[i10] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
        }
        return jArrCreate64;
    }

    public static int getBit(int[] iArr, int i10) {
        int i11;
        if (i10 == 0) {
            i11 = iArr[0];
        } else {
            if ((i10 & 255) != i10) {
                return 0;
            }
            i11 = iArr[i10 >>> 5] >>> (i10 & 31);
        }
        return i11 & 1;
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i10 = 7; i10 >= 0; i10--) {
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

    public static boolean isOne(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < 8; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isOne64(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < 4; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i10 = 0; i10 < 8; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero64(long[] jArr) {
        for (int i10 = 0; i10 < 4; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr2[0]) & f592M;
        long j11 = ((long) iArr2[1]) & f592M;
        long j12 = ((long) iArr2[2]) & f592M;
        long j13 = ((long) iArr2[3]) & f592M;
        long j14 = ((long) iArr2[4]) & f592M;
        long j15 = ((long) iArr2[5]) & f592M;
        long j16 = ((long) iArr2[6]) & f592M;
        long j17 = ((long) iArr2[7]) & f592M;
        long j18 = ((long) iArr[0]) & f592M;
        long j19 = j18 * j10;
        iArr3[0] = (int) j19;
        long j20 = (j18 * j11) + (j19 >>> 32);
        iArr3[1] = (int) j20;
        long j21 = (j18 * j12) + (j20 >>> 32);
        iArr3[2] = (int) j21;
        long j22 = (j18 * j13) + (j21 >>> 32);
        iArr3[3] = (int) j22;
        long j23 = (j18 * j14) + (j22 >>> 32);
        iArr3[4] = (int) j23;
        long j24 = (j18 * j15) + (j23 >>> 32);
        iArr3[5] = (int) j24;
        long j25 = (j18 * j16) + (j24 >>> 32);
        iArr3[6] = (int) j25;
        long j26 = (j18 * j17) + (j25 >>> 32);
        iArr3[7] = (int) j26;
        int i10 = (int) (j26 >>> 32);
        iArr3[8] = i10;
        int i11 = 1;
        for (int i12 = 8; i11 < i12; i12 = 8) {
            long j27 = ((long) iArr[i11]) & f592M;
            long j28 = j14;
            long j29 = (j27 * j10) + (((long) iArr3[i11]) & f592M);
            iArr3[i11] = (int) j29;
            int i13 = i11 + 1;
            long j30 = (j27 * j11) + (((long) iArr3[i13]) & f592M) + (j29 >>> 32);
            iArr3[i13] = (int) j30;
            int i14 = i11 + 2;
            long j31 = (j27 * j12) + (((long) iArr3[i14]) & f592M) + (j30 >>> 32);
            iArr3[i14] = (int) j31;
            int i15 = i11 + 3;
            long j32 = (j27 * j13) + (((long) iArr3[i15]) & f592M) + (j31 >>> 32);
            iArr3[i15] = (int) j32;
            int i16 = i11 + 4;
            long j33 = (j27 * j28) + (((long) iArr3[i16]) & f592M) + (j32 >>> 32);
            iArr3[i16] = (int) j33;
            int i17 = i11 + 5;
            long j34 = (j27 * j15) + (((long) iArr3[i17]) & f592M) + (j33 >>> 32);
            iArr3[i17] = (int) j34;
            int i18 = i11 + 6;
            long j35 = (j27 * j16) + (((long) iArr3[i18]) & f592M) + (j34 >>> 32);
            iArr3[i18] = (int) j35;
            long j36 = j35 >>> 32;
            int i19 = i11 + 7;
            long j37 = (j27 * j17) + (((long) iArr3[i19]) & f592M) + j36;
            iArr3[i19] = (int) j37;
            iArr3[i11 + 8] = (int) (j37 >>> 32);
            i11 = i13;
            j14 = j28;
        }
    }

    public static void mul128(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr[0]) & f592M;
        long j11 = ((long) iArr[1]) & f592M;
        long j12 = ((long) iArr[2]) & f592M;
        long j13 = ((long) iArr[3]) & f592M;
        long j14 = ((long) iArr[4]) & f592M;
        long j15 = ((long) iArr[5]) & f592M;
        long j16 = ((long) iArr[6]) & f592M;
        long j17 = ((long) iArr[7]) & f592M;
        long j18 = ((long) iArr2[0]) & f592M;
        long j19 = j18 * j10;
        iArr3[0] = (int) j19;
        long j20 = (j18 * j11) + (j19 >>> 32);
        iArr3[1] = (int) j20;
        long j21 = (j18 * j12) + (j20 >>> 32);
        iArr3[2] = (int) j21;
        long j22 = (j18 * j13) + (j21 >>> 32);
        iArr3[3] = (int) j22;
        long j23 = (j18 * j14) + (j22 >>> 32);
        iArr3[4] = (int) j23;
        long j24 = (j18 * j15) + (j23 >>> 32);
        iArr3[5] = (int) j24;
        long j25 = (j18 * j16) + (j24 >>> 32);
        iArr3[6] = (int) j25;
        long j26 = (j18 * j17) + (j25 >>> 32);
        iArr3[7] = (int) j26;
        iArr3[8] = (int) (j26 >>> 32);
        int i10 = 1;
        for (int i11 = 4; i10 < i11; i11 = 4) {
            long j27 = ((long) iArr2[i10]) & f592M;
            long j28 = j14;
            long j29 = (j27 * j10) + (((long) iArr3[i10]) & f592M);
            iArr3[i10] = (int) j29;
            int i12 = i10 + 1;
            long j30 = (j27 * j11) + (((long) iArr3[i12]) & f592M) + (j29 >>> 32);
            iArr3[i12] = (int) j30;
            int i13 = i10 + 2;
            long j31 = (j27 * j12) + (((long) iArr3[i13]) & f592M) + (j30 >>> 32);
            iArr3[i13] = (int) j31;
            int i14 = i10 + 3;
            long j32 = (j27 * j13) + (((long) iArr3[i14]) & f592M) + (j31 >>> 32);
            iArr3[i14] = (int) j32;
            int i15 = i10 + 4;
            long j33 = (j27 * j28) + (((long) iArr3[i15]) & f592M) + (j32 >>> 32);
            iArr3[i15] = (int) j33;
            int i16 = i10 + 5;
            long j34 = (j27 * j15) + (((long) iArr3[i16]) & f592M) + (j33 >>> 32);
            iArr3[i16] = (int) j34;
            int i17 = i10 + 6;
            long j35 = (j27 * j16) + (((long) iArr3[i17]) & f592M) + (j34 >>> 32);
            iArr3[i17] = (int) j35;
            long j36 = j35 >>> 32;
            int i18 = i10 + 7;
            long j37 = (j27 * j17) + (((long) iArr3[i18]) & f592M) + j36;
            iArr3[i18] = (int) j37;
            iArr3[i10 + 8] = (int) (j37 >>> 32);
            i10 = i12;
            j14 = j28;
        }
    }

    public static long mul33Add(int i10, int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3, int i13) {
        long j10 = ((long) i10) & f592M;
        long j11 = ((long) iArr[i11]) & f592M;
        long j12 = (j10 * j11) + (((long) iArr2[i12]) & f592M);
        iArr3[i13] = (int) j12;
        long j13 = ((long) iArr[i11 + 1]) & f592M;
        long j14 = (j10 * j13) + j11 + (((long) iArr2[i12 + 1]) & f592M) + (j12 >>> 32);
        iArr3[i13 + 1] = (int) j14;
        long j15 = ((long) iArr[i11 + 2]) & f592M;
        long j16 = (j10 * j15) + j13 + (((long) iArr2[i12 + 2]) & f592M) + (j14 >>> 32);
        iArr3[i13 + 2] = (int) j16;
        long j17 = ((long) iArr[i11 + 3]) & f592M;
        long j18 = (j10 * j17) + j15 + (((long) iArr2[i12 + 3]) & f592M) + (j16 >>> 32);
        iArr3[i13 + 3] = (int) j18;
        long j19 = ((long) iArr[i11 + 4]) & f592M;
        long j20 = (j10 * j19) + j17 + (((long) iArr2[i12 + 4]) & f592M) + (j18 >>> 32);
        iArr3[i13 + 4] = (int) j20;
        long j21 = ((long) iArr[i11 + 5]) & f592M;
        long j22 = (j10 * j21) + j19 + (((long) iArr2[i12 + 5]) & f592M) + (j20 >>> 32);
        iArr3[i13 + 5] = (int) j22;
        long j23 = ((long) iArr[i11 + 6]) & f592M;
        long j24 = (j10 * j23) + j21 + (((long) iArr2[i12 + 6]) & f592M) + (j22 >>> 32);
        iArr3[i13 + 6] = (int) j24;
        long j25 = ((long) iArr[i11 + 7]) & f592M;
        long j26 = (j10 * j25) + j23 + (f592M & ((long) iArr2[i12 + 7])) + (j24 >>> 32);
        iArr3[i13 + 7] = (int) j26;
        return (j26 >>> 32) + j25;
    }

    public static int mul33DWordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f592M;
        long j12 = j10 & f592M;
        long j13 = (j11 * j12) + (((long) iArr[i11]) & f592M);
        iArr[i11] = (int) j13;
        long j14 = j10 >>> 32;
        long j15 = (j11 * j14) + j12;
        int i12 = i11 + 1;
        long j16 = j15 + (((long) iArr[i12]) & f592M) + (j13 >>> 32);
        iArr[i12] = (int) j16;
        int i13 = i11 + 2;
        long j17 = j14 + (((long) iArr[i13]) & f592M) + (j16 >>> 32);
        iArr[i13] = (int) j17;
        int i14 = i11 + 3;
        long j18 = (j17 >>> 32) + (((long) iArr[i14]) & f592M);
        iArr[i14] = (int) j18;
        if ((j18 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(8, iArr, i11, 4);
    }

    public static int mul33WordAdd(int i10, int i11, int[] iArr, int i12) {
        long j10 = ((long) i10) & f592M;
        long j11 = ((long) i11) & f592M;
        long j12 = (j10 * j11) + (((long) iArr[i12]) & f592M);
        iArr[i12] = (int) j12;
        int i13 = i12 + 1;
        long j13 = j11 + (((long) iArr[i13]) & f592M) + (j12 >>> 32);
        iArr[i13] = (int) j13;
        int i14 = i12 + 2;
        long j14 = (j13 >>> 32) + (((long) iArr[i14]) & f592M);
        iArr[i14] = (int) j14;
        if ((j14 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(8, iArr, i12, 3);
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr2[0]) & f592M;
        long j11 = ((long) iArr2[1]) & f592M;
        long j12 = ((long) iArr2[2]) & f592M;
        long j13 = ((long) iArr2[3]) & f592M;
        long j14 = ((long) iArr2[4]) & f592M;
        long j15 = ((long) iArr2[5]) & f592M;
        long j16 = ((long) iArr2[6]) & f592M;
        long j17 = ((long) iArr2[7]) & f592M;
        long j18 = 0;
        int i10 = 0;
        while (i10 < 8) {
            long j19 = ((long) iArr[i10]) & f592M;
            long j20 = (j19 * j10) + (((long) iArr3[i10]) & f592M);
            int i11 = i10;
            iArr3[i11] = (int) j20;
            int i12 = i11 + 1;
            long j21 = (j19 * j11) + (((long) iArr3[i12]) & f592M) + (j20 >>> 32);
            iArr3[i12] = (int) j21;
            int i13 = i11 + 2;
            long j22 = (j19 * j12) + (((long) iArr3[i13]) & f592M) + (j21 >>> 32);
            iArr3[i13] = (int) j22;
            int i14 = i11 + 3;
            long j23 = (j19 * j13) + (((long) iArr3[i14]) & f592M) + (j22 >>> 32);
            iArr3[i14] = (int) j23;
            int i15 = i11 + 4;
            long j24 = (j19 * j14) + (((long) iArr3[i15]) & f592M) + (j23 >>> 32);
            iArr3[i15] = (int) j24;
            int i16 = i11 + 5;
            long j25 = (j19 * j15) + (((long) iArr3[i16]) & f592M) + (j24 >>> 32);
            iArr3[i16] = (int) j25;
            int i17 = i11 + 6;
            long j26 = (j19 * j16) + (((long) iArr3[i17]) & f592M) + (j25 >>> 32);
            iArr3[i17] = (int) j26;
            int i18 = i11 + 7;
            long j27 = (j19 * j17) + (((long) iArr3[i18]) & f592M) + (j26 >>> 32);
            iArr3[i18] = (int) j27;
            int i19 = i11 + 8;
            long j28 = (j27 >>> 32) + (((long) iArr3[i19]) & f592M) + j18;
            iArr3[i19] = (int) j28;
            j18 = j28 >>> 32;
            i10 = i12;
        }
        return (int) j18;
    }

    public static int mulByWord(int i10, int[] iArr) {
        long j10 = ((long) i10) & f592M;
        long j11 = (((long) iArr[0]) & f592M) * j10;
        iArr[0] = (int) j11;
        long j12 = ((((long) iArr[1]) & f592M) * j10) + (j11 >>> 32);
        iArr[1] = (int) j12;
        long j13 = ((((long) iArr[2]) & f592M) * j10) + (j12 >>> 32);
        iArr[2] = (int) j13;
        long j14 = ((((long) iArr[3]) & f592M) * j10) + (j13 >>> 32);
        iArr[3] = (int) j14;
        long j15 = ((((long) iArr[4]) & f592M) * j10) + (j14 >>> 32);
        iArr[4] = (int) j15;
        long j16 = ((((long) iArr[5]) & f592M) * j10) + (j15 >>> 32);
        iArr[5] = (int) j16;
        long j17 = ((((long) iArr[6]) & f592M) * j10) + (j16 >>> 32);
        iArr[6] = (int) j17;
        long j18 = (j10 * (f592M & ((long) iArr[7]))) + (j17 >>> 32);
        iArr[7] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int mulByWordAddTo(int i10, int[] iArr, int[] iArr2) {
        long j10 = ((long) i10) & f592M;
        long j11 = ((((long) iArr2[0]) & f592M) * j10) + (((long) iArr[0]) & f592M);
        iArr2[0] = (int) j11;
        long j12 = ((((long) iArr2[1]) & f592M) * j10) + (((long) iArr[1]) & f592M) + (j11 >>> 32);
        iArr2[1] = (int) j12;
        long j13 = ((((long) iArr2[2]) & f592M) * j10) + (((long) iArr[2]) & f592M) + (j12 >>> 32);
        iArr2[2] = (int) j13;
        long j14 = ((((long) iArr2[3]) & f592M) * j10) + (((long) iArr[3]) & f592M) + (j13 >>> 32);
        iArr2[3] = (int) j14;
        long j15 = ((((long) iArr2[4]) & f592M) * j10) + (((long) iArr[4]) & f592M) + (j14 >>> 32);
        iArr2[4] = (int) j15;
        long j16 = ((((long) iArr2[5]) & f592M) * j10) + (((long) iArr[5]) & f592M) + (j15 >>> 32);
        iArr2[5] = (int) j16;
        long j17 = ((((long) iArr2[6]) & f592M) * j10) + (((long) iArr[6]) & f592M) + (j16 >>> 32);
        iArr2[6] = (int) j17;
        long j18 = (j10 * (((long) iArr2[7]) & f592M)) + (f592M & ((long) iArr[7])) + (j17 >>> 32);
        iArr2[7] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int mulWord(int i10, int[] iArr, int[] iArr2, int i11) {
        long j10 = ((long) i10) & f592M;
        long j11 = 0;
        int i12 = 0;
        do {
            long j12 = ((((long) iArr[i12]) & f592M) * j10) + j11;
            iArr2[i11 + i12] = (int) j12;
            j11 = j12 >>> 32;
            i12++;
        } while (i12 < 8);
        return (int) j11;
    }

    public static int mulWordAddTo(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        long j10 = ((long) i10) & f592M;
        long j11 = ((((long) iArr[i11]) & f592M) * j10) + (((long) iArr2[i12]) & f592M);
        iArr2[i12] = (int) j11;
        int i13 = i12 + 1;
        long j12 = ((((long) iArr[i11 + 1]) & f592M) * j10) + (((long) iArr2[i13]) & f592M) + (j11 >>> 32);
        iArr2[i13] = (int) j12;
        int i14 = i12 + 2;
        long j13 = ((((long) iArr[i11 + 2]) & f592M) * j10) + (((long) iArr2[i14]) & f592M) + (j12 >>> 32);
        iArr2[i14] = (int) j13;
        int i15 = i12 + 3;
        long j14 = ((((long) iArr[i11 + 3]) & f592M) * j10) + (((long) iArr2[i15]) & f592M) + (j13 >>> 32);
        iArr2[i15] = (int) j14;
        int i16 = i12 + 4;
        long j15 = ((((long) iArr[i11 + 4]) & f592M) * j10) + (((long) iArr2[i16]) & f592M) + (j14 >>> 32);
        iArr2[i16] = (int) j15;
        int i17 = i12 + 5;
        long j16 = ((((long) iArr[i11 + 5]) & f592M) * j10) + (((long) iArr2[i17]) & f592M) + (j15 >>> 32);
        iArr2[i17] = (int) j16;
        int i18 = i12 + 6;
        long j17 = ((((long) iArr[i11 + 6]) & f592M) * j10) + (((long) iArr2[i18]) & f592M) + (j16 >>> 32);
        iArr2[i18] = (int) j17;
        int i19 = i12 + 7;
        long j18 = (j10 * (((long) iArr[i11 + 7]) & f592M)) + (((long) iArr2[i19]) & f592M) + (j17 >>> 32);
        iArr2[i19] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int mulWordDwordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f592M;
        long j12 = ((j10 & f592M) * j11) + (((long) iArr[i11]) & f592M);
        iArr[i11] = (int) j12;
        long j13 = j11 * (j10 >>> 32);
        int i12 = i11 + 1;
        long j14 = j13 + (((long) iArr[i12]) & f592M) + (j12 >>> 32);
        iArr[i12] = (int) j14;
        long j15 = j14 >>> 32;
        int i13 = i11 + 2;
        long j16 = j15 + (((long) iArr[i13]) & f592M);
        iArr[i13] = (int) j16;
        if ((j16 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(8, iArr, i11, 3);
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[0]) & f592M;
        int i10 = 16;
        int i11 = 0;
        int i12 = 7;
        while (true) {
            int i13 = i12 - 1;
            long j11 = ((long) iArr[i12]) & f592M;
            long j12 = j11 * j11;
            iArr2[i10 - 1] = (i11 << 31) | ((int) (j12 >>> 33));
            i10 -= 2;
            iArr2[i10] = (int) (j12 >>> 1);
            i11 = (int) j12;
            if (i13 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i11 << 31)) & f592M);
                iArr2[0] = (int) j13;
                int i14 = ((int) (j13 >>> 32)) & 1;
                long j15 = ((long) iArr[1]) & f592M;
                long j16 = ((long) iArr2[2]) & f592M;
                long j17 = (j15 * j10) + j14;
                int i15 = (int) j17;
                iArr2[1] = i14 | (i15 << 1);
                long j18 = ((long) iArr[2]) & f592M;
                long j19 = ((long) iArr2[3]) & f592M;
                long j20 = ((long) iArr2[4]) & f592M;
                long j21 = (j18 * j10) + j16 + (j17 >>> 32);
                int i16 = (int) j21;
                iArr2[2] = (i16 << 1) | (i15 >>> 31);
                long jEszJ2B0a = MY3jR.eszJ2B0a(j18, j15, j21 >>> 32, j19);
                long j22 = j20 + (jEszJ2B0a >>> 32);
                long j23 = jEszJ2B0a & f592M;
                long j24 = ((long) iArr[3]) & f592M;
                long j25 = (((long) iArr2[5]) & f592M) + (j22 >>> 32);
                long j26 = j22 & f592M;
                long j27 = (((long) iArr2[6]) & f592M) + (j25 >>> 32);
                long j28 = j25 & f592M;
                long j29 = (j24 * j10) + j23;
                int i17 = (int) j29;
                iArr2[3] = (i16 >>> 31) | (i17 << 1);
                int i18 = i17 >>> 31;
                long jEszJ2B0a2 = MY3jR.eszJ2B0a(j24, j15, j29 >>> 32, j26);
                long jEszJ2B0a3 = MY3jR.eszJ2B0a(j24, j18, jEszJ2B0a2 >>> 32, j28);
                long j30 = jEszJ2B0a2 & f592M;
                long j31 = j27 + (jEszJ2B0a3 >>> 32);
                long j32 = jEszJ2B0a3 & f592M;
                long j33 = ((long) iArr[4]) & f592M;
                long j34 = (((long) iArr2[7]) & f592M) + (j31 >>> 32);
                long j35 = j31 & f592M;
                long j36 = (((long) iArr2[8]) & f592M) + (j34 >>> 32);
                long j37 = j34 & f592M;
                long j38 = (j33 * j10) + j30;
                int i19 = (int) j38;
                iArr2[4] = i18 | (i19 << 1);
                long jEszJ2B0a4 = MY3jR.eszJ2B0a(j33, j15, j38 >>> 32, j32);
                long jEszJ2B0a5 = MY3jR.eszJ2B0a(j33, j18, jEszJ2B0a4 >>> 32, j35);
                long j39 = jEszJ2B0a4 & f592M;
                long jEszJ2B0a6 = MY3jR.eszJ2B0a(j33, j24, jEszJ2B0a5 >>> 32, j37);
                long j40 = jEszJ2B0a5 & f592M;
                long j41 = j36 + (jEszJ2B0a6 >>> 32);
                long j42 = jEszJ2B0a6 & f592M;
                long j43 = ((long) iArr[5]) & f592M;
                long j44 = (((long) iArr2[9]) & f592M) + (j41 >>> 32);
                long j45 = j41 & f592M;
                long j46 = (((long) iArr2[10]) & f592M) + (j44 >>> 32);
                long j47 = j44 & f592M;
                long j48 = (j43 * j10) + j39;
                int i20 = (int) j48;
                iArr2[5] = (i19 >>> 31) | (i20 << 1);
                int i21 = i20 >>> 31;
                long jEszJ2B0a7 = MY3jR.eszJ2B0a(j43, j15, j48 >>> 32, j40);
                long jEszJ2B0a8 = MY3jR.eszJ2B0a(j43, j18, jEszJ2B0a7 >>> 32, j42);
                long j49 = jEszJ2B0a7 & f592M;
                long jEszJ2B0a9 = MY3jR.eszJ2B0a(j43, j24, jEszJ2B0a8 >>> 32, j45);
                long j50 = jEszJ2B0a8 & f592M;
                long jEszJ2B0a10 = MY3jR.eszJ2B0a(j43, j33, jEszJ2B0a9 >>> 32, j47);
                long j51 = jEszJ2B0a9 & f592M;
                long j52 = j46 + (jEszJ2B0a10 >>> 32);
                long j53 = jEszJ2B0a10 & f592M;
                long j54 = ((long) iArr[6]) & f592M;
                long j55 = (((long) iArr2[11]) & f592M) + (j52 >>> 32);
                long j56 = j52 & f592M;
                long j57 = (((long) iArr2[12]) & f592M) + (j55 >>> 32);
                long j58 = j55 & f592M;
                long j59 = (j54 * j10) + j49;
                int i22 = (int) j59;
                iArr2[6] = i21 | (i22 << 1);
                int i23 = i22 >>> 31;
                long jEszJ2B0a11 = MY3jR.eszJ2B0a(j54, j15, j59 >>> 32, j50);
                long jEszJ2B0a12 = MY3jR.eszJ2B0a(j54, j18, jEszJ2B0a11 >>> 32, j51);
                long j60 = jEszJ2B0a11 & f592M;
                long jEszJ2B0a13 = MY3jR.eszJ2B0a(j54, j24, jEszJ2B0a12 >>> 32, j53);
                long j61 = jEszJ2B0a12 & f592M;
                long jEszJ2B0a14 = MY3jR.eszJ2B0a(j54, j33, jEszJ2B0a13 >>> 32, j56);
                long j62 = jEszJ2B0a13 & f592M;
                long jEszJ2B0a15 = MY3jR.eszJ2B0a(j54, j43, jEszJ2B0a14 >>> 32, j58);
                long j63 = jEszJ2B0a14 & f592M;
                long j64 = j57 + (jEszJ2B0a15 >>> 32);
                long j65 = jEszJ2B0a15 & f592M;
                long j66 = ((long) iArr[7]) & f592M;
                long j67 = (((long) iArr2[13]) & f592M) + (j64 >>> 32);
                long j68 = j64 & f592M;
                long j69 = (((long) iArr2[14]) & f592M) + (j67 >>> 32);
                long j70 = j67 & f592M;
                long j71 = (j66 * j10) + j60;
                int i24 = (int) j71;
                iArr2[7] = (i24 << 1) | i23;
                int i25 = i24 >>> 31;
                long jEszJ2B0a16 = MY3jR.eszJ2B0a(j66, j15, j71 >>> 32, j61);
                long jEszJ2B0a17 = MY3jR.eszJ2B0a(j66, j18, jEszJ2B0a16 >>> 32, j62);
                long jEszJ2B0a18 = MY3jR.eszJ2B0a(j66, j24, jEszJ2B0a17 >>> 32, j63);
                long jEszJ2B0a19 = MY3jR.eszJ2B0a(j66, j33, jEszJ2B0a18 >>> 32, j65);
                long jEszJ2B0a20 = MY3jR.eszJ2B0a(j66, j43, jEszJ2B0a19 >>> 32, j68);
                long jEszJ2B0a21 = MY3jR.eszJ2B0a(j66, j54, jEszJ2B0a20 >>> 32, j70);
                long j72 = j69 + (jEszJ2B0a21 >>> 32);
                int i26 = (int) jEszJ2B0a16;
                iArr2[8] = (i26 << 1) | i25;
                int i27 = (int) jEszJ2B0a17;
                iArr2[9] = (i26 >>> 31) | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = (int) jEszJ2B0a18;
                iArr2[10] = i28 | (i29 << 1);
                int i30 = i29 >>> 31;
                int i31 = (int) jEszJ2B0a19;
                iArr2[11] = i30 | (i31 << 1);
                int i32 = i31 >>> 31;
                int i33 = (int) jEszJ2B0a20;
                iArr2[12] = i32 | (i33 << 1);
                int i34 = i33 >>> 31;
                int i35 = (int) jEszJ2B0a21;
                iArr2[13] = i34 | (i35 << 1);
                int i36 = i35 >>> 31;
                int i37 = (int) j72;
                iArr2[14] = i36 | (i37 << 1);
                iArr2[15] = ((iArr2[15] + ((int) (j72 >>> 32))) << 1) | (i37 >>> 31);
                return;
            }
            i12 = i13;
        }
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f592M) - (((long) iArr2[0]) & f592M);
        iArr3[0] = (int) j10;
        long j11 = ((((long) iArr[1]) & f592M) - (((long) iArr2[1]) & f592M)) + (j10 >> 32);
        iArr3[1] = (int) j11;
        long j12 = ((((long) iArr[2]) & f592M) - (((long) iArr2[2]) & f592M)) + (j11 >> 32);
        iArr3[2] = (int) j12;
        long j13 = ((((long) iArr[3]) & f592M) - (((long) iArr2[3]) & f592M)) + (j12 >> 32);
        iArr3[3] = (int) j13;
        long j14 = ((((long) iArr[4]) & f592M) - (((long) iArr2[4]) & f592M)) + (j13 >> 32);
        iArr3[4] = (int) j14;
        long j15 = ((((long) iArr[5]) & f592M) - (((long) iArr2[5]) & f592M)) + (j14 >> 32);
        iArr3[5] = (int) j15;
        long j16 = ((((long) iArr[6]) & f592M) - (((long) iArr2[6]) & f592M)) + (j15 >> 32);
        iArr3[6] = (int) j16;
        long j17 = ((((long) iArr[7]) & f592M) - (((long) iArr2[7]) & f592M)) + (j16 >> 32);
        iArr3[7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((((long) iArr3[0]) & f592M) - (((long) iArr[0]) & f592M)) - (((long) iArr2[0]) & f592M);
        iArr3[0] = (int) j10;
        long j11 = (((((long) iArr3[1]) & f592M) - (((long) iArr[1]) & f592M)) - (((long) iArr2[1]) & f592M)) + (j10 >> 32);
        iArr3[1] = (int) j11;
        long j12 = (((((long) iArr3[2]) & f592M) - (((long) iArr[2]) & f592M)) - (((long) iArr2[2]) & f592M)) + (j11 >> 32);
        iArr3[2] = (int) j12;
        long j13 = (((((long) iArr3[3]) & f592M) - (((long) iArr[3]) & f592M)) - (((long) iArr2[3]) & f592M)) + (j12 >> 32);
        iArr3[3] = (int) j13;
        long j14 = (((((long) iArr3[4]) & f592M) - (((long) iArr[4]) & f592M)) - (((long) iArr2[4]) & f592M)) + (j13 >> 32);
        iArr3[4] = (int) j14;
        long j15 = (((((long) iArr3[5]) & f592M) - (((long) iArr[5]) & f592M)) - (((long) iArr2[5]) & f592M)) + (j14 >> 32);
        iArr3[5] = (int) j15;
        long j16 = (((((long) iArr3[6]) & f592M) - (((long) iArr[6]) & f592M)) - (((long) iArr2[6]) & f592M)) + (j15 >> 32);
        iArr3[6] = (int) j16;
        long j17 = (((((long) iArr3[7]) & f592M) - (((long) iArr[7]) & f592M)) - (((long) iArr2[7]) & f592M)) + (j16 >> 32);
        iArr3[7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr2[0]) & f592M) - (((long) iArr[0]) & f592M);
        iArr2[0] = (int) j10;
        long j11 = ((((long) iArr2[1]) & f592M) - (((long) iArr[1]) & f592M)) + (j10 >> 32);
        iArr2[1] = (int) j11;
        long j12 = ((((long) iArr2[2]) & f592M) - (((long) iArr[2]) & f592M)) + (j11 >> 32);
        iArr2[2] = (int) j12;
        long j13 = ((((long) iArr2[3]) & f592M) - (((long) iArr[3]) & f592M)) + (j12 >> 32);
        iArr2[3] = (int) j13;
        long j14 = ((((long) iArr2[4]) & f592M) - (((long) iArr[4]) & f592M)) + (j13 >> 32);
        iArr2[4] = (int) j14;
        long j15 = ((((long) iArr2[5]) & f592M) - (((long) iArr[5]) & f592M)) + (j14 >> 32);
        iArr2[5] = (int) j15;
        long j16 = ((((long) iArr2[6]) & f592M) - (((long) iArr[6]) & f592M)) + (j15 >> 32);
        iArr2[6] = (int) j16;
        long j17 = ((((long) iArr2[7]) & f592M) - (f592M & ((long) iArr[7]))) + (j16 >> 32);
        iArr2[7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i10 = 0; i10 < 8; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                Pack.intToBigEndian(i11, bArr, (7 - i10) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger toBigInteger64(long[] jArr) {
        byte[] bArr = new byte[32];
        for (int i10 = 0; i10 < 4; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                Pack.longToBigEndian(j10, bArr, (3 - i10) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void zero(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        iArr[6] = 0;
        iArr[7] = 0;
    }

    public static boolean gte(int[] iArr, int i10, int[] iArr2, int i11) {
        for (int i12 = 7; i12 >= 0; i12--) {
            int i13 = iArr[i10 + i12] ^ Integer.MIN_VALUE;
            int i14 = Integer.MIN_VALUE ^ iArr2[i11 + i12];
            if (i13 < i14) {
                return false;
            }
            if (i13 > i14) {
                return true;
            }
        }
        return true;
    }

    public static void copy64(long[] jArr, int i10, long[] jArr2, int i11) {
        jArr2[i11] = jArr[i10];
        jArr2[i11 + 1] = jArr[i10 + 1];
        jArr2[i11 + 2] = jArr[i10 + 2];
        jArr2[i11 + 3] = jArr[i10 + 3];
    }

    public static void copy(int[] iArr, int i10, int[] iArr2, int i11) {
        iArr2[i11] = iArr[i10];
        iArr2[i11 + 1] = iArr[i10 + 1];
        iArr2[i11 + 2] = iArr[i10 + 2];
        iArr2[i11 + 3] = iArr[i10 + 3];
        iArr2[i11 + 4] = iArr[i10 + 4];
        iArr2[i11 + 5] = iArr[i10 + 5];
        iArr2[i11 + 6] = iArr[i10 + 6];
        iArr2[i11 + 7] = iArr[i10 + 7];
    }

    public static int add(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f592M) + (((long) iArr2[i11]) & f592M);
        iArr3[i12] = (int) j10;
        long j11 = (((long) iArr[i10 + 1]) & f592M) + (((long) iArr2[i11 + 1]) & f592M) + (j10 >>> 32);
        iArr3[i12 + 1] = (int) j11;
        long j12 = (((long) iArr[i10 + 2]) & f592M) + (((long) iArr2[i11 + 2]) & f592M) + (j11 >>> 32);
        iArr3[i12 + 2] = (int) j12;
        long j13 = (((long) iArr[i10 + 3]) & f592M) + (((long) iArr2[i11 + 3]) & f592M) + (j12 >>> 32);
        iArr3[i12 + 3] = (int) j13;
        long j14 = (((long) iArr[i10 + 4]) & f592M) + (((long) iArr2[i11 + 4]) & f592M) + (j13 >>> 32);
        iArr3[i12 + 4] = (int) j14;
        long j15 = (((long) iArr[i10 + 5]) & f592M) + (((long) iArr2[i11 + 5]) & f592M) + (j14 >>> 32);
        iArr3[i12 + 5] = (int) j15;
        long j16 = (((long) iArr[i10 + 6]) & f592M) + (((long) iArr2[i11 + 6]) & f592M) + (j15 >>> 32);
        iArr3[i12 + 6] = (int) j16;
        long j17 = (((long) iArr[i10 + 7]) & f592M) + (((long) iArr2[i11 + 7]) & f592M) + (j16 >>> 32);
        iArr3[i12 + 7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addBothTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f592M) + (((long) iArr2[i11]) & f592M) + (((long) iArr3[i12]) & f592M);
        iArr3[i12] = (int) j10;
        int i13 = i12 + 1;
        long j11 = (((long) iArr[i10 + 1]) & f592M) + (((long) iArr2[i11 + 1]) & f592M) + (((long) iArr3[i13]) & f592M) + (j10 >>> 32);
        iArr3[i13] = (int) j11;
        int i14 = i12 + 2;
        long j12 = (((long) iArr[i10 + 2]) & f592M) + (((long) iArr2[i11 + 2]) & f592M) + (((long) iArr3[i14]) & f592M) + (j11 >>> 32);
        iArr3[i14] = (int) j12;
        int i15 = i12 + 3;
        long j13 = (((long) iArr[i10 + 3]) & f592M) + (((long) iArr2[i11 + 3]) & f592M) + (((long) iArr3[i15]) & f592M) + (j12 >>> 32);
        iArr3[i15] = (int) j13;
        int i16 = i12 + 4;
        long j14 = (((long) iArr[i10 + 4]) & f592M) + (((long) iArr2[i11 + 4]) & f592M) + (((long) iArr3[i16]) & f592M) + (j13 >>> 32);
        iArr3[i16] = (int) j14;
        int i17 = i12 + 5;
        long j15 = (((long) iArr[i10 + 5]) & f592M) + (((long) iArr2[i11 + 5]) & f592M) + (((long) iArr3[i17]) & f592M) + (j14 >>> 32);
        iArr3[i17] = (int) j15;
        int i18 = i12 + 6;
        long j16 = (((long) iArr[i10 + 6]) & f592M) + (((long) iArr2[i11 + 6]) & f592M) + (((long) iArr3[i18]) & f592M) + (j15 >>> 32);
        iArr3[i18] = (int) j16;
        int i19 = i12 + 7;
        long j17 = (((long) iArr[i10 + 7]) & f592M) + (((long) iArr2[i11 + 7]) & f592M) + (((long) iArr3[i19]) & f592M) + (j16 >>> 32);
        iArr3[i19] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2, int i10) {
        long j10 = (((long) iArr[0]) & f592M) + (((long) iArr2[0]) & f592M) + (((long) i10) & f592M);
        iArr2[0] = (int) j10;
        long j11 = (((long) iArr[1]) & f592M) + (((long) iArr2[1]) & f592M) + (j10 >>> 32);
        iArr2[1] = (int) j11;
        long j12 = (((long) iArr[2]) & f592M) + (((long) iArr2[2]) & f592M) + (j11 >>> 32);
        iArr2[2] = (int) j12;
        long j13 = (((long) iArr[3]) & f592M) + (((long) iArr2[3]) & f592M) + (j12 >>> 32);
        iArr2[3] = (int) j13;
        long j14 = (((long) iArr[4]) & f592M) + (((long) iArr2[4]) & f592M) + (j13 >>> 32);
        iArr2[4] = (int) j14;
        long j15 = (((long) iArr[5]) & f592M) + (((long) iArr2[5]) & f592M) + (j14 >>> 32);
        iArr2[5] = (int) j15;
        long j16 = (((long) iArr[6]) & f592M) + (((long) iArr2[6]) & f592M) + (j15 >>> 32);
        iArr2[6] = (int) j16;
        long j17 = (((long) iArr[7]) & f592M) + (f592M & ((long) iArr2[7])) + (j16 >>> 32);
        iArr2[7] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int sub(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f592M) - (((long) iArr2[i11]) & f592M);
        iArr3[i12] = (int) j10;
        long j11 = ((((long) iArr[i10 + 1]) & f592M) - (((long) iArr2[i11 + 1]) & f592M)) + (j10 >> 32);
        iArr3[i12 + 1] = (int) j11;
        long j12 = ((((long) iArr[i10 + 2]) & f592M) - (((long) iArr2[i11 + 2]) & f592M)) + (j11 >> 32);
        iArr3[i12 + 2] = (int) j12;
        long j13 = ((((long) iArr[i10 + 3]) & f592M) - (((long) iArr2[i11 + 3]) & f592M)) + (j12 >> 32);
        iArr3[i12 + 3] = (int) j13;
        long j14 = ((((long) iArr[i10 + 4]) & f592M) - (((long) iArr2[i11 + 4]) & f592M)) + (j13 >> 32);
        iArr3[i12 + 4] = (int) j14;
        long j15 = ((((long) iArr[i10 + 5]) & f592M) - (((long) iArr2[i11 + 5]) & f592M)) + (j14 >> 32);
        iArr3[i12 + 5] = (int) j15;
        long j16 = ((((long) iArr[i10 + 6]) & f592M) - (((long) iArr2[i11 + 6]) & f592M)) + (j15 >> 32);
        iArr3[i12 + 6] = (int) j16;
        long j17 = ((((long) iArr[i10 + 7]) & f592M) - (((long) iArr2[i11 + 7]) & f592M)) + (j16 >> 32);
        iArr3[i12 + 7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int subFrom(int[] iArr, int[] iArr2, int i10) {
        long j10 = ((((long) iArr2[0]) & f592M) - (((long) iArr[0]) & f592M)) + (((long) i10) & f592M);
        iArr2[0] = (int) j10;
        long j11 = ((((long) iArr2[1]) & f592M) - (((long) iArr[1]) & f592M)) + (j10 >> 32);
        iArr2[1] = (int) j11;
        long j12 = ((((long) iArr2[2]) & f592M) - (((long) iArr[2]) & f592M)) + (j11 >> 32);
        iArr2[2] = (int) j12;
        long j13 = ((((long) iArr2[3]) & f592M) - (((long) iArr[3]) & f592M)) + (j12 >> 32);
        iArr2[3] = (int) j13;
        long j14 = ((((long) iArr2[4]) & f592M) - (((long) iArr[4]) & f592M)) + (j13 >> 32);
        iArr2[4] = (int) j14;
        long j15 = ((((long) iArr2[5]) & f592M) - (((long) iArr[5]) & f592M)) + (j14 >> 32);
        iArr2[5] = (int) j15;
        long j16 = ((((long) iArr2[6]) & f592M) - (((long) iArr[6]) & f592M)) + (j15 >> 32);
        iArr2[6] = (int) j16;
        long j17 = ((((long) iArr2[7]) & f592M) - (f592M & ((long) iArr[7]))) + (j16 >> 32);
        iArr2[7] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static int mulAddTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & f592M;
        long j11 = ((long) iArr2[i11 + 1]) & f592M;
        long j12 = ((long) iArr2[i11 + 2]) & f592M;
        long j13 = ((long) iArr2[i11 + 3]) & f592M;
        long j14 = ((long) iArr2[i11 + 4]) & f592M;
        long j15 = ((long) iArr2[i11 + 5]) & f592M;
        long j16 = ((long) iArr2[i11 + 6]) & f592M;
        long j17 = ((long) iArr2[i11 + 7]) & f592M;
        int i13 = i12;
        int i14 = 0;
        long j18 = 0;
        while (i14 < 8) {
            long j19 = j11;
            long j20 = ((long) iArr[i10 + i14]) & f592M;
            long j21 = (j20 * j10) + (((long) iArr3[i13]) & f592M);
            iArr3[i13] = (int) j21;
            int i15 = i13 + 1;
            long j22 = (j20 * j19) + (((long) iArr3[i15]) & f592M) + (j21 >>> 32);
            iArr3[i15] = (int) j22;
            int i16 = i13 + 2;
            int i17 = i14;
            long j23 = (j20 * j12) + (((long) iArr3[i16]) & f592M) + (j22 >>> 32);
            iArr3[i16] = (int) j23;
            int i18 = i13 + 3;
            long j24 = (j20 * j13) + (((long) iArr3[i18]) & f592M) + (j23 >>> 32);
            iArr3[i18] = (int) j24;
            int i19 = i13 + 4;
            long j25 = (j20 * j14) + (((long) iArr3[i19]) & f592M) + (j24 >>> 32);
            iArr3[i19] = (int) j25;
            int i20 = i13 + 5;
            long j26 = (j20 * j15) + (((long) iArr3[i20]) & f592M) + (j25 >>> 32);
            iArr3[i20] = (int) j26;
            int i21 = i13 + 6;
            long j27 = (j20 * j16) + (((long) iArr3[i21]) & f592M) + (j26 >>> 32);
            iArr3[i21] = (int) j27;
            int i22 = i13 + 7;
            long j28 = (j20 * j17) + (((long) iArr3[i22]) & f592M) + (j27 >>> 32);
            iArr3[i22] = (int) j28;
            int i23 = i13 + 8;
            long j29 = (j28 >>> 32) + (((long) iArr3[i23]) & f592M) + j18;
            iArr3[i23] = (int) j29;
            j18 = j29 >>> 32;
            i14 = i17 + 1;
            j11 = j19;
            i13 = i15;
        }
        return (int) j18;
    }

    public static int addTo(int[] iArr, int i10, int[] iArr2, int i11, int i12) {
        long j10 = (((long) iArr[i10]) & f592M) + (((long) iArr2[i11]) & f592M) + (((long) i12) & f592M);
        iArr2[i11] = (int) j10;
        int i13 = i11 + 1;
        long j11 = (((long) iArr[i10 + 1]) & f592M) + (((long) iArr2[i13]) & f592M) + (j10 >>> 32);
        iArr2[i13] = (int) j11;
        int i14 = i11 + 2;
        long j12 = (((long) iArr[i10 + 2]) & f592M) + (((long) iArr2[i14]) & f592M) + (j11 >>> 32);
        iArr2[i14] = (int) j12;
        int i15 = i11 + 3;
        long j13 = (((long) iArr[i10 + 3]) & f592M) + (((long) iArr2[i15]) & f592M) + (j12 >>> 32);
        iArr2[i15] = (int) j13;
        int i16 = i11 + 4;
        long j14 = (((long) iArr[i10 + 4]) & f592M) + (((long) iArr2[i16]) & f592M) + (j13 >>> 32);
        iArr2[i16] = (int) j14;
        int i17 = i11 + 5;
        long j15 = (((long) iArr[i10 + 5]) & f592M) + (((long) iArr2[i17]) & f592M) + (j14 >>> 32);
        iArr2[i17] = (int) j15;
        int i18 = i11 + 6;
        long j16 = (((long) iArr[i10 + 6]) & f592M) + (((long) iArr2[i18]) & f592M) + (j15 >>> 32);
        iArr2[i18] = (int) j16;
        int i19 = i11 + 7;
        long j17 = (((long) iArr[i10 + 7]) & f592M) + (f592M & ((long) iArr2[i19])) + (j16 >>> 32);
        iArr2[i19] = (int) j17;
        return (int) (j17 >>> 32);
    }

    public static int subFrom(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr2[i11]) & f592M) - (((long) iArr[i10]) & f592M);
        iArr2[i11] = (int) j10;
        int i12 = i11 + 1;
        long j11 = ((((long) iArr2[i12]) & f592M) - (((long) iArr[i10 + 1]) & f592M)) + (j10 >> 32);
        iArr2[i12] = (int) j11;
        int i13 = i11 + 2;
        long j12 = ((((long) iArr2[i13]) & f592M) - (((long) iArr[i10 + 2]) & f592M)) + (j11 >> 32);
        iArr2[i13] = (int) j12;
        int i14 = i11 + 3;
        long j13 = ((((long) iArr2[i14]) & f592M) - (((long) iArr[i10 + 3]) & f592M)) + (j12 >> 32);
        iArr2[i14] = (int) j13;
        int i15 = i11 + 4;
        long j14 = ((((long) iArr2[i15]) & f592M) - (((long) iArr[i10 + 4]) & f592M)) + (j13 >> 32);
        iArr2[i15] = (int) j14;
        int i16 = i11 + 5;
        long j15 = ((((long) iArr2[i16]) & f592M) - (((long) iArr[i10 + 5]) & f592M)) + (j14 >> 32);
        iArr2[i16] = (int) j15;
        int i17 = i11 + 6;
        long j16 = ((((long) iArr2[i17]) & f592M) - (((long) iArr[i10 + 6]) & f592M)) + (j15 >> 32);
        iArr2[i17] = (int) j16;
        int i18 = i11 + 7;
        long j17 = ((((long) iArr2[i18]) & f592M) - (((long) iArr[i10 + 7]) & f592M)) + (j16 >> 32);
        iArr2[i18] = (int) j17;
        return (int) (j17 >> 32);
    }

    public static void mul(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & f592M;
        long j11 = ((long) iArr2[i11 + 1]) & f592M;
        long j12 = ((long) iArr2[i11 + 2]) & f592M;
        long j13 = ((long) iArr2[i11 + 3]) & f592M;
        long j14 = ((long) iArr2[i11 + 4]) & f592M;
        long j15 = ((long) iArr2[i11 + 5]) & f592M;
        long j16 = ((long) iArr2[i11 + 6]) & f592M;
        long j17 = ((long) iArr2[i11 + 7]) & f592M;
        long j18 = ((long) iArr[i10]) & f592M;
        long j19 = j18 * j10;
        iArr3[i12] = (int) j19;
        long j20 = (j18 * j11) + (j19 >>> 32);
        iArr3[i12 + 1] = (int) j20;
        long j21 = (j18 * j12) + (j20 >>> 32);
        iArr3[i12 + 2] = (int) j21;
        long j22 = (j18 * j13) + (j21 >>> 32);
        iArr3[i12 + 3] = (int) j22;
        long j23 = (j18 * j14) + (j22 >>> 32);
        iArr3[i12 + 4] = (int) j23;
        long j24 = (j18 * j15) + (j23 >>> 32);
        iArr3[i12 + 5] = (int) j24;
        long j25 = (j18 * j16) + (j24 >>> 32);
        iArr3[i12 + 6] = (int) j25;
        long j26 = (j18 * j17) + (j25 >>> 32);
        iArr3[i12 + 7] = (int) j26;
        iArr3[i12 + 8] = (int) (j26 >>> 32);
        int i13 = 1;
        int i14 = i12;
        while (i13 < 8) {
            int i15 = i14 + 1;
            int i16 = i14;
            long j27 = ((long) iArr[i10 + i13]) & f592M;
            long j28 = (j27 * j10) + (((long) iArr3[i15]) & f592M);
            iArr3[i15] = (int) j28;
            int i17 = i16 + 2;
            long j29 = (j27 * j11) + (((long) iArr3[i17]) & f592M) + (j28 >>> 32);
            iArr3[i17] = (int) j29;
            int i18 = i16 + 3;
            long j30 = (j27 * j12) + (((long) iArr3[i18]) & f592M) + (j29 >>> 32);
            iArr3[i18] = (int) j30;
            int i19 = i16 + 4;
            long j31 = (j27 * j13) + (((long) iArr3[i19]) & f592M) + (j30 >>> 32);
            iArr3[i19] = (int) j31;
            int i20 = i16 + 5;
            long j32 = (j27 * j14) + (((long) iArr3[i20]) & f592M) + (j31 >>> 32);
            iArr3[i20] = (int) j32;
            int i21 = i16 + 6;
            long j33 = (j27 * j15) + (((long) iArr3[i21]) & f592M) + (j32 >>> 32);
            iArr3[i21] = (int) j33;
            int i22 = i16 + 7;
            long j34 = (j27 * j16) + (((long) iArr3[i22]) & f592M) + (j33 >>> 32);
            iArr3[i22] = (int) j34;
            int i23 = i16 + 8;
            long j35 = (j27 * j17) + (((long) iArr3[i23]) & f592M) + (j34 >>> 32);
            iArr3[i23] = (int) j35;
            iArr3[i16 + 9] = (int) (j35 >>> 32);
            i13++;
            i14 = i15;
        }
    }

    public static int subFrom(int[] iArr, int i10, int[] iArr2, int i11, int i12) {
        long j10 = ((((long) iArr2[i11]) & f592M) - (((long) iArr[i10]) & f592M)) + (((long) i12) & f592M);
        iArr2[i11] = (int) j10;
        long j11 = j10 >> 32;
        int i13 = i11 + 1;
        long j12 = ((((long) iArr2[i13]) & f592M) - (((long) iArr[i10 + 1]) & f592M)) + j11;
        iArr2[i13] = (int) j12;
        int i14 = i11 + 2;
        long j13 = ((((long) iArr2[i14]) & f592M) - (((long) iArr[i10 + 2]) & f592M)) + (j12 >> 32);
        iArr2[i14] = (int) j13;
        int i15 = i11 + 3;
        long j14 = ((((long) iArr2[i15]) & f592M) - (((long) iArr[i10 + 3]) & f592M)) + (j13 >> 32);
        iArr2[i15] = (int) j14;
        int i16 = i11 + 4;
        long j15 = ((((long) iArr2[i16]) & f592M) - (((long) iArr[i10 + 4]) & f592M)) + (j14 >> 32);
        iArr2[i16] = (int) j15;
        int i17 = i11 + 5;
        long j16 = ((((long) iArr2[i17]) & f592M) - (((long) iArr[i10 + 5]) & f592M)) + (j15 >> 32);
        iArr2[i17] = (int) j16;
        int i18 = i11 + 6;
        long j17 = ((((long) iArr2[i18]) & f592M) - (((long) iArr[i10 + 6]) & f592M)) + (j16 >> 32);
        iArr2[i18] = (int) j17;
        int i19 = i11 + 7;
        long j18 = ((((long) iArr2[i19]) & f592M) - (((long) iArr[i10 + 7]) & f592M)) + (j17 >> 32);
        iArr2[i19] = (int) j18;
        return (int) (j18 >> 32);
    }

    public static void square(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = ((long) iArr[i10]) & f592M;
        int i12 = 0;
        int i13 = 16;
        int i14 = 7;
        while (true) {
            int i15 = i14 - 1;
            long j11 = ((long) iArr[i10 + i14]) & f592M;
            long j12 = j11 * j11;
            iArr2[(i13 - 1) + i11] = (i12 << 31) | ((int) (j12 >>> 33));
            i13 -= 2;
            iArr2[i11 + i13] = (int) (j12 >>> 1);
            i12 = (int) j12;
            if (i15 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i12 << 31)) & f592M);
                iArr2[i11] = (int) j13;
                int i16 = ((int) (j13 >>> 32)) & 1;
                long j15 = ((long) iArr[i10 + 1]) & f592M;
                int i17 = i11 + 2;
                long j16 = ((long) iArr2[i17]) & f592M;
                long j17 = (j15 * j10) + j14;
                int i18 = (int) j17;
                iArr2[i11 + 1] = (i18 << 1) | i16;
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[i10 + 2]) & f592M;
                int i19 = i11 + 3;
                long j20 = ((long) iArr2[i19]) & f592M;
                int i20 = i11 + 4;
                long j21 = ((long) iArr2[i20]) & f592M;
                long j22 = (j19 * j10) + j18;
                int i21 = (int) j22;
                iArr2[i17] = (i21 << 1) | (i18 >>> 31);
                long jEszJ2B0a = MY3jR.eszJ2B0a(j19, j15, j22 >>> 32, j20);
                long j23 = j21 + (jEszJ2B0a >>> 32);
                long j24 = jEszJ2B0a & f592M;
                long j25 = ((long) iArr[i10 + 3]) & f592M;
                int i22 = i11 + 5;
                long j26 = (((long) iArr2[i22]) & f592M) + (j23 >>> 32);
                long j27 = j23 & f592M;
                int i23 = i11 + 6;
                long j28 = (((long) iArr2[i23]) & f592M) + (j26 >>> 32);
                long j29 = j26 & f592M;
                long j30 = (j25 * j10) + j24;
                int i24 = (int) j30;
                iArr2[i19] = (i21 >>> 31) | (i24 << 1);
                long jEszJ2B0a2 = MY3jR.eszJ2B0a(j25, j15, j30 >>> 32, j27);
                long jEszJ2B0a3 = MY3jR.eszJ2B0a(j25, j19, jEszJ2B0a2 >>> 32, j29);
                long j31 = jEszJ2B0a2 & f592M;
                long j32 = j28 + (jEszJ2B0a3 >>> 32);
                long j33 = jEszJ2B0a3 & f592M;
                long j34 = ((long) iArr[i10 + 4]) & f592M;
                int i25 = i11 + 7;
                long j35 = (((long) iArr2[i25]) & f592M) + (j32 >>> 32);
                long j36 = j32 & f592M;
                int i26 = i11 + 8;
                long j37 = (((long) iArr2[i26]) & f592M) + (j35 >>> 32);
                long j38 = j35 & f592M;
                long j39 = (j34 * j10) + j31;
                int i27 = (int) j39;
                iArr2[i20] = (i24 >>> 31) | (i27 << 1);
                int i28 = i27 >>> 31;
                long jEszJ2B0a4 = MY3jR.eszJ2B0a(j34, j15, j39 >>> 32, j33);
                long jEszJ2B0a5 = MY3jR.eszJ2B0a(j34, j19, jEszJ2B0a4 >>> 32, j36);
                long j40 = jEszJ2B0a4 & f592M;
                long jEszJ2B0a6 = MY3jR.eszJ2B0a(j34, j25, jEszJ2B0a5 >>> 32, j38);
                long j41 = jEszJ2B0a5 & f592M;
                long j42 = j37 + (jEszJ2B0a6 >>> 32);
                long j43 = jEszJ2B0a6 & f592M;
                long j44 = ((long) iArr[i10 + 5]) & f592M;
                int i29 = i11 + 9;
                long j45 = (((long) iArr2[i29]) & f592M) + (j42 >>> 32);
                long j46 = j42 & f592M;
                int i30 = i11 + 10;
                long j47 = (((long) iArr2[i30]) & f592M) + (j45 >>> 32);
                long j48 = j45 & f592M;
                long j49 = (j44 * j10) + j40;
                int i31 = (int) j49;
                iArr2[i22] = i28 | (i31 << 1);
                int i32 = i31 >>> 31;
                long jEszJ2B0a7 = MY3jR.eszJ2B0a(j44, j15, j49 >>> 32, j41);
                long jEszJ2B0a8 = MY3jR.eszJ2B0a(j44, j19, jEszJ2B0a7 >>> 32, j43);
                long j50 = jEszJ2B0a7 & f592M;
                long jEszJ2B0a9 = MY3jR.eszJ2B0a(j44, j25, jEszJ2B0a8 >>> 32, j46);
                long j51 = jEszJ2B0a8 & f592M;
                long jEszJ2B0a10 = MY3jR.eszJ2B0a(j44, j34, jEszJ2B0a9 >>> 32, j48);
                long j52 = jEszJ2B0a9 & f592M;
                long j53 = j47 + (jEszJ2B0a10 >>> 32);
                long j54 = jEszJ2B0a10 & f592M;
                long j55 = ((long) iArr[i10 + 6]) & f592M;
                int i33 = i11 + 11;
                long j56 = (((long) iArr2[i33]) & f592M) + (j53 >>> 32);
                long j57 = j53 & f592M;
                int i34 = i11 + 12;
                long j58 = (((long) iArr2[i34]) & f592M) + (j56 >>> 32);
                long j59 = j56 & f592M;
                long j60 = (j55 * j10) + j50;
                int i35 = (int) j60;
                iArr2[i23] = (i35 << 1) | i32;
                int i36 = i35 >>> 31;
                long jEszJ2B0a11 = MY3jR.eszJ2B0a(j55, j15, j60 >>> 32, j51);
                long jEszJ2B0a12 = MY3jR.eszJ2B0a(j55, j19, jEszJ2B0a11 >>> 32, j52);
                long j61 = jEszJ2B0a11 & f592M;
                long jEszJ2B0a13 = MY3jR.eszJ2B0a(j55, j25, jEszJ2B0a12 >>> 32, j54);
                long j62 = jEszJ2B0a12 & f592M;
                long jEszJ2B0a14 = MY3jR.eszJ2B0a(j55, j34, jEszJ2B0a13 >>> 32, j57);
                long j63 = jEszJ2B0a13 & f592M;
                long jEszJ2B0a15 = MY3jR.eszJ2B0a(j55, j44, jEszJ2B0a14 >>> 32, j59);
                long j64 = jEszJ2B0a14 & f592M;
                long j65 = j58 + (jEszJ2B0a15 >>> 32);
                long j66 = jEszJ2B0a15 & f592M;
                long j67 = ((long) iArr[i10 + 7]) & f592M;
                int i37 = i11 + 13;
                long j68 = (((long) iArr2[i37]) & f592M) + (j65 >>> 32);
                long j69 = j65 & f592M;
                int i38 = i11 + 14;
                long j70 = (((long) iArr2[i38]) & f592M) + (j68 >>> 32);
                long j71 = j68 & f592M;
                long j72 = (j67 * j10) + j61;
                int i39 = (int) j72;
                iArr2[i25] = (i39 << 1) | i36;
                int i40 = i39 >>> 31;
                long jEszJ2B0a16 = MY3jR.eszJ2B0a(j67, j15, j72 >>> 32, j62);
                long jEszJ2B0a17 = MY3jR.eszJ2B0a(j67, j19, jEszJ2B0a16 >>> 32, j63);
                long jEszJ2B0a18 = MY3jR.eszJ2B0a(j67, j25, jEszJ2B0a17 >>> 32, j64);
                long jEszJ2B0a19 = MY3jR.eszJ2B0a(j67, j34, jEszJ2B0a18 >>> 32, j66);
                long jEszJ2B0a20 = MY3jR.eszJ2B0a(j67, j44, jEszJ2B0a19 >>> 32, j69);
                long jEszJ2B0a21 = MY3jR.eszJ2B0a(j67, j55, jEszJ2B0a20 >>> 32, j71);
                long j73 = j70 + (jEszJ2B0a21 >>> 32);
                int i41 = (int) jEszJ2B0a16;
                iArr2[i26] = (i41 << 1) | i40;
                int i42 = (int) jEszJ2B0a17;
                iArr2[i29] = (i41 >>> 31) | (i42 << 1);
                int i43 = i42 >>> 31;
                int i44 = (int) jEszJ2B0a18;
                iArr2[i30] = i43 | (i44 << 1);
                int i45 = i44 >>> 31;
                int i46 = (int) jEszJ2B0a19;
                iArr2[i33] = i45 | (i46 << 1);
                int i47 = i46 >>> 31;
                int i48 = (int) jEszJ2B0a20;
                iArr2[i34] = i47 | (i48 << 1);
                int i49 = i48 >>> 31;
                int i50 = (int) jEszJ2B0a21;
                iArr2[i37] = i49 | (i50 << 1);
                int i51 = i50 >>> 31;
                int i52 = (int) j73;
                iArr2[i38] = i51 | (i52 << 1);
                int i53 = i52 >>> 31;
                int i54 = i11 + 15;
                iArr2[i54] = i53 | ((iArr2[i54] + ((int) (j73 >>> 32))) << 1);
                return;
            }
            i14 = i15;
        }
    }
}
