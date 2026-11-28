package net.one97.paytm.passbook.caching.db.uthDetailsFeedback;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class W7Cnq5 {
    public final boolean aXYSYCVY;
    public final long eLbhX59K;
    public final String eszJ2B0a;

    public W7Cnq5(String txnId, boolean z10, long j10) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        this.eszJ2B0a = txnId;
        this.aXYSYCVY = z10;
        this.eLbhX59K = j10;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && this.aXYSYCVY == w7Cnq5.aXYSYCVY && this.eLbhX59K == w7Cnq5.eLbhX59K;
    }

    public final long eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "FeedbackUthDetails(txnId=" + this.eszJ2B0a + ", isFeedbackPositive=" + this.aXYSYCVY + ", feedbackUpdatedAt=" + this.eLbhX59K + ")";
    }
}
