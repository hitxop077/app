package V9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b extends MY3jR {
    public final Bv3FS aXYSYCVY;
    public final long eszJ2B0a;

    public XbU7b(long j10, Bv3FS result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.eszJ2B0a = j10;
        this.aXYSYCVY = result;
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

    public final int hashCode() {
        return this.aXYSYCVY.hashCode() + (Long.hashCode(this.eszJ2B0a) * 31);
    }

    public final String toString() {
        return "RuleUpdate(cycleId=" + this.eszJ2B0a + ", result=" + this.aXYSYCVY + ")";
    }
}
