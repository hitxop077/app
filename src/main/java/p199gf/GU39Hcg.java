package p199gf;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg {
    public final List aXYSYCVY;
    public final List eLbhX59K;
    public final List eszJ2B0a;

    public GU39Hcg(List initiationModes, List purposeCodes, List mccs) {
        Intrinsics.checkNotNullParameter(initiationModes, "initiationModes");
        Intrinsics.checkNotNullParameter(purposeCodes, "purposeCodes");
        Intrinsics.checkNotNullParameter(mccs, "mccs");
        this.eszJ2B0a = initiationModes;
        this.aXYSYCVY = purposeCodes;
        this.eLbhX59K = mccs;
    }

    public final List aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final List eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K);
    }

    public final List eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "IccwFallbackConfig(initiationModes=" + this.eszJ2B0a + ", purposeCodes=" + this.aXYSYCVY + ", mccs=" + this.eLbhX59K + ")";
    }
}
