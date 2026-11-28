package Gr;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class O0DWnU implements org.bouncycastle.crypto.MY3jR {
    public static final BigInteger zDWsfFRp = BigInteger.valueOf(1);
    public Or.FtRxP0tp aXYSYCVY;
    public SecureRandom eLbhX59K;
    public QLaNltKD eszJ2B0a = new QLaNltKD();

    public final BigInteger aXYSYCVY(BigInteger bigInteger) {
        Or.PNhZ1c pNhZ1c;
        BigInteger bigIntegerZPJpxWz;
        Or.FtRxP0tp ftRxP0tp = this.aXYSYCVY;
        if (!(ftRxP0tp instanceof Or.PNhZ1c) || (bigIntegerZPJpxWz = (pNhZ1c = (Or.PNhZ1c) ftRxP0tp).zPJpxWz()) == null) {
            return this.eszJ2B0a.dUI84(bigInteger);
        }
        BigInteger bigIntegerZDWsfFRp = pNhZ1c.zDWsfFRp();
        BigInteger bigInteger2 = zDWsfFRp;
        BigInteger bigIntegerOsx7Pl0E = wt.AAnYcst.osx7Pl0E(bigInteger2, bigIntegerZDWsfFRp.subtract(bigInteger2), this.eLbhX59K);
        return wt.AAnYcst.uTIfLNK0(bigIntegerZDWsfFRp, bigIntegerOsx7Pl0E).multiply(this.eszJ2B0a.dUI84(bigIntegerOsx7Pl0E.modPow(bigIntegerZPJpxWz, bigIntegerZDWsfFRp).multiply(bigInteger).mod(bigIntegerZDWsfFRp))).mod(bigIntegerZDWsfFRp);
    }

    public SecureRandom eszJ2B0a(boolean z10, SecureRandom secureRandom) {
        if (z10) {
            return org.bouncycastle.crypto.Gyx10a.ivfTYNl(secureRandom);
        }
        return null;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public int getInputBlockSize() {
        return this.eszJ2B0a.eLbhX59K();
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public int getOutputBlockSize() {
        return this.eszJ2B0a.zDWsfFRp();
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        SecureRandom secureRandomAXYSYCVY;
        if (jqavh instanceof Or.TPlO3) {
            Or.TPlO3 tPlO3 = (Or.TPlO3) jqavh;
            secureRandomAXYSYCVY = tPlO3.aXYSYCVY();
            jqavh = tPlO3.eszJ2B0a();
        } else {
            secureRandomAXYSYCVY = null;
        }
        this.eszJ2B0a.osx7Pl0E(z10, jqavh);
        Or.FtRxP0tp ftRxP0tp = (Or.FtRxP0tp) jqavh;
        this.aXYSYCVY = ftRxP0tp;
        this.eLbhX59K = eszJ2B0a(ftRxP0tp instanceof Or.PNhZ1c, secureRandomAXYSYCVY);
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public byte[] processBlock(byte[] bArr, int i10, int i11) {
        if (this.aXYSYCVY == null) {
            throw new IllegalStateException("RSA engine not initialised");
        }
        return this.eszJ2B0a.aXYSYCVY(aXYSYCVY(this.eszJ2B0a.eszJ2B0a(bArr, i10, i11)));
    }
}
