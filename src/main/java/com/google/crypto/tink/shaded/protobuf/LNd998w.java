package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {
    public static final boolean aXYSYCVY;
    public static final Class eszJ2B0a = eszJ2B0a("libcore.io.Memory");

    static {
        aXYSYCVY = eszJ2B0a("org.robolectric.Robolectric") != null;
    }

    public static Class aXYSYCVY() {
        return eszJ2B0a;
    }

    public static boolean eLbhX59K() {
        return (eszJ2B0a == null || aXYSYCVY) ? false : true;
    }

    public static Class eszJ2B0a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
