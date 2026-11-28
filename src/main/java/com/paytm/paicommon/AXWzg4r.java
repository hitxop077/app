package com.paytm.paicommon;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r {
    public static volatile com.paytm.paicommon.network.LNd998w aXYSYCVY;
    public static final AXWzg4r eszJ2B0a = new AXWzg4r();

    public final com.paytm.paicommon.network.LNd998w aXYSYCVY() {
        com.paytm.paicommon.network.LNd998w lNd998wEszJ2B0a;
        com.paytm.paicommon.network.LNd998w lNd998w = aXYSYCVY;
        if (lNd998w != null) {
            return lNd998w;
        }
        synchronized (this) {
            lNd998wEszJ2B0a = aXYSYCVY;
            if (lNd998wEszJ2B0a == null) {
                lNd998wEszJ2B0a = eszJ2B0a.eszJ2B0a();
            }
        }
        return lNd998wEszJ2B0a;
    }

    public final com.paytm.paicommon.network.LNd998w eszJ2B0a() {
        return new com.paytm.paicommon.network.N1vNRFSd();
    }
}
