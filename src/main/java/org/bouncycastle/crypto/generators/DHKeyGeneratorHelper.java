package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
class DHKeyGeneratorHelper {
    public static final DHKeyGeneratorHelper eszJ2B0a = new DHKeyGeneratorHelper();
    public static final BigInteger aXYSYCVY = BigInteger.valueOf(1);
    public static final BigInteger eLbhX59K = BigInteger.valueOf(2);

    private DHKeyGeneratorHelper() {
    }

    public BigInteger aXYSYCVY(Or.JQAVH jqavh, BigInteger bigInteger) {
        return jqavh.aXYSYCVY().modPow(bigInteger, jqavh.osx7Pl0E());
    }

    public BigInteger eszJ2B0a(Or.JQAVH jqavh, SecureRandom secureRandom) {
        BigInteger bigIntegerOsx7Pl0E;
        BigInteger bit;
        int iZDWsfFRp = jqavh.zDWsfFRp();
        if (iZDWsfFRp != 0) {
            int i10 = iZDWsfFRp >>> 2;
            do {
                bit = wt.AAnYcst.ivfTYNl(iZDWsfFRp, secureRandom).setBit(iZDWsfFRp - 1);
            } while (p638us.H8UuVVi.oZ7qYn(bit) < i10);
            return bit;
        }
        BigInteger bigInteger = eLbhX59K;
        int iIvfTYNl = jqavh.ivfTYNl();
        BigInteger bigIntegerShiftLeft = iIvfTYNl != 0 ? aXYSYCVY.shiftLeft(iIvfTYNl - 1) : bigInteger;
        BigInteger bigIntegerDUI84 = jqavh.dUI84();
        if (bigIntegerDUI84 == null) {
            bigIntegerDUI84 = jqavh.osx7Pl0E();
        }
        BigInteger bigIntegerSubtract = bigIntegerDUI84.subtract(bigInteger);
        int iBitLength = bigIntegerSubtract.bitLength() >>> 2;
        do {
            bigIntegerOsx7Pl0E = wt.AAnYcst.osx7Pl0E(bigIntegerShiftLeft, bigIntegerSubtract, secureRandom);
        } while (p638us.H8UuVVi.oZ7qYn(bigIntegerOsx7Pl0E) < iBitLength);
        return bigIntegerOsx7Pl0E;
    }
}
