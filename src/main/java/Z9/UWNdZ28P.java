package Z9;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class UWNdZ28P {
    public final boolean aXYSYCVY;
    public final ArrayList eszJ2B0a;

    public UWNdZ28P(ArrayList disabledComponents, boolean z10) {
        Intrinsics.checkNotNullParameter(disabledComponents, "disabledComponents");
        this.eszJ2B0a = disabledComponents;
        this.aXYSYCVY = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UWNdZ28P)) {
            return false;
        }
        UWNdZ28P uWNdZ28P = (UWNdZ28P) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, uWNdZ28P.eszJ2B0a) && this.aXYSYCVY == uWNdZ28P.aXYSYCVY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        boolean z10 = this.aXYSYCVY;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public final String toString() {
        return "DisabledComponentReport(disabledComponents=" + this.eszJ2B0a + ", isFound=" + this.aXYSYCVY + ")";
    }
}
