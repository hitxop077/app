package p489q;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ItX6BnZf {
    public static Object aXYSYCVY(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Object eLbhX59K(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static void eszJ2B0a(boolean z10, String str) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void zDWsfFRp(boolean z10, String str) {
        if (!z10) {
            throw new IllegalStateException(str);
        }
    }
}
