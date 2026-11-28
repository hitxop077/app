package androidx.work.impl.constraints;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean zDWsfFRp;

    public N1vNRFSd(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = z12;
        this.zDWsfFRp = z13;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return this.eszJ2B0a == n1vNRFSd.eszJ2B0a && this.aXYSYCVY == n1vNRFSd.aXYSYCVY && this.eLbhX59K == n1vNRFSd.eLbhX59K && this.zDWsfFRp == n1vNRFSd.zDWsfFRp;
    }

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "NetworkState(isConnected=" + this.eszJ2B0a + ", isValidated=" + this.aXYSYCVY + ", isMetered=" + this.eLbhX59K + ", isNotRoaming=" + this.zDWsfFRp + ')';
    }

    public final boolean zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
