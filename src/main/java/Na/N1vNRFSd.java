package Na;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd {
    public static final int aXYSYCVY;
    public static final long eszJ2B0a;

    static {
        Unsafe unsafe = RFQ3AA8.eLbhX59K;
        int iArrayIndexScale = unsafe.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            aXYSYCVY = 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size: " + iArrayIndexScale);
            }
            aXYSYCVY = 3;
        }
        eszJ2B0a = unsafe.arrayBaseOffset(Object[].class);
    }

    public static long aXYSYCVY(long j10, long j11) {
        return eszJ2B0a + ((j10 & j11) << aXYSYCVY);
    }

    public static void dUI84(Object[] objArr, long j10, Object obj) {
        RFQ3AA8.eLbhX59K.putObject(objArr, j10, obj);
    }

    public static long eLbhX59K(long j10) {
        return eszJ2B0a + (j10 << aXYSYCVY);
    }

    public static Object[] eszJ2B0a(int i10) {
        return new Object[i10];
    }

    public static Object ivfTYNl(Object[] objArr, long j10) {
        return RFQ3AA8.eLbhX59K.getObjectVolatile(objArr, j10);
    }

    public static void osx7Pl0E(Object[] objArr, long j10, Object obj) {
        RFQ3AA8.eLbhX59K.putOrderedObject(objArr, j10, obj);
    }

    public static Object zDWsfFRp(Object[] objArr, long j10) {
        return RFQ3AA8.eLbhX59K.getObject(objArr, j10);
    }
}
