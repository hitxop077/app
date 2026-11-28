package l0cqwz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends H8UuVVi.MY3jR {
    public final int aXYSYCVY;
    public final nuw20tz.B7egvu.GU39Hcg eLbhX59K;
    public final androidx.camera.core.LNd998w eszJ2B0a;

    public RFQ3AA8(androidx.camera.core.LNd998w lNd998w, int i10, nuw20tz.B7egvu.GU39Hcg gU39Hcg) {
        if (lNd998w == null) {
            throw new NullPointerException("Null imageProxy");
        }
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = i10;
        if (gU39Hcg == null) {
            throw new NullPointerException("Null outputFileOptions");
        }
        this.eLbhX59K = gU39Hcg;
    }

    @Override // l0cqwz.H8UuVVi.MY3jR
    public nuw20tz.B7egvu.GU39Hcg aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // l0cqwz.H8UuVVi.MY3jR
    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof H8UuVVi.MY3jR) {
            H8UuVVi.MY3jR mY3jR = (H8UuVVi.MY3jR) obj;
            if (this.eszJ2B0a.equals(mY3jR.eszJ2B0a()) && this.aXYSYCVY == mY3jR.eLbhX59K() && this.eLbhX59K.equals(mY3jR.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    @Override // l0cqwz.H8UuVVi.MY3jR
    public androidx.camera.core.LNd998w eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "In{imageProxy=" + this.eszJ2B0a + ", rotationDegrees=" + this.aXYSYCVY + ", outputFileOptions=" + this.eLbhX59K + "}";
    }
}
