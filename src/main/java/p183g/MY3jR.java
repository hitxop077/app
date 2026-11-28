package p183g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends Gyx10a {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final long eszJ2B0a;

    public MY3jR(long j10, long j11, long j12) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = j12;
    }

    @Override // p183g.Gyx10a
    public long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // p183g.Gyx10a
    public long eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Gyx10a) {
            Gyx10a gyx10a = (Gyx10a) obj;
            if (this.eszJ2B0a == gyx10a.eLbhX59K() && this.aXYSYCVY == gyx10a.aXYSYCVY() && this.eLbhX59K == gyx10a.zDWsfFRp()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.eszJ2B0a;
        long j11 = this.aXYSYCVY;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.eLbhX59K;
        return i10 ^ ((int) ((j12 >>> 32) ^ j12));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.eszJ2B0a + ", elapsedRealtime=" + this.aXYSYCVY + ", uptimeMillis=" + this.eLbhX59K + "}";
    }

    @Override // p183g.Gyx10a
    public long zDWsfFRp() {
        return this.eLbhX59K;
    }
}
