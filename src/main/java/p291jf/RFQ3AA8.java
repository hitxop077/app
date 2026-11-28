package p291jf;

import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public final W7Cnq5 aXYSYCVY;
    public final Triple eLbhX59K;
    public final JQAVH eszJ2B0a;

    public RFQ3AA8(JQAVH status, W7Cnq5 category, Triple triple) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(category, "category");
        this.eszJ2B0a = status;
        this.aXYSYCVY = category;
        this.eLbhX59K = triple;
    }

    public final Triple aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final JQAVH eLbhX59K() {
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
        return this.eszJ2B0a == rfq3aa8.eszJ2B0a && this.aXYSYCVY == rfq3aa8.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K);
    }

    public final W7Cnq5 eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        Triple triple = this.eLbhX59K;
        return iHashCode + (triple == null ? 0 : triple.hashCode());
    }

    public String toString() {
        return "EvaluationResult(status=" + this.eszJ2B0a + ", category=" + this.aXYSYCVY + ", promoOffer=" + this.eLbhX59K + ")";
    }
}
