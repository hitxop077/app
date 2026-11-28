package l0cqwz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends IMpOqqn.MY3jR {
    public final int aXYSYCVY;
    public final nhyo99.RkdvoZ eszJ2B0a;

    public LNd998w(nhyo99.RkdvoZ rkdvoZ, int i10) {
        if (rkdvoZ == null) {
            throw new NullPointerException("Null packet");
        }
        this.eszJ2B0a = rkdvoZ;
        this.aXYSYCVY = i10;
    }

    @Override // l0cqwz.IMpOqqn.MY3jR
    public nhyo99.RkdvoZ aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof IMpOqqn.MY3jR) {
            IMpOqqn.MY3jR mY3jR = (IMpOqqn.MY3jR) obj;
            if (this.eszJ2B0a.equals(mY3jR.aXYSYCVY()) && this.aXYSYCVY == mY3jR.eszJ2B0a()) {
                return true;
            }
        }
        return false;
    }

    @Override // l0cqwz.IMpOqqn.MY3jR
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
