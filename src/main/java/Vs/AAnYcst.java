package Vs;

import java.lang.reflect.Array;
import kotlin.UByte;
import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static final byte[][] eszJ2B0a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 256, 256);
    public static final byte[] aXYSYCVY = new byte[256];

    static {
        long j10;
        int i10 = 1;
        long j11 = 72340172838076673L;
        while (true) {
            j10 = 506097522914230528L;
            if (i10 > 255) {
                break;
            }
            for (int i11 = 0; i11 < 256; i11 += 8) {
                SFMiYa.c1pvtY(osx7Pl0E(j11, j10), eszJ2B0a[i10], i11);
                j10 += 578721382704613384L;
            }
            j11 += 72340172838076673L;
            i10++;
        }
        for (int i12 = 0; i12 < 256; i12 += 8) {
            SFMiYa.c1pvtY(ivfTYNl(j10), aXYSYCVY, i12);
            j10 += 578721382704613384L;
        }
    }

    public static long aXYSYCVY(long j10) {
        long j11 = 3689348814741910323L & j10;
        long j12 = j10 & (-3689348814741910324L);
        long j13 = (j11 << 2) ^ j12;
        long j14 = j12 >>> 2;
        return j14 ^ oZ7qYn(j13 ^ j14);
    }

    public static long dUI84(long j10) {
        long jZDWsfFRp = zDWsfFRp(j10);
        return jZDWsfFRp ^ (aXYSYCVY((-1085102592571150096L) & jZDWsfFRp) >>> 4);
    }

    public static long eLbhX59K(long j10, long j11) {
        long jRjljd6i = rjljd6i(j10, j11);
        long j12 = 3689348814741910323L & jRjljd6i;
        return (rjljd6i(((j10 ^ (j10 << 2)) & (-3689348814741910324L)) ^ ((jRjljd6i & (-3689348814741910324L)) >>> 2), ((j11 ^ (j11 << 2)) & (-3689348814741910324L)) ^ 2459565876494606882L) ^ (j12 << 2)) ^ j12;
    }

    public static short eszJ2B0a(short s10, short s11) {
        return (short) (s10 ^ s11);
    }

    public static long ivfTYNl(long j10) {
        long jDUI84 = dUI84(j10);
        long jDUI85 = dUI84(jDUI84);
        long jOsx7Pl0E = osx7Pl0E(osx7Pl0E(jDUI85, jDUI84), dUI84(jDUI85));
        return osx7Pl0E(jDUI84, dUI84(osx7Pl0E(dUI84(dUI84(dUI84(jOsx7Pl0E))), jOsx7Pl0E)));
    }

    public static long oZ7qYn(long j10) {
        long j11 = 6148914691236517205L & j10;
        long j12 = j10 & (-6148914691236517206L);
        return (j12 >>> 1) ^ ((j11 << 1) ^ j12);
    }

    public static long osx7Pl0E(long j10, long j11) {
        long jELbhX59K = eLbhX59K(j10, j11);
        long j12 = 1085102592571150095L & jELbhX59K;
        return (eLbhX59K(((j10 ^ (j10 << 4)) & (-1085102592571150096L)) ^ ((jELbhX59K & (-1085102592571150096L)) >>> 4), ((j11 ^ (j11 << 4)) & (-1085102592571150096L)) ^ 578721382704613384L) ^ (j12 << 4)) ^ j12;
    }

    public static short qLLw0g(short s10, short s11) {
        return (short) (eszJ2B0a[s10][s11] & UByte.MAX_VALUE);
    }

    public static long rjljd6i(long j10, long j11) {
        long j12 = (((j10 << 1) & j11) ^ ((j11 << 1) & j10)) & (-6148914691236517206L);
        long j13 = j10 & j11;
        return ((j13 & (-6148914691236517206L)) >>> 1) ^ (j13 ^ j12);
    }

    public static long zDWsfFRp(long j10) {
        long jZPJpxWz = zPJpxWz(j10);
        return jZPJpxWz ^ (oZ7qYn((-3689348814741910324L) & jZPJpxWz) >>> 2);
    }

    public static long zPJpxWz(long j10) {
        return j10 ^ (((-6148914691236517206L) & j10) >>> 1);
    }
}
