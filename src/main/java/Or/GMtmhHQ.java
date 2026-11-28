package Or;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public final class GMtmhHQ extends AAnYcst {
    public ZKBAd gmzPK;
    public final byte[] vo5p9AUA;

    public GMtmhHQ(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[32];
        this.vo5p9AUA = bArr;
        As.AAnYcst.yxejkub(secureRandom, bArr);
    }

    public static byte[] zDWsfFRp(byte[] bArr) {
        if (bArr.length == 32) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public ZKBAd aXYSYCVY() {
        ZKBAd zKBAd;
        synchronized (this.vo5p9AUA) {
            try {
                if (this.gmzPK == null) {
                    this.gmzPK = new ZKBAd(As.AAnYcst.mTWLV(this.vo5p9AUA, 0));
                }
                zKBAd = this.gmzPK;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zKBAd;
    }

    public void eLbhX59K(int i10, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        byte[] bArr4 = new byte[32];
        aXYSYCVY().aXYSYCVY(bArr4, 0);
        if (i10 == 0) {
            if (bArr != null) {
                throw new IllegalArgumentException("ctx");
            }
            As.AAnYcst.fIz14cTt(this.vo5p9AUA, 0, bArr4, 0, bArr2, i11, i12, bArr3, i13);
            return;
        }
        if (i10 == 1) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length > 255) {
                throw new IllegalArgumentException("ctx");
            }
            As.AAnYcst.sVizei(this.vo5p9AUA, 0, bArr4, 0, bArr, bArr2, i11, i12, bArr3, i13);
            return;
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("algorithm");
        }
        if (bArr == null) {
            throw new NullPointerException("'ctx' cannot be null");
        }
        if (bArr.length > 255) {
            throw new IllegalArgumentException("ctx");
        }
        if (64 != i12) {
            throw new IllegalArgumentException("msgLen");
        }
        As.AAnYcst.m7KrVcu(this.vo5p9AUA, 0, bArr4, 0, bArr, bArr2, i11, bArr3, i13);
    }

    public byte[] getEncoded() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    public GMtmhHQ(byte[] bArr) {
        this(zDWsfFRp(bArr), 0);
    }

    public GMtmhHQ(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.vo5p9AUA = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 32);
    }
}
