package p269io.netty.util.internal;

import Ia.PGzD6265;
import p269io.netty.util.internal.logging.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class O5Z56VT6 {
    public static void aXYSYCVY(PGzD6265 pGzD6265, Throwable th2, LNd998w lNd998w) {
        if (pGzD6265.oyaOvpOs(th2) || lNd998w == null) {
            return;
        }
        Throwable thOsx7Pl0E = pGzD6265.osx7Pl0E();
        if (thOsx7Pl0E == null) {
            lNd998w.warn("Failed to mark a promise as failure because it has succeeded already: {}", pGzD6265, th2);
        } else if (lNd998w.isWarnEnabled()) {
            lNd998w.warn("Failed to mark a promise as failure because it has failed already: {}, unnotified cause: {}", pGzD6265, PGzD6265.eLbhX59K(thOsx7Pl0E), th2);
        }
    }

    public static void eLbhX59K(PGzD6265 pGzD6265, Object obj, LNd998w lNd998w) {
        if (pGzD6265.q1ORKN(obj) || lNd998w == null) {
            return;
        }
        Throwable thOsx7Pl0E = pGzD6265.osx7Pl0E();
        if (thOsx7Pl0E == null) {
            lNd998w.warn("Failed to mark a promise as success because it has succeeded already: {}", pGzD6265);
        } else {
            lNd998w.warn("Failed to mark a promise as success because it has failed already: {}, unnotified cause:", pGzD6265, thOsx7Pl0E);
        }
    }

    public static void eszJ2B0a(PGzD6265 pGzD6265, LNd998w lNd998w) {
        if (pGzD6265.cancel(false) || lNd998w == null) {
            return;
        }
        Throwable thOsx7Pl0E = pGzD6265.osx7Pl0E();
        if (thOsx7Pl0E == null) {
            lNd998w.warn("Failed to cancel promise because it has succeeded already: {}", pGzD6265);
        } else {
            lNd998w.warn("Failed to cancel promise because it has failed already: {}, unnotified cause:", pGzD6265, thOsx7Pl0E);
        }
    }
}
