package Hn;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public final List aXYSYCVY;
    public final LNd998w eLbhX59K;
    public final List eszJ2B0a;
    public final List zDWsfFRp;

    public RFQ3AA8(List gaEvents, List traceMarkers, LNd998w timings, List asyncDataRequests) {
        Intrinsics.checkNotNullParameter(gaEvents, "gaEvents");
        Intrinsics.checkNotNullParameter(traceMarkers, "traceMarkers");
        Intrinsics.checkNotNullParameter(timings, "timings");
        Intrinsics.checkNotNullParameter(asyncDataRequests, "asyncDataRequests");
        this.eszJ2B0a = gaEvents;
        this.aXYSYCVY = traceMarkers;
        this.eLbhX59K = timings;
        this.zDWsfFRp = asyncDataRequests;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp);
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "SanitizationIntents(gaEvents=" + this.eszJ2B0a + ", traceMarkers=" + this.aXYSYCVY + ", timings=" + this.eLbhX59K + ", asyncDataRequests=" + this.zDWsfFRp + ")";
    }
}
