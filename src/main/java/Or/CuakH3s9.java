package Or;

/* JADX INFO: loaded from: classes5.dex */
public class CuakH3s9 implements org.bouncycastle.crypto.JQAVH {
    public byte[] njNibPNp;
    public org.bouncycastle.crypto.JQAVH vo5p9AUA;

    public CuakH3s9(org.bouncycastle.crypto.JQAVH jqavh, byte[] bArr) {
        this(jqavh, bArr, 0, bArr.length);
    }

    public byte[] aXYSYCVY() {
        return this.njNibPNp;
    }

    public org.bouncycastle.crypto.JQAVH eszJ2B0a() {
        return this.vo5p9AUA;
    }

    public CuakH3s9(org.bouncycastle.crypto.JQAVH jqavh, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.njNibPNp = bArr2;
        this.vo5p9AUA = jqavh;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
