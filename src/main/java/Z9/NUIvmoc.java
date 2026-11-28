package Z9;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc {
    public final int aXYSYCVY;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public NUIvmoc(int i10, String matchedSignatures, String matchedPaths, String version, boolean z10) {
        Intrinsics.checkNotNullParameter(matchedSignatures, "matchedSignatures");
        Intrinsics.checkNotNullParameter(matchedPaths, "matchedPaths");
        Intrinsics.checkNotNullParameter(version, "version");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = matchedSignatures;
        this.zDWsfFRp = matchedPaths;
        this.ivfTYNl = version;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NUIvmoc)) {
            return false;
        }
        NUIvmoc nUIvmoc = (NUIvmoc) obj;
        return this.eszJ2B0a == nUIvmoc.eszJ2B0a && this.aXYSYCVY == nUIvmoc.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, nUIvmoc.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, nUIvmoc.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, nUIvmoc.ivfTYNl);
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
        return this.ivfTYNl.hashCode() + YEvqLi.ihueSqAL(this.zDWsfFRp, YEvqLi.ihueSqAL(this.eLbhX59K, p104db.Gyx10a.eszJ2B0a(this.aXYSYCVY, r10 * 31, 31), 31), 31);
    }

    public final String toString() {
        return "ProbeResult(found=" + this.eszJ2B0a + ", matchCount=" + this.aXYSYCVY + ", matchedSignatures=" + this.eLbhX59K + ", matchedPaths=" + this.zDWsfFRp + ", version=" + this.ivfTYNl + ")";
    }
}
