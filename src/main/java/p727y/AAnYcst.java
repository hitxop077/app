package p727y;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends HicDZW {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String ivfTYNl;
    public final long osx7Pl0E;
    public final String zDWsfFRp;

    public AAnYcst(String str, String str2, String str3, String str4, long j10) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.aXYSYCVY = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.eLbhX59K = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.zDWsfFRp = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.ivfTYNl = str4;
        this.osx7Pl0E = j10;
    }

    @Override // p727y.HicDZW
    public String dUI84() {
        return this.ivfTYNl;
    }

    @Override // p727y.HicDZW
    public String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof HicDZW) {
            HicDZW hicDZW = (HicDZW) obj;
            if (this.aXYSYCVY.equals(hicDZW.ivfTYNl()) && this.eLbhX59K.equals(hicDZW.eLbhX59K()) && this.zDWsfFRp.equals(hicDZW.zDWsfFRp()) && this.ivfTYNl.equals(hicDZW.dUI84()) && this.osx7Pl0E == hicDZW.osx7Pl0E()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((this.aXYSYCVY.hashCode() ^ 1000003) * 1000003) ^ this.eLbhX59K.hashCode()) * 1000003) ^ this.zDWsfFRp.hashCode()) * 1000003) ^ this.ivfTYNl.hashCode()) * 1000003;
        long j10 = this.osx7Pl0E;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    @Override // p727y.HicDZW
    public String ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // p727y.HicDZW
    public long osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.aXYSYCVY + ", parameterKey=" + this.eLbhX59K + ", parameterValue=" + this.zDWsfFRp + ", variantId=" + this.ivfTYNl + ", templateVersion=" + this.osx7Pl0E + "}";
    }

    @Override // p727y.HicDZW
    public String zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
