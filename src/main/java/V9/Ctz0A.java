package V9;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Ctz0A extends MY3jR {
    public final Map aXYSYCVY;
    public final long dUI84;
    public final FtRxP0tp eLbhX59K;
    public final long eszJ2B0a;
    public final int ivfTYNl;
    public final long oZ7qYn;
    public final int osx7Pl0E;
    public final boolean qLLw0g;
    public final long rjljd6i;
    public final int zDWsfFRp;
    public final long zPJpxWz;

    public Ctz0A(long j10, Map results, FtRxP0tp overall, int i10, int i11, int i12, long j11, long j12, long j13, boolean z10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(overall, "overall");
        this.eszJ2B0a = j10;
        this.aXYSYCVY = results;
        this.eLbhX59K = overall;
        this.zDWsfFRp = i10;
        this.ivfTYNl = i11;
        this.osx7Pl0E = i12;
        this.dUI84 = j11;
        this.oZ7qYn = jCurrentTimeMillis;
        this.rjljd6i = j12;
        this.zPJpxWz = j13;
        this.qLLw0g = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ctz0A)) {
            return false;
        }
        Ctz0A ctz0A = (Ctz0A) obj;
        return this.eszJ2B0a == ctz0A.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, ctz0A.aXYSYCVY) && this.eLbhX59K == ctz0A.eLbhX59K && this.zDWsfFRp == ctz0A.zDWsfFRp && this.ivfTYNl == ctz0A.ivfTYNl && this.osx7Pl0E == ctz0A.osx7Pl0E && this.dUI84 == ctz0A.dUI84 && this.oZ7qYn == ctz0A.oZ7qYn && this.rjljd6i == ctz0A.rjljd6i && this.zPJpxWz == ctz0A.zPJpxWz && this.qLLw0g == ctz0A.qLLw0g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.zPJpxWz) + ((Long.hashCode(this.rjljd6i) + ((Long.hashCode(this.oZ7qYn) + ((Long.hashCode(this.dUI84) + p104db.Gyx10a.eszJ2B0a(this.osx7Pl0E, p104db.Gyx10a.eszJ2B0a(this.ivfTYNl, p104db.Gyx10a.eszJ2B0a(this.zDWsfFRp, (this.eLbhX59K.hashCode() + ((this.aXYSYCVY.hashCode() + (Long.hashCode(this.eszJ2B0a) * 31)) * 31)) * 31, 31), 31), 31)) * 31)) * 31)) * 31)) * 31;
        boolean z10 = this.qLLw0g;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public final String toString() {
        return "AggregatedVerdict(cycleId=" + this.eszJ2B0a + ", results=" + this.aXYSYCVY + ", overall=" + this.eLbhX59K + ", safeCount=" + this.zDWsfFRp + ", unsafeCount=" + this.ivfTYNl + ", errorCount=" + this.osx7Pl0E + ", startedAtMs=" + this.dUI84 + ", completedAtMs=" + this.oZ7qYn + ", startedUptimeMs=" + this.rjljd6i + ", completedUptimeMs=" + this.zPJpxWz + ", allRulesCompleted=" + this.qLLw0g + ")";
    }
}
