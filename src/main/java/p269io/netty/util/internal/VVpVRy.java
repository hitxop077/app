package p269io.netty.util.internal;

import java.util.Collection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VVpVRy {
    public static Collection aXYSYCVY(Collection collection, String str) {
        if (!((Collection) eLbhX59K(collection, str)).isEmpty()) {
            return collection;
        }
        throw new IllegalArgumentException("Param '" + str + "' must not be empty");
    }

    public static long dUI84(long j10, String str) {
        if (j10 > 0) {
            return j10;
        }
        throw new IllegalArgumentException(str + " : " + j10 + " (expected: > 0)");
    }

    public static Object eLbhX59K(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static String eszJ2B0a(String str, String str2) {
        if (!((String) eLbhX59K(str, str2)).isEmpty()) {
            return str;
        }
        throw new IllegalArgumentException("Param '" + str2 + "' must not be empty");
    }

    public static double ivfTYNl(double d10, String str) {
        if (d10 > 0.0d) {
            return d10;
        }
        throw new IllegalArgumentException(str + " : " + d10 + " (expected: > 0)");
    }

    public static int oZ7qYn(int i10, String str) {
        if (i10 >= 0) {
            return i10;
        }
        throw new IllegalArgumentException(str + " : " + i10 + " (expected: >= 0)");
    }

    public static int osx7Pl0E(int i10, String str) {
        if (i10 > 0) {
            return i10;
        }
        throw new IllegalArgumentException(str + " : " + i10 + " (expected: > 0)");
    }

    public static long rjljd6i(long j10, String str) {
        if (j10 >= 0) {
            return j10;
        }
        throw new IllegalArgumentException(str + " : " + j10 + " (expected: >= 0)");
    }

    public static Object zDWsfFRp(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new IllegalArgumentException("Param '" + str + "' must not be null");
    }

    public static int zPJpxWz(Integer num, int i10) {
        return num != null ? num.intValue() : i10;
    }
}
