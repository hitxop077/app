package Or;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class FtRxP0tp extends AAnYcst {
    public BigInteger gmzPK;
    public BigInteger vo5p9AUA;
    public static final wt.AAnYcst.MY3jR zYD7SXW6 = new wt.AAnYcst.MY3jR();
    public static final BigInteger xINpNt2d = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);

    public FtRxP0tp(boolean z10, BigInteger bigInteger, BigInteger bigInteger2) {
        this(z10, bigInteger, bigInteger2, false);
    }

    public static int eLbhX59K(int i10) {
        if (i10 >= 1536) {
            return 3;
        }
        if (i10 >= 1024) {
            return 4;
        }
        return i10 >= 512 ? 7 : 50;
    }

    public static boolean ivfTYNl(BigInteger bigInteger) {
        BigInteger bigInteger2 = xINpNt2d;
        if (bigInteger.bitLength() < bigInteger2.bitLength()) {
            bigInteger2 = bigInteger;
            bigInteger = bigInteger2;
        }
        return !wt.AAnYcst.yxejkub(bigInteger, bigInteger2);
    }

    public static BigInteger osx7Pl0E(BigInteger bigInteger, boolean z10) {
        if (!z10) {
            if ((bigInteger.intValue() & 1) == 0) {
                throw new IllegalArgumentException("RSA modulus is even");
            }
            if (wt.U080F.zDWsfFRp("org.bouncycastle.rsa.allow_unsafe_mod")) {
                return bigInteger;
            }
            if (wt.U080F.aXYSYCVY("org.bouncycastle.rsa.max_size", p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) < bigInteger.bitLength()) {
                throw new IllegalArgumentException("RSA modulus out of range");
            }
            if (ivfTYNl(bigInteger)) {
                throw new IllegalArgumentException("RSA modulus has a small prime factor");
            }
            int iAXYSYCVY = wt.U080F.aXYSYCVY("org.bouncycastle.rsa.max_mr_tests", eLbhX59K(bigInteger.bitLength() / 2));
            if (iAXYSYCVY > 0 && !p608ts.MY3jR.aXYSYCVY(bigInteger, org.bouncycastle.crypto.Gyx10a.zDWsfFRp(), iAXYSYCVY).zDWsfFRp()) {
                throw new IllegalArgumentException("RSA modulus is not composite");
            }
        }
        zYD7SXW6.eszJ2B0a(bigInteger);
        return bigInteger;
    }

    public BigInteger aXYSYCVY() {
        return this.gmzPK;
    }

    public BigInteger zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public FtRxP0tp(boolean z10, BigInteger bigInteger, BigInteger bigInteger2, boolean z11) {
        super(z10);
        if (!z10 && (bigInteger2.intValue() & 1) == 0) {
            throw new IllegalArgumentException("RSA publicExponent is even");
        }
        this.vo5p9AUA = zYD7SXW6.aXYSYCVY(bigInteger) ? bigInteger : osx7Pl0E(bigInteger, z11);
        this.gmzPK = bigInteger2;
    }
}
