package Or;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class O5Z56VT6 extends U080F {
    public BigInteger gmzPK;
    public static final BigInteger zYD7SXW6 = BigInteger.valueOf(1);
    public static final BigInteger xINpNt2d = BigInteger.valueOf(2);

    public O5Z56VT6(BigInteger bigInteger, Gyx10a gyx10a) {
        super(false, gyx10a);
        this.gmzPK = zDWsfFRp(bigInteger, gyx10a);
    }

    public BigInteger eLbhX59K() {
        return this.gmzPK;
    }

    public final BigInteger zDWsfFRp(BigInteger bigInteger, Gyx10a gyx10a) {
        if (gyx10a == null) {
            return bigInteger;
        }
        BigInteger bigInteger2 = xINpNt2d;
        if (bigInteger2.compareTo(bigInteger) > 0 || gyx10a.aXYSYCVY().subtract(bigInteger2).compareTo(bigInteger) < 0 || !zYD7SXW6.equals(bigInteger.modPow(gyx10a.eLbhX59K(), gyx10a.aXYSYCVY()))) {
            throw new IllegalArgumentException("y value does not appear to be in correct group");
        }
        return bigInteger;
    }
}
