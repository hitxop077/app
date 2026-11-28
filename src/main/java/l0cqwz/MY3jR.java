package l0cqwz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends JQAVH.AAnYcst {
    public final int aXYSYCVY;
    public final nhyo99.RkdvoZ eszJ2B0a;

    public MY3jR(nhyo99.RkdvoZ rkdvoZ, int i10) {
        if (rkdvoZ == null) {
            throw new NullPointerException("Null packet");
        }
        this.eszJ2B0a = rkdvoZ;
        this.aXYSYCVY = i10;
    }

    @Override // l0cqwz.JQAVH.AAnYcst
    public nhyo99.RkdvoZ aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JQAVH.AAnYcst) {
            JQAVH.AAnYcst aAnYcst = (JQAVH.AAnYcst) obj;
            if (this.eszJ2B0a.equals(aAnYcst.aXYSYCVY()) && this.aXYSYCVY == aAnYcst.eszJ2B0a()) {
                return true;
            }
        }
        return false;
    }

    @Override // l0cqwz.JQAVH.AAnYcst
    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY;
    }

    public String toString() {
        return "In{packet=" + this.eszJ2B0a + ", jpegQuality=" + this.aXYSYCVY + "}";
    }
}
