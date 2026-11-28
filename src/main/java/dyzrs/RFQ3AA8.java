package dyzrs;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends JQAVH.AAnYcst {
    public final Bv3FS aXYSYCVY;
    public final int eLbhX59K;

    public RFQ3AA8(Bv3FS bv3FS, int i10) {
        if (bv3FS == null) {
            throw new NullPointerException("Null fallbackQuality");
        }
        this.aXYSYCVY = bv3FS;
        this.eLbhX59K = i10;
    }

    @Override // dyzrs.JQAVH.AAnYcst
    public Bv3FS aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // dyzrs.JQAVH.AAnYcst
    public int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JQAVH.AAnYcst) {
            JQAVH.AAnYcst aAnYcst = (JQAVH.AAnYcst) obj;
            if (this.aXYSYCVY.equals(aAnYcst.aXYSYCVY()) && this.eLbhX59K == aAnYcst.eLbhX59K()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.aXYSYCVY.hashCode() ^ 1000003) * 1000003) ^ this.eLbhX59K;
    }

    public String toString() {
        return "RuleStrategy{fallbackQuality=" + this.aXYSYCVY + ", fallbackRule=" + this.eLbhX59K + "}";
    }
}
