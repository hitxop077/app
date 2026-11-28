package Z9;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N5eB4Pb {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final ArrayList zDWsfFRp;

    public N5eB4Pb(String lib, String symArray, String symSize, ArrayList allow, boolean z10) {
        Intrinsics.checkNotNullParameter(lib, "lib");
        Intrinsics.checkNotNullParameter(symArray, "symArray");
        Intrinsics.checkNotNullParameter(symSize, "symSize");
        Intrinsics.checkNotNullParameter(allow, "allow");
        this.eszJ2B0a = lib;
        this.aXYSYCVY = symArray;
        this.eLbhX59K = symSize;
        this.zDWsfFRp = allow;
        this.ivfTYNl = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N5eB4Pb)) {
            return false;
        }
        N5eB4Pb n5eB4Pb = (N5eB4Pb) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n5eB4Pb.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n5eB4Pb.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n5eB4Pb.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, n5eB4Pb.zDWsfFRp) && this.ivfTYNl == n5eB4Pb.ivfTYNl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    public final int hashCode() {
        int iHashCode = (this.zDWsfFRp.hashCode() + YEvqLi.ihueSqAL(this.eLbhX59K, YEvqLi.ihueSqAL(this.aXYSYCVY, this.eszJ2B0a.hashCode() * 31, 31), 31)) * 31;
        boolean z10 = this.ivfTYNl;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public final String toString() {
        return "Config(lib=" + this.eszJ2B0a + ", symArray=" + this.aXYSYCVY + ", symSize=" + this.eLbhX59K + ", allow=" + this.zDWsfFRp + ", reportStatus=" + this.ivfTYNl + ")";
    }
}
