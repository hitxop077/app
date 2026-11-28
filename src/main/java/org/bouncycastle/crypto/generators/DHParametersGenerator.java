package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class DHParametersGenerator {
    public static final BigInteger zDWsfFRp = BigInteger.valueOf(2);
    public int aXYSYCVY;
    public SecureRandom eLbhX59K;
    public int eszJ2B0a;

    public void aXYSYCVY(int i10, int i11, SecureRandom secureRandom) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = secureRandom;
    }

    public Or.JQAVH eszJ2B0a() {
        BigInteger[] bigIntegerArrEszJ2B0a = DHParametersHelper.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        BigInteger bigInteger = bigIntegerArrEszJ2B0a[0];
        BigInteger bigInteger2 = bigIntegerArrEszJ2B0a[1];
        return new Or.JQAVH(bigInteger, DHParametersHelper.aXYSYCVY(bigInteger, bigInteger2, this.eLbhX59K), bigInteger2, zDWsfFRp, null);
    }
}
