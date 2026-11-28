package twssb0;

import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SFMiYa {
    public static final int[] eszJ2B0a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean aXYSYCVY(l1vhbl.HicDZW hicDZW) {
        return eLbhX59K(hicDZW, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean eLbhX59K(l1vhbl.HicDZW hicDZW, boolean z10, boolean z11) {
        boolean z12;
        int i10;
        long length = hicDZW.getLength();
        long j10 = -1;
        int i11 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j11 = 4096;
        if (i11 != 0 && length <= 4096) {
            j11 = length;
        }
        int i12 = (int) j11;
        ZKBAd zKBAd = new ZKBAd(64);
        int i13 = 0;
        int i14 = 0;
        boolean z13 = false;
        while (true) {
            if (i14 < i12) {
                zKBAd.myMyVU(8);
                if (hicDZW.rjljd6i(zKBAd.zDWsfFRp(), i13, 8, true)) {
                    long jFk0tr = zKBAd.fk0tr();
                    int iUYRSwDm = zKBAd.uYRSwDm();
                    if (jFk0tr == 1) {
                        hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), 8, 8);
                        zKBAd.aNB31q(16);
                        i10 = 16;
                        jFk0tr = zKBAd.sMxPLer();
                    } else {
                        if (jFk0tr == 0) {
                            long length2 = hicDZW.getLength();
                            if (length2 != j10) {
                                jFk0tr = (length2 - hicDZW.qLLw0g()) + ((long) 8);
                            }
                        }
                        i10 = 8;
                    }
                    long j12 = i10;
                    if (jFk0tr < j12) {
                        return i13;
                    }
                    int i15 = i14 + i10;
                    boolean z14 = i13;
                    if (iUYRSwDm == 1836019574) {
                        i12 += (int) jFk0tr;
                        if (i11 != 0 && i12 > length) {
                            i12 = (int) length;
                        }
                        i14 = i15;
                        i13 = z14 ? 1 : 0;
                        j10 = -1;
                    } else {
                        if (iUYRSwDm == 1836019558 || iUYRSwDm == 1836475768) {
                            z12 = true;
                            return z13 && z10 == z12;
                        }
                        int i16 = i11;
                        if ((((long) i15) + jFk0tr) - j12 < i12) {
                            int i17 = (int) (jFk0tr - j12);
                            i14 = i15 + i17;
                            if (iUYRSwDm == 1718909296) {
                                if (i17 < 8) {
                                    return z14;
                                }
                                zKBAd.myMyVU(i17);
                                hicDZW.oZ7qYn(zKBAd.zDWsfFRp(), z14 ? 1 : 0, i17);
                                int i18 = i17 / 4;
                                for (int i19 = 0; i19 < i18; i19++) {
                                    if (i19 != 1) {
                                        if (eszJ2B0a(zKBAd.uYRSwDm(), z11)) {
                                            z13 = true;
                                            break;
                                        }
                                    } else {
                                        zKBAd.sVizei(4);
                                    }
                                }
                                if (!z13) {
                                    return false;
                                }
                            } else if (i17 != 0) {
                                hicDZW.q1ORKN(i17);
                            }
                            i11 = i16;
                            j10 = -1;
                            i13 = 0;
                        }
                    }
                }
            }
            z12 = false;
            if (z13) {
                return false;
            }
        }
    }

    public static boolean eszJ2B0a(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z10) {
            return true;
        }
        for (int i11 : eszJ2B0a) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static boolean zDWsfFRp(l1vhbl.HicDZW hicDZW, boolean z10) {
        return eLbhX59K(hicDZW, false, z10);
    }
}
