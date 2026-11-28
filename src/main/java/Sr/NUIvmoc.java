package Sr;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc implements RFQ3AA8 {
    public static final BigInteger eLbhX59K = BigInteger.valueOf(0);
    public SecureRandom aXYSYCVY;
    public BigInteger eszJ2B0a;

    @Override // Sr.RFQ3AA8
    public BigInteger aXYSYCVY() {
        int iBitLength = this.eszJ2B0a.bitLength();
        while (true) {
            BigInteger bigIntegerIvfTYNl = wt.AAnYcst.ivfTYNl(iBitLength, this.aXYSYCVY);
            if (!bigIntegerIvfTYNl.equals(eLbhX59K) && bigIntegerIvfTYNl.compareTo(this.eszJ2B0a) < 0) {
                return bigIntegerIvfTYNl;
            }
        }
    }

    @Override // Sr.RFQ3AA8
    public boolean eLbhX59K() {
        return false;
    }

    @Override // Sr.RFQ3AA8
    public void eszJ2B0a(BigInteger bigInteger, SecureRandom secureRandom) {
        this.eszJ2B0a = bigInteger;
        this.aXYSYCVY = secureRandom;
    }

    @Override // Sr.RFQ3AA8
    public void zDWsfFRp(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        throw new IllegalStateException("Operation not supported");
    }
}
