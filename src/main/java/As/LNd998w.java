package As;

import Cs.GU39Hcg;
import Cs.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LNd998w {
    public static final int[] eszJ2B0a = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, 268435456};
    public static final int[] aXYSYCVY = {-1424848535, -487721339, 580428573, 1745064566, -770181698, 1036971123, 461123738, -1582065343, 1268693629, -889041821, -731974758, 43769659, 0, 0, 0, 16777216};

    public static void aXYSYCVY(byte[] bArr, int[] iArr) {
        MY3jR.zDWsfFRp(bArr, 0, iArr, 0, 8);
    }

    public static void dUI84(int i10, int[] iArr) {
        SFMiYa.rjljd6i(8, (~iArr[0]) & 1, eszJ2B0a, iArr);
        SFMiYa.egsKh(8, iArr, 1);
    }

    public static void eLbhX59K(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[12];
        GU39Hcg.mK94T(iArr, iArr2, iArr4);
        if (iArr2[3] < 0) {
            GU39Hcg.eLbhX59K(eszJ2B0a, 0, iArr4, 4, 0);
            GU39Hcg.d3penA(iArr, 0, iArr4, 4, 0);
        }
        byte[] bArr = new byte[48];
        MY3jR.dUI84(iArr4, 0, 12, bArr, 0);
        aXYSYCVY(zDWsfFRp(bArr), iArr3);
    }

    public static boolean eszJ2B0a(byte[] bArr, int[] iArr) {
        aXYSYCVY(bArr, iArr);
        return !GU39Hcg.rtsRj(iArr, eszJ2B0a);
    }

    public static byte[] ivfTYNl(byte[] bArr) {
        long jELbhX59K = ((long) MY3jR.eLbhX59K(bArr, 0)) & 4294967295L;
        long jAXYSYCVY = ((long) (MY3jR.aXYSYCVY(bArr, 4) << 4)) & 4294967295L;
        long jELbhX59K2 = ((long) MY3jR.eLbhX59K(bArr, 7)) & 4294967295L;
        long jAXYSYCVY2 = ((long) (MY3jR.aXYSYCVY(bArr, 11) << 4)) & 4294967295L;
        long jELbhX59K3 = ((long) MY3jR.eLbhX59K(bArr, 14)) & 4294967295L;
        long jAXYSYCVY3 = ((long) (MY3jR.aXYSYCVY(bArr, 18) << 4)) & 4294967295L;
        long jELbhX59K4 = ((long) MY3jR.eLbhX59K(bArr, 21)) & 4294967295L;
        long jAXYSYCVY4 = ((long) (MY3jR.aXYSYCVY(bArr, 25) << 4)) & 4294967295L;
        long jELbhX59K5 = ((long) MY3jR.eLbhX59K(bArr, 28)) & 4294967295L;
        long jAXYSYCVY5 = ((long) (MY3jR.aXYSYCVY(bArr, 32) << 4)) & 4294967295L;
        long jELbhX59K6 = ((long) MY3jR.eLbhX59K(bArr, 35)) & 4294967295L;
        long jAXYSYCVY6 = ((long) (MY3jR.aXYSYCVY(bArr, 39) << 4)) & 4294967295L;
        long jELbhX59K7 = ((long) MY3jR.eLbhX59K(bArr, 42)) & 4294967295L;
        long jAXYSYCVY7 = ((long) (MY3jR.aXYSYCVY(bArr, 46) << 4)) & 4294967295L;
        long jELbhX59K8 = MY3jR.eLbhX59K(bArr, 49);
        long j10 = jELbhX59K8 & 4294967295L;
        long jAXYSYCVY8 = ((long) (MY3jR.aXYSYCVY(bArr, 53) << 4)) & 4294967295L;
        long jELbhX59K9 = MY3jR.eLbhX59K(bArr, 56);
        long jAXYSYCVY9 = ((long) (MY3jR.aXYSYCVY(bArr, 60) << 4)) & 4294967295L;
        long j11 = ((long) bArr[63]) & 255;
        long j12 = jAXYSYCVY9 + ((jELbhX59K9 & 4294967295L) >> 28);
        long j13 = jELbhX59K9 & 268435455;
        long j14 = (jELbhX59K7 - (j11 * (-6428113))) - (j12 * 5343);
        long j15 = (jELbhX59K5 - (j12 * (-50998291))) - (j13 * 19280294);
        long j16 = ((jAXYSYCVY5 - (j11 * (-50998291))) - (j12 * 19280294)) - (j13 * 127719000);
        long j17 = ((jELbhX59K6 - (j11 * 19280294)) - (j12 * 127719000)) - (j13 * (-6428113));
        long j18 = ((jAXYSYCVY6 - (j11 * 127719000)) - (j12 * (-6428113))) - (j13 * 5343);
        long j19 = jAXYSYCVY8 + (j10 >> 28);
        long j20 = jELbhX59K8 & 268435455;
        long j21 = j17 - (j19 * 5343);
        long j22 = (j16 - (j19 * (-6428113))) - (j20 * 5343);
        long j23 = (jAXYSYCVY7 - (j11 * 5343)) + (j14 >> 28);
        long j24 = ((jELbhX59K4 - (j19 * (-50998291))) - (j20 * 19280294)) - (j23 * 127719000);
        long j25 = (((jAXYSYCVY4 - (j13 * (-50998291))) - (j19 * 19280294)) - (j20 * 127719000)) - (j23 * (-6428113));
        long j26 = ((j15 - (j19 * 127719000)) - (j20 * (-6428113))) - (j23 * 5343);
        long j27 = (j14 & 268435455) + (j18 >> 28);
        long j28 = (jELbhX59K3 - (j23 * (-50998291))) - (j27 * 19280294);
        long j29 = ((jAXYSYCVY3 - (j20 * (-50998291))) - (j23 * 19280294)) - (j27 * 127719000);
        long j30 = j25 - (j27 * 5343);
        long j31 = (j18 & 268435455) + (j21 >> 28);
        long j32 = (jAXYSYCVY2 - (j27 * (-50998291))) - (j31 * 19280294);
        long j33 = (j24 - (j27 * (-6428113))) - (j31 * 5343);
        long j34 = (j21 & 268435455) + (j22 >> 28);
        long j35 = jAXYSYCVY - (j34 * (-50998291));
        long j36 = (jELbhX59K2 - (j31 * (-50998291))) - (j34 * 19280294);
        long j37 = j32 - (j34 * 127719000);
        long j38 = (j28 - (j31 * 127719000)) - (j34 * (-6428113));
        long j39 = (j29 - (j31 * (-6428113))) - (j34 * 5343);
        long j40 = j26 + (j30 >> 28);
        long j41 = j30 & 268435455;
        long j42 = (j22 & 268435455) + (j40 >> 28);
        long j43 = j40 & 268435455;
        long j44 = j43 >>> 27;
        long j45 = j42 + j44;
        long j46 = jELbhX59K - (j45 * (-50998291));
        long j47 = j36 - (j45 * 127719000);
        long j48 = j37 - (j45 * (-6428113));
        long j49 = j38 - (j45 * 5343);
        long j50 = (j35 - (j45 * 19280294)) + (j46 >> 28);
        long j51 = j46 & 268435455;
        long j52 = j47 + (j50 >> 28);
        long j53 = j48 + (j52 >> 28);
        long j54 = j49 + (j53 >> 28);
        long j55 = j39 + (j54 >> 28);
        long j56 = j33 + (j55 >> 28);
        long j57 = j41 + (j56 >> 28);
        long j58 = j43 + (j57 >> 28);
        long j59 = (j58 >> 28) - j44;
        long j60 = j51 + (j59 & (-50998291));
        long j61 = (j50 & 268435455) + (j59 & 19280294) + (j60 >> 28);
        long j62 = (j52 & 268435455) + (j59 & 127719000) + (j61 >> 28);
        long j63 = (j53 & 268435455) + (j59 & (-6428113)) + (j62 >> 28);
        long j64 = (j54 & 268435455) + (j59 & 5343) + (j63 >> 28);
        long j65 = (j55 & 268435455) + (j64 >> 28);
        long j66 = (j56 & 268435455) + (j65 >> 28);
        long j67 = (j57 & 268435455) + (j66 >> 28);
        long j68 = (j58 & 268435455) + (j67 >> 28);
        long j69 = j67 & 268435455;
        byte[] bArr2 = new byte[32];
        MY3jR.oZ7qYn((j60 & 268435455) | ((j61 & 268435455) << 28), bArr2, 0);
        MY3jR.oZ7qYn((j62 & 268435455) | ((j63 & 268435455) << 28), bArr2, 7);
        MY3jR.oZ7qYn(((j65 & 268435455) << 28) | (j64 & 268435455), bArr2, 14);
        MY3jR.oZ7qYn((j69 << 28) | (j66 & 268435455), bArr2, 21);
        MY3jR.osx7Pl0E((int) j68, bArr2, 28);
        return bArr2;
    }

    public static boolean osx7Pl0E(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        System.arraycopy(aXYSYCVY, 0, iArr4, 0, 16);
        int[] iArr5 = new int[16];
        GU39Hcg.z3luKc(iArr, iArr5);
        iArr5[0] = iArr5[0] + 1;
        int[] iArr6 = new int[16];
        int[] iArr7 = eszJ2B0a;
        GU39Hcg.eImdmIyv(iArr7, iArr, iArr6);
        int[] iArr8 = new int[16];
        int[] iArr9 = new int[4];
        System.arraycopy(iArr7, 0, iArr9, 0, 4);
        int[] iArr10 = new int[4];
        System.arraycopy(iArr, 0, iArr10, 0, 4);
        int[] iArr11 = new int[4];
        iArr11[0] = 1;
        int i10 = 1016;
        int[] iArr12 = iArr11;
        int[] iArr13 = new int[4];
        int[] iArr14 = iArr9;
        int[] iArr15 = iArr10;
        int i11 = 15;
        int iZDWsfFRp = XbU7b.zDWsfFRp(15, iArr5);
        int[] iArr16 = iArr4;
        int[] iArr17 = iArr5;
        while (iZDWsfFRp > 254) {
            i10--;
            if (i10 < 0) {
                return false;
            }
            int iELbhX59K = XbU7b.eLbhX59K(i11, iArr6) - iZDWsfFRp;
            int i12 = iELbhX59K & (~(iELbhX59K >> 31));
            if (iArr6[i11] < 0) {
                XbU7b.eszJ2B0a(i11, i12, iArr16, iArr17, iArr6, iArr8);
                XbU7b.aXYSYCVY(3, i12, iArr14, iArr13, iArr15, iArr12);
            } else {
                XbU7b.osx7Pl0E(i11, i12, iArr16, iArr17, iArr6, iArr8);
                XbU7b.dUI84(3, i12, iArr14, iArr13, iArr15, iArr12);
            }
            int[] iArr18 = iArr15;
            int[] iArr19 = iArr12;
            if (XbU7b.ivfTYNl(i11, iArr16, iArr17)) {
                int i13 = iZDWsfFRp >>> 5;
                int iZDWsfFRp2 = XbU7b.zDWsfFRp(i13, iArr16);
                int[] iArr20 = iArr17;
                iArr17 = iArr16;
                iArr16 = iArr20;
                i11 = i13;
                iZDWsfFRp = iZDWsfFRp2;
                iArr15 = iArr14;
                iArr12 = iArr13;
                iArr13 = iArr19;
                iArr14 = iArr18;
            } else {
                iArr12 = iArr19;
                iArr15 = iArr18;
            }
        }
        System.arraycopy(iArr15, 0, iArr2, 0, 4);
        System.arraycopy(iArr12, 0, iArr3, 0, 4);
        return true;
    }

    public static byte[] zDWsfFRp(byte[] bArr) {
        long jELbhX59K = ((long) MY3jR.eLbhX59K(bArr, 0)) & 4294967295L;
        long jAXYSYCVY = ((long) (MY3jR.aXYSYCVY(bArr, 4) << 4)) & 4294967295L;
        long jELbhX59K2 = ((long) MY3jR.eLbhX59K(bArr, 7)) & 4294967295L;
        long jAXYSYCVY2 = ((long) (MY3jR.aXYSYCVY(bArr, 11) << 4)) & 4294967295L;
        long jELbhX59K3 = ((long) MY3jR.eLbhX59K(bArr, 14)) & 4294967295L;
        long jAXYSYCVY3 = ((long) (MY3jR.aXYSYCVY(bArr, 18) << 4)) & 4294967295L;
        long jELbhX59K4 = ((long) MY3jR.eLbhX59K(bArr, 21)) & 4294967295L;
        long jAXYSYCVY4 = ((long) (MY3jR.aXYSYCVY(bArr, 25) << 4)) & 4294967295L;
        long jELbhX59K5 = ((long) MY3jR.eLbhX59K(bArr, 28)) & 4294967295L;
        long jAXYSYCVY5 = MY3jR.aXYSYCVY(bArr, 32) << 4;
        long j10 = jAXYSYCVY5 & 4294967295L;
        long jELbhX59K6 = MY3jR.eLbhX59K(bArr, 35);
        long j11 = jELbhX59K6 & 4294967295L;
        long jAXYSYCVY6 = MY3jR.aXYSYCVY(bArr, 39) << 4;
        long j12 = jAXYSYCVY6 & 4294967295L;
        long jELbhX59K7 = MY3jR.eLbhX59K(bArr, 42);
        long jEszJ2B0a = (((long) (MY3jR.eszJ2B0a(bArr, 46) << 4)) & 4294967295L) + ((jELbhX59K7 & 4294967295L) >> 28);
        long j13 = jELbhX59K5 - (jEszJ2B0a * 5343);
        long j14 = (jELbhX59K7 & 268435455) + (j12 >> 28);
        long j15 = (jELbhX59K3 - (jEszJ2B0a * (-50998291))) - (j14 * 19280294);
        long j16 = (jAXYSYCVY3 - (jEszJ2B0a * 19280294)) - (j14 * 127719000);
        long j17 = (jELbhX59K4 - (jEszJ2B0a * 127719000)) - (j14 * (-6428113));
        long j18 = (jAXYSYCVY4 - (jEszJ2B0a * (-6428113))) - (j14 * 5343);
        long j19 = (jAXYSYCVY6 & 268435455) + (j11 >> 28);
        long j20 = (jAXYSYCVY2 - (j14 * (-50998291))) - (j19 * 19280294);
        long j21 = j17 - (j19 * 5343);
        long j22 = (jELbhX59K6 & 268435455) + (j10 >> 28);
        long j23 = jAXYSYCVY - (j22 * (-50998291));
        long j24 = (jELbhX59K2 - (j19 * (-50998291))) - (j22 * 19280294);
        long j25 = j20 - (j22 * 127719000);
        long j26 = (j15 - (j19 * 127719000)) - (j22 * (-6428113));
        long j27 = (j16 - (j19 * (-6428113))) - (j22 * 5343);
        long j28 = j13 + (j18 >> 28);
        long j29 = (jAXYSYCVY5 & 268435455) + (j28 >> 28);
        long j30 = j28 & 268435455;
        long j31 = j30 >>> 27;
        long j32 = j29 + j31;
        long j33 = jELbhX59K - (j32 * (-50998291));
        long j34 = j24 - (j32 * 127719000);
        long j35 = j25 - (j32 * (-6428113));
        long j36 = j26 - (j32 * 5343);
        long j37 = (j23 - (j32 * 19280294)) + (j33 >> 28);
        long j38 = j33 & 268435455;
        long j39 = j34 + (j37 >> 28);
        long j40 = j35 + (j39 >> 28);
        long j41 = j36 + (j40 >> 28);
        long j42 = j27 + (j41 >> 28);
        long j43 = j21 + (j42 >> 28);
        long j44 = (j18 & 268435455) + (j43 >> 28);
        long j45 = j30 + (j44 >> 28);
        long j46 = (j45 >> 28) - j31;
        long j47 = j38 + (j46 & (-50998291));
        long j48 = (j37 & 268435455) + (j46 & 19280294) + (j47 >> 28);
        long j49 = (j39 & 268435455) + (j46 & 127719000) + (j48 >> 28);
        long j50 = (j40 & 268435455) + (j46 & (-6428113)) + (j49 >> 28);
        long j51 = (j41 & 268435455) + (j46 & 5343) + (j50 >> 28);
        long j52 = (j42 & 268435455) + (j51 >> 28);
        long j53 = (j43 & 268435455) + (j52 >> 28);
        long j54 = (j44 & 268435455) + (j53 >> 28);
        long j55 = (j45 & 268435455) + (j54 >> 28);
        long j56 = 268435455 & j54;
        byte[] bArr2 = new byte[64];
        MY3jR.oZ7qYn((j47 & 268435455) | ((j48 & 268435455) << 28), bArr2, 0);
        MY3jR.oZ7qYn((j49 & 268435455) | ((j50 & 268435455) << 28), bArr2, 7);
        MY3jR.oZ7qYn(((j52 & 268435455) << 28) | (j51 & 268435455), bArr2, 14);
        MY3jR.oZ7qYn((j56 << 28) | (j53 & 268435455), bArr2, 21);
        MY3jR.osx7Pl0E((int) j55, bArr2, 28);
        return bArr2;
    }
}
