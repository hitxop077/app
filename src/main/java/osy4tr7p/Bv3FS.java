package osy4tr7p;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS extends Jg4Z0Io9 {
    public final long eszJ2B0a;

    public Bv3FS(long j10) {
        this.eszJ2B0a = j10;
    }

    @Override // osy4tr7p.Jg4Z0Io9
    public long eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof Jg4Z0Io9) && this.eszJ2B0a == ((Jg4Z0Io9) obj).eLbhX59K();
    }

    public int hashCode() {
        long j10 = this.eszJ2B0a;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.eszJ2B0a + "}";
    }
}
