package Or;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public final class CPitRVD extends AAnYcst {
    public final byte[] vo5p9AUA;

    public CPitRVD(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[32];
        this.vo5p9AUA = bArr;
        p784zs.MY3jR.zDWsfFRp(secureRandom, bArr);
    }

    private static byte[] zDWsfFRp(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public BcXKTU aXYSYCVY() {
        byte[] bArr = new byte[32];
        p784zs.MY3jR.ivfTYNl(this.vo5p9AUA, 0, bArr, 0);
        return new BcXKTU(bArr, 0);
    }

    public void eLbhX59K(BcXKTU bcXKTU, byte[] bArr, int i10) {
        byte[] bArr2 = new byte[32];
        bcXKTU.aXYSYCVY(bArr2, 0);
        if (!p784zs.MY3jR.eszJ2B0a(this.vo5p9AUA, 0, bArr2, 0, bArr, i10)) {
            throw new IllegalStateException("X25519 agreement failed");
        }
    }

    public byte[] getEncoded() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    public CPitRVD(byte[] bArr) {
        this(zDWsfFRp(bArr), 0);
    }

    public CPitRVD(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.vo5p9AUA = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 32);
    }
}
