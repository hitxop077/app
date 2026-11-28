package W3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final com.paytm.android.pd.scanner.usecase.XbU7b aXYSYCVY;
    public final boolean eLbhX59K;
    public final com.paytm.android.pd.scanner.usecase.N1vNRFSd eszJ2B0a;

    public MY3jR(com.paytm.android.pd.scanner.usecase.N1vNRFSd n1vNRFSd, com.paytm.android.pd.scanner.usecase.XbU7b xbU7b, boolean z10) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = z10;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final com.paytm.android.pd.scanner.usecase.XbU7b eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K;
    }

    public final com.paytm.android.pd.scanner.usecase.N1vNRFSd eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        com.paytm.android.pd.scanner.usecase.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
        int iHashCode = (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode()) * 31;
        com.paytm.android.pd.scanner.usecase.XbU7b xbU7b = this.aXYSYCVY;
        return ((iHashCode + (xbU7b != null ? xbU7b.hashCode() : 0)) * 31) + Boolean.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "CameraPermissionEmission(popupChoice=" + this.eszJ2B0a + ", uiShown=" + this.aXYSYCVY + ", popupShown=" + this.eLbhX59K + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MY3jR(com.paytm.android.pd.scanner.usecase.N1vNRFSd n1vNRFSd, com.paytm.android.pd.scanner.usecase.XbU7b xbU7b, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        n1vNRFSd = (i10 & 1) != 0 ? null : n1vNRFSd;
        this(n1vNRFSd, (i10 & 2) != 0 ? null : xbU7b, (i10 & 4) != 0 ? n1vNRFSd != null : z10);
    }
}
