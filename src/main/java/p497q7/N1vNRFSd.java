package p497q7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd {
    public int aXYSYCVY;
    public boolean eszJ2B0a;

    public N1vNRFSd(boolean z10, int i10) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
    }

    public final boolean aXYSYCVY() {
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
        return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && this.aXYSYCVY == n1vNRFSd.aXYSYCVY;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "AuthFailureData(isLogout=" + this.eszJ2B0a + ", statusCode=" + this.aXYSYCVY + ")";
    }
}
