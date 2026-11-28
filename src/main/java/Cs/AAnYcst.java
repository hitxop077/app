package Cs;

import net.one97.storefront.customviews.PriceRangeSeekBar;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static long aXYSYCVY(int i10) {
        int iEszJ2B0a = MY3jR.eszJ2B0a(MY3jR.eszJ2B0a(MY3jR.eszJ2B0a(MY3jR.eszJ2B0a(i10, PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK, 8), 15728880, 4), 202116108, 2), 572662306, 1);
        return ((((long) (iEszJ2B0a >>> 1)) & 1431655765) << 32) | (1431655765 & ((long) iEszJ2B0a));
    }

    public static int dUI84(int i10) {
        return MY3jR.eszJ2B0a(MY3jR.eszJ2B0a(MY3jR.eszJ2B0a(MY3jR.eszJ2B0a(i10, 11141290, 7), 52428, 14), 15728880, 4), PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK, 8);
    }

    public static void eLbhX59K(long j10, long[] jArr, int i10) {
        long jAXYSYCVY = MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(j10, 4294901760L, 16), 280375465148160L, 8), 67555025218437360L, 4), 868082074056920076L, 2), 2459565876494606882L, 1);
        jArr[i10] = jAXYSYCVY & 6148914691236517205L;
        jArr[i10 + 1] = (jAXYSYCVY >>> 1) & 6148914691236517205L;
    }

    public static int eszJ2B0a(int i10) {
        int i11 = i10 & 65535;
        int i12 = (i11 | (i11 << 8)) & 16711935;
        int i13 = (i12 | (i12 << 4)) & 252645135;
        int i14 = (i13 | (i13 << 2)) & 858993459;
        return (i14 | (i14 << 1)) & 1431655765;
    }

    public static void ivfTYNl(long j10, long[] jArr, int i10) {
        long jAXYSYCVY = MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(j10, 4294901760L, 16), 280375465148160L, 8), 67555025218437360L, 4), 868082074056920076L, 2), 2459565876494606882L, 1);
        jArr[i10] = jAXYSYCVY & (-6148914691236517206L);
        jArr[i10 + 1] = (jAXYSYCVY << 1) & (-6148914691236517206L);
    }

    public static long oZ7qYn(long j10) {
        return MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(MY3jR.aXYSYCVY(j10, 2459565876494606882L, 1), 868082074056920076L, 2), 67555025218437360L, 4), 280375465148160L, 8), 4294901760L, 16);
    }

    public static int osx7Pl0E(int i10) {
        int i11 = i10 & 255;
        int i12 = (i11 | (i11 << 4)) & 3855;
        int i13 = (i12 | (i12 << 2)) & 13107;
        return (i13 | (i13 << 1)) & 21845;
    }

    public static void zDWsfFRp(long[] jArr, int i10, int i11, long[] jArr2, int i12) {
        for (int i13 = 0; i13 < i11; i13++) {
            eLbhX59K(jArr[i10 + i13], jArr2, i12);
            i12 += 2;
        }
    }
}
