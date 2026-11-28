package Or;

/* JADX INFO: loaded from: classes5.dex */
public class Db8eU7XV implements org.bouncycastle.crypto.JQAVH {
    public byte[] njNibPNp;
    public org.bouncycastle.crypto.JQAVH vo5p9AUA;

    public Db8eU7XV(org.bouncycastle.crypto.JQAVH jqavh, byte[] bArr) {
        this(jqavh, bArr, 0, bArr.length);
    }

    public org.bouncycastle.crypto.JQAVH aXYSYCVY() {
        return this.vo5p9AUA;
    }

    public byte[] eszJ2B0a() {
        return this.njNibPNp;
    }

    public Db8eU7XV(org.bouncycastle.crypto.JQAVH jqavh, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.njNibPNp = bArr2;
        this.vo5p9AUA = jqavh;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
