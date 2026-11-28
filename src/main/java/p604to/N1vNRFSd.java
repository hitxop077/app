package p604to;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class N1vNRFSd {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    public N1vNRFSd(String name, String subHeader, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(subHeader, "subHeader");
        this.eszJ2B0a = name;
        this.aXYSYCVY = subHeader;
        this.eLbhX59K = str;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "VerifyVPAUIModel(name=" + this.eszJ2B0a + ", subHeader=" + this.aXYSYCVY + ", mcc=" + this.eLbhX59K + ")";
    }
}
