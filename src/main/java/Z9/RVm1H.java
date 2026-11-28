package Z9;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RVm1H {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final boolean eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final int zDWsfFRp;

    public RVm1H(boolean z10, int i10, int i11, int i12, String status, String detail) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = status;
        this.osx7Pl0E = detail;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RVm1H)) {
            return false;
        }
        RVm1H rVm1H = (RVm1H) obj;
        return this.eszJ2B0a == rVm1H.eszJ2B0a && this.aXYSYCVY == rVm1H.aXYSYCVY && this.eLbhX59K == rVm1H.eLbhX59K && this.zDWsfFRp == rVm1H.zDWsfFRp && Intrinsics.areEqual(this.ivfTYNl, rVm1H.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, rVm1H.osx7Pl0E);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    public final int hashCode() {
        boolean z10 = this.eszJ2B0a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return this.osx7Pl0E.hashCode() + YEvqLi.ihueSqAL(this.ivfTYNl, p104db.Gyx10a.eszJ2B0a(this.zDWsfFRp, p104db.Gyx10a.eszJ2B0a(this.eLbhX59K, p104db.Gyx10a.eszJ2B0a(this.aXYSYCVY, r10 * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "ProbeResult(found=" + this.eszJ2B0a + ", orphanCount=" + this.aXYSYCVY + ", allowedCount=" + this.eLbhX59K + ", size=" + this.zDWsfFRp + ", status=" + this.ivfTYNl + ", detail=" + this.osx7Pl0E + ")";
    }
}
