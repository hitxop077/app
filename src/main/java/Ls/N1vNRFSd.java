package Ls;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends AAnYcst {
    public final byte[] gmzPK;
    public final byte[] zYD7SXW6;

    public N1vNRFSd(RFQ3AA8 rfq3aa8, byte[] bArr) {
        super(false, rfq3aa8);
        this.gmzPK = wt.MY3jR.c1pvtY(bArr, 0, 32);
        this.zYD7SXW6 = wt.MY3jR.c1pvtY(bArr, 32, bArr.length);
    }

    public static byte[] eLbhX59K(byte[] bArr, byte[] bArr2) {
        return wt.MY3jR.mTWLV(bArr, bArr2);
    }

    public byte[] getEncoded() {
        return eLbhX59K(this.gmzPK, this.zYD7SXW6);
    }

    public byte[] zDWsfFRp() {
        return wt.MY3jR.oZ7qYn(this.zYD7SXW6);
    }

    public N1vNRFSd(RFQ3AA8 rfq3aa8, byte[] bArr, byte[] bArr2) {
        super(false, rfq3aa8);
        this.gmzPK = wt.MY3jR.oZ7qYn(bArr);
        this.zYD7SXW6 = wt.MY3jR.oZ7qYn(bArr2);
    }
}
