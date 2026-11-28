package com.google.zxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS extends U080F {
    private static final Bv3FS INSTANCE;

    static {
        Bv3FS bv3FS = new Bv3FS();
        INSTANCE = bv3FS;
        bv3FS.setStackTrace(U080F.NO_TRACE);
    }

    private Bv3FS() {
    }

    public static Bv3FS getNotFoundInstance() {
        return INSTANCE;
    }
}
