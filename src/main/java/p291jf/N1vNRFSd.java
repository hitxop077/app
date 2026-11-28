package p291jf;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas.model.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public final XbU7b aXYSYCVY;
    public final List eszJ2B0a;

    public N1vNRFSd(List nonSelfInstruments, XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(nonSelfInstruments, "nonSelfInstruments");
        this.eszJ2B0a = nonSelfInstruments;
        this.aXYSYCVY = xbU7b;
    }

    public final XbU7b aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY);
    }

    public final List eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        XbU7b xbU7b = this.aXYSYCVY;
        return iHashCode + (xbU7b == null ? 0 : xbU7b.hashCode());
    }

    public String toString() {
        return "FilteredInstrumentResult(nonSelfInstruments=" + this.eszJ2B0a + ", selfInstrument=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ N1vNRFSd(List list, XbU7b xbU7b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : xbU7b);
    }
}
