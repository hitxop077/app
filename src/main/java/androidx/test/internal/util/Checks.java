package androidx.test.internal.util;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Checks {
    public static Object aXYSYCVY(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    public static void eLbhX59K(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    public static Object eszJ2B0a(Object obj) {
        obj.getClass();
        return obj;
    }
}
