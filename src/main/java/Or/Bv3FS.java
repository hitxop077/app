package Or;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS extends W7Cnq5 {
    public BigInteger gmzPK;
    public static final BigInteger zYD7SXW6 = BigInteger.valueOf(1);
    public static final BigInteger xINpNt2d = BigInteger.valueOf(2);

    public Bv3FS(BigInteger bigInteger, JQAVH jqavh) {
        super(false, jqavh);
        this.gmzPK = ivfTYNl(bigInteger, jqavh);
    }

    public static int zDWsfFRp(BigInteger bigInteger, BigInteger bigInteger2) {
        int iBitLength = bigInteger2.bitLength();
        int[] iArrRJCQt16 = Cs.SFMiYa.rJCQt16(iBitLength, bigInteger);
        int[] iArrRJCQt17 = Cs.SFMiYa.rJCQt16(iBitLength, bigInteger2);
        int length = iArrRJCQt17.length;
        int i10 = 0;
        while (true) {
            int i11 = iArrRJCQt16[0];
            if (i11 == 0) {
                Cs.SFMiYa.f4bPf(length, iArrRJCQt16, 0);
            } else {
                int iAXYSYCVY = wt.HicDZW.aXYSYCVY(i11);
                if (iAXYSYCVY > 0) {
                    Cs.SFMiYa.ceTXybVl(length, iArrRJCQt16, iAXYSYCVY, 0);
                    int i12 = iArrRJCQt17[0];
                    i10 ^= (iAXYSYCVY << 1) & (i12 ^ (i12 >>> 1));
                }
                int iZPJpxWz = Cs.SFMiYa.zPJpxWz(length, iArrRJCQt16, iArrRJCQt17);
                if (iZPJpxWz == 0) {
                    break;
                }
                if (iZPJpxWz < 0) {
                    i10 ^= iArrRJCQt16[0] & iArrRJCQt17[0];
                    int[] iArr = iArrRJCQt17;
                    iArrRJCQt17 = iArrRJCQt16;
                    iArrRJCQt16 = iArr;
                }
                while (true) {
                    int i13 = length - 1;
                    if (iArrRJCQt16[i13] != 0) {
                        break;
                    }
                    length = i13;
                }
                Cs.SFMiYa.rrOpSI(length, iArrRJCQt16, iArrRJCQt17, iArrRJCQt16);
            }
        }
        if (Cs.SFMiYa.mK94T(length, iArrRJCQt17)) {
            return 1 - (i10 & 2);
        }
        return 0;
    }

    public BigInteger eLbhX59K() {
        return this.gmzPK;
    }

    @Override // Or.W7Cnq5
    public boolean equals(Object obj) {
        return (obj instanceof Bv3FS) && ((Bv3FS) obj).eLbhX59K().equals(this.gmzPK) && super.equals(obj);
    }

    @Override // Or.W7Cnq5
    public int hashCode() {
        return this.gmzPK.hashCode() ^ super.hashCode();
    }

    public final BigInteger ivfTYNl(BigInteger bigInteger, JQAVH jqavh) {
        if (bigInteger == null) {
            throw new NullPointerException("y value cannot be null");
        }
        BigInteger bigIntegerOsx7Pl0E = jqavh.osx7Pl0E();
        BigInteger bigInteger2 = xINpNt2d;
        if (bigInteger.compareTo(bigInteger2) < 0 || bigInteger.compareTo(bigIntegerOsx7Pl0E.subtract(bigInteger2)) > 0) {
            throw new IllegalArgumentException("invalid DH public key");
        }
        BigInteger bigIntegerDUI84 = jqavh.dUI84();
        if (bigIntegerDUI84 != null && (!(bigIntegerOsx7Pl0E.testBit(0) && bigIntegerOsx7Pl0E.bitLength() - 1 == bigIntegerDUI84.bitLength() && bigIntegerOsx7Pl0E.shiftRight(1).equals(bigIntegerDUI84)) ? zYD7SXW6.equals(bigInteger.modPow(bigIntegerDUI84, bigIntegerOsx7Pl0E)) : 1 == zDWsfFRp(bigInteger, bigIntegerOsx7Pl0E))) {
            throw new IllegalArgumentException("Y value does not appear to be in correct group");
        }
        return bigInteger;
    }
}
