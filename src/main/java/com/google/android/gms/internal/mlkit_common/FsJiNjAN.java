package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class FsJiNjAN {
    public static int aXYSYCVY(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(zDWsfFRp(i10, i11, "index"));
        }
        return i10;
    }

    public static void eLbhX59K(int i10, int i11, int i12) {
        String strZDWsfFRp;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strZDWsfFRp = zDWsfFRp(i10, i12, "start index");
            } else {
                strZDWsfFRp = (i11 < 0 || i11 > i12) ? zDWsfFRp(i11, i12, "end index") : Kuh1mAB7.eszJ2B0a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strZDWsfFRp);
        }
    }

    public static int eszJ2B0a(int i10, int i11, String str) {
        String strEszJ2B0a;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strEszJ2B0a = Kuh1mAB7.eszJ2B0a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                throw new IllegalArgumentException("negative size: " + i11);
            }
            strEszJ2B0a = Kuh1mAB7.eszJ2B0a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strEszJ2B0a);
    }

    public static String zDWsfFRp(int i10, int i11, String str) {
        if (i10 < 0) {
            return Kuh1mAB7.eszJ2B0a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return Kuh1mAB7.eszJ2B0a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }
}
