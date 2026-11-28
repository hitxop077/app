package C2;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean zDWsfFRp;

    public LNd998w(String errorDesc, String errorCTAText, String errorDeepLink, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        Intrinsics.checkNotNullParameter(errorCTAText, "errorCTAText");
        Intrinsics.checkNotNullParameter(errorDeepLink, "errorDeepLink");
        this.eszJ2B0a = errorDesc;
        this.aXYSYCVY = errorCTAText;
        this.eLbhX59K = errorDeepLink;
        this.zDWsfFRp = z10;
        this.ivfTYNl = z11;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K) && this.zDWsfFRp == lNd998w.zDWsfFRp && this.ivfTYNl == lNd998w.ivfTYNl;
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl);
    }

    public final boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "UIInlineCTAErrorData(errorDesc=" + this.eszJ2B0a + ", errorCTAText=" + this.aXYSYCVY + ", errorDeepLink=" + this.eLbhX59K + ", showOnLastCard=" + this.zDWsfFRp + ", showOnAllCard=" + this.ivfTYNl + ")";
    }

    public final boolean zDWsfFRp() {
        return this.ivfTYNl;
    }
}
