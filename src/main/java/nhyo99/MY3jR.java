package nhyo99;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends AXWzg4r.AAnYcst {
    public final int aXYSYCVY;
    public final androidx.concurrent.futures.RFQ3AA8.MY3jR eLbhX59K;
    public final int eszJ2B0a;

    public MY3jR(int i10, int i11, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        if (mY3jR == null) {
            throw new NullPointerException("Null completer");
        }
        this.eLbhX59K = mY3jR;
    }

    @Override // nhyo99.AXWzg4r.AAnYcst
    public int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // nhyo99.AXWzg4r.AAnYcst
    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AXWzg4r.AAnYcst) {
            AXWzg4r.AAnYcst aAnYcst = (AXWzg4r.AAnYcst) obj;
            if (this.eszJ2B0a == aAnYcst.aXYSYCVY() && this.aXYSYCVY == aAnYcst.eLbhX59K() && this.eLbhX59K.equals(aAnYcst.eszJ2B0a())) {
                return true;
            }
        }
        return false;
    }

    @Override // nhyo99.AXWzg4r.AAnYcst
    public androidx.concurrent.futures.RFQ3AA8.MY3jR eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a ^ 1000003) * 1000003) ^ this.aXYSYCVY) * 1000003) ^ this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.eszJ2B0a + ", rotationDegrees=" + this.aXYSYCVY + ", completer=" + this.eLbhX59K + "}";
    }
}
