package p638us;

import java.math.BigInteger;
import wt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AXWzg4r {
    public static final BigInteger aXYSYCVY;
    public static final byte[][] dUI84;
    public static final BigInteger eLbhX59K;
    public static final BigInteger eszJ2B0a;
    public static final byte[][] ivfTYNl;
    public static final IMpOqqn[] osx7Pl0E;
    public static final IMpOqqn[] zDWsfFRp;

    static {
        BigInteger bigInteger = LNd998w.aXYSYCVY;
        BigInteger bigIntegerNegate = bigInteger.negate();
        eszJ2B0a = bigIntegerNegate;
        aXYSYCVY = LNd998w.eLbhX59K.negate();
        BigInteger bigInteger2 = LNd998w.zDWsfFRp;
        BigInteger bigIntegerNegate2 = bigInteger2.negate();
        eLbhX59K = bigIntegerNegate2;
        BigInteger bigInteger3 = LNd998w.eszJ2B0a;
        zDWsfFRp = new IMpOqqn[]{null, new IMpOqqn(bigInteger, bigInteger3), null, new IMpOqqn(bigIntegerNegate2, bigIntegerNegate), null, new IMpOqqn(bigIntegerNegate, bigIntegerNegate), null, new IMpOqqn(bigInteger, bigIntegerNegate), null, new IMpOqqn(bigIntegerNegate, bigInteger), null, new IMpOqqn(bigInteger, bigInteger), null, new IMpOqqn(bigInteger2, bigInteger), null, new IMpOqqn(bigIntegerNegate, bigInteger3)};
        ivfTYNl = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, 1}};
        osx7Pl0E = new IMpOqqn[]{null, new IMpOqqn(bigInteger, bigInteger3), null, new IMpOqqn(bigIntegerNegate2, bigInteger), null, new IMpOqqn(bigIntegerNegate, bigInteger), null, new IMpOqqn(bigInteger, bigInteger), null, new IMpOqqn(bigIntegerNegate, bigIntegerNegate), null, new IMpOqqn(bigInteger, bigIntegerNegate), null, new IMpOqqn(bigInteger2, bigIntegerNegate), null, new IMpOqqn(bigIntegerNegate, bigInteger3)};
        dUI84 = new byte[][]{null, new byte[]{1}, null, new byte[]{-1, 0, 1}, null, new byte[]{1, 0, 1}, null, new byte[]{-1, 0, 0, -1}};
    }

    public static BigInteger[] aXYSYCVY(byte b10, int i10, boolean z10) {
        BigInteger bigInteger;
        BigInteger bigIntegerSubtract;
        if (b10 != 1 && b10 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        if (z10) {
            bigInteger = LNd998w.eLbhX59K;
            bigIntegerSubtract = BigInteger.valueOf(b10);
        } else {
            bigInteger = LNd998w.eszJ2B0a;
            bigIntegerSubtract = LNd998w.aXYSYCVY;
        }
        int i11 = 1;
        while (i11 < i10) {
            i11++;
            BigInteger bigInteger2 = bigIntegerSubtract;
            bigIntegerSubtract = (b10 < 0 ? bigIntegerSubtract.negate() : bigIntegerSubtract).subtract(bigInteger.shiftLeft(1));
            bigInteger = bigInteger2;
        }
        return new BigInteger[]{bigInteger, bigIntegerSubtract};
    }

    public static BigInteger[] dUI84(N1vNRFSd.AAnYcst aAnYcst) {
        if (aAnYcst.f4bPf()) {
            return osx7Pl0E(aAnYcst.n84TFkA9(), aAnYcst.yxejkub().oyaOvpOs().intValue(), aAnYcst.rJCQt16());
        }
        throw new IllegalArgumentException("si is defined for Koblitz curves only");
    }

    public static byte eLbhX59K(int i10) {
        return (byte) (i10 == 0 ? -1 : 1);
    }

    public static O5Z56VT6 eszJ2B0a(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte b10, int i10, int i11) {
        int i12 = ((i10 + 5) / 2) + i11;
        BigInteger bigIntegerMultiply = bigInteger2.multiply(bigInteger.shiftRight(((i10 - i12) - 2) + b10));
        BigInteger bigIntegerAdd = bigIntegerMultiply.add(bigInteger3.multiply(bigIntegerMultiply.shiftRight(i10)));
        int i13 = i12 - i11;
        BigInteger bigIntegerShiftRight = bigIntegerAdd.shiftRight(i13);
        if (bigIntegerAdd.testBit(i13 - 1)) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(LNd998w.aXYSYCVY);
        }
        return new O5Z56VT6(bigIntegerShiftRight, i11);
    }

    public static int ivfTYNl(BigInteger bigInteger) {
        if (bigInteger != null) {
            if (bigInteger.equals(LNd998w.eLbhX59K)) {
                return 1;
            }
            if (bigInteger.equals(LNd998w.ivfTYNl)) {
                return 2;
            }
        }
        throw new IllegalArgumentException("h (Cofactor) must be 2 or 4");
    }

    public static BigInteger oZ7qYn(byte b10, int i10) {
        if (i10 == 4) {
            return b10 == 1 ? BigInteger.valueOf(6L) : BigInteger.valueOf(10L);
        }
        BigInteger[] bigIntegerArrAXYSYCVY = aXYSYCVY(b10, i10, false);
        BigInteger bit = LNd998w.eszJ2B0a.setBit(i10);
        return bigIntegerArrAXYSYCVY[0].shiftLeft(1).multiply(bigIntegerArrAXYSYCVY[1].modInverse(bit)).mod(bit);
    }

    public static BigInteger[] osx7Pl0E(int i10, int i11, BigInteger bigInteger) {
        byte bELbhX59K = eLbhX59K(i11);
        int iIvfTYNl = ivfTYNl(bigInteger);
        BigInteger[] bigIntegerArrAXYSYCVY = aXYSYCVY(bELbhX59K, (i10 + 3) - i11, false);
        if (bELbhX59K == 1) {
            bigIntegerArrAXYSYCVY[0] = bigIntegerArrAXYSYCVY[0].negate();
            bigIntegerArrAXYSYCVY[1] = bigIntegerArrAXYSYCVY[1].negate();
        }
        BigInteger bigInteger2 = LNd998w.aXYSYCVY;
        return new BigInteger[]{bigInteger2.add(bigIntegerArrAXYSYCVY[1]).shiftRight(iIvfTYNl), bigInteger2.add(bigIntegerArrAXYSYCVY[0]).shiftRight(iIvfTYNl).negate()};
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        if (r5.zDWsfFRp(r9) >= 0) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p638us.IMpOqqn q1ORKN(p638us.O5Z56VT6 r8, p638us.O5Z56VT6 r9, byte r10) {
        /*
            int r0 = r8.osx7Pl0E()
            int r1 = r9.osx7Pl0E()
            if (r1 != r0) goto La8
            r0 = -1
            r1 = 1
            if (r10 == r1) goto L19
            if (r10 != r0) goto L11
            goto L19
        L11:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "mu must be 1 or -1"
            r8.<init>(r9)
            throw r8
        L19:
            java.math.BigInteger r2 = r8.oZ7qYn()
            java.math.BigInteger r3 = r9.oZ7qYn()
            us.O5Z56VT6 r8 = r8.rjljd6i(r2)
            us.O5Z56VT6 r9 = r9.rjljd6i(r3)
            us.O5Z56VT6 r4 = r8.eszJ2B0a(r8)
            if (r10 != r1) goto L34
            us.O5Z56VT6 r4 = r4.eszJ2B0a(r9)
            goto L38
        L34:
            us.O5Z56VT6 r4 = r4.zPJpxWz(r9)
        L38:
            us.O5Z56VT6 r5 = r9.eszJ2B0a(r9)
            us.O5Z56VT6 r5 = r5.eszJ2B0a(r9)
            us.O5Z56VT6 r9 = r5.eszJ2B0a(r9)
            if (r10 != r1) goto L4f
            us.O5Z56VT6 r5 = r8.zPJpxWz(r5)
            us.O5Z56VT6 r8 = r8.eszJ2B0a(r9)
            goto L57
        L4f:
            us.O5Z56VT6 r5 = r8.eszJ2B0a(r5)
            us.O5Z56VT6 r8 = r8.zPJpxWz(r9)
        L57:
            java.math.BigInteger r9 = p638us.LNd998w.aXYSYCVY
            int r6 = r4.zDWsfFRp(r9)
            r7 = 0
            if (r6 < 0) goto L69
            java.math.BigInteger r6 = p638us.AXWzg4r.eszJ2B0a
            int r6 = r5.zDWsfFRp(r6)
            if (r6 >= 0) goto L75
            goto L71
        L69:
            java.math.BigInteger r1 = p638us.LNd998w.eLbhX59K
            int r1 = r8.zDWsfFRp(r1)
            if (r1 < 0) goto L74
        L71:
            r1 = r7
            r7 = r10
            goto L75
        L74:
            r1 = r7
        L75:
            java.math.BigInteger r6 = p638us.AXWzg4r.eszJ2B0a
            int r4 = r4.zDWsfFRp(r6)
            if (r4 >= 0) goto L87
            int r8 = r5.zDWsfFRp(r9)
            if (r8 < 0) goto L90
        L83:
            int r8 = -r10
            byte r7 = (byte) r8
        L85:
            r0 = r1
            goto L90
        L87:
            java.math.BigInteger r9 = p638us.AXWzg4r.aXYSYCVY
            int r8 = r8.zDWsfFRp(r9)
            if (r8 >= 0) goto L85
            goto L83
        L90:
            long r8 = (long) r0
            java.math.BigInteger r8 = java.math.BigInteger.valueOf(r8)
            java.math.BigInteger r8 = r2.add(r8)
            long r9 = (long) r7
            java.math.BigInteger r9 = java.math.BigInteger.valueOf(r9)
            java.math.BigInteger r9 = r3.add(r9)
            us.IMpOqqn r10 = new us.IMpOqqn
            r10.<init>(r8, r9)
            return r10
        La8:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "lambda0 and lambda1 do not have same scale"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p638us.AXWzg4r.q1ORKN(us.O5Z56VT6, us.O5Z56VT6, byte):us.IMpOqqn");
    }

    public static IMpOqqn qLLw0g(N1vNRFSd.AAnYcst aAnYcst, BigInteger bigInteger, byte b10, byte b11, byte b12) {
        BigInteger bigIntegerSubtract;
        int iN84TFkA9 = aAnYcst.n84TFkA9();
        BigInteger[] bigIntegerArrCeTXybVl = aAnYcst.ceTXybVl();
        BigInteger bigIntegerAdd = b11 == 1 ? bigIntegerArrCeTXybVl[0].add(bigIntegerArrCeTXybVl[1]) : bigIntegerArrCeTXybVl[0].subtract(bigIntegerArrCeTXybVl[1]);
        if (aAnYcst.f4bPf()) {
            BigInteger bigInteger2 = LNd998w.aXYSYCVY;
            bigIntegerSubtract = bigInteger2.shiftLeft(iN84TFkA9).add(bigInteger2).subtract(aAnYcst.eImdmIyv().multiply(aAnYcst.rJCQt16()));
        } else {
            bigIntegerSubtract = aXYSYCVY(b11, iN84TFkA9, true)[1];
        }
        BigInteger bigInteger3 = bigIntegerSubtract;
        IMpOqqn iMpOqqnQ1ORKN = q1ORKN(eszJ2B0a(bigInteger, bigIntegerArrCeTXybVl[0], bigInteger3, b10, iN84TFkA9, b12), eszJ2B0a(bigInteger, bigIntegerArrCeTXybVl[1], bigInteger3, b10, iN84TFkA9, b12), b11);
        return new IMpOqqn(bigInteger.subtract(bigIntegerAdd.multiply(iMpOqqnQ1ORKN.eszJ2B0a)).subtract(bigIntegerArrCeTXybVl[1].multiply(iMpOqqnQ1ORKN.aXYSYCVY).shiftLeft(1)), bigIntegerArrCeTXybVl[1].multiply(iMpOqqnQ1ORKN.eszJ2B0a).subtract(bigIntegerArrCeTXybVl[0].multiply(iMpOqqnQ1ORKN.aXYSYCVY)));
    }

    public static HicDZW.AAnYcst rjljd6i(HicDZW.AAnYcst aAnYcst, HicDZW.AAnYcst aAnYcst2, byte[] bArr) {
        HicDZW.AAnYcst aAnYcst3 = (HicDZW.AAnYcst) aAnYcst.rjljd6i().bsO5Vo();
        int i10 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i10++;
            byte b10 = bArr[length];
            if (b10 != 0) {
                aAnYcst3 = (HicDZW.AAnYcst) aAnYcst3.myMyVU(i10).eszJ2B0a(b10 > 0 ? aAnYcst : aAnYcst2);
                i10 = 0;
            }
        }
        return i10 > 0 ? aAnYcst3.myMyVU(i10) : aAnYcst3;
    }

    public static byte[] uTIfLNK0(byte b10, IMpOqqn iMpOqqn, int i10, int i11, IMpOqqn[] iMpOqqnArr) {
        if (b10 != 1 && b10 != -1) {
            throw new IllegalArgumentException("mu must be 1 or -1");
        }
        int iBitLength = zPJpxWz(b10, iMpOqqn).bitLength();
        byte[] bArr = new byte[iBitLength > 30 ? iBitLength + 4 + i10 : i10 + 34];
        int i12 = (1 << i10) - 1;
        int i13 = 32 - i10;
        BigInteger bigIntegerSubtract = iMpOqqn.eszJ2B0a;
        BigInteger bigIntegerSubtract2 = iMpOqqn.aXYSYCVY;
        int i14 = 0;
        while (true) {
            if (bigIntegerSubtract.bitLength() <= 62 && bigIntegerSubtract2.bitLength() <= 62) {
                break;
            }
            if (bigIntegerSubtract.testBit(0)) {
                int iIntValue = bigIntegerSubtract.intValue() + (bigIntegerSubtract2.intValue() * i11);
                int i15 = iIntValue & i12;
                bArr[i14] = (byte) ((iIntValue << i13) >> i13);
                bigIntegerSubtract = bigIntegerSubtract.subtract(iMpOqqnArr[i15].eszJ2B0a);
                bigIntegerSubtract2 = bigIntegerSubtract2.subtract(iMpOqqnArr[i15].aXYSYCVY);
            }
            i14++;
            BigInteger bigIntegerShiftRight = bigIntegerSubtract.shiftRight(1);
            BigInteger bigIntegerAdd = b10 == 1 ? bigIntegerSubtract2.add(bigIntegerShiftRight) : bigIntegerSubtract2.subtract(bigIntegerShiftRight);
            BigInteger bigIntegerNegate = bigIntegerShiftRight.negate();
            bigIntegerSubtract = bigIntegerAdd;
            bigIntegerSubtract2 = bigIntegerNegate;
        }
        long jQ1ORKN = AAnYcst.q1ORKN(bigIntegerSubtract);
        long jQ1ORKN2 = AAnYcst.q1ORKN(bigIntegerSubtract2);
        while ((jQ1ORKN | jQ1ORKN2) != 0) {
            if ((1 & jQ1ORKN) != 0) {
                int i16 = ((int) jQ1ORKN) + (((int) jQ1ORKN2) * i11);
                int i17 = i16 & i12;
                bArr[i14] = (byte) ((i16 << i13) >> i13);
                jQ1ORKN -= (long) iMpOqqnArr[i17].eszJ2B0a.intValue();
                jQ1ORKN2 -= (long) iMpOqqnArr[i17].aXYSYCVY.intValue();
            }
            i14++;
            long j10 = jQ1ORKN >> 1;
            long j11 = b10 == 1 ? jQ1ORKN2 + j10 : jQ1ORKN2 - j10;
            jQ1ORKN2 = -j10;
            jQ1ORKN = j11;
        }
        return bArr;
    }

    public static HicDZW.AAnYcst[] zDWsfFRp(HicDZW.AAnYcst aAnYcst, byte b10) {
        HicDZW.AAnYcst aAnYcst2 = (HicDZW.AAnYcst) aAnYcst.mK94T();
        byte[][] bArr = b10 == 0 ? ivfTYNl : dUI84;
        HicDZW.AAnYcst[] aAnYcstArr = new HicDZW.AAnYcst[(bArr.length + 1) >>> 1];
        aAnYcstArr[0] = aAnYcst;
        int length = bArr.length;
        for (int i10 = 3; i10 < length; i10 += 2) {
            aAnYcstArr[i10 >>> 1] = rjljd6i(aAnYcst, aAnYcst2, bArr[i10]);
        }
        aAnYcst.rjljd6i().nyeBEo(aAnYcstArr);
        return aAnYcstArr;
    }

    public static BigInteger zPJpxWz(byte b10, IMpOqqn iMpOqqn) {
        BigInteger bigIntegerSubtract;
        BigInteger bigInteger = iMpOqqn.eszJ2B0a;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger);
        if (b10 == 1) {
            bigIntegerSubtract = iMpOqqn.aXYSYCVY.shiftLeft(1).add(iMpOqqn.eszJ2B0a);
        } else {
            if (b10 != -1) {
                throw new IllegalArgumentException("mu must be 1 or -1");
            }
            bigIntegerSubtract = iMpOqqn.aXYSYCVY.shiftLeft(1).subtract(iMpOqqn.eszJ2B0a);
        }
        return bigIntegerSubtract.multiply(iMpOqqn.aXYSYCVY).add(bigIntegerMultiply);
    }
}
