package com.google.android.gms.internal.mlkit_vision_text_common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Do6pME6L {
    public static int aXYSYCVY(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(ivfTYNl(i10, i11, "index"));
        }
        return i10;
    }

    public static void eLbhX59K(int i10, int i11, int i12) {
        String strIvfTYNl;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strIvfTYNl = ivfTYNl(i10, i12, "start index");
            } else {
                strIvfTYNl = (i11 < 0 || i11 > i12) ? ivfTYNl(i11, i12, "end index") : BYxfGM7.eszJ2B0a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strIvfTYNl);
        }
    }

    public static int eszJ2B0a(int i10, int i11, String str) {
        String strEszJ2B0a;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strEszJ2B0a = BYxfGM7.eszJ2B0a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                throw new IllegalArgumentException("negative size: " + i11);
            }
            strEszJ2B0a = BYxfGM7.eszJ2B0a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strEszJ2B0a);
    }

    public static String ivfTYNl(int i10, int i11, String str) {
        if (i10 < 0) {
            return BYxfGM7.eszJ2B0a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return BYxfGM7.eszJ2B0a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }

    public static void zDWsfFRp(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException((String) obj);
        }
    }
}
