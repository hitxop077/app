package p656vg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;

    public N1vNRFSd(boolean z10, boolean z11, boolean z12) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && this.aXYSYCVY == n1vNRFSd.aXYSYCVY && this.eLbhX59K == n1vNRFSd.eLbhX59K;
    }

    public final boolean eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "LoginNativeConsentSnapshot(upsConsentProvided=" + this.eszJ2B0a + ", tncCreditConsentProvided=" + this.aXYSYCVY + ", upsConsentBoxVisible=" + this.eLbhX59K + ")";
    }
}
