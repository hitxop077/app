package Or;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public final class Wg91SLQ extends AAnYcst {
    public final byte[] vo5p9AUA;

    public Wg91SLQ(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[56];
        this.vo5p9AUA = bArr;
        p784zs.RFQ3AA8.zDWsfFRp(secureRandom, bArr);
    }

    private static byte[] zDWsfFRp(byte[] bArr) {
        if (bArr.length == 56) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 56");
    }

    public ZIAa4n aXYSYCVY() {
        byte[] bArr = new byte[56];
        p784zs.RFQ3AA8.ivfTYNl(this.vo5p9AUA, 0, bArr, 0);
        return new ZIAa4n(bArr, 0);
    }

    public void eLbhX59K(ZIAa4n zIAa4n, byte[] bArr, int i10) {
        byte[] bArr2 = new byte[56];
        zIAa4n.aXYSYCVY(bArr2, 0);
        if (!p784zs.RFQ3AA8.eszJ2B0a(this.vo5p9AUA, 0, bArr2, 0, bArr, i10)) {
            throw new IllegalStateException("X448 agreement failed");
        }
    }

    public byte[] getEncoded() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    public Wg91SLQ(byte[] bArr) {
        this(zDWsfFRp(bArr), 0);
    }

    public Wg91SLQ(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[56];
        this.vo5p9AUA = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 56);
    }
}
