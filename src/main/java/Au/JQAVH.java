package Au;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class JQAVH {
    public final Boolean aXYSYCVY;
    public final Boolean dUI84;
    public final Boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final Boolean ivfTYNl;
    public final Boolean oZ7qYn;
    public final Boolean osx7Pl0E;
    public final String rjljd6i;
    public final Boolean zDWsfFRp;

    public JQAVH(boolean z10, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, String rawPayload) {
        Intrinsics.checkNotNullParameter(rawPayload, "rawPayload");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = bool;
        this.eLbhX59K = bool2;
        this.zDWsfFRp = bool3;
        this.ivfTYNl = bool4;
        this.osx7Pl0E = bool5;
        this.dUI84 = bool6;
        this.oZ7qYn = bool7;
        this.rjljd6i = rawPayload;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return this.eszJ2B0a == jqavh.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, jqavh.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, jqavh.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, jqavh.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, jqavh.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, jqavh.dUI84) && Intrinsics.areEqual(this.oZ7qYn, jqavh.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, jqavh.rjljd6i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    public final int hashCode() {
        boolean z10 = this.eszJ2B0a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = r10 * 31;
        Boolean bool = this.aXYSYCVY;
        int iHashCode = (i10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.eLbhX59K;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.zDWsfFRp;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.ivfTYNl;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.osx7Pl0E;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.dUI84;
        int iHashCode6 = (iHashCode5 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.oZ7qYn;
        return this.rjljd6i.hashCode() + ((iHashCode6 + (bool7 != null ? bool7.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Result(isDetected=" + this.eszJ2B0a + ", domainValid=" + this.aXYSYCVY + ", fileValid=" + this.eLbhX59K + ", mDomainValid=" + this.zDWsfFRp + ", mFileValid=" + this.ivfTYNl + ", lFileValid=" + this.osx7Pl0E + ", xFileValid=" + this.dUI84 + ", xDataValid=" + this.oZ7qYn + ", rawPayload=" + this.rjljd6i + ")";
    }
}
