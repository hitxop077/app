package p073ca;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg {
    public final XbU7b aXYSYCVY;
    public final XbU7b eLbhX59K;
    public final XbU7b eszJ2B0a;
    public final XbU7b zDWsfFRp;

    public GU39Hcg(XbU7b deletedSo, XbU7b suspiciousMemfd, XbU7b execAshmem, XbU7b devZeroExec) {
        Intrinsics.checkNotNullParameter(deletedSo, "deletedSo");
        Intrinsics.checkNotNullParameter(suspiciousMemfd, "suspiciousMemfd");
        Intrinsics.checkNotNullParameter(execAshmem, "execAshmem");
        Intrinsics.checkNotNullParameter(devZeroExec, "devZeroExec");
        this.eszJ2B0a = deletedSo;
        this.aXYSYCVY = suspiciousMemfd;
        this.eLbhX59K = execAshmem;
        this.zDWsfFRp = devZeroExec;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, gU39Hcg.zDWsfFRp);
    }

    public final int hashCode() {
        return this.zDWsfFRp.hashCode() + ((this.eLbhX59K.hashCode() + ((this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "FdReport(deletedSo=" + this.eszJ2B0a + ", suspiciousMemfd=" + this.aXYSYCVY + ", execAshmem=" + this.eLbhX59K + ", devZeroExec=" + this.zDWsfFRp + ")";
    }
}
