package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static final Class aXYSYCVY = eszJ2B0a("libcore.io.Memory");
    public static final boolean eLbhX59K;
    public static boolean eszJ2B0a;

    static {
        eLbhX59K = (eszJ2B0a || eszJ2B0a("org.robolectric.Robolectric") == null) ? false : true;
    }

    public static Class aXYSYCVY() {
        return aXYSYCVY;
    }

    public static boolean eLbhX59K() {
        if (eszJ2B0a) {
            return true;
        }
        return (aXYSYCVY == null || eLbhX59K) ? false : true;
    }

    public static Class eszJ2B0a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
