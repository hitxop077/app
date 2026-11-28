package p191g7;

import androidx.work.PGzD6265;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p161f7.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd {
    public final List aXYSYCVY;
    public final PGzD6265 eLbhX59K;
    public final MY3jR.EnumC1366MY3jR eszJ2B0a;

    public N1vNRFSd(MY3jR.EnumC1366MY3jR enqueueResult, List list, PGzD6265 pGzD6265) {
        Intrinsics.checkNotNullParameter(enqueueResult, "enqueueResult");
        this.eszJ2B0a = enqueueResult;
        this.aXYSYCVY = list;
        this.eLbhX59K = pGzD6265;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K);
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        List list = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        PGzD6265 pGzD6265 = this.eLbhX59K;
        return iHashCode2 + (pGzD6265 != null ? pGzD6265.hashCode() : 0);
    }

    public String toString() {
        return "TasksOperation(enqueueResult=" + this.eszJ2B0a + ", uids=" + this.aXYSYCVY + ", operation=" + this.eLbhX59K + ")";
    }
}
