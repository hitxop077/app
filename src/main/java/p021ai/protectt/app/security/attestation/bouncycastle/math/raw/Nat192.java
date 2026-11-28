package p021ai.protectt.app.security.attestation.bouncycastle.math.raw;

import Fb.MY3jR;
import java.math.BigInteger;
import p021ai.protectt.app.security.attestation.bouncycastle.util.Pack;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Nat192 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f590M = 4294967295L;

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f590M) + (((long) iArr2[0]) & f590M);
        iArr3[0] = (int) j10;
        long j11 = (((long) iArr[1]) & f590M) + (((long) iArr2[1]) & f590M) + (j10 >>> 32);
        iArr3[1] = (int) j11;
        long j12 = (((long) iArr[2]) & f590M) + (((long) iArr2[2]) & f590M) + (j11 >>> 32);
        iArr3[2] = (int) j12;
        long j13 = (((long) iArr[3]) & f590M) + (((long) iArr2[3]) & f590M) + (j12 >>> 32);
        iArr3[3] = (int) j13;
        long j14 = (((long) iArr[4]) & f590M) + (((long) iArr2[4]) & f590M) + (j13 >>> 32);
        iArr3[4] = (int) j14;
        long j15 = (((long) iArr[5]) & f590M) + (((long) iArr2[5]) & f590M) + (j14 >>> 32);
        iArr3[5] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f590M) + (((long) iArr2[0]) & f590M) + (((long) iArr3[0]) & f590M);
        iArr3[0] = (int) j10;
        long j11 = (((long) iArr[1]) & f590M) + (((long) iArr2[1]) & f590M) + (((long) iArr3[1]) & f590M) + (j10 >>> 32);
        iArr3[1] = (int) j11;
        long j12 = (((long) iArr[2]) & f590M) + (((long) iArr2[2]) & f590M) + (((long) iArr3[2]) & f590M) + (j11 >>> 32);
        iArr3[2] = (int) j12;
        long j13 = (((long) iArr[3]) & f590M) + (((long) iArr2[3]) & f590M) + (((long) iArr3[3]) & f590M) + (j12 >>> 32);
        iArr3[3] = (int) j13;
        long j14 = (((long) iArr[4]) & f590M) + (((long) iArr2[4]) & f590M) + (((long) iArr3[4]) & f590M) + (j13 >>> 32);
        iArr3[4] = (int) j14;
        long j15 = (((long) iArr[5]) & f590M) + (((long) iArr2[5]) & f590M) + (((long) iArr3[5]) & f590M) + (j14 >>> 32);
        iArr3[5] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr[0]) & f590M) + (((long) iArr2[0]) & f590M);
        iArr2[0] = (int) j10;
        long j11 = (((long) iArr[1]) & f590M) + (((long) iArr2[1]) & f590M) + (j10 >>> 32);
        iArr2[1] = (int) j11;
        long j12 = (((long) iArr[2]) & f590M) + (((long) iArr2[2]) & f590M) + (j11 >>> 32);
        iArr2[2] = (int) j12;
        long j13 = (((long) iArr[3]) & f590M) + (((long) iArr2[3]) & f590M) + (j12 >>> 32);
        iArr2[3] = (int) j13;
        long j14 = (((long) iArr[4]) & f590M) + (((long) iArr2[4]) & f590M) + (j13 >>> 32);
        iArr2[4] = (int) j14;
        long j15 = (((long) iArr[5]) & f590M) + (f590M & ((long) iArr2[5])) + (j14 >>> 32);
        iArr2[5] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr[i10]) & f590M) + (((long) iArr2[i11]) & f590M);
        int i12 = (int) j10;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i10 + 1;
        int i14 = i11 + 1;
        long j11 = (((long) iArr[i13]) & f590M) + (((long) iArr2[i14]) & f590M) + (j10 >>> 32);
        int i15 = (int) j11;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i10 + 2;
        int i17 = i11 + 2;
        long j12 = (((long) iArr[i16]) & f590M) + (((long) iArr2[i17]) & f590M) + (j11 >>> 32);
        int i18 = (int) j12;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i10 + 3;
        int i20 = i11 + 3;
        long j13 = (((long) iArr[i19]) & f590M) + (((long) iArr2[i20]) & f590M) + (j12 >>> 32);
        int i21 = (int) j13;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        int i22 = i10 + 4;
        int i23 = i11 + 4;
        long j14 = (((long) iArr[i22]) & f590M) + (((long) iArr2[i23]) & f590M) + (j13 >>> 32);
        int i24 = (int) j14;
        iArr[i22] = i24;
        iArr2[i23] = i24;
        int i25 = i10 + 5;
        int i26 = i11 + 5;
        long j15 = (((long) iArr[i25]) & f590M) + (f590M & ((long) iArr2[i26])) + (j14 >>> 32);
        int i27 = (int) j15;
        iArr[i25] = i27;
        iArr2[i26] = i27;
        return (int) (j15 >>> 32);
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
    }

    public static void copy64(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
    }

    public static int[] create() {
        return new int[6];
    }

    public static long[] create64() {
        return new long[3];
    }

    public static int[] createExt() {
        return new int[12];
    }

    public static long[] createExt64() {
        return new long[6];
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
        for (int i10 = 5; i10 >= 0; i10--) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static boolean eq64(long[] jArr, long[] jArr2) {
        for (int i10 = 2; i10 >= 0; i10--) {
            if (jArr[i10] != jArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new IllegalArgumentException();
        }
        int[] iArrCreate = create();
        for (int i10 = 0; i10 < 6; i10++) {
            iArrCreate[i10] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArrCreate;
    }

    public static long[] fromBigInteger64(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new IllegalArgumentException();
        }
        long[] jArrCreate64 = create64();
        for (int i10 = 0; i10 < 3; i10++) {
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
            int i12 = i10 >> 5;
            if (i12 < 0 || i12 >= 6) {
                return 0;
            }
            i11 = iArr[i12] >>> (i10 & 31);
        }
        return i11 & 1;
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i10 = 5; i10 >= 0; i10--) {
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
        for (int i10 = 1; i10 < 6; i10++) {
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
        for (int i10 = 1; i10 < 3; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i10 = 0; i10 < 6; i10++) {
            if (iArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero64(long[] jArr) {
        for (int i10 = 0; i10 < 3; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((long) iArr2[0]) & f590M;
        long j11 = ((long) iArr2[1]) & f590M;
        long j12 = ((long) iArr2[2]) & f590M;
        long j13 = ((long) iArr2[3]) & f590M;
        long j14 = ((long) iArr2[4]) & f590M;
        long j15 = ((long) iArr2[5]) & f590M;
        int i10 = 1;
        long j16 = ((long) iArr[0]) & f590M;
        long j17 = j16 * j10;
        iArr3[0] = (int) j17;
        long j18 = (j16 * j11) + (j17 >>> 32);
        iArr3[1] = (int) j18;
        long j19 = (j16 * j12) + (j18 >>> 32);
        iArr3[2] = (int) j19;
        long j20 = (j16 * j13) + (j19 >>> 32);
        iArr3[3] = (int) j20;
        long j21 = (j16 * j14) + (j20 >>> 32);
        iArr3[4] = (int) j21;
        long j22 = (j16 * j15) + (j21 >>> 32);
        iArr3[5] = (int) j22;
        int i11 = 6;
        iArr3[6] = (int) (j22 >>> 32);
        while (true) {
            int i12 = i10;
            if (i12 >= i11) {
                return;
            }
            long j23 = ((long) iArr[i12]) & f590M;
            long j24 = (j23 * j10) + (((long) iArr3[i12]) & f590M);
            iArr3[i12] = (int) j24;
            i10 = i12 + 1;
            long j25 = j14;
            long j26 = (j23 * j11) + (((long) iArr3[i10]) & f590M) + (j24 >>> 32);
            iArr3[i10] = (int) j26;
            int i13 = i12 + 2;
            long j27 = (j23 * j12) + (((long) iArr3[i13]) & f590M) + (j26 >>> 32);
            iArr3[i13] = (int) j27;
            int i14 = i12 + 3;
            long j28 = (j23 * j13) + (((long) iArr3[i14]) & f590M) + (j27 >>> 32);
            iArr3[i14] = (int) j28;
            int i15 = i12 + 4;
            long j29 = (j23 * j25) + (((long) iArr3[i15]) & f590M) + (j28 >>> 32);
            iArr3[i15] = (int) j29;
            int i16 = i12 + 5;
            long j30 = (j23 * j15) + (((long) iArr3[i16]) & f590M) + (j29 >>> 32);
            iArr3[i16] = (int) j30;
            iArr3[i12 + 6] = (int) (j30 >>> 32);
            j14 = j25;
            i11 = 6;
        }
    }

    public static long mul33Add(int i10, int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3, int i13) {
        long j10 = ((long) i10) & f590M;
        long j11 = ((long) iArr[i11]) & f590M;
        long j12 = (j10 * j11) + (((long) iArr2[i12]) & f590M);
        iArr3[i13] = (int) j12;
        long j13 = ((long) iArr[i11 + 1]) & f590M;
        long j14 = (j10 * j13) + j11 + (((long) iArr2[i12 + 1]) & f590M) + (j12 >>> 32);
        iArr3[i13 + 1] = (int) j14;
        long j15 = ((long) iArr[i11 + 2]) & f590M;
        long j16 = (j10 * j15) + j13 + (((long) iArr2[i12 + 2]) & f590M) + (j14 >>> 32);
        iArr3[i13 + 2] = (int) j16;
        long j17 = ((long) iArr[i11 + 3]) & f590M;
        long j18 = (j10 * j17) + j15 + (((long) iArr2[i12 + 3]) & f590M) + (j16 >>> 32);
        iArr3[i13 + 3] = (int) j18;
        long j19 = ((long) iArr[i11 + 4]) & f590M;
        long j20 = (j10 * j19) + j17 + (((long) iArr2[i12 + 4]) & f590M) + (j18 >>> 32);
        iArr3[i13 + 4] = (int) j20;
        long j21 = ((long) iArr[i11 + 5]) & f590M;
        long j22 = (j10 * j21) + j19 + (f590M & ((long) iArr2[i12 + 5])) + (j20 >>> 32);
        iArr3[i13 + 5] = (int) j22;
        return (j22 >>> 32) + j21;
    }

    public static int mul33DWordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f590M;
        long j12 = j10 & f590M;
        long j13 = (j11 * j12) + (((long) iArr[i11]) & f590M);
        iArr[i11] = (int) j13;
        long j14 = j10 >>> 32;
        long j15 = (j11 * j14) + j12;
        int i12 = i11 + 1;
        long j16 = j15 + (((long) iArr[i12]) & f590M) + (j13 >>> 32);
        iArr[i12] = (int) j16;
        int i13 = i11 + 2;
        long j17 = j14 + (((long) iArr[i13]) & f590M) + (j16 >>> 32);
        iArr[i13] = (int) j17;
        int i14 = i11 + 3;
        long j18 = (j17 >>> 32) + (((long) iArr[i14]) & f590M);
        iArr[i14] = (int) j18;
        if ((j18 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(6, iArr, i11, 4);
    }

    public static int mul33WordAdd(int i10, int i11, int[] iArr, int i12) {
        long j10 = ((long) i10) & f590M;
        long j11 = ((long) i11) & f590M;
        long j12 = (j10 * j11) + (((long) iArr[i12]) & f590M);
        iArr[i12] = (int) j12;
        int i13 = i12 + 1;
        long j13 = j11 + (((long) iArr[i13]) & f590M) + (j12 >>> 32);
        iArr[i13] = (int) j13;
        int i14 = i12 + 2;
        long j14 = (j13 >>> 32) + (((long) iArr[i14]) & f590M);
        iArr[i14] = (int) j14;
        if ((j14 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(6, iArr, i12, 3);
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = 0;
        long j10 = ((long) iArr2[0]) & f590M;
        long j11 = ((long) iArr2[1]) & f590M;
        long j12 = ((long) iArr2[2]) & f590M;
        long j13 = ((long) iArr2[3]) & f590M;
        long j14 = ((long) iArr2[4]) & f590M;
        long j15 = ((long) iArr2[5]) & f590M;
        long j16 = 0;
        while (i10 < 6) {
            long j17 = j10;
            int i11 = i10;
            long j18 = ((long) iArr[i10]) & f590M;
            long j19 = (((long) iArr3[i11]) & f590M) + (j18 * j17);
            iArr3[i11] = (int) j19;
            int i12 = i11 + 1;
            long j20 = (j18 * j11) + (((long) iArr3[i12]) & f590M) + (j19 >>> 32);
            iArr3[i12] = (int) j20;
            int i13 = i11 + 2;
            long j21 = (j18 * j12) + (((long) iArr3[i13]) & f590M) + (j20 >>> 32);
            iArr3[i13] = (int) j21;
            int i14 = i11 + 3;
            long j22 = (j18 * j13) + (((long) iArr3[i14]) & f590M) + (j21 >>> 32);
            iArr3[i14] = (int) j22;
            int i15 = i11 + 4;
            long j23 = (j18 * j14) + (((long) iArr3[i15]) & f590M) + (j22 >>> 32);
            iArr3[i15] = (int) j23;
            int i16 = i11 + 5;
            long j24 = (j18 * j15) + (((long) iArr3[i16]) & f590M) + (j23 >>> 32);
            iArr3[i16] = (int) j24;
            int i17 = i11 + 6;
            long j25 = (j24 >>> 32) + (((long) iArr3[i17]) & f590M) + j16;
            iArr3[i17] = (int) j25;
            j16 = j25 >>> 32;
            i10 = i12;
            j10 = j17;
        }
        return (int) j16;
    }

    public static int mulWord(int i10, int[] iArr, int[] iArr2, int i11) {
        long j10 = ((long) i10) & f590M;
        long j11 = 0;
        int i12 = 0;
        do {
            long j12 = ((((long) iArr[i12]) & f590M) * j10) + j11;
            iArr2[i11 + i12] = (int) j12;
            j11 = j12 >>> 32;
            i12++;
        } while (i12 < 6);
        return (int) j11;
    }

    public static int mulWordAddExt(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        long j10 = ((long) i10) & f590M;
        long j11 = ((((long) iArr[i11]) & f590M) * j10) + (((long) iArr2[i12]) & f590M);
        iArr2[i12] = (int) j11;
        int i13 = i12 + 1;
        long j12 = ((((long) iArr[i11 + 1]) & f590M) * j10) + (((long) iArr2[i13]) & f590M) + (j11 >>> 32);
        iArr2[i13] = (int) j12;
        int i14 = i12 + 2;
        long j13 = ((((long) iArr[i11 + 2]) & f590M) * j10) + (((long) iArr2[i14]) & f590M) + (j12 >>> 32);
        iArr2[i14] = (int) j13;
        int i15 = i12 + 3;
        long j14 = ((((long) iArr[i11 + 3]) & f590M) * j10) + (((long) iArr2[i15]) & f590M) + (j13 >>> 32);
        iArr2[i15] = (int) j14;
        int i16 = i12 + 4;
        long j15 = ((((long) iArr[i11 + 4]) & f590M) * j10) + (((long) iArr2[i16]) & f590M) + (j14 >>> 32);
        iArr2[i16] = (int) j15;
        int i17 = i12 + 5;
        long j16 = (j10 * (((long) iArr[i11 + 5]) & f590M)) + (((long) iArr2[i17]) & f590M) + (j15 >>> 32);
        iArr2[i17] = (int) j16;
        return (int) (j16 >>> 32);
    }

    public static int mulWordDwordAdd(int i10, long j10, int[] iArr, int i11) {
        long j11 = ((long) i10) & f590M;
        long j12 = ((j10 & f590M) * j11) + (((long) iArr[i11]) & f590M);
        iArr[i11] = (int) j12;
        long j13 = j11 * (j10 >>> 32);
        int i12 = i11 + 1;
        long j14 = j13 + (((long) iArr[i12]) & f590M) + (j12 >>> 32);
        iArr[i12] = (int) j14;
        long j15 = j14 >>> 32;
        int i13 = i11 + 2;
        long j16 = j15 + (((long) iArr[i13]) & f590M);
        iArr[i13] = (int) j16;
        if ((j16 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(6, iArr, i11, 3);
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[0]) & f590M;
        int i10 = 12;
        int i11 = 0;
        int i12 = 5;
        while (true) {
            int i13 = i12 - 1;
            long j11 = ((long) iArr[i12]) & f590M;
            long j12 = j11 * j11;
            iArr2[i10 - 1] = (i11 << 31) | ((int) (j12 >>> 33));
            i10 -= 2;
            iArr2[i10] = (int) (j12 >>> 1);
            i11 = (int) j12;
            if (i13 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i11 << 31)) & f590M);
                iArr2[0] = (int) j13;
                int i14 = ((int) (j13 >>> 32)) & 1;
                long j15 = ((long) iArr[1]) & f590M;
                long j16 = ((long) iArr2[2]) & f590M;
                long j17 = (j15 * j10) + j14;
                int i15 = (int) j17;
                iArr2[1] = i14 | (i15 << 1);
                long j18 = ((long) iArr[2]) & f590M;
                long j19 = ((long) iArr2[3]) & f590M;
                long j20 = ((long) iArr2[4]) & f590M;
                long j21 = (j18 * j10) + j16 + (j17 >>> 32);
                int i16 = (int) j21;
                iArr2[2] = (i16 << 1) | (i15 >>> 31);
                long jEszJ2B0a = MY3jR.eszJ2B0a(j18, j15, j21 >>> 32, j19);
                long j22 = j20 + (jEszJ2B0a >>> 32);
                long j23 = jEszJ2B0a & f590M;
                long j24 = ((long) iArr[3]) & f590M;
                long j25 = (((long) iArr2[5]) & f590M) + (j22 >>> 32);
                long j26 = j22 & f590M;
                long j27 = (((long) iArr2[6]) & f590M) + (j25 >>> 32);
                long j28 = j25 & f590M;
                long j29 = (j24 * j10) + j23;
                int i17 = (int) j29;
                iArr2[3] = (i16 >>> 31) | (i17 << 1);
                int i18 = i17 >>> 31;
                long jEszJ2B0a2 = MY3jR.eszJ2B0a(j24, j15, j29 >>> 32, j26);
                long jEszJ2B0a3 = MY3jR.eszJ2B0a(j24, j18, jEszJ2B0a2 >>> 32, j28);
                long j30 = jEszJ2B0a2 & f590M;
                long j31 = j27 + (jEszJ2B0a3 >>> 32);
                long j32 = jEszJ2B0a3 & f590M;
                long j33 = ((long) iArr[4]) & f590M;
                long j34 = (((long) iArr2[7]) & f590M) + (j31 >>> 32);
                long j35 = j31 & f590M;
                long j36 = (((long) iArr2[8]) & f590M) + (j34 >>> 32);
                long j37 = j34 & f590M;
                long j38 = (j33 * j10) + j30;
                int i19 = (int) j38;
                iArr2[4] = i18 | (i19 << 1);
                int i20 = i19 >>> 31;
                long jEszJ2B0a4 = MY3jR.eszJ2B0a(j33, j15, j38 >>> 32, j32);
                long jEszJ2B0a5 = MY3jR.eszJ2B0a(j33, j18, jEszJ2B0a4 >>> 32, j35);
                long j39 = jEszJ2B0a4 & f590M;
                long jEszJ2B0a6 = MY3jR.eszJ2B0a(j33, j24, jEszJ2B0a5 >>> 32, j37);
                long j40 = jEszJ2B0a5 & f590M;
                long j41 = j36 + (jEszJ2B0a6 >>> 32);
                long j42 = jEszJ2B0a6 & f590M;
                long j43 = ((long) iArr[5]) & f590M;
                long j44 = (((long) iArr2[9]) & f590M) + (j41 >>> 32);
                long j45 = j41 & f590M;
                long j46 = (((long) iArr2[10]) & f590M) + (j44 >>> 32);
                long j47 = j44 & f590M;
                long j48 = (j43 * j10) + j39;
                int i21 = (int) j48;
                iArr2[5] = i20 | (i21 << 1);
                int i22 = i21 >>> 31;
                long jEszJ2B0a7 = MY3jR.eszJ2B0a(j43, j15, j48 >>> 32, j40);
                long jEszJ2B0a8 = MY3jR.eszJ2B0a(j43, j18, jEszJ2B0a7 >>> 32, j42);
                long jEszJ2B0a9 = MY3jR.eszJ2B0a(j43, j24, jEszJ2B0a8 >>> 32, j45);
                long jEszJ2B0a10 = MY3jR.eszJ2B0a(j43, j33, jEszJ2B0a9 >>> 32, j47);
                long j49 = j46 + (jEszJ2B0a10 >>> 32);
                int i23 = (int) jEszJ2B0a7;
                iArr2[6] = (i23 << 1) | i22;
                int i24 = (int) jEszJ2B0a8;
                iArr2[7] = (i23 >>> 31) | (i24 << 1);
                int i25 = i24 >>> 31;
                int i26 = (int) jEszJ2B0a9;
                iArr2[8] = i25 | (i26 << 1);
                int i27 = i26 >>> 31;
                int i28 = (int) jEszJ2B0a10;
                iArr2[9] = i27 | (i28 << 1);
                int i29 = i28 >>> 31;
                int i30 = (int) j49;
                iArr2[10] = i29 | (i30 << 1);
                iArr2[11] = ((iArr2[11] + ((int) (j49 >>> 32))) << 1) | (i30 >>> 31);
                return;
            }
            i12 = i13;
        }
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = (((long) iArr[0]) & f590M) - (((long) iArr2[0]) & f590M);
        iArr3[0] = (int) j10;
        long j11 = ((((long) iArr[1]) & f590M) - (((long) iArr2[1]) & f590M)) + (j10 >> 32);
        iArr3[1] = (int) j11;
        long j12 = ((((long) iArr[2]) & f590M) - (((long) iArr2[2]) & f590M)) + (j11 >> 32);
        iArr3[2] = (int) j12;
        long j13 = ((((long) iArr[3]) & f590M) - (((long) iArr2[3]) & f590M)) + (j12 >> 32);
        iArr3[3] = (int) j13;
        long j14 = ((((long) iArr[4]) & f590M) - (((long) iArr2[4]) & f590M)) + (j13 >> 32);
        iArr3[4] = (int) j14;
        long j15 = ((((long) iArr[5]) & f590M) - (((long) iArr2[5]) & f590M)) + (j14 >> 32);
        iArr3[5] = (int) j15;
        return (int) (j15 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j10 = ((((long) iArr3[0]) & f590M) - (((long) iArr[0]) & f590M)) - (((long) iArr2[0]) & f590M);
        iArr3[0] = (int) j10;
        long j11 = (((((long) iArr3[1]) & f590M) - (((long) iArr[1]) & f590M)) - (((long) iArr2[1]) & f590M)) + (j10 >> 32);
        iArr3[1] = (int) j11;
        long j12 = (((((long) iArr3[2]) & f590M) - (((long) iArr[2]) & f590M)) - (((long) iArr2[2]) & f590M)) + (j11 >> 32);
        iArr3[2] = (int) j12;
        long j13 = (((((long) iArr3[3]) & f590M) - (((long) iArr[3]) & f590M)) - (((long) iArr2[3]) & f590M)) + (j12 >> 32);
        iArr3[3] = (int) j13;
        long j14 = (((((long) iArr3[4]) & f590M) - (((long) iArr[4]) & f590M)) - (((long) iArr2[4]) & f590M)) + (j13 >> 32);
        iArr3[4] = (int) j14;
        long j15 = (((((long) iArr3[5]) & f590M) - (((long) iArr[5]) & f590M)) - (((long) iArr2[5]) & f590M)) + (j14 >> 32);
        iArr3[5] = (int) j15;
        return (int) (j15 >> 32);
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j10 = (((long) iArr2[0]) & f590M) - (((long) iArr[0]) & f590M);
        iArr2[0] = (int) j10;
        long j11 = ((((long) iArr2[1]) & f590M) - (((long) iArr[1]) & f590M)) + (j10 >> 32);
        iArr2[1] = (int) j11;
        long j12 = ((((long) iArr2[2]) & f590M) - (((long) iArr[2]) & f590M)) + (j11 >> 32);
        iArr2[2] = (int) j12;
        long j13 = ((((long) iArr2[3]) & f590M) - (((long) iArr[3]) & f590M)) + (j12 >> 32);
        iArr2[3] = (int) j13;
        long j14 = ((((long) iArr2[4]) & f590M) - (((long) iArr[4]) & f590M)) + (j13 >> 32);
        iArr2[4] = (int) j14;
        long j15 = ((((long) iArr2[5]) & f590M) - (f590M & ((long) iArr[5]))) + (j14 >> 32);
        iArr2[5] = (int) j15;
        return (int) (j15 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[24];
        for (int i10 = 0; i10 < 6; i10++) {
            int i11 = iArr[i10];
            if (i11 != 0) {
                Pack.intToBigEndian(i11, bArr, (5 - i10) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger toBigInteger64(long[] jArr) {
        byte[] bArr = new byte[24];
        for (int i10 = 0; i10 < 3; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                Pack.longToBigEndian(j10, bArr, (2 - i10) << 3);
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
    }

    public static boolean gte(int[] iArr, int i10, int[] iArr2, int i11) {
        for (int i12 = 5; i12 >= 0; i12--) {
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
    }

    public static void copy(int[] iArr, int i10, int[] iArr2, int i11) {
        iArr2[i11] = iArr[i10];
        iArr2[i11 + 1] = iArr[i10 + 1];
        iArr2[i11 + 2] = iArr[i10 + 2];
        iArr2[i11 + 3] = iArr[i10 + 3];
        iArr2[i11 + 4] = iArr[i10 + 4];
        iArr2[i11 + 5] = iArr[i10 + 5];
    }

    public static int addTo(int[] iArr, int i10, int[] iArr2, int i11, int i12) {
        long j10 = (((long) iArr[i10]) & f590M) + (((long) iArr2[i11]) & f590M) + (((long) i12) & f590M);
        iArr2[i11] = (int) j10;
        int i13 = i11 + 1;
        long j11 = (((long) iArr[i10 + 1]) & f590M) + (((long) iArr2[i13]) & f590M) + (j10 >>> 32);
        iArr2[i13] = (int) j11;
        int i14 = i11 + 2;
        long j12 = (((long) iArr[i10 + 2]) & f590M) + (((long) iArr2[i14]) & f590M) + (j11 >>> 32);
        iArr2[i14] = (int) j12;
        int i15 = i11 + 3;
        long j13 = (((long) iArr[i10 + 3]) & f590M) + (((long) iArr2[i15]) & f590M) + (j12 >>> 32);
        iArr2[i15] = (int) j13;
        int i16 = i11 + 4;
        long j14 = (((long) iArr[i10 + 4]) & f590M) + (((long) iArr2[i16]) & f590M) + (j13 >>> 32);
        iArr2[i16] = (int) j14;
        int i17 = i11 + 5;
        long j15 = (((long) iArr[i10 + 5]) & f590M) + (f590M & ((long) iArr2[i17])) + (j14 >>> 32);
        iArr2[i17] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int sub(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = (((long) iArr[i10]) & f590M) - (((long) iArr2[i11]) & f590M);
        iArr3[i12] = (int) j10;
        long j11 = ((((long) iArr[i10 + 1]) & f590M) - (((long) iArr2[i11 + 1]) & f590M)) + (j10 >> 32);
        iArr3[i12 + 1] = (int) j11;
        long j12 = ((((long) iArr[i10 + 2]) & f590M) - (((long) iArr2[i11 + 2]) & f590M)) + (j11 >> 32);
        iArr3[i12 + 2] = (int) j12;
        long j13 = ((((long) iArr[i10 + 3]) & f590M) - (((long) iArr2[i11 + 3]) & f590M)) + (j12 >> 32);
        iArr3[i12 + 3] = (int) j13;
        long j14 = ((((long) iArr[i10 + 4]) & f590M) - (((long) iArr2[i11 + 4]) & f590M)) + (j13 >> 32);
        iArr3[i12 + 4] = (int) j14;
        long j15 = ((((long) iArr[i10 + 5]) & f590M) - (((long) iArr2[i11 + 5]) & f590M)) + (j14 >> 32);
        iArr3[i12 + 5] = (int) j15;
        return (int) (j15 >> 32);
    }

    public static int subFrom(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = (((long) iArr2[i11]) & f590M) - (((long) iArr[i10]) & f590M);
        iArr2[i11] = (int) j10;
        int i12 = i11 + 1;
        long j11 = ((((long) iArr2[i12]) & f590M) - (((long) iArr[i10 + 1]) & f590M)) + (j10 >> 32);
        iArr2[i12] = (int) j11;
        int i13 = i11 + 2;
        long j12 = ((((long) iArr2[i13]) & f590M) - (((long) iArr[i10 + 2]) & f590M)) + (j11 >> 32);
        iArr2[i13] = (int) j12;
        int i14 = i11 + 3;
        long j13 = ((((long) iArr2[i14]) & f590M) - (((long) iArr[i10 + 3]) & f590M)) + (j12 >> 32);
        iArr2[i14] = (int) j13;
        int i15 = i11 + 4;
        long j14 = ((((long) iArr2[i15]) & f590M) - (((long) iArr[i10 + 4]) & f590M)) + (j13 >> 32);
        iArr2[i15] = (int) j14;
        int i16 = i11 + 5;
        long j15 = ((((long) iArr2[i16]) & f590M) - (((long) iArr[i10 + 5]) & f590M)) + (j14 >> 32);
        iArr2[i16] = (int) j15;
        return (int) (j15 >> 32);
    }

    public static int mulAddTo(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & f590M;
        long j11 = ((long) iArr2[i11 + 1]) & f590M;
        long j12 = ((long) iArr2[i11 + 2]) & f590M;
        long j13 = ((long) iArr2[i11 + 3]) & f590M;
        long j14 = ((long) iArr2[i11 + 4]) & f590M;
        long j15 = ((long) iArr2[i11 + 5]) & f590M;
        long j16 = 0;
        int i13 = 0;
        int i14 = i12;
        while (i13 < 6) {
            long j17 = ((long) iArr[i10 + i13]) & f590M;
            long j18 = (j17 * j10) + (((long) iArr3[i14]) & f590M);
            long j19 = j11;
            iArr3[i14] = (int) j18;
            int i15 = i14 + 1;
            long j20 = (j17 * j19) + (((long) iArr3[i15]) & f590M) + (j18 >>> 32);
            iArr3[i15] = (int) j20;
            int i16 = i14 + 2;
            long j21 = (j17 * j12) + (((long) iArr3[i16]) & f590M) + (j20 >>> 32);
            iArr3[i16] = (int) j21;
            int i17 = i14 + 3;
            long j22 = (j17 * j13) + (((long) iArr3[i17]) & f590M) + (j21 >>> 32);
            iArr3[i17] = (int) j22;
            int i18 = i14 + 4;
            long j23 = (j17 * j14) + (((long) iArr3[i18]) & f590M) + (j22 >>> 32);
            iArr3[i18] = (int) j23;
            int i19 = i14 + 5;
            long j24 = (j17 * j15) + (((long) iArr3[i19]) & f590M) + (j23 >>> 32);
            iArr3[i19] = (int) j24;
            int i20 = i14 + 6;
            long j25 = (j24 >>> 32) + (((long) iArr3[i20]) & f590M) + j16;
            iArr3[i20] = (int) j25;
            j16 = j25 >>> 32;
            i13++;
            i14 = i15;
            j11 = j19;
        }
        return (int) j16;
    }

    public static void mul(int[] iArr, int i10, int[] iArr2, int i11, int[] iArr3, int i12) {
        long j10 = ((long) iArr2[i11]) & f590M;
        long j11 = ((long) iArr2[i11 + 1]) & f590M;
        long j12 = ((long) iArr2[i11 + 2]) & f590M;
        long j13 = ((long) iArr2[i11 + 3]) & f590M;
        long j14 = ((long) iArr2[i11 + 4]) & f590M;
        long j15 = ((long) iArr2[i11 + 5]) & f590M;
        long j16 = ((long) iArr[i10]) & f590M;
        long j17 = j16 * j10;
        iArr3[i12] = (int) j17;
        long j18 = (j16 * j11) + (j17 >>> 32);
        iArr3[i12 + 1] = (int) j18;
        long j19 = (j16 * j12) + (j18 >>> 32);
        iArr3[i12 + 2] = (int) j19;
        long j20 = (j16 * j13) + (j19 >>> 32);
        iArr3[i12 + 3] = (int) j20;
        long j21 = (j16 * j14) + (j20 >>> 32);
        iArr3[i12 + 4] = (int) j21;
        long j22 = (j16 * j15) + (j21 >>> 32);
        iArr3[i12 + 5] = (int) j22;
        iArr3[i12 + 6] = (int) (j22 >>> 32);
        int i13 = 1;
        int i14 = i12;
        while (i13 < 6) {
            int i15 = i14 + 1;
            long j23 = ((long) iArr[i10 + i13]) & f590M;
            int i16 = i14;
            long j24 = (j23 * j10) + (((long) iArr3[i15]) & f590M);
            iArr3[i15] = (int) j24;
            int i17 = i16 + 2;
            long j25 = (j23 * j11) + (((long) iArr3[i17]) & f590M) + (j24 >>> 32);
            iArr3[i17] = (int) j25;
            int i18 = i16 + 3;
            long j26 = (j23 * j12) + (((long) iArr3[i18]) & f590M) + (j25 >>> 32);
            iArr3[i18] = (int) j26;
            int i19 = i16 + 4;
            long j27 = (j23 * j13) + (((long) iArr3[i19]) & f590M) + (j26 >>> 32);
            iArr3[i19] = (int) j27;
            int i20 = i16 + 5;
            long j28 = (j23 * j14) + (((long) iArr3[i20]) & f590M) + (j27 >>> 32);
            iArr3[i20] = (int) j28;
            long j29 = j28 >>> 32;
            int i21 = i16 + 6;
            long j30 = (j23 * j15) + (((long) iArr3[i21]) & f590M) + j29;
            iArr3[i21] = (int) j30;
            iArr3[i16 + 7] = (int) (j30 >>> 32);
            i13++;
            i14 = i15;
        }
    }

    public static void square(int[] iArr, int i10, int[] iArr2, int i11) {
        long j10 = ((long) iArr[i10]) & f590M;
        int i12 = 0;
        int i13 = 12;
        int i14 = 5;
        while (true) {
            int i15 = i14 - 1;
            long j11 = ((long) iArr[i10 + i14]) & f590M;
            long j12 = j11 * j11;
            iArr2[(i13 - 1) + i11] = (i12 << 31) | ((int) (j12 >>> 33));
            i13 -= 2;
            iArr2[i11 + i13] = (int) (j12 >>> 1);
            i12 = (int) j12;
            if (i15 <= 0) {
                long j13 = j10 * j10;
                long j14 = (j13 >>> 33) | (((long) (i12 << 31)) & f590M);
                iArr2[i11] = (int) j13;
                int i16 = ((int) (j13 >>> 32)) & 1;
                long j15 = ((long) iArr[i10 + 1]) & f590M;
                int i17 = i11 + 2;
                long j16 = ((long) iArr2[i17]) & f590M;
                long j17 = (j15 * j10) + j14;
                int i18 = (int) j17;
                iArr2[i11 + 1] = (i18 << 1) | i16;
                long j18 = j16 + (j17 >>> 32);
                long j19 = ((long) iArr[i10 + 2]) & f590M;
                int i19 = i11 + 3;
                long j20 = ((long) iArr2[i19]) & f590M;
                int i20 = i11 + 4;
                long j21 = ((long) iArr2[i20]) & f590M;
                long j22 = (j19 * j10) + j18;
                int i21 = (int) j22;
                iArr2[i17] = (i21 << 1) | (i18 >>> 31);
                long jEszJ2B0a = MY3jR.eszJ2B0a(j19, j15, j22 >>> 32, j20);
                long j23 = j21 + (jEszJ2B0a >>> 32);
                long j24 = jEszJ2B0a & f590M;
                long j25 = ((long) iArr[i10 + 3]) & f590M;
                int i22 = i11 + 5;
                long j26 = (((long) iArr2[i22]) & f590M) + (j23 >>> 32);
                long j27 = j23 & f590M;
                int i23 = i11 + 6;
                long j28 = (((long) iArr2[i23]) & f590M) + (j26 >>> 32);
                long j29 = j26 & f590M;
                long j30 = (j25 * j10) + j24;
                int i24 = (int) j30;
                iArr2[i19] = (i21 >>> 31) | (i24 << 1);
                long jEszJ2B0a2 = MY3jR.eszJ2B0a(j25, j15, j30 >>> 32, j27);
                long jEszJ2B0a3 = MY3jR.eszJ2B0a(j25, j19, jEszJ2B0a2 >>> 32, j29);
                long j31 = jEszJ2B0a2 & f590M;
                long j32 = j28 + (jEszJ2B0a3 >>> 32);
                long j33 = jEszJ2B0a3 & f590M;
                long j34 = ((long) iArr[i10 + 4]) & f590M;
                int i25 = i11 + 7;
                long j35 = (((long) iArr2[i25]) & f590M) + (j32 >>> 32);
                long j36 = j32 & f590M;
                int i26 = i11 + 8;
                long j37 = (((long) iArr2[i26]) & f590M) + (j35 >>> 32);
                long j38 = j35 & f590M;
                long j39 = (j34 * j10) + j31;
                int i27 = (int) j39;
                iArr2[i20] = (i24 >>> 31) | (i27 << 1);
                int i28 = i27 >>> 31;
                long jEszJ2B0a4 = MY3jR.eszJ2B0a(j34, j15, j39 >>> 32, j33);
                long jEszJ2B0a5 = MY3jR.eszJ2B0a(j34, j19, jEszJ2B0a4 >>> 32, j36);
                long j40 = jEszJ2B0a4 & f590M;
                long jEszJ2B0a6 = MY3jR.eszJ2B0a(j34, j25, jEszJ2B0a5 >>> 32, j38);
                long j41 = jEszJ2B0a5 & f590M;
                long j42 = j37 + (jEszJ2B0a6 >>> 32);
                long j43 = jEszJ2B0a6 & f590M;
                long j44 = ((long) iArr[i10 + 5]) & f590M;
                int i29 = i11 + 9;
                long j45 = (((long) iArr2[i29]) & f590M) + (j42 >>> 32);
                long j46 = j42 & f590M;
                int i30 = i11 + 10;
                long j47 = (((long) iArr2[i30]) & f590M) + (j45 >>> 32);
                long j48 = j45 & f590M;
                long j49 = (j44 * j10) + j40;
                int i31 = (int) j49;
                iArr2[i22] = i28 | (i31 << 1);
                int i32 = i31 >>> 31;
                long jEszJ2B0a7 = MY3jR.eszJ2B0a(j44, j15, j49 >>> 32, j41);
                long jEszJ2B0a8 = MY3jR.eszJ2B0a(j44, j19, jEszJ2B0a7 >>> 32, j43);
                long jEszJ2B0a9 = MY3jR.eszJ2B0a(j44, j25, jEszJ2B0a8 >>> 32, j46);
                long jEszJ2B0a10 = MY3jR.eszJ2B0a(j44, j34, jEszJ2B0a9 >>> 32, j48);
                long j50 = j47 + (jEszJ2B0a10 >>> 32);
                int i33 = (int) jEszJ2B0a7;
                iArr2[i23] = i32 | (i33 << 1);
                int i34 = (int) jEszJ2B0a8;
                iArr2[i25] = (i33 >>> 31) | (i34 << 1);
                int i35 = i34 >>> 31;
                int i36 = (int) jEszJ2B0a9;
                iArr2[i26] = i35 | (i36 << 1);
                int i37 = i36 >>> 31;
                int i38 = (int) jEszJ2B0a10;
                iArr2[i29] = i37 | (i38 << 1);
                int i39 = i38 >>> 31;
                int i40 = (int) j50;
                iArr2[i30] = i39 | (i40 << 1);
                int i41 = i40 >>> 31;
                int i42 = i11 + 11;
                iArr2[i42] = ((iArr2[i42] + ((int) (j50 >>> 32))) << 1) | i41;
                return;
            }
            i14 = i15;
        }
    }
}
