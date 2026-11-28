package Na;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {
    public static final int aXYSYCVY;
    public static final long eszJ2B0a;

    static {
        Unsafe unsafe = RFQ3AA8.eLbhX59K;
        int iArrayIndexScale = unsafe.arrayIndexScale(long[].class);
        if (8 == iArrayIndexScale) {
            aXYSYCVY = 3;
            eszJ2B0a = unsafe.arrayBaseOffset(long[].class);
        } else {
            throw new IllegalStateException("Unknown pointer size: " + iArrayIndexScale);
        }
    }

    public static long aXYSYCVY(long j10, long j11) {
        return eszJ2B0a + ((j10 & j11) << aXYSYCVY);
    }

    public static long eLbhX59K(long[] jArr, long j10) {
        return RFQ3AA8.eLbhX59K.getLongVolatile(jArr, j10);
    }

    public static long[] eszJ2B0a(int i10) {
        return new long[i10];
    }

    public static void zDWsfFRp(long[] jArr, long j10, long j11) {
        RFQ3AA8.eLbhX59K.putOrderedLong(jArr, j10, j11);
    }
}
