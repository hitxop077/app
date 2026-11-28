package Bs;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static final MY3jR eszJ2B0a = new W7Cnq5(BigInteger.valueOf(2));
    public static final MY3jR aXYSYCVY = new W7Cnq5(BigInteger.valueOf(3));

    public static MY3jR aXYSYCVY(BigInteger bigInteger) {
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || iBitLength < 2) {
            throw new IllegalArgumentException("'characteristic' must be >= 2");
        }
        if (iBitLength < 3) {
            int iQLLw0g = wt.AAnYcst.qLLw0g(bigInteger);
            if (iQLLw0g == 2) {
                return eszJ2B0a;
            }
            if (iQLLw0g == 3) {
                return aXYSYCVY;
            }
        }
        return new W7Cnq5(bigInteger);
    }

    public static XbU7b eszJ2B0a(int[] iArr) {
        if (iArr[0] != 0) {
            throw new IllegalArgumentException("Irreducible polynomials in GF(2) must have constant term");
        }
        for (int i10 = 1; i10 < iArr.length; i10++) {
            if (iArr[i10] <= iArr[i10 - 1]) {
                throw new IllegalArgumentException("Polynomial exponents must be monotonically increasing");
            }
        }
        return new LNd998w(eszJ2B0a, new RFQ3AA8(iArr));
    }
}
