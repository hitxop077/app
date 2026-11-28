package org.bouncycastle.crypto.generators;

import Or.FtRxP0tp;
import Or.KpPYc30;
import Or.PNhZ1c;
import java.math.BigInteger;
import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class JmXmcSi implements org.bouncycastle.crypto.RFQ3AA8 {
    public static final BigInteger oZ7qYn = BigInteger.valueOf(1);
    public KpPYc30 dUI84;

    public static int eLbhX59K(int i10, int i11) {
        if (i10 >= 1536) {
            if (i11 <= 100) {
                return 3;
            }
            if (i11 <= 128) {
                return 4;
            }
            return ((i11 - 127) / 2) + 4;
        }
        if (i10 >= 1024) {
            if (i11 <= 100) {
                return 4;
            }
            if (i11 <= 112) {
                return 5;
            }
            return ((i11 - 111) / 2) + 5;
        }
        if (i10 < 512) {
            if (i11 <= 80) {
                return 40;
            }
            return ((i11 - 79) / 2) + 40;
        }
        if (i11 <= 80) {
            return 5;
        }
        if (i11 <= 100) {
            return 7;
        }
        return ((i11 - 99) / 2) + 7;
    }

    public BigInteger aXYSYCVY(int i10, BigInteger bigInteger, BigInteger bigInteger2) {
        for (int i11 = 0; i11 != i10 * 5; i11++) {
            BigInteger bigIntegerDUI84 = wt.AAnYcst.dUI84(i10, 1, this.dUI84.eszJ2B0a());
            BigInteger bigIntegerMod = bigIntegerDUI84.mod(bigInteger);
            BigInteger bigInteger3 = oZ7qYn;
            if (!bigIntegerMod.equals(bigInteger3) && bigIntegerDUI84.multiply(bigIntegerDUI84).compareTo(bigInteger2) >= 0 && zDWsfFRp(bigIntegerDUI84) && bigInteger.gcd(bigIntegerDUI84.subtract(bigInteger3)).equals(bigInteger3)) {
                return bigIntegerDUI84;
            }
        }
        throw new IllegalStateException("unable to generate prime number for RSA key");
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public void eszJ2B0a(ItX6BnZf itX6BnZf) {
        this.dUI84 = (KpPYc30) itX6BnZf;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("RSAKeyGen", Dr.MY3jR.eLbhX59K(itX6BnZf.aXYSYCVY()), null, org.bouncycastle.crypto.SFMiYa.KEYGEN));
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public org.bouncycastle.crypto.AAnYcst generateKeyPair() {
        BigInteger bigIntegerAXYSYCVY;
        BigInteger bigIntegerAXYSYCVY2;
        BigInteger bigIntegerMultiply;
        JmXmcSi jmXmcSi = this;
        int iAXYSYCVY = jmXmcSi.dUI84.aXYSYCVY();
        int i10 = (iAXYSYCVY + 1) / 2;
        int i11 = iAXYSYCVY - i10;
        int i12 = iAXYSYCVY / 2;
        int i13 = i12 - 100;
        int i14 = iAXYSYCVY / 3;
        if (i13 < i14) {
            i13 = i14;
        }
        int i15 = iAXYSYCVY >> 2;
        BigInteger bigIntegerPow = BigInteger.valueOf(2L).pow(i12);
        BigInteger bigInteger = oZ7qYn;
        BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(iAXYSYCVY - 1);
        BigInteger bigIntegerShiftLeft2 = bigInteger.shiftLeft(i13);
        org.bouncycastle.crypto.AAnYcst aAnYcst = null;
        boolean z10 = false;
        while (!z10) {
            BigInteger bigIntegerZDWsfFRp = jmXmcSi.dUI84.zDWsfFRp();
            do {
                bigIntegerAXYSYCVY = jmXmcSi.aXYSYCVY(i10, bigIntegerZDWsfFRp, bigIntegerShiftLeft);
                while (true) {
                    bigIntegerAXYSYCVY2 = jmXmcSi.aXYSYCVY(i11, bigIntegerZDWsfFRp, bigIntegerShiftLeft);
                    BigInteger bigIntegerAbs = bigIntegerAXYSYCVY2.subtract(bigIntegerAXYSYCVY).abs();
                    if (bigIntegerAbs.bitLength() >= i13 && bigIntegerAbs.compareTo(bigIntegerShiftLeft2) > 0) {
                        bigIntegerMultiply = bigIntegerAXYSYCVY.multiply(bigIntegerAXYSYCVY2);
                        if (bigIntegerMultiply.bitLength() == iAXYSYCVY) {
                            break;
                        }
                        bigIntegerAXYSYCVY = bigIntegerAXYSYCVY.max(bigIntegerAXYSYCVY2);
                    } else {
                        jmXmcSi = this;
                        iAXYSYCVY = iAXYSYCVY;
                    }
                }
            } while (p638us.H8UuVVi.oZ7qYn(bigIntegerMultiply) < i15);
            if (bigIntegerAXYSYCVY.compareTo(bigIntegerAXYSYCVY2) < 0) {
                bigIntegerAXYSYCVY2 = bigIntegerAXYSYCVY;
                bigIntegerAXYSYCVY = bigIntegerAXYSYCVY2;
            }
            BigInteger bigInteger2 = oZ7qYn;
            BigInteger bigIntegerSubtract = bigIntegerAXYSYCVY.subtract(bigInteger2);
            BigInteger bigIntegerSubtract2 = bigIntegerAXYSYCVY2.subtract(bigInteger2);
            int i16 = iAXYSYCVY;
            BigInteger bigIntegerModInverse = bigIntegerZDWsfFRp.modInverse(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2));
            if (bigIntegerModInverse.compareTo(bigIntegerPow) > 0) {
                z10 = true;
                aAnYcst = new org.bouncycastle.crypto.AAnYcst(new FtRxP0tp(false, bigIntegerMultiply, bigIntegerZDWsfFRp, true), new PNhZ1c(bigIntegerMultiply, bigIntegerZDWsfFRp, bigIntegerModInverse, bigIntegerAXYSYCVY, bigIntegerAXYSYCVY2, bigIntegerModInverse.remainder(bigIntegerSubtract), bigIntegerModInverse.remainder(bigIntegerSubtract2), wt.AAnYcst.uTIfLNK0(bigIntegerAXYSYCVY, bigIntegerAXYSYCVY2), true));
            }
            jmXmcSi = this;
            iAXYSYCVY = i16;
        }
        return aAnYcst;
    }

    public boolean zDWsfFRp(BigInteger bigInteger) {
        return !p608ts.MY3jR.eLbhX59K(bigInteger) && p608ts.MY3jR.osx7Pl0E(bigInteger, this.dUI84.eszJ2B0a(), eLbhX59K(bigInteger.bitLength(), this.dUI84.eLbhX59K()));
    }
}
