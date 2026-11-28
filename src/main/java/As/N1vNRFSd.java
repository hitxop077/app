package As;

import Cs.Lx1jI;
import Cs.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd {
    public static final int[] eszJ2B0a = {-1420278541, 595116690, -1916432555, 560775794, -1361693040, -1001465015, 2093622249, -1, -1, -1, -1, -1, -1, 1073741823};
    public static final int[] aXYSYCVY = {463601321, -1045562440, 1239460018, -1189350089, -412821483, 1160071467, -1564970643, 1256291574, -1170454588, -240530412, 2118977290, -1845154869, -1618855054, -1019204973, 1437344377, -1849925303, 1189267370, 280387897, -680846520, -500732508, -1100672524, -1, -1, -1, -1, -1, -1, 268435455};

    public static void aXYSYCVY(byte[] bArr, int[] iArr) {
        MY3jR.zDWsfFRp(bArr, 0, iArr, 0, 14);
    }

    public static void dUI84(int i10, int[] iArr, int[] iArr2) {
        iArr2[14] = (1 << (i10 - 448)) + SFMiYa.oZ7qYn(14, 1 & (~iArr[0]), iArr, eszJ2B0a, iArr2);
        SFMiYa.egsKh(15, iArr2, 0);
    }

    public static void eLbhX59K(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[22];
        SFMiYa.wtGiK9b(iArr2, 0, 8, iArr, 0, 14, iArr4, 0);
        if (iArr2[7] < 0) {
            SFMiYa.zDWsfFRp(14, eszJ2B0a, 0, iArr4, 8);
            SFMiYa.yiLiUsMh(14, iArr, 0, iArr4, 8);
        }
        byte[] bArr = new byte[88];
        MY3jR.dUI84(iArr4, 0, 22, bArr, 0);
        aXYSYCVY(zDWsfFRp(bArr), iArr3);
    }

    public static boolean eszJ2B0a(byte[] bArr, int[] iArr) {
        if (bArr[56] != 0) {
            return false;
        }
        aXYSYCVY(bArr, iArr);
        return !SFMiYa.n84TFkA9(14, iArr, eszJ2B0a);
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
        long jELbhX59K8 = ((long) MY3jR.eLbhX59K(bArr, 49)) & 4294967295L;
        long jAXYSYCVY8 = ((long) (MY3jR.aXYSYCVY(bArr, 53) << 4)) & 4294967295L;
        long jELbhX59K9 = ((long) MY3jR.eLbhX59K(bArr, 56)) & 4294967295L;
        long jAXYSYCVY9 = ((long) (MY3jR.aXYSYCVY(bArr, 60) << 4)) & 4294967295L;
        long jELbhX59K10 = ((long) MY3jR.eLbhX59K(bArr, 63)) & 4294967295L;
        long jAXYSYCVY10 = ((long) (MY3jR.aXYSYCVY(bArr, 67) << 4)) & 4294967295L;
        long jELbhX59K11 = ((long) MY3jR.eLbhX59K(bArr, 70)) & 4294967295L;
        long jAXYSYCVY11 = ((long) (MY3jR.aXYSYCVY(bArr, 74) << 4)) & 4294967295L;
        long jELbhX59K12 = ((long) MY3jR.eLbhX59K(bArr, 77)) & 4294967295L;
        long jAXYSYCVY12 = ((long) (MY3jR.aXYSYCVY(bArr, 81) << 4)) & 4294967295L;
        long jELbhX59K13 = MY3jR.eLbhX59K(bArr, 84);
        long j10 = jELbhX59K13 & 4294967295L;
        long jAXYSYCVY13 = ((long) (MY3jR.aXYSYCVY(bArr, 88) << 4)) & 4294967295L;
        long jELbhX59K14 = MY3jR.eLbhX59K(bArr, 91);
        long j11 = jELbhX59K14 & 4294967295L;
        long jAXYSYCVY14 = ((long) (MY3jR.aXYSYCVY(bArr, 95) << 4)) & 4294967295L;
        long jELbhX59K15 = MY3jR.eLbhX59K(bArr, 98);
        long j12 = jELbhX59K15 & 4294967295L;
        long jAXYSYCVY15 = ((long) (MY3jR.aXYSYCVY(bArr, 102) << 4)) & 4294967295L;
        long jELbhX59K16 = MY3jR.eLbhX59K(bArr, 105);
        long j13 = jELbhX59K16 & 4294967295L;
        long jAXYSYCVY16 = ((long) (MY3jR.aXYSYCVY(bArr, 109) << 4)) & 4294967295L;
        long jEszJ2B0a = ((long) MY3jR.eszJ2B0a(bArr, 112)) & 4294967295L;
        long j14 = jAXYSYCVY16 + (j13 >>> 28);
        long j15 = jELbhX59K16 & 268435455;
        long j16 = jAXYSYCVY11 + (jEszJ2B0a * 227822194) + (j14 * 149865618);
        long j17 = jELbhX59K12 + (jEszJ2B0a * 149865618) + (j14 * 550336261);
        long j18 = jAXYSYCVY8 + (j14 * 43969588) + (j15 * 30366549);
        long j19 = jELbhX59K9 + (jEszJ2B0a * 43969588) + (j14 * 30366549) + (j15 * 163752818);
        long j20 = jAXYSYCVY9 + (jEszJ2B0a * 30366549) + (j14 * 163752818) + (j15 * 258169998);
        long j21 = jELbhX59K10 + (jEszJ2B0a * 163752818) + (j14 * 258169998) + (j15 * 96434764);
        long j22 = jAXYSYCVY10 + (jEszJ2B0a * 258169998) + (j14 * 96434764) + (j15 * 227822194);
        long j23 = jELbhX59K11 + (jEszJ2B0a * 96434764) + (j14 * 227822194) + (j15 * 149865618);
        long j24 = jAXYSYCVY15 + (j12 >>> 28);
        long j25 = jELbhX59K15 & 268435455;
        long j26 = j22 + (j24 * 149865618);
        long j27 = j23 + (j24 * 550336261);
        long j28 = jAXYSYCVY7 + (j24 * 43969588) + (j25 * 30366549);
        long j29 = jELbhX59K8 + (j15 * 43969588) + (j24 * 30366549) + (j25 * 163752818);
        long j30 = j18 + (j24 * 163752818) + (j25 * 258169998);
        long j31 = j19 + (j24 * 258169998) + (j25 * 96434764);
        long j32 = j20 + (j24 * 96434764) + (j25 * 227822194);
        long j33 = j21 + (j24 * 227822194) + (j25 * 149865618);
        long j34 = jAXYSYCVY14 + (j11 >>> 28);
        long j35 = jELbhX59K14 & 268435455;
        long j36 = j33 + (j34 * 550336261);
        long j37 = jAXYSYCVY6 + (j34 * 43969588) + (j35 * 30366549);
        long j38 = jELbhX59K7 + (j25 * 43969588) + (j34 * 30366549) + (j35 * 163752818);
        long j39 = j28 + (j34 * 163752818) + (j35 * 258169998);
        long j40 = j29 + (j34 * 258169998) + (j35 * 96434764);
        long j41 = j30 + (j34 * 96434764) + (j35 * 227822194);
        long j42 = j31 + (j34 * 227822194) + (j35 * 149865618);
        long j43 = j32 + (j34 * 149865618) + (j35 * 550336261);
        long j44 = jAXYSYCVY13 + (j10 >>> 28);
        long j45 = j16 + (j15 * 550336261) + (j27 >>> 28);
        long j46 = j17 + (j45 >>> 28);
        long j47 = jAXYSYCVY12 + (jEszJ2B0a * 550336261) + (j46 >>> 28);
        long j48 = j46 & 268435455;
        long j49 = (jELbhX59K13 & 268435455) + (j47 >>> 28);
        long j50 = j47 & 268435455;
        long j51 = j39 + (j44 * 96434764) + (j49 * 227822194) + (j50 * 149865618);
        long j52 = j40 + (j44 * 227822194) + (j49 * 149865618) + (j50 * 550336261);
        long j53 = jAXYSYCVY4 + (j50 * 43969588) + (j48 * 30366549);
        long j54 = jELbhX59K5 + (j49 * 43969588) + (j50 * 30366549) + (j48 * 163752818);
        long j55 = jAXYSYCVY5 + (j44 * 43969588) + (j49 * 30366549) + (j50 * 163752818) + (j48 * 258169998);
        long j56 = jELbhX59K6 + (j35 * 43969588) + (j44 * 30366549) + (j49 * 163752818) + (j50 * 258169998) + (j48 * 96434764);
        long j57 = j37 + (j44 * 163752818) + (j49 * 258169998) + (j50 * 96434764) + (j48 * 227822194);
        long j58 = j38 + (j44 * 258169998) + (j49 * 96434764) + (j50 * 227822194) + (j48 * 149865618);
        long j59 = j36 + (j43 >>> 28);
        long j60 = j43 & 268435455;
        long j61 = j26 + (j25 * 550336261) + (j59 >>> 28);
        long j62 = j59 & 268435455;
        long j63 = (j27 & 268435455) + (j61 >>> 28);
        long j64 = j61 & 268435455;
        long j65 = (j45 & 268435455) + (j63 >>> 28);
        long j66 = j63 & 268435455;
        long j67 = j41 + (j44 * 149865618) + (j49 * 550336261) + (j52 >>> 28);
        long j68 = j42 + (j44 * 550336261) + (j67 >>> 28);
        long j69 = j60 + (j68 >>> 28);
        long j70 = j62 + (j69 >>> 28);
        long j71 = j69 & 268435455;
        long j72 = ((j68 & 268435455) * 4) + ((j67 & 268435455) >>> 26) + 1;
        long j73 = jELbhX59K + (78101261 * j72);
        long j74 = jELbhX59K2 + (j70 * 43969588) + (30366549 * j71) + (175155932 * j72);
        long j75 = jAXYSYCVY2 + (j64 * 43969588) + (j70 * 30366549) + (163752818 * j71) + (64542499 * j72);
        long j76 = jELbhX59K3 + (j66 * 43969588) + (j64 * 30366549) + (j70 * 163752818) + (258169998 * j71) + (158326419 * j72);
        long j77 = jAXYSYCVY3 + (j65 * 43969588) + (j66 * 30366549) + (j64 * 163752818) + (j70 * 258169998) + (96434764 * j71) + (191173276 * j72);
        long j78 = jELbhX59K4 + (j48 * 43969588) + (j65 * 30366549) + (j66 * 163752818) + (j64 * 258169998) + (j70 * 96434764) + (227822194 * j71) + (104575268 * j72);
        long j79 = j53 + (j65 * 163752818) + (j66 * 258169998) + (j64 * 96434764) + (j70 * 227822194) + (149865618 * j71) + (j72 * 137584065);
        long j80 = jAXYSYCVY + (43969588 * j71) + (141809365 * j72) + (j73 >>> 28);
        long j81 = j73 & 268435455;
        long j82 = j74 + (j80 >>> 28);
        long j83 = j75 + (j82 >>> 28);
        long j84 = j76 + (j83 >>> 28);
        long j85 = j77 + (j84 >>> 28);
        long j86 = j78 + (j85 >>> 28);
        long j87 = j79 + (j86 >>> 28);
        long j88 = j54 + (j65 * 258169998) + (j66 * 96434764) + (j64 * 227822194) + (j70 * 149865618) + (j71 * 550336261) + (j87 >>> 28);
        long j89 = j55 + (j65 * 96434764) + (j66 * 227822194) + (j64 * 149865618) + (j70 * 550336261) + (j88 >>> 28);
        long j90 = j56 + (j65 * 227822194) + (j66 * 149865618) + (j64 * 550336261) + (j89 >>> 28);
        long j91 = j89 & 268435455;
        long j92 = j57 + (j65 * 149865618) + (j66 * 550336261) + (j90 >>> 28);
        long j93 = j90 & 268435455;
        long j94 = j58 + (j65 * 550336261) + (j92 >>> 28);
        long j95 = j92 & 268435455;
        long j96 = j51 + (j48 * 550336261) + (j94 >>> 28);
        long j97 = j94 & 268435455;
        long j98 = (j52 & 268435455) + (j96 >>> 28);
        long j99 = j96 & 268435455;
        long j100 = (j67 & 67108863) + (j98 >>> 28);
        long j101 = j98 & 268435455;
        long j102 = (j100 >>> 26) - 1;
        long j103 = j81 - (j102 & 78101261);
        long j104 = ((j80 & 268435455) - (j102 & 141809365)) + (j103 >> 28);
        long j105 = ((j82 & 268435455) - (j102 & 175155932)) + (j104 >> 28);
        long j106 = ((j83 & 268435455) - (j102 & 64542499)) + (j105 >> 28);
        long j107 = ((j84 & 268435455) - (j102 & 158326419)) + (j106 >> 28);
        long j108 = ((j85 & 268435455) - (j102 & 191173276)) + (j107 >> 28);
        long j109 = ((j86 & 268435455) - (j102 & 104575268)) + (j108 >> 28);
        long j110 = ((j87 & 268435455) - (j102 & 137584065)) + (j109 >> 28);
        long j111 = (j88 & 268435455) + (j110 >> 28);
        long j112 = j91 + (j111 >> 28);
        long j113 = j93 + (j112 >> 28);
        long j114 = j95 + (j113 >> 28);
        long j115 = j97 + (j114 >> 28);
        long j116 = j99 + (j115 >> 28);
        long j117 = j101 + (j116 >> 28);
        byte[] bArr2 = new byte[57];
        MY3jR.oZ7qYn((j103 & 268435455) | ((j104 & 268435455) << 28), bArr2, 0);
        MY3jR.oZ7qYn((j105 & 268435455) | ((j106 & 268435455) << 28), bArr2, 7);
        MY3jR.oZ7qYn(((j108 & 268435455) << 28) | (j107 & 268435455), bArr2, 14);
        MY3jR.oZ7qYn(((j110 & 268435455) << 28) | (j109 & 268435455), bArr2, 21);
        MY3jR.oZ7qYn(((j112 & 268435455) << 28) | (j111 & 268435455), bArr2, 28);
        MY3jR.oZ7qYn((j113 & 268435455) | ((j114 & 268435455) << 28), bArr2, 35);
        MY3jR.oZ7qYn((j115 & 268435455) | ((j116 & 268435455) << 28), bArr2, 42);
        MY3jR.oZ7qYn((j117 & 268435455) | (((j100 & 67108863) + (j117 >> 28)) << 28), bArr2, 49);
        return bArr2;
    }

    public static boolean osx7Pl0E(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[28];
        System.arraycopy(aXYSYCVY, 0, iArr4, 0, 28);
        int[] iArr5 = new int[28];
        Lx1jI.rjljd6i(iArr, iArr5);
        iArr5[0] = iArr5[0] + 1;
        int[] iArr6 = new int[28];
        int[] iArr7 = eszJ2B0a;
        Lx1jI.oZ7qYn(iArr7, iArr, iArr6);
        int[] iArr8 = new int[28];
        int[] iArr9 = new int[8];
        System.arraycopy(iArr7, 0, iArr9, 0, 8);
        int[] iArr10 = new int[8];
        System.arraycopy(iArr, 0, iArr10, 0, 8);
        int[] iArr11 = new int[8];
        iArr11[0] = 1;
        int i10 = 1788;
        int[] iArr12 = iArr11;
        int[] iArr13 = new int[8];
        int[] iArr14 = iArr9;
        int[] iArr15 = iArr10;
        int i11 = 27;
        int iZDWsfFRp = XbU7b.zDWsfFRp(27, iArr5);
        int[] iArr16 = iArr4;
        int[] iArr17 = iArr5;
        while (iZDWsfFRp > 447) {
            i10--;
            if (i10 < 0) {
                return false;
            }
            int iELbhX59K = XbU7b.eLbhX59K(i11, iArr6) - iZDWsfFRp;
            int i12 = iELbhX59K & (~(iELbhX59K >> 31));
            if (iArr6[i11] < 0) {
                XbU7b.eszJ2B0a(i11, i12, iArr16, iArr17, iArr6, iArr8);
                XbU7b.aXYSYCVY(7, i12, iArr14, iArr13, iArr15, iArr12);
            } else {
                XbU7b.osx7Pl0E(i11, i12, iArr16, iArr17, iArr6, iArr8);
                XbU7b.dUI84(7, i12, iArr14, iArr13, iArr15, iArr12);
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
        System.arraycopy(iArr15, 0, iArr2, 0, 8);
        System.arraycopy(iArr12, 0, iArr3, 0, 8);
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
        long jAXYSYCVY5 = ((long) (MY3jR.aXYSYCVY(bArr, 32) << 4)) & 4294967295L;
        long jELbhX59K6 = ((long) MY3jR.eLbhX59K(bArr, 35)) & 4294967295L;
        long jAXYSYCVY6 = ((long) (MY3jR.aXYSYCVY(bArr, 39) << 4)) & 4294967295L;
        long jELbhX59K7 = ((long) MY3jR.eLbhX59K(bArr, 42)) & 4294967295L;
        long jAXYSYCVY7 = ((long) (MY3jR.aXYSYCVY(bArr, 46) << 4)) & 4294967295L;
        long jELbhX59K8 = ((long) MY3jR.eLbhX59K(bArr, 49)) & 4294967295L;
        long jAXYSYCVY8 = ((long) (MY3jR.aXYSYCVY(bArr, 53) << 4)) & 4294967295L;
        long jELbhX59K9 = ((long) MY3jR.eLbhX59K(bArr, 56)) & 4294967295L;
        long jAXYSYCVY9 = MY3jR.aXYSYCVY(bArr, 60) << 4;
        long j10 = jAXYSYCVY9 & 4294967295L;
        long jELbhX59K10 = ((long) MY3jR.eLbhX59K(bArr, 63)) & 4294967295L;
        long jAXYSYCVY10 = ((long) (MY3jR.aXYSYCVY(bArr, 67) << 4)) & 4294967295L;
        long jELbhX59K11 = MY3jR.eLbhX59K(bArr, 70);
        long j11 = jELbhX59K11 & 4294967295L;
        long jAXYSYCVY11 = ((long) (MY3jR.aXYSYCVY(bArr, 74) << 4)) & 4294967295L;
        long jELbhX59K12 = ((long) MY3jR.eLbhX59K(bArr, 77)) & 4294967295L;
        long jAXYSYCVY12 = ((long) (MY3jR.aXYSYCVY(bArr, 81) << 4)) & 4294967295L;
        long jELbhX59K13 = MY3jR.eLbhX59K(bArr, 84);
        long j12 = (jELbhX59K13 & 4294967295L) >>> 28;
        long j13 = jAXYSYCVY11 + (j11 >>> 28);
        long j14 = jELbhX59K12 + (j13 >>> 28);
        long j15 = jAXYSYCVY12 + (j14 >>> 28);
        long j16 = j14 & 268435455;
        long j17 = (jELbhX59K13 & 268435455) + (j15 >>> 28);
        long j18 = j15 & 268435455;
        long j19 = jAXYSYCVY8 + (j12 * 149865618) + (j17 * 550336261);
        long j20 = jAXYSYCVY7 + (j12 * 96434764) + (j17 * 227822194) + (j18 * 149865618);
        long j21 = jELbhX59K8 + (j12 * 227822194) + (j17 * 149865618) + (j18 * 550336261);
        long j22 = jELbhX59K5 + (j17 * 43969588) + (j18 * 30366549) + (j16 * 163752818);
        long j23 = jAXYSYCVY5 + (j12 * 43969588) + (j17 * 30366549) + (j18 * 163752818) + (j16 * 258169998);
        long j24 = jELbhX59K6 + (j12 * 30366549) + (j17 * 163752818) + (j18 * 258169998) + (j16 * 96434764);
        long j25 = jAXYSYCVY6 + (j12 * 163752818) + (j17 * 258169998) + (j18 * 96434764) + (j16 * 227822194);
        long j26 = jELbhX59K7 + (j12 * 258169998) + (j17 * 96434764) + (j18 * 227822194) + (j16 * 149865618);
        long j27 = jELbhX59K10 + (j10 >>> 28);
        long j28 = jAXYSYCVY10 + (j27 >>> 28);
        long j29 = (jELbhX59K11 & 268435455) + (j28 >>> 28);
        long j30 = j28 & 268435455;
        long j31 = (j13 & 268435455) + (j29 >>> 28);
        long j32 = j29 & 268435455;
        long j33 = j19 + (j21 >>> 28);
        long j34 = jELbhX59K9 + (j12 * 550336261) + (j33 >>> 28);
        long j35 = (jAXYSYCVY9 & 268435455) + (j34 >>> 28);
        long j36 = (j27 & 268435455) + (j35 >>> 28);
        long j37 = j35 & 268435455;
        long j38 = jELbhX59K2 + (j36 * 43969588);
        long j39 = j22 + (j31 * 258169998) + (j32 * 96434764) + (j30 * 227822194) + (j36 * 149865618);
        long j40 = j23 + (j31 * 96434764) + (j32 * 227822194) + (j30 * 149865618) + (j36 * 550336261);
        long j41 = ((j34 & 268435455) * 4) + ((j33 & 268435455) >>> 26) + 1;
        long j42 = jELbhX59K + (78101261 * j41);
        long j43 = j38 + (30366549 * j37) + (175155932 * j41);
        long j44 = jAXYSYCVY2 + (j30 * 43969588) + (j36 * 30366549) + (163752818 * j37) + (64542499 * j41);
        long j45 = jELbhX59K3 + (j32 * 43969588) + (j30 * 30366549) + (j36 * 163752818) + (258169998 * j37) + (158326419 * j41);
        long j46 = jAXYSYCVY3 + (j31 * 43969588) + (j32 * 30366549) + (j30 * 163752818) + (j36 * 258169998) + (96434764 * j37) + (191173276 * j41);
        long j47 = jELbhX59K4 + (j16 * 43969588) + (j31 * 30366549) + (j32 * 163752818) + (j30 * 258169998) + (j36 * 96434764) + (227822194 * j37) + (104575268 * j41);
        long j48 = jAXYSYCVY4 + (j18 * 43969588) + (j16 * 30366549) + (j31 * 163752818) + (j32 * 258169998) + (j30 * 96434764) + (j36 * 227822194) + (149865618 * j37) + (j41 * 137584065);
        long j49 = jAXYSYCVY + (43969588 * j37) + (141809365 * j41) + (j42 >>> 28);
        long j50 = j42 & 268435455;
        long j51 = j43 + (j49 >>> 28);
        long j52 = j44 + (j51 >>> 28);
        long j53 = j45 + (j52 >>> 28);
        long j54 = j46 + (j53 >>> 28);
        long j55 = j47 + (j54 >>> 28);
        long j56 = j48 + (j55 >>> 28);
        long j57 = j39 + (j37 * 550336261) + (j56 >>> 28);
        long j58 = j40 + (j57 >>> 28);
        long j59 = j24 + (j31 * 227822194) + (j32 * 149865618) + (j30 * 550336261) + (j58 >>> 28);
        long j60 = j58 & 268435455;
        long j61 = j25 + (j31 * 149865618) + (j32 * 550336261) + (j59 >>> 28);
        long j62 = j59 & 268435455;
        long j63 = j26 + (j31 * 550336261) + (j61 >>> 28);
        long j64 = j61 & 268435455;
        long j65 = j20 + (j16 * 550336261) + (j63 >>> 28);
        long j66 = j63 & 268435455;
        long j67 = (j21 & 268435455) + (j65 >>> 28);
        long j68 = j65 & 268435455;
        long j69 = (j33 & 67108863) + (j67 >>> 28);
        long j70 = j67 & 268435455;
        long j71 = (j69 >>> 26) - 1;
        long j72 = j50 - (j71 & 78101261);
        long j73 = ((j49 & 268435455) - (j71 & 141809365)) + (j72 >> 28);
        long j74 = ((j51 & 268435455) - (j71 & 175155932)) + (j73 >> 28);
        long j75 = j73 & 268435455;
        long j76 = ((j52 & 268435455) - (j71 & 64542499)) + (j74 >> 28);
        long j77 = ((j53 & 268435455) - (j71 & 158326419)) + (j76 >> 28);
        long j78 = ((j54 & 268435455) - (j71 & 191173276)) + (j77 >> 28);
        long j79 = ((j55 & 268435455) - (j71 & 104575268)) + (j78 >> 28);
        long j80 = ((j56 & 268435455) - (j71 & 137584065)) + (j79 >> 28);
        long j81 = (j57 & 268435455) + (j80 >> 28);
        long j82 = j60 + (j81 >> 28);
        long j83 = j62 + (j82 >> 28);
        long j84 = j64 + (j83 >> 28);
        long j85 = j66 + (j84 >> 28);
        long j86 = j68 + (j85 >> 28);
        long j87 = j70 + (j86 >> 28);
        byte[] bArr2 = new byte[57];
        MY3jR.oZ7qYn((j72 & 268435455) | (j75 << 28), bArr2, 0);
        MY3jR.oZ7qYn((j74 & 268435455) | ((j76 & 268435455) << 28), bArr2, 7);
        MY3jR.oZ7qYn(((j78 & 268435455) << 28) | (j77 & 268435455), bArr2, 14);
        MY3jR.oZ7qYn(((j80 & 268435455) << 28) | (j79 & 268435455), bArr2, 21);
        MY3jR.oZ7qYn(((j82 & 268435455) << 28) | (j81 & 268435455), bArr2, 28);
        MY3jR.oZ7qYn((j83 & 268435455) | ((j84 & 268435455) << 28), bArr2, 35);
        MY3jR.oZ7qYn((j85 & 268435455) | ((j86 & 268435455) << 28), bArr2, 42);
        MY3jR.oZ7qYn((j87 & 268435455) | (((j69 & 67108863) + (j87 >> 28)) << 28), bArr2, 49);
        return bArr2;
    }
}
