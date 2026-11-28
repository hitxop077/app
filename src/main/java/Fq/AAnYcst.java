package Fq;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst {
    public final XbU7b aXYSYCVY;
    public final XbU7b eLbhX59K;
    public final XbU7b eszJ2B0a;
    public final XbU7b zDWsfFRp;

    public AAnYcst(XbU7b writableExec, XbU7b anonymousExec, XbU7b swappedExec, XbU7b sharedDirtyExec) {
        Intrinsics.checkNotNullParameter(writableExec, "writableExec");
        Intrinsics.checkNotNullParameter(anonymousExec, "anonymousExec");
        Intrinsics.checkNotNullParameter(swappedExec, "swappedExec");
        Intrinsics.checkNotNullParameter(sharedDirtyExec, "sharedDirtyExec");
        this.eszJ2B0a = writableExec;
        this.aXYSYCVY = anonymousExec;
        this.eLbhX59K = swappedExec;
        this.zDWsfFRp = sharedDirtyExec;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp);
    }

    public final int hashCode() {
        return this.zDWsfFRp.hashCode() + ((this.eLbhX59K.hashCode() + ((this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MapsAnomalyResult(writableExec=" + this.eszJ2B0a + ", anonymousExec=" + this.aXYSYCVY + ", swappedExec=" + this.eLbhX59K + ", sharedDirtyExec=" + this.zDWsfFRp + ")";
    }
}
