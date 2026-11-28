package a3q01h;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends W7Cnq5 {
    public final long aXYSYCVY;
    public final W7Cnq5.MY3jR eszJ2B0a;

    public AAnYcst(W7Cnq5.MY3jR mY3jR, long j10) {
        if (mY3jR == null) {
            throw new NullPointerException("Null status");
        }
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = j10;
    }

    @Override // a3q01h.W7Cnq5
    public long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // a3q01h.W7Cnq5
    public W7Cnq5.MY3jR eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof W7Cnq5) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            if (this.eszJ2B0a.equals(w7Cnq5.eLbhX59K()) && this.aXYSYCVY == w7Cnq5.aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.eszJ2B0a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.aXYSYCVY;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.eszJ2B0a + ", nextRequestWaitMillis=" + this.aXYSYCVY + "}";
    }
}
