package p202gi;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final Long eszJ2B0a;

    public RFQ3AA8(Long l10, int i10, int i11) {
        this.eszJ2B0a = l10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
    }

    public final int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final Long eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY && this.eLbhX59K == rfq3aa8.eLbhX59K;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        Long l10 = this.eszJ2B0a;
        return ((((l10 == null ? 0 : l10.hashCode()) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "ReconRequestModel(lastUpdatedTime=" + this.eszJ2B0a + ", countTxn=" + this.aXYSYCVY + ", hiddenTxnCount=" + this.eLbhX59K + ")";
    }
}
