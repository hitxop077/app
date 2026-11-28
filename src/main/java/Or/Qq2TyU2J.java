package Or;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public final class Qq2TyU2J extends AAnYcst {
    public AfGFIA gmzPK;
    public final byte[] vo5p9AUA;

    public Qq2TyU2J(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[57];
        this.vo5p9AUA = bArr;
        As.RFQ3AA8.yxejkub(secureRandom, bArr);
    }

    private static byte[] zDWsfFRp(byte[] bArr) {
        if (bArr.length == 57) {
            return bArr;
        }
        throw new IllegalArgumentException("'buf' must have length 57");
    }

    public AfGFIA aXYSYCVY() {
        AfGFIA afGFIA;
        synchronized (this.vo5p9AUA) {
            try {
                if (this.gmzPK == null) {
                    this.gmzPK = new AfGFIA(As.RFQ3AA8.mTWLV(this.vo5p9AUA, 0));
                }
                afGFIA = this.gmzPK;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return afGFIA;
    }

    public void eLbhX59K(int i10, byte[] bArr, byte[] bArr2, int i11, int i12, byte[] bArr3, int i13) {
        byte[] bArr4 = new byte[57];
        aXYSYCVY().aXYSYCVY(bArr4, 0);
        if (i10 == 0) {
            if (bArr == null) {
                throw new NullPointerException("'ctx' cannot be null");
            }
            if (bArr.length > 255) {
                throw new IllegalArgumentException("ctx");
            }
            As.RFQ3AA8.sgXstV(this.vo5p9AUA, 0, bArr4, 0, bArr, bArr2, i11, i12, bArr3, i13);
            return;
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
        if (64 != i12) {
            throw new IllegalArgumentException("msgLen");
        }
        As.RFQ3AA8.ydGaB1bU(this.vo5p9AUA, 0, bArr4, 0, bArr, bArr2, i11, bArr3, i13);
    }

    public byte[] getEncoded() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    public Qq2TyU2J(byte[] bArr) {
        this(zDWsfFRp(bArr), 0);
    }

    public Qq2TyU2J(byte[] bArr, int i10) {
        super(true);
        byte[] bArr2 = new byte[57];
        this.vo5p9AUA = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, 57);
    }
}
