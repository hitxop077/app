package com.google.zxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends U080F {
    private static final LNd998w INSTANCE;

    static {
        LNd998w lNd998w = new LNd998w();
        INSTANCE = lNd998w;
        lNd998w.setStackTrace(U080F.NO_TRACE);
    }

    private LNd998w() {
    }

    public static LNd998w getChecksumInstance() {
        return U080F.isStackTrace ? new LNd998w() : INSTANCE;
    }

    private LNd998w(Throwable th2) {
        super(th2);
    }

    public static LNd998w getChecksumInstance(Throwable th2) {
        return U080F.isStackTrace ? new LNd998w(th2) : INSTANCE;
    }
}
