package S1;

import com.paytm.ads.GU39Hcg;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public List aXYSYCVY;
    public GU39Hcg eLbhX59K;
    public List eszJ2B0a;
    public List ivfTYNl;
    public LNd998w osx7Pl0E;
    public ArrayList zDWsfFRp;

    public XbU7b(List clickPixelUrls, List impressionUrls, GU39Hcg gU39Hcg, ArrayList quartilePixelUrls, List list, LNd998w lNd998w) {
        Intrinsics.checkNotNullParameter(clickPixelUrls, "clickPixelUrls");
        Intrinsics.checkNotNullParameter(impressionUrls, "impressionUrls");
        Intrinsics.checkNotNullParameter(quartilePixelUrls, "quartilePixelUrls");
        this.eszJ2B0a = clickPixelUrls;
        this.aXYSYCVY = impressionUrls;
        this.eLbhX59K = gU39Hcg;
        this.zDWsfFRp = quartilePixelUrls;
        this.ivfTYNl = list;
        this.osx7Pl0E = lNd998w;
    }

    public final LNd998w aXYSYCVY() {
        return this.osx7Pl0E;
    }

    public final List eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, xbU7b.osx7Pl0E);
    }

    public final List eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        GU39Hcg gU39Hcg = this.eLbhX59K;
        int iHashCode2 = (((iHashCode + (gU39Hcg == null ? 0 : gU39Hcg.hashCode())) * 31) + this.zDWsfFRp.hashCode()) * 31;
        List list = this.ivfTYNl;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        LNd998w lNd998w = this.osx7Pl0E;
        return iHashCode3 + (lNd998w != null ? lNd998w.hashCode() : 0);
    }

    public final List ivfTYNl() {
        return this.ivfTYNl;
    }

    public final GU39Hcg osx7Pl0E() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "Metadata(clickPixelUrls=" + this.eszJ2B0a + ", impressionUrls=" + this.aXYSYCVY + ", verificationResources=" + this.eLbhX59K + ", quartilePixelUrls=" + this.zDWsfFRp + ", signalEvents=" + this.ivfTYNl + ", config=" + this.osx7Pl0E + ")";
    }

    public final ArrayList zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
