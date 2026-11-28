package Uf;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public final List aXYSYCVY;
    public final List eLbhX59K;
    public final List eszJ2B0a;

    public AAnYcst(List percentageRanges, List whitelistedCustIds, List blacklistedCustIds) {
        Intrinsics.checkNotNullParameter(percentageRanges, "percentageRanges");
        Intrinsics.checkNotNullParameter(whitelistedCustIds, "whitelistedCustIds");
        Intrinsics.checkNotNullParameter(blacklistedCustIds, "blacklistedCustIds");
        this.eszJ2B0a = percentageRanges;
        this.aXYSYCVY = whitelistedCustIds;
        this.eLbhX59K = blacklistedCustIds;
    }

    public final List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final List eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
    }

    public final List eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "FeatureAccessConfig(percentageRanges=" + this.eszJ2B0a + ", whitelistedCustIds=" + this.aXYSYCVY + ", blacklistedCustIds=" + this.eLbhX59K + ")";
    }
}
