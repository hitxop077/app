package p638us;

import Bs.XbU7b;
import Cs.SFMiYa;
import java.math.BigInteger;
import p755ys.LNd998w;
import p755ys.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RFQ3AA8 {
    public static HicDZW aXYSYCVY(HicDZW hicDZW) {
        if (hicDZW.c1pvtY()) {
            return hicDZW;
        }
        throw new IllegalStateException("Invalid result");
    }

    public static HicDZW dUI84(MY3jR mY3jR, HicDZW[] hicDZWArr, BigInteger[] bigIntegerArr) {
        HicDZW[] hicDZWArr2 = hicDZWArr;
        int length = hicDZWArr2.length;
        int i10 = length << 1;
        boolean[] zArr = new boolean[i10];
        XR9Xco[] xR9XcoArr = new XR9Xco[i10];
        byte[][] bArr = new byte[i10][];
        JQAVH jqavhELbhX59K = mY3jR.eLbhX59K();
        int i11 = 0;
        while (i11 < length) {
            int i12 = i11 << 1;
            int i13 = i12 + 1;
            BigInteger bigInteger = bigIntegerArr[i12];
            zArr[i12] = bigInteger.signum() < 0;
            BigInteger bigIntegerAbs = bigInteger.abs();
            BigInteger bigInteger2 = bigIntegerArr[i13];
            zArr[i13] = bigInteger2.signum() < 0;
            BigInteger bigIntegerAbs2 = bigInteger2.abs();
            int iZPJpxWz = H8UuVVi.zPJpxWz(Math.max(bigIntegerAbs.bitLength(), bigIntegerAbs2.bitLength()), 8);
            HicDZW hicDZW = hicDZWArr2[i11];
            XR9Xco xR9XcoQ1ORKN = H8UuVVi.q1ORKN(hicDZW, iZPJpxWz, true);
            XR9Xco xR9XcoUTIfLNK0 = H8UuVVi.uTIfLNK0(p755ys.RFQ3AA8.eLbhX59K(mY3jR, hicDZW), jqavhELbhX59K, xR9XcoQ1ORKN, true);
            int iMin = Math.min(8, xR9XcoQ1ORKN.dUI84());
            int iMin2 = Math.min(8, xR9XcoUTIfLNK0.dUI84());
            xR9XcoArr[i12] = xR9XcoQ1ORKN;
            xR9XcoArr[i13] = xR9XcoUTIfLNK0;
            bArr[i12] = H8UuVVi.dUI84(iMin, bigIntegerAbs);
            bArr[i13] = H8UuVVi.dUI84(iMin2, bigIntegerAbs2);
            i11++;
            hicDZWArr2 = hicDZWArr;
        }
        return rjljd6i(zArr, xR9XcoArr, bArr);
    }

    public static HicDZW eLbhX59K(HicDZW hicDZW, BigInteger bigInteger, HicDZW hicDZW2, BigInteger bigInteger2) {
        HicDZW hicDZWEszJ2B0a;
        HicDZW hicDZWAXYSYCVY;
        N1vNRFSd n1vNRFSdRjljd6i = hicDZW.rjljd6i();
        int iEszJ2B0a = VVpVRy.eszJ2B0a(n1vNRFSdRjljd6i);
        if (bigInteger.bitLength() > iEszJ2B0a || bigInteger2.bitLength() > iEszJ2B0a) {
            throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
        }
        Bv3FS bv3FSAXYSYCVY = VVpVRy.aXYSYCVY(hicDZW);
        Bv3FS bv3FSAXYSYCVY2 = VVpVRy.aXYSYCVY(hicDZW2);
        W7Cnq5 w7Cnq5EszJ2B0a = bv3FSAXYSYCVY.eszJ2B0a();
        W7Cnq5 w7Cnq5EszJ2B0a2 = bv3FSAXYSYCVY2.eszJ2B0a();
        int iELbhX59K = bv3FSAXYSYCVY.eLbhX59K();
        if (iELbhX59K != bv3FSAXYSYCVY2.eLbhX59K()) {
            Lx1jI lx1jI = new Lx1jI();
            hicDZWEszJ2B0a = lx1jI.eszJ2B0a(hicDZW, bigInteger);
            hicDZWAXYSYCVY = lx1jI.eszJ2B0a(hicDZW2, bigInteger2);
        } else {
            int i10 = ((iEszJ2B0a + iELbhX59K) - 1) / iELbhX59K;
            HicDZW hicDZWBsO5Vo = n1vNRFSdRjljd6i.bsO5Vo();
            int i11 = iELbhX59K * i10;
            int[] iArrRJCQt16 = SFMiYa.rJCQt16(i11, bigInteger);
            int[] iArrRJCQt17 = SFMiYa.rJCQt16(i11, bigInteger2);
            int i12 = i11 - 1;
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = 0;
                int i15 = 0;
                for (int i16 = i12 - i13; i16 >= 0; i16 -= i10) {
                    int i17 = i16 >>> 5;
                    int i18 = i16 & 31;
                    int i19 = iArrRJCQt16[i17] >>> i18;
                    i14 = ((i14 ^ (i19 >>> 1)) << 1) ^ i19;
                    int i20 = iArrRJCQt17[i17] >>> i18;
                    i15 = ((i15 ^ (i20 >>> 1)) << 1) ^ i20;
                }
                hicDZWBsO5Vo = hicDZWBsO5Vo.f4bPf(w7Cnq5EszJ2B0a.eLbhX59K(i14).eszJ2B0a(w7Cnq5EszJ2B0a2.eLbhX59K(i15)));
            }
            hicDZWEszJ2B0a = hicDZWBsO5Vo.eszJ2B0a(bv3FSAXYSYCVY.aXYSYCVY());
            hicDZWAXYSYCVY = bv3FSAXYSYCVY2.aXYSYCVY();
        }
        return hicDZWEszJ2B0a.eszJ2B0a(hicDZWAXYSYCVY);
    }

    public static HicDZW eszJ2B0a(N1vNRFSd n1vNRFSd, HicDZW hicDZW) {
        if (n1vNRFSd.uTIfLNK0(hicDZW.rjljd6i())) {
            return n1vNRFSd.qLLw0g(hicDZW.q1ORKN(false));
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    public static HicDZW ivfTYNl(MY3jR mY3jR, HicDZW hicDZW, BigInteger bigInteger, BigInteger bigInteger2) {
        boolean z10 = bigInteger.signum() < 0;
        boolean z11 = bigInteger2.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger.abs();
        BigInteger bigIntegerAbs2 = bigInteger2.abs();
        XR9Xco xR9XcoQ1ORKN = H8UuVVi.q1ORKN(hicDZW, H8UuVVi.zPJpxWz(Math.max(bigIntegerAbs.bitLength(), bigIntegerAbs2.bitLength()), 8), true);
        XR9Xco xR9XcoUTIfLNK0 = H8UuVVi.uTIfLNK0(p755ys.RFQ3AA8.eLbhX59K(mY3jR, hicDZW), mY3jR.eLbhX59K(), xR9XcoQ1ORKN, true);
        int iMin = Math.min(8, xR9XcoQ1ORKN.dUI84());
        int iMin2 = Math.min(8, xR9XcoUTIfLNK0.dUI84());
        return osx7Pl0E(z10 ? xR9XcoQ1ORKN.zDWsfFRp() : xR9XcoQ1ORKN.eLbhX59K(), z10 ? xR9XcoQ1ORKN.eLbhX59K() : xR9XcoQ1ORKN.zDWsfFRp(), H8UuVVi.dUI84(iMin, bigIntegerAbs), z11 ? xR9XcoUTIfLNK0.zDWsfFRp() : xR9XcoUTIfLNK0.eLbhX59K(), z11 ? xR9XcoUTIfLNK0.eLbhX59K() : xR9XcoUTIfLNK0.zDWsfFRp(), H8UuVVi.dUI84(iMin2, bigIntegerAbs2));
    }

    public static HicDZW jAM6dcNA(HicDZW hicDZW, BigInteger bigInteger, HicDZW hicDZW2, BigInteger bigInteger2) {
        HicDZW hicDZWZPJpxWz;
        N1vNRFSd n1vNRFSdRjljd6i = hicDZW.rjljd6i();
        HicDZW hicDZWQLLw0g = qLLw0g(n1vNRFSdRjljd6i, hicDZW2);
        if ((n1vNRFSdRjljd6i instanceof N1vNRFSd.AAnYcst) && ((N1vNRFSd.AAnYcst) n1vNRFSdRjljd6i).f4bPf()) {
            hicDZWZPJpxWz = hicDZW.eImdmIyv(bigInteger).eszJ2B0a(hicDZWQLLw0g.eImdmIyv(bigInteger2));
        } else {
            MY3jR mY3jRRtsRj = n1vNRFSdRjljd6i.rtsRj();
            hicDZWZPJpxWz = mY3jRRtsRj instanceof LNd998w ? zPJpxWz(new HicDZW[]{hicDZW, hicDZWQLLw0g}, new BigInteger[]{bigInteger, bigInteger2}, (LNd998w) mY3jRRtsRj) : zDWsfFRp(hicDZW, bigInteger, hicDZWQLLw0g, bigInteger2);
        }
        return aXYSYCVY(hicDZWZPJpxWz);
    }

    public static void mTWLV(XbU7b[] xbU7bArr, int i10, int i11, XbU7b xbU7b) {
        XbU7b[] xbU7bArr2 = new XbU7b[i11];
        int i12 = 0;
        xbU7bArr2[0] = xbU7bArr[i10];
        while (true) {
            int i13 = i12 + 1;
            if (i13 >= i11) {
                break;
            }
            xbU7bArr2[i13] = xbU7bArr2[i12].zPJpxWz(xbU7bArr[i10 + i13]);
            i12 = i13;
        }
        if (xbU7b != null) {
            xbU7bArr2[i12] = xbU7bArr2[i12].zPJpxWz(xbU7b);
        }
        XbU7b xbU7bDUI84 = xbU7bArr2[i12].dUI84();
        while (i12 > 0) {
            int i14 = i12 - 1;
            int i15 = i12 + i10;
            XbU7b xbU7b2 = xbU7bArr[i15];
            xbU7bArr[i15] = xbU7bArr2[i14].zPJpxWz(xbU7bDUI84);
            xbU7bDUI84 = xbU7bDUI84.zPJpxWz(xbU7b2);
            i12 = i14;
        }
        xbU7bArr[i10] = xbU7bDUI84;
    }

    public static HicDZW oZ7qYn(HicDZW[] hicDZWArr, BigInteger[] bigIntegerArr) {
        int length = hicDZWArr.length;
        boolean[] zArr = new boolean[length];
        XR9Xco[] xR9XcoArr = new XR9Xco[length];
        byte[][] bArr = new byte[length][];
        for (int i10 = 0; i10 < length; i10++) {
            BigInteger bigInteger = bigIntegerArr[i10];
            zArr[i10] = bigInteger.signum() < 0;
            BigInteger bigIntegerAbs = bigInteger.abs();
            XR9Xco xR9XcoQ1ORKN = H8UuVVi.q1ORKN(hicDZWArr[i10], H8UuVVi.zPJpxWz(bigIntegerAbs.bitLength(), 8), true);
            int iMin = Math.min(8, xR9XcoQ1ORKN.dUI84());
            xR9XcoArr[i10] = xR9XcoQ1ORKN;
            bArr[i10] = H8UuVVi.dUI84(iMin, bigIntegerAbs);
        }
        return rjljd6i(zArr, xR9XcoArr, bArr);
    }

    public static HicDZW osx7Pl0E(HicDZW[] hicDZWArr, HicDZW[] hicDZWArr2, byte[] bArr, HicDZW[] hicDZWArr3, HicDZW[] hicDZWArr4, byte[] bArr2) {
        HicDZW hicDZWEszJ2B0a;
        int iMax = Math.max(bArr.length, bArr2.length);
        HicDZW hicDZWBsO5Vo = hicDZWArr[0].rjljd6i().bsO5Vo();
        int i10 = iMax - 1;
        int i11 = 0;
        HicDZW hicDZWF4bPf = hicDZWBsO5Vo;
        while (i10 >= 0) {
            byte b10 = i10 < bArr.length ? bArr[i10] : (byte) 0;
            byte b11 = i10 < bArr2.length ? bArr2[i10] : (byte) 0;
            if ((b10 | b11) == 0) {
                i11++;
            } else {
                if (b10 != 0) {
                    hicDZWEszJ2B0a = hicDZWBsO5Vo.eszJ2B0a((b10 < 0 ? hicDZWArr2 : hicDZWArr)[Math.abs((int) b10) >>> 1]);
                } else {
                    hicDZWEszJ2B0a = hicDZWBsO5Vo;
                }
                if (b11 != 0) {
                    hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a((b11 < 0 ? hicDZWArr4 : hicDZWArr3)[Math.abs((int) b11) >>> 1]);
                }
                if (i11 > 0) {
                    hicDZWF4bPf = hicDZWF4bPf.ceTXybVl(i11);
                    i11 = 0;
                }
                hicDZWF4bPf = hicDZWF4bPf.f4bPf(hicDZWEszJ2B0a);
            }
            i10--;
        }
        return i11 > 0 ? hicDZWF4bPf.ceTXybVl(i11) : hicDZWF4bPf;
    }

    public static boolean q1ORKN(N1vNRFSd n1vNRFSd) {
        return uTIfLNK0(n1vNRFSd.oyaOvpOs());
    }

    public static HicDZW qLLw0g(N1vNRFSd n1vNRFSd, HicDZW hicDZW) {
        if (n1vNRFSd.uTIfLNK0(hicDZW.rjljd6i())) {
            return n1vNRFSd.mK94T(hicDZW);
        }
        throw new IllegalArgumentException("Point must be on the same curve");
    }

    public static HicDZW rJCQt16(HicDZW hicDZW, BigInteger bigInteger) {
        BigInteger bigIntegerAbs = bigInteger.abs();
        HicDZW hicDZWBsO5Vo = hicDZW.rjljd6i().bsO5Vo();
        int iBitLength = bigIntegerAbs.bitLength();
        if (iBitLength > 0) {
            if (bigIntegerAbs.testBit(0)) {
                hicDZWBsO5Vo = hicDZW;
            }
            for (int i10 = 1; i10 < iBitLength; i10++) {
                hicDZW = hicDZW.d3penA();
                if (bigIntegerAbs.testBit(i10)) {
                    hicDZWBsO5Vo = hicDZWBsO5Vo.eszJ2B0a(hicDZW);
                }
            }
        }
        return bigInteger.signum() < 0 ? hicDZWBsO5Vo.mK94T() : hicDZWBsO5Vo;
    }

    public static HicDZW rjljd6i(boolean[] zArr, XR9Xco[] xR9XcoArr, byte[][] bArr) {
        int length = bArr.length;
        int iMax = 0;
        for (byte[] bArr2 : bArr) {
            iMax = Math.max(iMax, bArr2.length);
        }
        HicDZW hicDZWBsO5Vo = xR9XcoArr[0].eLbhX59K()[0].rjljd6i().bsO5Vo();
        int i10 = iMax - 1;
        int i11 = 0;
        HicDZW hicDZWF4bPf = hicDZWBsO5Vo;
        while (i10 >= 0) {
            HicDZW hicDZWEszJ2B0a = hicDZWBsO5Vo;
            for (int i12 = 0; i12 < length; i12++) {
                byte[] bArr3 = bArr[i12];
                byte b10 = i10 < bArr3.length ? bArr3[i10] : (byte) 0;
                if (b10 != 0) {
                    int iAbs = Math.abs((int) b10);
                    XR9Xco xR9Xco = xR9XcoArr[i12];
                    hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a(((b10 < 0) == zArr[i12] ? xR9Xco.eLbhX59K() : xR9Xco.zDWsfFRp())[iAbs >>> 1]);
                }
            }
            if (hicDZWEszJ2B0a == hicDZWBsO5Vo) {
                i11++;
            } else {
                if (i11 > 0) {
                    hicDZWF4bPf = hicDZWF4bPf.ceTXybVl(i11);
                    i11 = 0;
                }
                hicDZWF4bPf = hicDZWF4bPf.f4bPf(hicDZWEszJ2B0a);
            }
            i10--;
        }
        return i11 > 0 ? hicDZWF4bPf.ceTXybVl(i11) : hicDZWF4bPf;
    }

    public static boolean uTIfLNK0(Bs.MY3jR mY3jR) {
        return mY3jR.eszJ2B0a() > 1 && mY3jR.aXYSYCVY().equals(LNd998w.eLbhX59K) && (mY3jR instanceof XbU7b);
    }

    public static boolean uYRSwDm(N1vNRFSd n1vNRFSd) {
        return yxejkub(n1vNRFSd.oyaOvpOs());
    }

    public static boolean yxejkub(Bs.MY3jR mY3jR) {
        return mY3jR.eszJ2B0a() == 1;
    }

    public static HicDZW zDWsfFRp(HicDZW hicDZW, BigInteger bigInteger, HicDZW hicDZW2, BigInteger bigInteger2) {
        boolean z10 = bigInteger.signum() < 0;
        boolean z11 = bigInteger2.signum() < 0;
        BigInteger bigIntegerAbs = bigInteger.abs();
        BigInteger bigIntegerAbs2 = bigInteger2.abs();
        int iZPJpxWz = H8UuVVi.zPJpxWz(bigIntegerAbs.bitLength(), 8);
        int iZPJpxWz2 = H8UuVVi.zPJpxWz(bigIntegerAbs2.bitLength(), 8);
        XR9Xco xR9XcoQ1ORKN = H8UuVVi.q1ORKN(hicDZW, iZPJpxWz, true);
        XR9Xco xR9XcoQ1ORKN2 = H8UuVVi.q1ORKN(hicDZW2, iZPJpxWz2, true);
        int iEszJ2B0a = VVpVRy.eszJ2B0a(hicDZW.rjljd6i());
        if (!z10 && !z11 && bigInteger.bitLength() <= iEszJ2B0a && bigInteger2.bitLength() <= iEszJ2B0a && xR9XcoQ1ORKN.oZ7qYn() && xR9XcoQ1ORKN2.oZ7qYn()) {
            return eLbhX59K(hicDZW, bigInteger, hicDZW2, bigInteger2);
        }
        int iMin = Math.min(8, xR9XcoQ1ORKN.dUI84());
        int iMin2 = Math.min(8, xR9XcoQ1ORKN2.dUI84());
        return osx7Pl0E(z10 ? xR9XcoQ1ORKN.zDWsfFRp() : xR9XcoQ1ORKN.eLbhX59K(), z10 ? xR9XcoQ1ORKN.eLbhX59K() : xR9XcoQ1ORKN.zDWsfFRp(), H8UuVVi.dUI84(iMin, bigIntegerAbs), z11 ? xR9XcoQ1ORKN2.zDWsfFRp() : xR9XcoQ1ORKN2.eLbhX59K(), z11 ? xR9XcoQ1ORKN2.eLbhX59K() : xR9XcoQ1ORKN2.zDWsfFRp(), H8UuVVi.dUI84(iMin2, bigIntegerAbs2));
    }

    public static HicDZW zPJpxWz(HicDZW[] hicDZWArr, BigInteger[] bigIntegerArr, LNd998w lNd998w) {
        BigInteger bigIntegerEImdmIyv = hicDZWArr[0].rjljd6i().eImdmIyv();
        int length = hicDZWArr.length;
        int i10 = length << 1;
        BigInteger[] bigIntegerArr2 = new BigInteger[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            BigInteger[] bigIntegerArrEszJ2B0a = lNd998w.eszJ2B0a(bigIntegerArr[i12].mod(bigIntegerEImdmIyv));
            int i13 = i11 + 1;
            bigIntegerArr2[i11] = bigIntegerArrEszJ2B0a[0];
            i11 += 2;
            bigIntegerArr2[i13] = bigIntegerArrEszJ2B0a[1];
        }
        if (lNd998w.aXYSYCVY()) {
            return dUI84(lNd998w, hicDZWArr, bigIntegerArr2);
        }
        HicDZW[] hicDZWArr2 = new HicDZW[i10];
        int i14 = 0;
        for (HicDZW hicDZW : hicDZWArr) {
            HicDZW hicDZWELbhX59K = p755ys.RFQ3AA8.eLbhX59K(lNd998w, hicDZW);
            int i15 = i14 + 1;
            hicDZWArr2[i14] = hicDZW;
            i14 += 2;
            hicDZWArr2[i15] = hicDZWELbhX59K;
        }
        return oZ7qYn(hicDZWArr2, bigIntegerArr2);
    }
}
