package com.google.android.gms.internal.fido;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH {
    public static int aXYSYCVY(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(osx7Pl0E(i10, i11, "index"));
        }
        return i10;
    }

    public static void eLbhX59K(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    public static int eszJ2B0a(int i10, int i11, String str) {
        String strEszJ2B0a;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strEszJ2B0a = Lx1jI.eszJ2B0a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                throw new IllegalArgumentException("negative size: " + i11);
            }
            strEszJ2B0a = Lx1jI.eszJ2B0a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strEszJ2B0a);
    }

    public static void ivfTYNl(int i10, int i11, int i12) {
        String strOsx7Pl0E;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strOsx7Pl0E = osx7Pl0E(i10, i12, "start index");
            } else {
                strOsx7Pl0E = (i11 < 0 || i11 > i12) ? osx7Pl0E(i11, i12, "end index") : Lx1jI.eszJ2B0a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strOsx7Pl0E);
        }
    }

    public static String osx7Pl0E(int i10, int i11, String str) {
        if (i10 < 0) {
            return Lx1jI.eszJ2B0a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return Lx1jI.eszJ2B0a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }

    public static void zDWsfFRp(boolean z10, String str, char c10) {
        if (!z10) {
            throw new IllegalArgumentException(Lx1jI.eszJ2B0a(str, Character.valueOf(c10)));
        }
    }
}
