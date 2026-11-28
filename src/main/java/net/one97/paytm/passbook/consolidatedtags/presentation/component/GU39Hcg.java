package net.one97.paytm.passbook.consolidatedtags.presentation.component;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class GU39Hcg {
    public final Map aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    public GU39Hcg(String label, Map map, String str) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.eszJ2B0a = label;
        this.aXYSYCVY = map;
        this.eLbhX59K = str;
    }

    public final Map aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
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

    public final String eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        Map map = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.eLbhX59K;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "InstrumentFilterTab(label=" + this.eszJ2B0a + ", filterIdentifier=" + this.aXYSYCVY + ", cardType=" + this.eLbhX59K + ")";
    }
}
