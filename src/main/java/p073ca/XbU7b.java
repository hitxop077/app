package p073ca;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b {
    public final LNd998w aXYSYCVY;
    public final List eLbhX59K;
    public final boolean eszJ2B0a;

    public XbU7b(boolean z10, LNd998w severity, List details) {
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(details, "details");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = severity;
        this.eLbhX59K = details;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return this.eszJ2B0a == xbU7b.eszJ2B0a && this.aXYSYCVY == xbU7b.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final int hashCode() {
        boolean z10 = this.eszJ2B0a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return this.eLbhX59K.hashCode() + ((this.aXYSYCVY.hashCode() + (r10 * 31)) * 31);
    }

    public final String toString() {
        return "FdSignal(detected=" + this.eszJ2B0a + ", severity=" + this.aXYSYCVY + ", details=" + this.eLbhX59K + ")";
    }

    public XbU7b() {
        LNd998w severity = LNd998w.LOW;
        List details = CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(details, "details");
        this.eszJ2B0a = false;
        this.aXYSYCVY = severity;
        this.eLbhX59K = details;
    }
}
