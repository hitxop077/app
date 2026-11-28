package Or;

/* JADX INFO: loaded from: classes5.dex */
public class D4KLUvX implements org.bouncycastle.crypto.JQAVH {
    public byte[] njNibPNp;
    public int vo5p9AUA;

    public D4KLUvX(byte[] bArr, int i10) {
        if (bArr.length > 255) {
            throw new IllegalArgumentException("RC5 key length can be no greater than 255");
        }
        byte[] bArr2 = new byte[bArr.length];
        this.njNibPNp = bArr2;
        this.vo5p9AUA = i10;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    public int aXYSYCVY() {
        return this.vo5p9AUA;
    }

    public byte[] eszJ2B0a() {
        return this.njNibPNp;
    }
}
