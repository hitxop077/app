package C5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final RFQ3AA8 osx7Pl0E;
    public final LNd998w zDWsfFRp;

    public AAnYcst(String packageName, String sha, N1vNRFSd state, LNd998w source, boolean z10, RFQ3AA8 kind) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(sha, "sha");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.eszJ2B0a = packageName;
        this.aXYSYCVY = sha;
        this.eLbhX59K = state;
        this.zDWsfFRp = source;
        this.ivfTYNl = z10;
        this.osx7Pl0E = kind;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && this.eLbhX59K == aAnYcst.eLbhX59K && this.zDWsfFRp == aAnYcst.zDWsfFRp && this.ivfTYNl == aAnYcst.ivfTYNl && this.osx7Pl0E == aAnYcst.osx7Pl0E;
    }

    public final RFQ3AA8 eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public final int hashCode() {
        return this.osx7Pl0E.hashCode() + ((Boolean.hashCode(this.ivfTYNl) + ((this.zDWsfFRp.hashCode() + ((this.eLbhX59K.hashCode() + ((this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final boolean ivfTYNl() {
        return this.ivfTYNl;
    }

    public final String toString() {
        return "A11yFinding(packageName=" + this.eszJ2B0a + ", sha=" + this.aXYSYCVY + ", state=" + this.eLbhX59K + ", source=" + this.zDWsfFRp + ", suspicious=" + this.ivfTYNl + ", kind=" + this.osx7Pl0E + ")";
    }

    public final LNd998w zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
