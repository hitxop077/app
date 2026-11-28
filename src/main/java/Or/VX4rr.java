package Or;

/* JADX INFO: loaded from: classes5.dex */
public class VX4rr implements org.bouncycastle.crypto.JQAVH {
    public byte[] njNibPNp;

    public VX4rr(int i10) {
        this.njNibPNp = new byte[i10];
    }

    public byte[] aXYSYCVY() {
        return this.njNibPNp;
    }

    public int eLbhX59K() {
        return this.njNibPNp.length;
    }

    public void eszJ2B0a(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = this.njNibPNp;
        if (bArr2.length != i11) {
            throw new IllegalArgumentException("len");
        }
        System.arraycopy(bArr2, 0, bArr, i10, i11);
    }

    public VX4rr zDWsfFRp() {
        VX4rr vX4rr = new VX4rr(this.njNibPNp.length);
        wt.MY3jR.fIz14cTt(this.njNibPNp, vX4rr.njNibPNp);
        return vX4rr;
    }

    public VX4rr(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public VX4rr(byte[] bArr, int i10, int i11) {
        this(i11);
        System.arraycopy(bArr, i10, this.njNibPNp, 0, i11);
    }
}
