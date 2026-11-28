package E5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public final Exception aXYSYCVY;
    public final int eLbhX59K;
    public final com.google.android.play.core.integrity.RFQ3AA8.LNd998w eszJ2B0a;

    public N1vNRFSd(com.google.android.play.core.integrity.RFQ3AA8.LNd998w lNd998w) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = null;
        this.eLbhX59K = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && this.eLbhX59K == n1vNRFSd.eLbhX59K;
    }

    public final int hashCode() {
        com.google.android.play.core.integrity.RFQ3AA8.LNd998w lNd998w = this.eszJ2B0a;
        int iHashCode = (lNd998w == null ? 0 : lNd998w.hashCode()) * 31;
        Exception exc = this.aXYSYCVY;
        return Integer.hashCode(this.eLbhX59K) + ((iHashCode + (exc != null ? exc.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "IntegrityWarmupResult(tokenProvider=" + this.eszJ2B0a + ", failureReason=" + this.aXYSYCVY + ", failureErrorCode=" + this.eLbhX59K + ")";
    }

    public N1vNRFSd(Exception exc, int i10) {
        this.eszJ2B0a = null;
        this.aXYSYCVY = exc;
        this.eLbhX59K = i10;
    }
}
