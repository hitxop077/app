package l0cqwz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg extends ZnYtB8l.MY3jR {
    public final nuw20tz.TPlO3 aXYSYCVY;
    public final int eszJ2B0a;

    public GU39Hcg(int i10, nuw20tz.TPlO3 tPlO3) {
        this.eszJ2B0a = i10;
        if (tPlO3 == null) {
            throw new NullPointerException("Null imageCaptureException");
        }
        this.aXYSYCVY = tPlO3;
    }

    @Override // l0cqwz.ZnYtB8l.MY3jR
    public int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ZnYtB8l.MY3jR) {
            ZnYtB8l.MY3jR mY3jR = (ZnYtB8l.MY3jR) obj;
            if (this.eszJ2B0a == mY3jR.aXYSYCVY() && this.aXYSYCVY.equals(mY3jR.eszJ2B0a())) {
                return true;
            }
        }
        return false;
    }

    @Override // l0cqwz.ZnYtB8l.MY3jR
    public nuw20tz.TPlO3 eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return ((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "CaptureError{requestId=" + this.eszJ2B0a + ", imageCaptureException=" + this.aXYSYCVY + "}";
    }
}
