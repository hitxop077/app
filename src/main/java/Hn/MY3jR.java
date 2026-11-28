package Hn;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final Long eszJ2B0a;

    public MY3jR(Long l10, String str, String kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.eszJ2B0a = l10;
        this.aXYSYCVY = str;
        this.eLbhX59K = kind;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
    }

    public int hashCode() {
        Long l10 = this.eszJ2B0a;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.aXYSYCVY;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "AsyncDataRequest(viewId=" + this.eszJ2B0a + ", storefrontId=" + this.aXYSYCVY + ", kind=" + this.eLbhX59K + ")";
    }
}
