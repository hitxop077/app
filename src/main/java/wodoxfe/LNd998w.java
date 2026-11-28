package wodoxfe;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static int aXYSYCVY(Object... objArr) {
        return Objects.hash(objArr);
    }

    public static Object eLbhX59K(Object obj) {
        obj.getClass();
        return obj;
    }

    public static boolean eszJ2B0a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static String ivfTYNl(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }

    public static Object zDWsfFRp(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }
}
