package p784zs;

import Cs.RFQ3AA8;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static final int[] eszJ2B0a = {-19, -1, -1, -1, -1, -1, -1, IntCompanionObject.MAX_VALUE};
    public static final int[] aXYSYCVY = {-32595792, -7943725, 4688975, 3500415, 6194736, 33281959, -12573105, -1002827, 163343, 5703241};

    public static void aNB31q(int[] iArr) {
        for (int i10 = 0; i10 < 10; i10++) {
            iArr[i10] = 0;
        }
    }

    public static void aXYSYCVY(int[] iArr) {
        iArr[0] = iArr[0] + 1;
    }

    public static void bsO5Vo(int[] iArr, int i10, byte[] bArr, int i11) {
        int i12 = iArr[i10];
        int i13 = iArr[i10 + 1];
        int i14 = iArr[i10 + 2];
        int i15 = iArr[i10 + 3];
        int i16 = iArr[i10 + 4];
        c1pvtY((i13 << 26) | i12, bArr, i11);
        c1pvtY((i13 >>> 6) | (i14 << 20), bArr, i11 + 4);
        c1pvtY((i14 >>> 12) | (i15 << 13), bArr, i11 + 8);
        c1pvtY((i16 << 7) | (i15 >>> 19), bArr, i11 + 12);
    }

    public static void c1pvtY(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public static void ceTXybVl(int[] iArr, int i10) {
        int i11 = iArr[9];
        long j10 = ((long) (((i11 >> 24) + i10) * 19)) + ((long) iArr[0]);
        iArr[0] = ((int) j10) & 67108863;
        long j11 = (j10 >> 26) + ((long) iArr[1]);
        iArr[1] = ((int) j11) & 67108863;
        long j12 = (j11 >> 26) + ((long) iArr[2]);
        iArr[2] = ((int) j12) & 33554431;
        long j13 = (j12 >> 25) + ((long) iArr[3]);
        iArr[3] = ((int) j13) & 67108863;
        long j14 = (j13 >> 26) + ((long) iArr[4]);
        iArr[4] = ((int) j14) & 33554431;
        long j15 = (j14 >> 25) + ((long) iArr[5]);
        iArr[5] = ((int) j15) & 67108863;
        long j16 = (j15 >> 26) + ((long) iArr[6]);
        iArr[6] = ((int) j16) & 67108863;
        long j17 = (j16 >> 26) + ((long) iArr[7]);
        iArr[7] = 33554431 & ((int) j17);
        long j18 = (j17 >> 25) + ((long) iArr[8]);
        iArr[8] = 67108863 & ((int) j18);
        iArr[9] = (16777215 & i11) + ((int) (j18 >> 26));
    }

    public static void d3penA(int[] iArr, int i10, int[] iArr2) {
        f4bPf(iArr, iArr2);
        while (true) {
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                f4bPf(iArr2, iArr2);
            }
        }
    }

    public static void dUI84(int i10, int[] iArr, int i11, int[] iArr2, int i12) {
        for (int i13 = 0; i13 < 10; i13++) {
            int i14 = i12 + i13;
            int i15 = iArr2[i14];
            iArr2[i14] = i15 ^ ((iArr[i11 + i13] ^ i15) & i10);
        }
    }

    public static void eImdmIyv(int[] iArr, int[] iArr2) {
        int[] iArrZPJpxWz = zPJpxWz();
        int[] iArr3 = new int[8];
        rjljd6i(iArr, 0, iArrZPJpxWz, 0);
        fk0tr(iArrZPJpxWz);
        n84TFkA9(iArrZPJpxWz, iArr3, 0);
        RFQ3AA8.uYRSwDm(eszJ2B0a, iArr3, iArr3);
        yxejkub(iArr3, 0, iArr2);
    }

    public static void eLbhX59K(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        for (int i10 = 0; i10 < 10; i10++) {
            int i11 = iArr[i10];
            int i12 = iArr2[i10];
            iArr3[i10] = i11 + i12;
            iArr4[i10] = i11 - i12;
        }
    }

    public static int eTQUrp(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 10; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void egsKh(int[] iArr, int[] iArr2, int[] iArr3) {
        f4bPf(iArr, iArr2);
        jdF33N(iArr, iArr2, iArr2);
        int[] iArrZPJpxWz = zPJpxWz();
        f4bPf(iArr2, iArrZPJpxWz);
        jdF33N(iArr, iArrZPJpxWz, iArrZPJpxWz);
        d3penA(iArrZPJpxWz, 2, iArrZPJpxWz);
        jdF33N(iArr2, iArrZPJpxWz, iArrZPJpxWz);
        int[] iArrZPJpxWz2 = zPJpxWz();
        d3penA(iArrZPJpxWz, 5, iArrZPJpxWz2);
        jdF33N(iArrZPJpxWz, iArrZPJpxWz2, iArrZPJpxWz2);
        int[] iArrZPJpxWz3 = zPJpxWz();
        d3penA(iArrZPJpxWz2, 5, iArrZPJpxWz3);
        jdF33N(iArrZPJpxWz, iArrZPJpxWz3, iArrZPJpxWz3);
        d3penA(iArrZPJpxWz3, 10, iArrZPJpxWz);
        jdF33N(iArrZPJpxWz2, iArrZPJpxWz, iArrZPJpxWz);
        d3penA(iArrZPJpxWz, 25, iArrZPJpxWz2);
        jdF33N(iArrZPJpxWz, iArrZPJpxWz2, iArrZPJpxWz2);
        d3penA(iArrZPJpxWz2, 25, iArrZPJpxWz3);
        jdF33N(iArrZPJpxWz, iArrZPJpxWz3, iArrZPJpxWz3);
        d3penA(iArrZPJpxWz3, 50, iArrZPJpxWz);
        jdF33N(iArrZPJpxWz2, iArrZPJpxWz, iArrZPJpxWz);
        d3penA(iArrZPJpxWz, 125, iArrZPJpxWz2);
        jdF33N(iArrZPJpxWz, iArrZPJpxWz2, iArrZPJpxWz2);
        d3penA(iArrZPJpxWz2, 2, iArrZPJpxWz);
        jdF33N(iArrZPJpxWz, iArr, iArr3);
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i10 = 0; i10 < 10; i10++) {
            iArr3[i10] = iArr[i10] + iArr2[i10];
        }
    }

    public static void f4bPf(int[] iArr, int[] iArr2) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = iArr[9];
        long j10 = i10;
        long j11 = j10 * j10;
        long j12 = i11 * 2;
        long j13 = j10 * j12;
        long j14 = i12 * 2;
        long j15 = j10 * j14;
        long j16 = i11;
        long j17 = j15 + (j16 * j16);
        long j18 = i13 * 2;
        long j19 = (j12 * j14) + (j10 * j18);
        long j20 = i14 * 2;
        long j21 = (((long) i12) * j14) + (j10 * j20) + (j16 * j18);
        long j22 = (j12 * j20) + (j14 * j18);
        long j23 = j14 * j20;
        long j24 = i13;
        long j25 = j23 + (j24 * j24);
        long j26 = j24 * j20;
        long j27 = i15;
        long j28 = j27 * j27;
        long j29 = i16 * 2;
        long j30 = j27 * j29;
        long j31 = i17 * 2;
        long j32 = j27 * j31;
        long j33 = i16;
        long j34 = j32 + (j33 * j33);
        long j35 = j29 * j31;
        long j36 = i18 * 2;
        long j37 = i19 * 2;
        long j38 = (((long) i17) * j31) + (j27 * j37) + (j33 * j36);
        long j39 = (j29 * j37) + (j31 * j36);
        long j40 = j31 * j37;
        long j41 = i18;
        long j42 = j11 - (j39 * 38);
        long j43 = j13 - ((j40 + (j41 * j41)) * 38);
        long j44 = j17 - ((j41 * j37) * 38);
        long j45 = j19 - ((((long) i19) * j37) * 38);
        long j46 = j22 - j28;
        long j47 = j25 - j30;
        long j48 = j26 - j34;
        long j49 = (((long) i14) * j20) - (j35 + (j27 * j36));
        int i20 = i11 + i16;
        int i21 = i12 + i17;
        int i22 = i13 + i18;
        int i23 = i14 + i19;
        long j50 = i10 + i15;
        long j51 = j50 * j50;
        long j52 = i20 * 2;
        long j53 = j50 * j52;
        long j54 = i21 * 2;
        long j55 = i20;
        long j56 = (j50 * j54) + (j55 * j55);
        long j57 = i22 * 2;
        long j58 = (j52 * j54) + (j50 * j57);
        long j59 = i23 * 2;
        long j60 = (((long) i21) * j54) + (j50 * j59) + (j55 * j57);
        long j61 = (j52 * j59) + (j57 * j54);
        long j62 = i22;
        long j63 = (j54 * j59) + (j62 * j62);
        long j64 = j62 * j59;
        long j65 = ((long) i23) * j59;
        long j66 = j49 + (j58 - j45);
        int i24 = ((int) j66) & 67108863;
        long j67 = (j66 >> 26) + ((j60 - j21) - j38);
        int i25 = ((int) j67) & 33554431;
        long j68 = j42 + ((((j67 >> 25) + j61) - j46) * 38);
        iArr2[0] = ((int) j68) & 67108863;
        long j69 = (j68 >> 26) + j43 + ((j63 - j47) * 38);
        iArr2[1] = ((int) j69) & 67108863;
        long j70 = (j69 >> 26) + j44 + ((j64 - j48) * 38);
        iArr2[2] = ((int) j70) & 33554431;
        long j71 = (j70 >> 25) + j45 + ((j65 - j49) * 38);
        iArr2[3] = ((int) j71) & 67108863;
        long j72 = (j71 >> 26) + j21 + (j38 * 38);
        iArr2[4] = ((int) j72) & 33554431;
        long j73 = (j72 >> 25) + j46 + (j51 - j42);
        iArr2[5] = ((int) j73) & 67108863;
        long j74 = (j73 >> 26) + j47 + (j53 - j43);
        iArr2[6] = ((int) j74) & 67108863;
        long j75 = (j74 >> 26) + j48 + (j56 - j44);
        iArr2[7] = ((int) j75) & 33554431;
        long j76 = (j75 >> 25) + ((long) i24);
        iArr2[8] = ((int) j76) & 67108863;
        iArr2[9] = i25 + ((int) (j76 >> 26));
    }

    public static void fk0tr(int[] iArr) {
        int i10 = (iArr[9] >>> 23) & 1;
        ceTXybVl(iArr, i10);
        ceTXybVl(iArr, -i10);
    }

    public static void gA0EO(int[] iArr, int[] iArr2) {
        for (int i10 = 0; i10 < 10; i10++) {
            iArr2[i10] = -iArr[i10];
        }
    }

    public static boolean ivfTYNl(int[] iArr, int[] iArr2) {
        return zDWsfFRp(iArr, iArr2) != 0;
    }

    public static int jAM6dcNA(byte[] bArr, int i10) {
        return (bArr[i10 + 3] << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
    }

    public static void jdF33N(int[] iArr, int[] iArr2, int[] iArr3) {
        int i10 = iArr[0];
        int i11 = iArr2[0];
        int i12 = iArr[1];
        int i13 = iArr2[1];
        int i14 = iArr[2];
        int i15 = iArr2[2];
        int i16 = iArr[3];
        int i17 = iArr2[3];
        int i18 = iArr[4];
        int i19 = iArr2[4];
        int i20 = iArr[5];
        int i21 = iArr2[5];
        int i22 = iArr[6];
        int i23 = iArr2[6];
        int i24 = iArr[7];
        int i25 = iArr2[7];
        int i26 = iArr[8];
        int i27 = iArr2[8];
        int i28 = iArr[9];
        int i29 = iArr2[9];
        long j10 = i10;
        long j11 = i11;
        long j12 = j10 * j11;
        long j13 = i13;
        long j14 = j10 * j13;
        long j15 = i12;
        long j16 = j14 + (j15 * j11);
        long j17 = i15;
        long j18 = (j10 * j17) + (j15 * j13);
        long j19 = i14;
        long j20 = j18 + (j19 * j11);
        long j21 = ((j15 * j17) + (j19 * j13)) << 1;
        long j22 = i17;
        long j23 = j10 * j22;
        long j24 = i16;
        long j25 = j21 + j23 + (j24 * j11);
        long j26 = (j19 * j17) << 1;
        long j27 = i19;
        long j28 = i18;
        long j29 = j26 + (j10 * j27) + (j15 * j22) + (j24 * j13) + (j11 * j28);
        long j30 = ((((j15 * j27) + (j19 * j22)) + (j24 * j17)) + (j28 * j13)) << 1;
        long j31 = (((j19 * j27) + (j28 * j17)) << 1) + (j24 * j22);
        long j32 = (j24 * j27) + (j28 * j22);
        long j33 = (j28 * j27) << 1;
        long j34 = i20;
        long j35 = i21;
        long j36 = j34 * j35;
        long j37 = i23;
        long j38 = j34 * j37;
        long j39 = i22;
        long j40 = j38 + (j39 * j35);
        long j41 = i25;
        long j42 = (j34 * j41) + (j39 * j37);
        long j43 = i24;
        long j44 = i27;
        long j45 = j34 * j44;
        long j46 = i26;
        long j47 = (((j39 * j41) + (j43 * j37)) << 1) + j45 + (j46 * j35);
        long j48 = i29;
        long j49 = (j34 * j48) + (j39 * j44) + (j46 * j37);
        long j50 = i28;
        long j51 = ((j43 * j41) << 1) + j49 + (j35 * j50);
        long j52 = j12 - (((((j39 * j48) + (j43 * j44)) + (j46 * j41)) + (j50 * j37)) * 76);
        long j53 = j16 - (((((j43 * j48) + (j50 * j41)) << 1) + (j46 * j44)) * 38);
        long j54 = j20 - (((j46 * j48) + (j50 * j44)) * 38);
        long j55 = j25 - ((j50 * j48) * 76);
        long j56 = j30 - j36;
        long j57 = j31 - j40;
        long j58 = j32 - (j42 + (j43 * j35));
        long j59 = j33 - j47;
        int i30 = i11 + i21;
        int i31 = i12 + i22;
        long j60 = i10 + i20;
        long j61 = i30;
        long j62 = j60 * j61;
        long j63 = i13 + i23;
        long j64 = j60 * j63;
        long j65 = i31;
        long j66 = j64 + (j65 * j61);
        long j67 = i15 + i25;
        long j68 = i14 + i24;
        long j69 = (j60 * j67) + (j65 * j63) + (j68 * j61);
        long j70 = ((j65 * j67) + (j68 * j63)) << 1;
        long j71 = i17 + i27;
        long j72 = i16 + i26;
        long j73 = j70 + (j60 * j71) + (j72 * j61);
        long j74 = i19 + i29;
        long j75 = i18 + i28;
        long j76 = ((j68 * j67) << 1) + (j60 * j74) + (j65 * j71) + (j72 * j63) + (j75 * j61);
        long j77 = ((((j65 * j74) + (j68 * j71)) + (j72 * j67)) + (j75 * j63)) << 1;
        long j78 = (((j68 * j74) + (j67 * j75)) << 1) + (j72 * j71);
        long j79 = j59 + (j73 - j55);
        int i32 = ((int) j79) & 67108863;
        long j80 = (j79 >> 26) + ((j76 - j29) - j51);
        int i33 = ((int) j80) & 33554431;
        long j81 = j52 + ((((j80 >> 25) + j77) - j56) * 38);
        iArr3[0] = ((int) j81) & 67108863;
        long j82 = (j81 >> 26) + j53 + ((j78 - j57) * 38);
        iArr3[1] = ((int) j82) & 67108863;
        long j83 = (j82 >> 26) + j54 + ((((j72 * j74) + (j75 * j71)) - j58) * 38);
        iArr3[2] = ((int) j83) & 33554431;
        long j84 = (j83 >> 25) + j55 + ((((j75 * j74) << 1) - j59) * 38);
        iArr3[3] = ((int) j84) & 67108863;
        long j85 = (j84 >> 26) + j29 + (j51 * 38);
        iArr3[4] = ((int) j85) & 33554431;
        long j86 = (j85 >> 25) + j56 + (j62 - j52);
        iArr3[5] = ((int) j86) & 67108863;
        long j87 = (j86 >> 26) + j57 + (j66 - j53);
        iArr3[6] = ((int) j87) & 67108863;
        long j88 = (j87 >> 26) + j58 + (j69 - j54);
        iArr3[7] = ((int) j88) & 33554431;
        long j89 = (j88 >> 25) + ((long) i32);
        iArr3[8] = ((int) j89) & 67108863;
        iArr3[9] = i33 + ((int) (j89 >> 26));
    }

    public static void mK94T(int[] iArr, int[] iArr2) {
        int[] iArrZPJpxWz = zPJpxWz();
        int[] iArr3 = new int[8];
        rjljd6i(iArr, 0, iArrZPJpxWz, 0);
        fk0tr(iArrZPJpxWz);
        n84TFkA9(iArrZPJpxWz, iArr3, 0);
        RFQ3AA8.yxejkub(eszJ2B0a, iArr3, iArr3);
        yxejkub(iArr3, 0, iArr2);
    }

    public static void mTWLV(byte[] bArr, int i10, int[] iArr, int i11) {
        int iJAM6dcNA = jAM6dcNA(bArr, i10);
        int iJAM6dcNA2 = jAM6dcNA(bArr, i10 + 4);
        int iJAM6dcNA3 = jAM6dcNA(bArr, i10 + 8);
        int iJAM6dcNA4 = jAM6dcNA(bArr, i10 + 12);
        iArr[i11] = iJAM6dcNA & 67108863;
        iArr[i11 + 1] = ((iJAM6dcNA >>> 26) | (iJAM6dcNA2 << 6)) & 67108863;
        iArr[i11 + 2] = ((iJAM6dcNA2 >>> 20) | (iJAM6dcNA3 << 12)) & 33554431;
        iArr[i11 + 3] = 67108863 & ((iJAM6dcNA4 << 19) | (iJAM6dcNA3 >>> 13));
        iArr[i11 + 4] = iJAM6dcNA4 >>> 7;
    }

    public static boolean myMyVU(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrZPJpxWz = zPJpxWz();
        int[] iArrZPJpxWz2 = zPJpxWz();
        jdF33N(iArr, iArr2, iArrZPJpxWz);
        f4bPf(iArr2, iArrZPJpxWz2);
        jdF33N(iArrZPJpxWz, iArrZPJpxWz2, iArrZPJpxWz);
        f4bPf(iArrZPJpxWz2, iArrZPJpxWz2);
        jdF33N(iArrZPJpxWz2, iArrZPJpxWz, iArrZPJpxWz2);
        int[] iArrZPJpxWz3 = zPJpxWz();
        int[] iArrZPJpxWz4 = zPJpxWz();
        egsKh(iArrZPJpxWz2, iArrZPJpxWz3, iArrZPJpxWz4);
        jdF33N(iArrZPJpxWz4, iArrZPJpxWz, iArrZPJpxWz4);
        int[] iArrZPJpxWz5 = zPJpxWz();
        f4bPf(iArrZPJpxWz4, iArrZPJpxWz5);
        jdF33N(iArrZPJpxWz5, iArr2, iArrZPJpxWz5);
        sgXstV(iArrZPJpxWz5, iArr, iArrZPJpxWz3);
        fk0tr(iArrZPJpxWz3);
        if (nyeBEo(iArrZPJpxWz3)) {
            rjljd6i(iArrZPJpxWz4, 0, iArr3, 0);
            return true;
        }
        eszJ2B0a(iArrZPJpxWz5, iArr, iArrZPJpxWz3);
        fk0tr(iArrZPJpxWz3);
        if (!nyeBEo(iArrZPJpxWz3)) {
            return false;
        }
        jdF33N(iArrZPJpxWz4, aXYSYCVY, iArr3);
        return true;
    }

    public static void n84TFkA9(int[] iArr, int[] iArr2, int i10) {
        sMxPLer(iArr, 0, iArr2, i10);
        sMxPLer(iArr, 5, iArr2, i10 + 4);
    }

    public static boolean nyeBEo(int[] iArr) {
        return eTQUrp(iArr) != 0;
    }

    public static void oZ7qYn(int i10, int[] iArr) {
        int i11 = 0 - i10;
        for (int i12 = 0; i12 < 10; i12++) {
            iArr[i12] = (iArr[i12] ^ i11) - i11;
        }
    }

    public static void osx7Pl0E(int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = iArr[8];
        int i19 = i12 + (i11 >> 26);
        int i20 = i14 + (i13 >> 26);
        int i21 = i17 + (i16 >> 26);
        int i22 = iArr[9] + (i18 >> 26);
        int i23 = (i13 & 67108863) + (i19 >> 25);
        int i24 = i15 + (i20 >> 25);
        int i25 = (i18 & 67108863) + (i21 >> 25);
        int i26 = i10 + ((i22 >> 25) * 38);
        int i27 = (i11 & 67108863) + (i26 >> 26);
        int i28 = (i16 & 67108863) + (i24 >> 26);
        iArr[0] = i26 & 67108863;
        iArr[1] = i27 & 67108863;
        iArr[2] = (i19 & 33554431) + (i27 >> 26);
        iArr[3] = i23 & 67108863;
        iArr[4] = (i20 & 33554431) + (i23 >> 26);
        iArr[5] = i24 & 67108863;
        iArr[6] = i28 & 67108863;
        iArr[7] = (i21 & 33554431) + (i28 >> 26);
        iArr[8] = i25 & 67108863;
        iArr[9] = (i22 & 33554431) + (i25 >> 26);
    }

    public static void oyaOvpOs(int[] iArr, byte[] bArr, int i10) {
        bsO5Vo(iArr, 0, bArr, i10);
        bsO5Vo(iArr, 5, bArr, i10 + 16);
    }

    public static void q1ORKN(int i10, int[] iArr, int[] iArr2) {
        int i11 = 0 - i10;
        for (int i12 = 0; i12 < 10; i12++) {
            int i13 = iArr[i12];
            int i14 = iArr2[i12];
            int i15 = (i13 ^ i14) & i11;
            iArr[i12] = i13 ^ i15;
            iArr2[i12] = i14 ^ i15;
        }
    }

    public static int[] qLLw0g(int i10) {
        return new int[i10 * 10];
    }

    public static void rJCQt16(int[] iArr, int i10, int[] iArr2, int i11) {
        int i12 = iArr[i10];
        int i13 = iArr[i10 + 1];
        int i14 = iArr[i10 + 2];
        int i15 = iArr[i10 + 3];
        iArr2[i11] = i12 & 67108863;
        iArr2[i11 + 1] = ((i12 >>> 26) | (i13 << 6)) & 67108863;
        iArr2[i11 + 2] = ((i13 >>> 20) | (i14 << 12)) & 33554431;
        iArr2[i11 + 3] = 67108863 & ((i15 << 19) | (i14 >>> 13));
        iArr2[i11 + 4] = i15 >>> 7;
    }

    public static void rjljd6i(int[] iArr, int i10, int[] iArr2, int i11) {
        for (int i12 = 0; i12 < 10; i12++) {
            iArr2[i11 + i12] = iArr[i10 + i12];
        }
    }

    public static void rtsRj(int[] iArr, int i10, byte[] bArr, int i11) {
        bsO5Vo(iArr, i10, bArr, i11);
        bsO5Vo(iArr, i10 + 5, bArr, i11 + 16);
    }

    public static void sMxPLer(int[] iArr, int i10, int[] iArr2, int i11) {
        int i12 = iArr[i10];
        int i13 = iArr[i10 + 1];
        int i14 = iArr[i10 + 2];
        int i15 = iArr[i10 + 3];
        int i16 = iArr[i10 + 4];
        iArr2[i11] = (i13 << 26) | i12;
        iArr2[i11 + 1] = (i13 >>> 6) | (i14 << 20);
        iArr2[i11 + 2] = (i14 >>> 12) | (i15 << 13);
        iArr2[i11 + 3] = (i16 << 7) | (i15 >>> 19);
    }

    public static void sgXstV(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i10 = 0; i10 < 10; i10++) {
            iArr3[i10] = iArr[i10] - iArr2[i10];
        }
    }

    public static void uTIfLNK0(byte[] bArr, int i10, int[] iArr) {
        mTWLV(bArr, i10, iArr, 0);
        mTWLV(bArr, i10 + 16, iArr, 5);
        iArr[9] = iArr[9] & 16777215;
    }

    public static void uYRSwDm(byte[] bArr, int[] iArr) {
        mTWLV(bArr, 0, iArr, 0);
        mTWLV(bArr, 16, iArr, 5);
        iArr[9] = iArr[9] & 16777215;
    }

    public static void wtGiK9b(int[] iArr, int i10, int[] iArr2) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        long j10 = i10;
        long j11 = ((long) i13) * j10;
        int i20 = ((int) j11) & 33554431;
        long j12 = j11 >> 25;
        long j13 = ((long) i15) * j10;
        int i21 = ((int) j13) & 33554431;
        long j14 = ((long) i18) * j10;
        int i22 = ((int) j14) & 33554431;
        long j15 = ((long) iArr[9]) * j10;
        int i23 = ((int) j15) & 33554431;
        long j16 = ((j15 >> 25) * 38) + (((long) i11) * j10);
        iArr2[0] = ((int) j16) & 67108863;
        long j17 = (j13 >> 25) + (((long) i16) * j10);
        iArr2[5] = ((int) j17) & 67108863;
        long j18 = (j16 >> 26) + (((long) i12) * j10);
        iArr2[1] = ((int) j18) & 67108863;
        long j19 = j12 + (((long) i14) * j10);
        iArr2[3] = ((int) j19) & 67108863;
        long j20 = (j17 >> 26) + (((long) i17) * j10);
        iArr2[6] = ((int) j20) & 67108863;
        long j21 = (j14 >> 25) + (((long) i19) * j10);
        iArr2[8] = ((int) j21) & 67108863;
        iArr2[2] = i20 + ((int) (j18 >> 26));
        iArr2[4] = i21 + ((int) (j19 >> 26));
        iArr2[7] = i22 + ((int) (j20 >> 26));
        iArr2[9] = i23 + ((int) (j21 >> 26));
    }

    public static void ydGaB1bU(int[] iArr) {
        iArr[0] = iArr[0] - 1;
    }

    public static void yxejkub(int[] iArr, int i10, int[] iArr2) {
        rJCQt16(iArr, i10, iArr2, 0);
        rJCQt16(iArr, i10 + 4, iArr2, 5);
        iArr2[9] = iArr2[9] & 16777215;
    }

    public static void z3luKc(int[] iArr) {
        iArr[0] = 1;
        for (int i10 = 1; i10 < 10; i10++) {
            iArr[i10] = 0;
        }
    }

    public static int zDWsfFRp(int[] iArr, int[] iArr2) {
        int i10 = 0;
        for (int i11 = 0; i11 < 10; i11++) {
            i10 |= iArr[i11] ^ iArr2[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static int[] zPJpxWz() {
        return new int[10];
    }
}
