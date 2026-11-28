package org.bouncycastle.crypto.ec;

import java.math.BigInteger;
import java.security.SecureRandom;
import p638us.LNd998w;
import wt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
class ECUtil {
    public static BigInteger generateK(BigInteger bigInteger, SecureRandom secureRandom) {
        int iBitLength = bigInteger.bitLength();
        while (true) {
            BigInteger bigIntegerIvfTYNl = AAnYcst.ivfTYNl(iBitLength, secureRandom);
            if (!bigIntegerIvfTYNl.equals(LNd998w.eszJ2B0a) && bigIntegerIvfTYNl.compareTo(bigInteger) < 0) {
                return bigIntegerIvfTYNl;
            }
        }
    }
}
