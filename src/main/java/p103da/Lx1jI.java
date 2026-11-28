package p103da;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final boolean eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public Lx1jI(boolean z10, String reason, String zone, String jniZone, String prologue) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(jniZone, "jniZone");
        Intrinsics.checkNotNullParameter(prologue, "prologue");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = reason;
        this.eLbhX59K = zone;
        this.zDWsfFRp = jniZone;
        this.ivfTYNl = prologue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return this.eszJ2B0a == lx1jI.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, lx1jI.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lx1jI.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, lx1jI.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, lx1jI.ivfTYNl);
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
        return this.ivfTYNl.hashCode() + YEvqLi.ihueSqAL(this.zDWsfFRp, YEvqLi.ihueSqAL(this.eLbhX59K, YEvqLi.ihueSqAL(this.aXYSYCVY, r10 * 31, 31), 31), 31);
    }

    public final String toString() {
        return "suspicious=" + this.eszJ2B0a + " zone=" + this.eLbhX59K + " jniZone=" + this.zDWsfFRp + " prologue=" + this.ivfTYNl + " :: " + this.aXYSYCVY;
    }
}
