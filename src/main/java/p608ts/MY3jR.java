package p608ts;

import easypay.manager.Constants;
import java.math.BigInteger;
import java.security.SecureRandom;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import wt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static final BigInteger eszJ2B0a = BigInteger.valueOf(1);
    public static final BigInteger aXYSYCVY = BigInteger.valueOf(2);
    public static final BigInteger eLbhX59K = BigInteger.valueOf(3);

    /* JADX INFO: renamed from: ts.MY3jR$MY3jR, reason: collision with other inner class name */
    public static class C2270MY3jR {
        public BigInteger aXYSYCVY;
        public boolean eszJ2B0a;

        public C2270MY3jR(boolean z10, BigInteger bigInteger) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = bigInteger;
        }

        public static C2270MY3jR dUI84(BigInteger bigInteger) {
            return new C2270MY3jR(true, bigInteger);
        }

        public static C2270MY3jR ivfTYNl() {
            return new C2270MY3jR(false, null);
        }

        public static C2270MY3jR osx7Pl0E() {
            return new C2270MY3jR(true, null);
        }

        public boolean zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    public static C2270MY3jR aXYSYCVY(BigInteger bigInteger, SecureRandom secureRandom, int i10) {
        boolean z10;
        BigInteger bigIntegerModPow;
        eszJ2B0a(bigInteger, "candidate");
        if (secureRandom == null) {
            throw new IllegalArgumentException("'random' cannot be null");
        }
        if (i10 < 1) {
            throw new IllegalArgumentException("'iterations' must be > 0");
        }
        if (bigInteger.bitLength() == 2) {
            return C2270MY3jR.ivfTYNl();
        }
        if (!bigInteger.testBit(0)) {
            return C2270MY3jR.dUI84(aXYSYCVY);
        }
        BigInteger bigIntegerSubtract = bigInteger.subtract(eszJ2B0a);
        BigInteger bigIntegerSubtract2 = bigInteger.subtract(aXYSYCVY);
        int lowestSetBit = bigIntegerSubtract.getLowestSetBit();
        BigInteger bigIntegerShiftRight = bigIntegerSubtract.shiftRight(lowestSetBit);
        for (int i11 = 0; i11 < i10; i11++) {
            BigInteger bigIntegerOsx7Pl0E = AAnYcst.osx7Pl0E(aXYSYCVY, bigIntegerSubtract2, secureRandom);
            BigInteger bigIntegerGcd = bigIntegerOsx7Pl0E.gcd(bigInteger);
            BigInteger bigInteger2 = eszJ2B0a;
            if (bigIntegerGcd.compareTo(bigInteger2) > 0) {
                return C2270MY3jR.dUI84(bigIntegerGcd);
            }
            BigInteger bigIntegerModPow2 = bigIntegerOsx7Pl0E.modPow(bigIntegerShiftRight, bigInteger);
            if (!bigIntegerModPow2.equals(bigInteger2) && !bigIntegerModPow2.equals(bigIntegerSubtract)) {
                int i12 = 1;
                while (true) {
                    if (i12 >= lowestSetBit) {
                        z10 = false;
                        bigIntegerModPow = bigIntegerModPow2;
                        break;
                    }
                    bigIntegerModPow = bigIntegerModPow2.modPow(aXYSYCVY, bigInteger);
                    if (bigIntegerModPow.equals(bigIntegerSubtract)) {
                        z10 = true;
                        break;
                    }
                    if (bigIntegerModPow.equals(eszJ2B0a)) {
                        z10 = false;
                        break;
                    }
                    i12++;
                    bigIntegerModPow2 = bigIntegerModPow;
                }
                if (!z10) {
                    BigInteger bigInteger3 = eszJ2B0a;
                    if (!bigIntegerModPow.equals(bigInteger3)) {
                        bigIntegerModPow2 = bigIntegerModPow.modPow(aXYSYCVY, bigInteger);
                        if (bigIntegerModPow2.equals(bigInteger3)) {
                            bigIntegerModPow2 = bigIntegerModPow;
                        }
                    }
                    BigInteger bigIntegerGcd2 = bigIntegerModPow2.subtract(bigInteger3).gcd(bigInteger);
                    return bigIntegerGcd2.compareTo(bigInteger3) > 0 ? C2270MY3jR.dUI84(bigIntegerGcd2) : C2270MY3jR.osx7Pl0E();
                }
            }
        }
        return C2270MY3jR.ivfTYNl();
    }

    public static boolean eLbhX59K(BigInteger bigInteger) {
        eszJ2B0a(bigInteger, "candidate");
        return zDWsfFRp(bigInteger);
    }

    public static void eszJ2B0a(BigInteger bigInteger, String str) {
        if (bigInteger == null || bigInteger.signum() < 1 || bigInteger.bitLength() < 2) {
            throw new IllegalArgumentException("'" + str + "' must be non-null and >= 2");
        }
    }

    public static boolean ivfTYNl(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i10, BigInteger bigInteger4) {
        BigInteger bigIntegerModPow = bigInteger4.modPow(bigInteger3, bigInteger);
        if (bigIntegerModPow.equals(eszJ2B0a) || bigIntegerModPow.equals(bigInteger2)) {
            return true;
        }
        for (int i11 = 1; i11 < i10; i11++) {
            bigIntegerModPow = bigIntegerModPow.modPow(aXYSYCVY, bigInteger);
            if (bigIntegerModPow.equals(bigInteger2)) {
                return true;
            }
            if (bigIntegerModPow.equals(eszJ2B0a)) {
                return false;
            }
        }
        return false;
    }

    public static boolean osx7Pl0E(BigInteger bigInteger, SecureRandom secureRandom, int i10) {
        eszJ2B0a(bigInteger, "candidate");
        if (secureRandom == null) {
            throw new IllegalArgumentException("'random' cannot be null");
        }
        if (i10 < 1) {
            throw new IllegalArgumentException("'iterations' must be > 0");
        }
        if (bigInteger.bitLength() == 2) {
            return true;
        }
        if (!bigInteger.testBit(0)) {
            return false;
        }
        BigInteger bigIntegerSubtract = bigInteger.subtract(eszJ2B0a);
        BigInteger bigIntegerSubtract2 = bigInteger.subtract(aXYSYCVY);
        int lowestSetBit = bigIntegerSubtract.getLowestSetBit();
        BigInteger bigIntegerShiftRight = bigIntegerSubtract.shiftRight(lowestSetBit);
        for (int i11 = 0; i11 < i10; i11++) {
            if (!ivfTYNl(bigInteger, bigIntegerSubtract, bigIntegerShiftRight, lowestSetBit, AAnYcst.osx7Pl0E(aXYSYCVY, bigIntegerSubtract2, secureRandom))) {
                return false;
            }
        }
        return true;
    }

    public static boolean zDWsfFRp(BigInteger bigInteger) {
        int iIntValue = bigInteger.mod(BigInteger.valueOf(223092870)).intValue();
        if (iIntValue % 2 != 0 && iIntValue % 3 != 0 && iIntValue % 5 != 0 && iIntValue % 7 != 0 && iIntValue % 11 != 0 && iIntValue % 13 != 0 && iIntValue % 17 != 0 && iIntValue % 19 != 0 && iIntValue % 23 != 0) {
            int iIntValue2 = bigInteger.mod(BigInteger.valueOf(58642669)).intValue();
            if (iIntValue2 % 29 != 0 && iIntValue2 % 31 != 0 && iIntValue2 % 37 != 0 && iIntValue2 % 41 != 0 && iIntValue2 % 43 != 0) {
                int iIntValue3 = bigInteger.mod(BigInteger.valueOf(600662303)).intValue();
                if (iIntValue3 % 47 != 0 && iIntValue3 % 53 != 0 && iIntValue3 % 59 != 0 && iIntValue3 % 61 != 0 && iIntValue3 % 67 != 0) {
                    int iIntValue4 = bigInteger.mod(BigInteger.valueOf(33984931)).intValue();
                    if (iIntValue4 % 71 != 0 && iIntValue4 % 73 != 0 && iIntValue4 % 79 != 0 && iIntValue4 % 83 != 0) {
                        int iIntValue5 = bigInteger.mod(BigInteger.valueOf(89809099)).intValue();
                        if (iIntValue5 % 89 != 0 && iIntValue5 % 97 != 0 && iIntValue5 % 101 != 0 && iIntValue5 % 103 != 0) {
                            int iIntValue6 = bigInteger.mod(BigInteger.valueOf(167375713)).intValue();
                            if (iIntValue6 % 107 != 0 && iIntValue6 % 109 != 0 && iIntValue6 % 113 != 0 && iIntValue6 % 127 != 0) {
                                int iIntValue7 = bigInteger.mod(BigInteger.valueOf(371700317)).intValue();
                                if (iIntValue7 % 131 != 0 && iIntValue7 % 137 != 0 && iIntValue7 % 139 != 0 && iIntValue7 % Constants.ACTION_CAPTCHA_VIEWER != 0) {
                                    int iIntValue8 = bigInteger.mod(BigInteger.valueOf(645328247)).intValue();
                                    if (iIntValue8 % Constants.ACTION_PASSWORD_VIEWER != 0 && iIntValue8 % Constants.ACTION_SAVE_CUST_ID != 0 && iIntValue8 % SFConstants.STATIC_COMBO_48_RATIO_WIDTH != 0 && iIntValue8 % 167 != 0) {
                                        int iIntValue9 = bigInteger.mod(BigInteger.valueOf(1070560157)).intValue();
                                        if (iIntValue9 % 173 != 0 && iIntValue9 % 179 != 0 && iIntValue9 % 181 != 0 && iIntValue9 % 191 != 0) {
                                            int iIntValue10 = bigInteger.mod(BigInteger.valueOf(1596463769)).intValue();
                                            if (iIntValue10 % 193 != 0 && iIntValue10 % 197 != 0 && iIntValue10 % SFMiYa.PP_SAVED_CARD_REQUEST_CODE != 0 && iIntValue10 % 211 != 0) {
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
