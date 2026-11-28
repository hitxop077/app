package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Qx6rZux1 {
    public static final Vq0zTrP6 aXYSYCVY;
    public static final String[] eszJ2B0a = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};

    static {
        Vq0zTrP6 j91M57db;
        for (int i10 = 0; i10 < 2; i10++) {
            j91M57db = null;
            try {
                j91M57db = (Vq0zTrP6) Class.forName(eszJ2B0a[i10]).asSubclass(Vq0zTrP6.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (j91M57db != null) {
                aXYSYCVY = j91M57db;
            }
        }
        j91M57db = new J91M57db();
        aXYSYCVY = j91M57db;
    }

    public static StackTraceElement[] eszJ2B0a(Class cls, int i10, int i11) {
        if (i10 > 0 || i10 == -1) {
            return aXYSYCVY.eszJ2B0a(cls, i10, 2);
        }
        throw new IllegalArgumentException("invalid maximum depth: 0");
    }
}
