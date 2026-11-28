package l0cqwz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends GMtmhHQ.MY3jR {
    public final nuw20tz.B7egvu.GU39Hcg aXYSYCVY;
    public final nhyo99.RkdvoZ eszJ2B0a;

    public N1vNRFSd(nhyo99.RkdvoZ rkdvoZ, nuw20tz.B7egvu.GU39Hcg gU39Hcg) {
        if (rkdvoZ == null) {
            throw new NullPointerException("Null packet");
        }
        this.eszJ2B0a = rkdvoZ;
        if (gU39Hcg == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.aXYSYCVY = gU39Hcg;
    }

    @Override // l0cqwz.GMtmhHQ.MY3jR
    public nhyo99.RkdvoZ aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GMtmhHQ.MY3jR) {
            GMtmhHQ.MY3jR mY3jR = (GMtmhHQ.MY3jR) obj;
            if (this.eszJ2B0a.equals(mY3jR.aXYSYCVY()) && this.aXYSYCVY.equals(mY3jR.eszJ2B0a())) {
                return true;
            }
        }
        return false;
    }

    @Override // l0cqwz.GMtmhHQ.MY3jR
    public nuw20tz.B7egvu.GU39Hcg eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "In{packet=" + this.eszJ2B0a + ", outputFileOptions=" + this.aXYSYCVY + "}";
    }
}
