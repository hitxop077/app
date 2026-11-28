package p639ut;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd {
    public static final BigInteger eszJ2B0a = BigInteger.valueOf(0);
    public static final BigInteger aXYSYCVY = BigInteger.valueOf(1);
    public static final BigInteger eLbhX59K = BigInteger.valueOf(2);
    public static final BigInteger zDWsfFRp = BigInteger.valueOf(4);
    public static final int[] ivfTYNl = {3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41};
    public static SecureRandom osx7Pl0E = null;
    public static final int[] dUI84 = {0, 1, 0, -1, 0, -1, 0, 1};

    public static int eszJ2B0a(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 < 0) {
            i10 = -i10;
        }
        int i11 = 0;
        while (i10 > 0) {
            i11++;
            i10 >>>= 8;
        }
        return i11;
    }
}
