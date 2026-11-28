package Or;

/* JADX INFO: loaded from: classes5.dex */
public final class BcXKTU extends AAnYcst {
    public final byte[] vo5p9AUA;

    public BcXKTU(byte[] bArr) {
        this(eLbhX59K(bArr), 0);
    }

    private static byte[] eLbhX59K(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public void aXYSYCVY(byte[] bArr, int i10) {
        System.arraycopy(this.vo5p9AUA, 0, bArr, i10, 32);
    }

    public byte[] getEncoded() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    public BcXKTU(byte[] bArr, int i10) {
        super(false);
        byte[] bArr2 = new byte[32];
        this.vo5p9AUA = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 32);
    }
}
