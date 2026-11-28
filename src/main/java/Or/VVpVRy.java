package Or;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy {
    public int aXYSYCVY;
    public byte[] eszJ2B0a;

    public VVpVRy(byte[] bArr, int i10) {
        this.eszJ2B0a = wt.MY3jR.oZ7qYn(bArr);
        this.aXYSYCVY = i10;
    }

    public byte[] aXYSYCVY() {
        return wt.MY3jR.oZ7qYn(this.eszJ2B0a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        if (vVpVRy.aXYSYCVY != this.aXYSYCVY) {
            return false;
        }
        return wt.MY3jR.eLbhX59K(this.eszJ2B0a, vVpVRy.eszJ2B0a);
    }

    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return this.aXYSYCVY ^ wt.MY3jR.z3luKc(this.eszJ2B0a);
    }
}
