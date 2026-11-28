package p104db;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final String zDWsfFRp;

    public RFQ3AA8(int i10, String packageName, String issueCode, String detail, boolean z10) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(issueCode, "issueCode");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.eszJ2B0a = packageName;
        this.aXYSYCVY = issueCode;
        this.eLbhX59K = i10;
        this.zDWsfFRp = detail;
        this.ivfTYNl = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && this.eLbhX59K == rfq3aa8.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, rfq3aa8.zDWsfFRp) && this.ivfTYNl == rfq3aa8.ivfTYNl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int iIhueSqAL = YEvqLi.ihueSqAL(this.zDWsfFRp, Gyx10a.eszJ2B0a(this.eLbhX59K, YEvqLi.ihueSqAL(this.aXYSYCVY, this.eszJ2B0a.hashCode() * 31, 31), 31), 31);
        boolean z10 = this.ivfTYNl;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iIhueSqAL + r10;
    }

    public final String toString() {
        return "ThreatFinding(packageName=" + this.eszJ2B0a + ", issueCode=" + this.aXYSYCVY + ", score=" + this.eLbhX59K + ", detail=" + this.zDWsfFRp + ", fromA11yScan=" + this.ivfTYNl + ")";
    }
}
