package p103da;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b {
    public final String aXYSYCVY;
    public final boolean eszJ2B0a;

    public XbU7b(boolean z10, String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = detail;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return this.eszJ2B0a == xbU7b.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final int hashCode() {
        boolean z10 = this.eszJ2B0a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return this.aXYSYCVY.hashCode() + (r10 * 31);
    }

    public final String toString() {
        return "Result(suspicious=" + this.eszJ2B0a + ", detail=" + this.aXYSYCVY + ")";
    }
}
