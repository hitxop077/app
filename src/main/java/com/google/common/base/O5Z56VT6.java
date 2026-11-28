package com.google.common.base;

import com.google.android.exoplayer2.WRf.SMGb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class O5Z56VT6 {
    public static String aXYSYCVY(int i10, int i11, String str) {
        if (i10 < 0) {
            return LksRT6.eszJ2B0a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return LksRT6.eszJ2B0a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }

    public static void bsO5Vo(boolean z10, String str, Object obj) {
        if (!z10) {
            throw new IllegalStateException(NUIvmoc.eszJ2B0a(str, obj));
        }
    }

    public static void dUI84(boolean z10, String str, int i10) {
        if (!z10) {
            throw new IllegalArgumentException(LksRT6.eszJ2B0a(str, Integer.valueOf(i10)));
        }
    }

    public static String eLbhX59K(int i10, int i11, int i12) {
        if (i10 < 0 || i10 > i12) {
            return aXYSYCVY(i10, i12, "start index");
        }
        return (i11 < 0 || i11 > i12) ? aXYSYCVY(i11, i12, "end index") : LksRT6.eszJ2B0a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
    }

    public static void ivfTYNl(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(NUIvmoc.eLbhX59K(obj));
        }
    }

    public static void jAM6dcNA(int i10, int i11, int i12) {
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            throw new IndexOutOfBoundsException(eLbhX59K(i10, i11, i12));
        }
    }

    public static int mTWLV(int i10, int i11) {
        return rJCQt16(i10, i11, "index");
    }

    public static void n84TFkA9(boolean z10, String str, int i10) {
        if (!z10) {
            throw new IllegalStateException(LksRT6.eszJ2B0a(str, Integer.valueOf(i10)));
        }
    }

    public static void oZ7qYn(boolean z10, String str, int i10, int i11) {
        if (!z10) {
            throw new IllegalArgumentException(LksRT6.eszJ2B0a(str, Integer.valueOf(i10), Integer.valueOf(i11)));
        }
    }

    public static void osx7Pl0E(boolean z10, String str, char c10) {
        if (!z10) {
            throw new IllegalArgumentException(LksRT6.eszJ2B0a(str, Character.valueOf(c10)));
        }
    }

    public static void oyaOvpOs(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException(NUIvmoc.eLbhX59K(obj));
        }
    }

    public static int q1ORKN(int i10, int i11) {
        return uTIfLNK0(i10, i11, "index");
    }

    public static void qLLw0g(boolean z10, String str, Object obj, Object obj2) {
        if (!z10) {
            throw new IllegalArgumentException(NUIvmoc.eszJ2B0a(str, obj, obj2));
        }
    }

    public static int rJCQt16(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(aXYSYCVY(i10, i11, str));
        }
        return i10;
    }

    public static void rjljd6i(boolean z10, String str, long j10) {
        if (!z10) {
            throw new IllegalArgumentException(LksRT6.eszJ2B0a(str, Long.valueOf(j10)));
        }
    }

    public static void rtsRj(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    public static int uTIfLNK0(int i10, int i11, String str) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(eszJ2B0a(i10, i11, str));
        }
        return i10;
    }

    public static Object uYRSwDm(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Object yxejkub(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(NUIvmoc.eLbhX59K(obj2));
    }

    public static void zDWsfFRp(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    public static void zPJpxWz(boolean z10, String str, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(NUIvmoc.eszJ2B0a(str, obj));
        }
    }

    public static String eszJ2B0a(int i10, int i11, String str) {
        if (i10 < 0) {
            return LksRT6.eszJ2B0a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return LksRT6.eszJ2B0a("%s (%s) must be less than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(SMGb.rpKaCe + i11);
    }
}
