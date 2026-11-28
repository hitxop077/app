package cjh72uj;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends Lx1jI {
    public final hd07qwtb.VI3TfJlk aXYSYCVY;
    public final hd07qwtb.HicDZW eLbhX59K;
    public final long eszJ2B0a;

    public AAnYcst(long j10, hd07qwtb.VI3TfJlk vI3TfJlk, hd07qwtb.HicDZW hicDZW) {
        this.eszJ2B0a = j10;
        if (vI3TfJlk == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.aXYSYCVY = vI3TfJlk;
        if (hicDZW == null) {
            throw new NullPointerException("Null event");
        }
        this.eLbhX59K = hicDZW;
    }

    @Override // cjh72uj.Lx1jI
    public hd07qwtb.HicDZW aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // cjh72uj.Lx1jI
    public long eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Lx1jI) {
            Lx1jI lx1jI = (Lx1jI) obj;
            if (this.eszJ2B0a == lx1jI.eLbhX59K() && this.aXYSYCVY.equals(lx1jI.zDWsfFRp()) && this.eLbhX59K.equals(lx1jI.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.eszJ2B0a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.eszJ2B0a + ", transportContext=" + this.aXYSYCVY + ", event=" + this.eLbhX59K + "}";
    }

    @Override // cjh72uj.Lx1jI
    public hd07qwtb.VI3TfJlk zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
