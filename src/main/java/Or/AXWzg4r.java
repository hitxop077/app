package Or;

/* JADX INFO: loaded from: classes5.dex */
public class AXWzg4r {
    public byte[] aXYSYCVY;
    public int eLbhX59K;
    public int eszJ2B0a;

    public AXWzg4r(byte[] bArr, int i10) {
        this(bArr, i10, -1);
    }

    public byte[] aXYSYCVY() {
        return wt.MY3jR.oZ7qYn(this.aXYSYCVY);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AXWzg4r)) {
            return false;
        }
        AXWzg4r aXWzg4r = (AXWzg4r) obj;
        if (aXWzg4r.eLbhX59K != this.eLbhX59K) {
            return false;
        }
        return wt.MY3jR.eLbhX59K(this.aXYSYCVY, aXWzg4r.aXYSYCVY);
    }

    public int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return this.eLbhX59K ^ wt.MY3jR.z3luKc(this.aXYSYCVY);
    }

    public AXWzg4r(byte[] bArr, int i10, int i11) {
        this.aXYSYCVY = wt.MY3jR.oZ7qYn(bArr);
        this.eLbhX59K = i10;
        this.eszJ2B0a = i11;
    }
}
