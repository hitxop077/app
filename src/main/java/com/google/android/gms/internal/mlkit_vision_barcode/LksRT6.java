package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LksRT6 {
    public static int aXYSYCVY(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(dUI84(i10, i11, "index"));
        }
        return i10;
    }

    public static String dUI84(int i10, int i11, String str) {
        if (i10 < 0) {
            return IMpOqqn.aXYSYCVY("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return IMpOqqn.aXYSYCVY("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }

    public static Object eLbhX59K(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Executor was null.");
    }

    public static int eszJ2B0a(int i10, int i11, String str) {
        String strAXYSYCVY;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strAXYSYCVY = IMpOqqn.aXYSYCVY("%s (%s) must not be negative", "index", Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                throw new IllegalArgumentException("negative size: " + i11);
            }
            strAXYSYCVY = IMpOqqn.aXYSYCVY("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strAXYSYCVY);
    }

    public static void ivfTYNl(int i10, int i11, int i12) {
        String strDUI84;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strDUI84 = dUI84(i10, i12, "start index");
            } else {
                strDUI84 = (i11 < 0 || i11 > i12) ? dUI84(i11, i12, "end index") : IMpOqqn.aXYSYCVY("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strDUI84);
        }
    }

    public static void osx7Pl0E(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException((String) obj);
        }
    }

    public static void zDWsfFRp(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }
}
