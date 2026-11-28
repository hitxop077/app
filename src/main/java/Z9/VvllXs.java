package Z9;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class VvllXs {
    public final long aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final long ivfTYNl;
    public final boolean osx7Pl0E;
    public final long zDWsfFRp;

    public VvllXs(String st2, long j10, String oNm, long j11, long j12, boolean z10, String ids) {
        Intrinsics.checkNotNullParameter(st2, "st");
        Intrinsics.checkNotNullParameter(oNm, "oNm");
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.eszJ2B0a = st2;
        this.aXYSYCVY = j10;
        this.eLbhX59K = oNm;
        this.zDWsfFRp = j11;
        this.ivfTYNl = j12;
        this.osx7Pl0E = z10;
        this.dUI84 = ids;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VvllXs)) {
            return false;
        }
        VvllXs vvllXs = (VvllXs) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, vvllXs.eszJ2B0a) && this.aXYSYCVY == vvllXs.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, vvllXs.eLbhX59K) && this.zDWsfFRp == vvllXs.zDWsfFRp && this.ivfTYNl == vvllXs.ivfTYNl && this.osx7Pl0E == vvllXs.osx7Pl0E && Intrinsics.areEqual(this.dUI84, vvllXs.dUI84);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.ivfTYNl) + ((Long.hashCode(this.zDWsfFRp) + YEvqLi.ihueSqAL(this.eLbhX59K, (Long.hashCode(this.aXYSYCVY) + (this.eszJ2B0a.hashCode() * 31)) * 31, 31)) * 31)) * 31;
        boolean z10 = this.osx7Pl0E;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return this.dUI84.hashCode() + ((iHashCode + r10) * 31);
    }

    public final String toString() {
        return "Ev(st=" + this.eszJ2B0a + ", oId=" + this.aXYSYCVY + ", oNm=" + this.eLbhX59K + ", oPid=" + this.zDWsfFRp + ", oUid=" + this.ivfTYNl + ", ok=" + this.osx7Pl0E + ", ids=" + this.dUI84 + ")";
    }
}
