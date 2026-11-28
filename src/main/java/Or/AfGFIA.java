package Or;

/* JADX INFO: loaded from: classes5.dex */
public final class AfGFIA extends AAnYcst {
    public final As.RFQ3AA8.N1vNRFSd vo5p9AUA;

    public AfGFIA(As.RFQ3AA8.N1vNRFSd n1vNRFSd) {
        super(false);
        if (n1vNRFSd == null) {
            throw new NullPointerException("'publicPoint' cannot be null");
        }
        this.vo5p9AUA = n1vNRFSd;
    }

    public static As.RFQ3AA8.N1vNRFSd eLbhX59K(byte[] bArr, int i10) {
        As.RFQ3AA8.N1vNRFSd n1vNRFSdANB31q = As.RFQ3AA8.aNB31q(bArr, i10);
        if (n1vNRFSdANB31q != null) {
            return n1vNRFSdANB31q;
        }
        throw new IllegalArgumentException("invalid public key");
    }

    private static byte[] zDWsfFRp(byte[] bArr) {
        if (bArr.length == 57) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 57");
    }

    public void aXYSYCVY(byte[] bArr, int i10) {
        As.RFQ3AA8.q1ORKN(this.vo5p9AUA, bArr, i10);
    }

    public byte[] getEncoded() {
        byte[] bArr = new byte[57];
        aXYSYCVY(bArr, 0);
        return bArr;
    }

    public boolean ivfTYNl(int i10, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        if (i10 == 0) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length <= 255) {
                return As.RFQ3AA8.fIz14cTt(bArr3, i13, this.vo5p9AUA, bArr, bArr2, i11, i12);
            }
            throw new IllegalArgumentException("ctx");
        }
        if (i10 != 1) {
            throw new IllegalArgumentException("algorithm");
        }
        if (bArr == null) {
            throw new NullPointerException("'ctx' cannot be null");
        }
        if (bArr.length > 255) {
            throw new IllegalArgumentException("ctx");
        }
        if (64 == i12) {
            return As.RFQ3AA8.sVizei(bArr3, i13, this.vo5p9AUA, bArr, bArr2, i11);
        }
        throw new IllegalArgumentException("msgLen");
    }

    public AfGFIA(byte[] bArr) {
        this(zDWsfFRp(bArr), 0);
    }

    public AfGFIA(byte[] bArr, int i10) {
        super(false);
        this.vo5p9AUA = eLbhX59K(bArr, i10);
    }
}
