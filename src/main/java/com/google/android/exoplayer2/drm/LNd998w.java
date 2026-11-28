package com.google.android.exoplayer2.drm;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends IOException {
        public final int errorCode;

        public MY3jR(Throwable th2, int i10) {
            super(th2);
            this.errorCode = i10;
        }
    }

    static void ivfTYNl(LNd998w lNd998w, LNd998w lNd998w2) {
        if (lNd998w == lNd998w2) {
            return;
        }
        if (lNd998w2 != null) {
            lNd998w2.dUI84(null);
        }
        if (lNd998w != null) {
            lNd998w.eszJ2B0a(null);
        }
    }

    MY3jR aXYSYCVY();

    void dUI84(N1vNRFSd.MY3jR mY3jR);

    boolean eLbhX59K();

    void eszJ2B0a(N1vNRFSd.MY3jR mY3jR);

    int getState();

    UUID oZ7qYn();

    Map osx7Pl0E();

    boolean rjljd6i(String str);

    btej7.AAnYcst zDWsfFRp();
}
