package Sr;

import Or.FtRxP0tp;
import java.math.BigInteger;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.QLaNltKD;

/* JADX INFO: loaded from: classes5.dex */
public class Jg4Z0Io9 implements QLaNltKD {
    public LksRT6 dUI84;
    public org.bouncycastle.crypto.MY3jR oZ7qYn;
    public byte[] q1ORKN;
    public int qLLw0g;
    public FtRxP0tp rjljd6i;
    public int zPJpxWz;

    public Jg4Z0Io9(org.bouncycastle.crypto.MY3jR mY3jR, LksRT6 lksRT6) {
        this(mY3jR, lksRT6, false);
    }

    private void eLbhX59K(byte[] bArr) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public byte[] aXYSYCVY() {
        zDWsfFRp(this.zPJpxWz);
        org.bouncycastle.crypto.MY3jR mY3jR = this.oZ7qYn;
        byte[] bArr = this.q1ORKN;
        BigInteger bigInteger = new BigInteger(1, mY3jR.processBlock(bArr, 0, bArr.length));
        eLbhX59K(this.q1ORKN);
        return wt.AAnYcst.aXYSYCVY(wt.AAnYcst.zPJpxWz(this.rjljd6i.zDWsfFRp()), bigInteger.min(this.rjljd6i.zDWsfFRp().subtract(bigInteger)));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002f A[PHI: r4
  0x002f: PHI (r4v3 java.math.BigInteger) = (r4v2 java.math.BigInteger), (r4v5 java.math.BigInteger) binds: [B:5:0x001a, B:8:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // org.bouncycastle.crypto.QLaNltKD
    public boolean eszJ2B0a(byte[] bArr) {
        byte[] bArrAXYSYCVY;
        boolean zN84TFkA9 = false;
        try {
            this.q1ORKN = this.oZ7qYn.processBlock(bArr, 0, bArr.length);
            BigInteger bigInteger = new BigInteger(1, this.q1ORKN);
            if ((bigInteger.intValue() & 15) == 12) {
                zDWsfFRp(this.zPJpxWz);
                bArrAXYSYCVY = wt.AAnYcst.aXYSYCVY(this.q1ORKN.length, bigInteger);
                zN84TFkA9 = wt.MY3jR.n84TFkA9(this.q1ORKN, bArrAXYSYCVY);
                if (this.zPJpxWz == 15052 && !zN84TFkA9) {
                    byte[] bArr2 = this.q1ORKN;
                    bArr2[bArr2.length - 2] = 64;
                    zN84TFkA9 = wt.MY3jR.n84TFkA9(bArr2, bArrAXYSYCVY);
                }
                eLbhX59K(this.q1ORKN);
                eLbhX59K(bArrAXYSYCVY);
            } else {
                bigInteger = this.rjljd6i.zDWsfFRp().subtract(bigInteger);
                if ((bigInteger.intValue() & 15) == 12) {
                    zDWsfFRp(this.zPJpxWz);
                    bArrAXYSYCVY = wt.AAnYcst.aXYSYCVY(this.q1ORKN.length, bigInteger);
                    zN84TFkA9 = wt.MY3jR.n84TFkA9(this.q1ORKN, bArrAXYSYCVY);
                    if (this.zPJpxWz == 15052) {
                        byte[] bArr3 = this.q1ORKN;
                        bArr3[bArr3.length - 2] = 64;
                        zN84TFkA9 = wt.MY3jR.n84TFkA9(bArr3, bArrAXYSYCVY);
                    }
                    eLbhX59K(this.q1ORKN);
                    eLbhX59K(bArrAXYSYCVY);
                }
            }
        } catch (Exception unused) {
        }
        return zN84TFkA9;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        FtRxP0tp ftRxP0tp = (FtRxP0tp) jqavh;
        this.rjljd6i = ftRxP0tp;
        this.oZ7qYn.init(z10, ftRxP0tp);
        int iBitLength = this.rjljd6i.zDWsfFRp().bitLength();
        this.qLLw0g = iBitLength;
        this.q1ORKN = new byte[(iBitLength + 7) / 8];
        ivfTYNl();
    }

    public void ivfTYNl() {
        this.dUI84.reset();
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte b10) {
        this.dUI84.update(b10);
    }

    public final void zDWsfFRp(int i10) {
        int length;
        int digestSize = this.dUI84.getDigestSize();
        if (i10 == 188) {
            byte[] bArr = this.q1ORKN;
            length = (bArr.length - digestSize) - 1;
            this.dUI84.doFinal(bArr, length);
            byte[] bArr2 = this.q1ORKN;
            bArr2[bArr2.length - 1] = -68;
        } else {
            byte[] bArr3 = this.q1ORKN;
            int length2 = (bArr3.length - digestSize) - 2;
            this.dUI84.doFinal(bArr3, length2);
            byte[] bArr4 = this.q1ORKN;
            bArr4[bArr4.length - 2] = (byte) (i10 >>> 8);
            bArr4[bArr4.length - 1] = (byte) i10;
            length = length2;
        }
        this.q1ORKN[0] = 107;
        for (int i11 = length - 2; i11 != 0; i11--) {
            this.q1ORKN[i11] = -69;
        }
        this.q1ORKN[length - 1] = -70;
    }

    public Jg4Z0Io9(org.bouncycastle.crypto.MY3jR mY3jR, LksRT6 lksRT6, boolean z10) {
        int iIntValue;
        this.oZ7qYn = mY3jR;
        this.dUI84 = lksRT6;
        if (z10) {
            iIntValue = 188;
        } else {
            Integer numEszJ2B0a = SFMiYa.eszJ2B0a(lksRT6);
            if (numEszJ2B0a == null) {
                throw new IllegalArgumentException("no valid trailer for digest: " + lksRT6.getAlgorithmName());
            }
            iIntValue = numEszJ2B0a.intValue();
        }
        this.zPJpxWz = iIntValue;
    }

    @Override // org.bouncycastle.crypto.QLaNltKD
    public void update(byte[] bArr, int i10, int i11) {
        this.dUI84.update(bArr, i10, i11);
    }
}
