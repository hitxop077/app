package V9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS {
    public final LNd998w aXYSYCVY;
    public final String eLbhX59K;
    public final int eszJ2B0a;
    public final long ivfTYNl;
    public final long zDWsfFRp;

    public Bv3FS(int i10, LNd998w state, String str, long j10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(state, "state");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = state;
        this.eLbhX59K = str;
        this.zDWsfFRp = jCurrentTimeMillis;
        this.ivfTYNl = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bv3FS)) {
            return false;
        }
        Bv3FS bv3FS = (Bv3FS) obj;
        return this.eszJ2B0a == bv3FS.eszJ2B0a && this.aXYSYCVY == bv3FS.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, bv3FS.eLbhX59K) && this.zDWsfFRp == bv3FS.zDWsfFRp && this.ivfTYNl == bv3FS.ivfTYNl;
    }

    public final int hashCode() {
        int iHashCode = (this.aXYSYCVY.hashCode() + (Integer.hashCode(this.eszJ2B0a) * 31)) * 31;
        String str = this.eLbhX59K;
        return Long.hashCode(this.ivfTYNl) + ((Long.hashCode(this.zDWsfFRp) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "RuleResult(ruleId=" + this.eszJ2B0a + ", state=" + this.aXYSYCVY + ", reason=" + this.eLbhX59K + ", timestampMs=" + this.zDWsfFRp + ", uptimeMs=" + this.ivfTYNl + ")";
    }
}
