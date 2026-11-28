package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
class DHParametersHelper {
    public static final BigInteger eszJ2B0a = BigInteger.valueOf(1);
    public static final BigInteger aXYSYCVY = BigInteger.valueOf(2);

    public static BigInteger aXYSYCVY(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger bigIntegerModPow;
        BigInteger bigIntegerSubtract = bigInteger.subtract(aXYSYCVY);
        do {
            BigInteger bigInteger3 = aXYSYCVY;
            bigIntegerModPow = wt.AAnYcst.osx7Pl0E(bigInteger3, bigIntegerSubtract, secureRandom).modPow(bigInteger3, bigInteger);
        } while (bigIntegerModPow.equals(eszJ2B0a));
        return bigIntegerModPow;
    }

    public static BigInteger[] eszJ2B0a(int i10, int i11, SecureRandom secureRandom) {
        int i12 = i10 - 1;
        int i13 = i10 >>> 2;
        while (true) {
            BigInteger bigIntegerDUI84 = wt.AAnYcst.dUI84(i12, 2, secureRandom);
            BigInteger bigIntegerAdd = bigIntegerDUI84.shiftLeft(1).add(eszJ2B0a);
            if (bigIntegerAdd.isProbablePrime(i11) && (i11 <= 2 || bigIntegerDUI84.isProbablePrime(i11 - 2))) {
                if (p638us.H8UuVVi.oZ7qYn(bigIntegerAdd) >= i13) {
                    return new BigInteger[]{bigIntegerAdd, bigIntegerDUI84};
                }
            }
        }
    }
}
