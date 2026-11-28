package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements org.bouncycastle.crypto.RFQ3AA8 {
    public static final BigInteger oZ7qYn = BigInteger.valueOf(1);
    public Or.SFMiYa dUI84;

    public static BigInteger aXYSYCVY(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        return bigInteger2.modPow(bigInteger3, bigInteger);
    }

    public static BigInteger eLbhX59K(BigInteger bigInteger, SecureRandom secureRandom) {
        BigInteger bigIntegerOsx7Pl0E;
        int iBitLength = bigInteger.bitLength() >>> 2;
        do {
            BigInteger bigInteger2 = oZ7qYn;
            bigIntegerOsx7Pl0E = wt.AAnYcst.osx7Pl0E(bigInteger2, bigInteger.subtract(bigInteger2), secureRandom);
        } while (p638us.H8UuVVi.oZ7qYn(bigIntegerOsx7Pl0E) < iBitLength);
        return bigIntegerOsx7Pl0E;
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public void eszJ2B0a(ItX6BnZf itX6BnZf) {
        Or.SFMiYa sFMiYa = (Or.SFMiYa) itX6BnZf;
        this.dUI84 = sFMiYa;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("DSAKeyGen", Dr.MY3jR.eszJ2B0a(sFMiYa.eLbhX59K().aXYSYCVY()), this.dUI84.eLbhX59K(), org.bouncycastle.crypto.SFMiYa.KEYGEN));
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public org.bouncycastle.crypto.AAnYcst generateKeyPair() {
        Or.Gyx10a gyx10aELbhX59K = this.dUI84.eLbhX59K();
        BigInteger bigIntegerELbhX59K = eLbhX59K(gyx10aELbhX59K.eLbhX59K(), this.dUI84.eszJ2B0a());
        return new org.bouncycastle.crypto.AAnYcst(new Or.O5Z56VT6(aXYSYCVY(gyx10aELbhX59K.aXYSYCVY(), gyx10aELbhX59K.eszJ2B0a(), bigIntegerELbhX59K), gyx10aELbhX59K), new Or.NUIvmoc(bigIntegerELbhX59K, gyx10aELbhX59K));
    }
}
