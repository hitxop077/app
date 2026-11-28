package wt;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static final BigInteger eszJ2B0a = BigInteger.valueOf(0);
    public static final BigInteger aXYSYCVY = BigInteger.valueOf(1);
    public static final BigInteger eLbhX59K = BigInteger.valueOf(2);
    public static final BigInteger zDWsfFRp = BigInteger.valueOf(3);
    public static final BigInteger ivfTYNl = new BigInteger("8138e8a0fcf3a4e84a771d40fd305d7f4aa59306d7251de54d98af8fe95729a1f73d893fa424cd2edc8636a6c3285e022b0e3866a565ae8108eed8591cd4fe8d2ce86165a978d719ebf647f362d33fca29cd179fb42401cbaf3df0c614056f9c8f3cfd51e474afb6bc6974f78db8aba8e9e517fded658591ab7502bd41849462f", 16);
    public static final int osx7Pl0E = BigInteger.valueOf(743).bitLength();

    public static class MY3jR {
        public final Map eszJ2B0a = new WeakHashMap();
        public final BigInteger[] aXYSYCVY = new BigInteger[8];
        public int eLbhX59K = 0;

        public synchronized boolean aXYSYCVY(BigInteger bigInteger) {
            return this.eszJ2B0a.containsKey(bigInteger);
        }

        public synchronized void eszJ2B0a(BigInteger bigInteger) {
            this.eszJ2B0a.put(bigInteger, Boolean.TRUE);
            BigInteger[] bigIntegerArr = this.aXYSYCVY;
            int i10 = this.eLbhX59K;
            bigIntegerArr[i10] = bigInteger;
            this.eLbhX59K = (i10 + 1) % bigIntegerArr.length;
        }
    }

    public static byte[] aXYSYCVY(int i10, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i10) {
            return byteArray;
        }
        int i11 = 0;
        if (byteArray[0] == 0 && byteArray.length != 1) {
            i11 = 1;
        }
        int length = byteArray.length - i11;
        if (length > i10) {
            throw new IllegalArgumentException("standard length exceeded for value");
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(byteArray, i11, bArr, i10 - length, length);
        return bArr;
    }

    public static BigInteger dUI84(int i10, int i11, SecureRandom secureRandom) {
        BigInteger bigInteger;
        if (i10 < 2) {
            throw new IllegalArgumentException("bitLength < 2");
        }
        if (i10 == 2) {
            return secureRandom.nextInt() < 0 ? eLbhX59K : zDWsfFRp;
        }
        do {
            byte[] bArrZDWsfFRp = zDWsfFRp(i10, secureRandom);
            bArrZDWsfFRp[0] = (byte) (((byte) (1 << (7 - ((bArrZDWsfFRp.length * 8) - i10)))) | bArrZDWsfFRp[0]);
            int length = bArrZDWsfFRp.length - 1;
            bArrZDWsfFRp[length] = (byte) (bArrZDWsfFRp[length] | 1);
            bigInteger = new BigInteger(1, bArrZDWsfFRp);
            if (i10 > osx7Pl0E) {
                while (!bigInteger.gcd(ivfTYNl).equals(aXYSYCVY)) {
                    bigInteger = bigInteger.add(eLbhX59K);
                }
            }
        } while (!bigInteger.isProbablePrime(i11));
        return bigInteger;
    }

    public static byte[] eLbhX59K(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] != 0 || byteArray.length == 1) {
            return byteArray;
        }
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 1, bArr, 0, length);
        return bArr;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    public static void eszJ2B0a(BigInteger bigInteger, byte[] bArr, int i10, int i11) {
        int i12;
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i11) {
            System.arraycopy(byteArray, 0, bArr, i10, i11);
            return;
        }
        if (byteArray[0] == 0) {
            i12 = byteArray.length == 1 ? 0 : 1;
        }
        int length = byteArray.length - i12;
        if (length > i11) {
            throw new IllegalArgumentException("standard length exceeded for value");
        }
        int i13 = (i11 - length) + i10;
        wt.MY3jR.eTQUrp(bArr, i10, i13, (byte) 0);
        System.arraycopy(byteArray, i12, bArr, i13, length);
    }

    public static BigInteger ivfTYNl(int i10, SecureRandom secureRandom) {
        return new BigInteger(1, zDWsfFRp(i10, secureRandom));
    }

    public static BigInteger oZ7qYn(byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    public static BigInteger osx7Pl0E(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger bigIntegerIvfTYNl;
        int iCompareTo = bigInteger.compareTo(bigInteger2);
        if (iCompareTo >= 0) {
            if (iCompareTo <= 0) {
                return bigInteger;
            }
            throw new IllegalArgumentException("'min' may not be greater than 'max'");
        }
        if (bigInteger.bitLength() > bigInteger2.bitLength() / 2) {
            bigIntegerIvfTYNl = osx7Pl0E(eszJ2B0a, bigInteger2.subtract(bigInteger), secureRandom);
        } else {
            for (int i10 = 0; i10 < 1000; i10++) {
                BigInteger bigIntegerIvfTYNl2 = ivfTYNl(bigInteger2.bitLength(), secureRandom);
                if (bigIntegerIvfTYNl2.compareTo(bigInteger) >= 0 && bigIntegerIvfTYNl2.compareTo(bigInteger2) <= 0) {
                    return bigIntegerIvfTYNl2;
                }
            }
            bigIntegerIvfTYNl = ivfTYNl(bigInteger2.subtract(bigInteger).bitLength() - 1, secureRandom);
        }
        return bigIntegerIvfTYNl.add(bigInteger);
    }

    public static long q1ORKN(BigInteger bigInteger) {
        if (bigInteger.bitLength() <= 63) {
            return bigInteger.longValue();
        }
        throw new ArithmeticException("BigInteger out of long range");
    }

    public static int qLLw0g(BigInteger bigInteger) {
        if (bigInteger.bitLength() <= 31) {
            return bigInteger.intValue();
        }
        throw new ArithmeticException("BigInteger out of int range");
    }

    public static BigInteger rjljd6i(byte[] bArr, int i10, int i11) {
        if (i10 != 0 || i11 != bArr.length) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            bArr = bArr2;
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger uTIfLNK0(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        }
        if (bigInteger.signum() != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        if (bigInteger2.signum() < 0 || bigInteger2.bitLength() > bigInteger.bitLength()) {
            bigInteger2 = bigInteger2.mod(bigInteger);
        }
        int iBitLength = bigInteger.bitLength();
        int[] iArrRJCQt16 = Cs.SFMiYa.rJCQt16(iBitLength, bigInteger);
        int[] iArrRJCQt17 = Cs.SFMiYa.rJCQt16(iBitLength, bigInteger2);
        int length = iArrRJCQt16.length;
        int[] iArrQ1ORKN = Cs.SFMiYa.q1ORKN(length);
        if (Cs.RFQ3AA8.uYRSwDm(iArrRJCQt16, iArrRJCQt17, iArrQ1ORKN) != 0) {
            return Cs.SFMiYa.jNLC3lHE(length, iArrQ1ORKN);
        }
        throw new ArithmeticException("BigInteger not invertible.");
    }

    public static BigInteger uYRSwDm(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        }
        if (bigInteger.signum() != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        BigInteger bigInteger3 = aXYSYCVY;
        if (bigInteger.equals(bigInteger3)) {
            return eszJ2B0a;
        }
        if (bigInteger2.signum() < 0 || bigInteger2.bitLength() > bigInteger.bitLength()) {
            bigInteger2 = bigInteger2.mod(bigInteger);
        }
        if (bigInteger2.equals(bigInteger3)) {
            return bigInteger3;
        }
        int iBitLength = bigInteger.bitLength();
        int[] iArrRJCQt16 = Cs.SFMiYa.rJCQt16(iBitLength, bigInteger);
        int[] iArrRJCQt17 = Cs.SFMiYa.rJCQt16(iBitLength, bigInteger2);
        int length = iArrRJCQt16.length;
        int[] iArrQ1ORKN = Cs.SFMiYa.q1ORKN(length);
        if (Cs.RFQ3AA8.yxejkub(iArrRJCQt16, iArrRJCQt17, iArrQ1ORKN)) {
            return Cs.SFMiYa.jNLC3lHE(length, iArrQ1ORKN);
        }
        throw new ArithmeticException("BigInteger not invertible.");
    }

    public static boolean yxejkub(BigInteger bigInteger, BigInteger bigInteger2) {
        if (!bigInteger.testBit(0)) {
            throw new IllegalArgumentException("'M' must be odd");
        }
        if (bigInteger.signum() != 1) {
            throw new ArithmeticException("BigInteger: modulus not positive");
        }
        if (bigInteger2.signum() < 0 || bigInteger2.bitLength() > bigInteger.bitLength()) {
            bigInteger2 = bigInteger2.mod(bigInteger);
        }
        if (bigInteger2.equals(aXYSYCVY)) {
            return true;
        }
        int iBitLength = bigInteger.bitLength();
        return Cs.RFQ3AA8.mTWLV(Cs.SFMiYa.rJCQt16(iBitLength, bigInteger), Cs.SFMiYa.rJCQt16(iBitLength, bigInteger2));
    }

    public static byte[] zDWsfFRp(int i10, SecureRandom secureRandom) {
        if (i10 < 1) {
            throw new IllegalArgumentException("bitLength must be at least 1");
        }
        int i11 = (i10 + 7) / 8;
        byte[] bArr = new byte[i11];
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & ((byte) (255 >>> ((i11 * 8) - i10))));
        return bArr;
    }

    public static int zPJpxWz(BigInteger bigInteger) {
        if (bigInteger.equals(eszJ2B0a)) {
            return 1;
        }
        return (bigInteger.bitLength() + 7) / 8;
    }
}
