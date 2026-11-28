package t3jmd7k;

import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static void aXYSYCVY(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void dUI84(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static int eLbhX59K(int i10, int i11, int i12) {
        if (i10 < i11 || i10 >= i12) {
            throw new IndexOutOfBoundsException();
        }
        return i10;
    }

    public static void eszJ2B0a(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    public static Object ivfTYNl(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Object oZ7qYn(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException();
    }

    public static void osx7Pl0E(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    public static Object rjljd6i(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new IllegalStateException(String.valueOf(obj2));
    }

    public static String zDWsfFRp(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        return str;
    }
}
