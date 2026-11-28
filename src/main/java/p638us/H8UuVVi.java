package p638us;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class H8UuVVi {
    public static final int[] eszJ2B0a = {13, 41, 121, 337, 897, 2305};
    public static final byte[] aXYSYCVY = new byte[0];
    public static final int[] eLbhX59K = new int[0];
    public static final HicDZW[] zDWsfFRp = new HicDZW[0];

    public static class AAnYcst implements VI3TfJlk {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ HicDZW eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;
        public final /* synthetic */ N1vNRFSd zDWsfFRp;

        public AAnYcst(int i10, boolean z10, HicDZW hicDZW, N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = z10;
            this.eLbhX59K = hicDZW;
            this.zDWsfFRp = n1vNRFSd;
        }

        public final boolean aXYSYCVY(XR9Xco xR9Xco, int i10, int i11, boolean z10) {
            if (xR9Xco == null || xR9Xco.dUI84() < Math.max(xR9Xco.aXYSYCVY(), i10) || !eLbhX59K(xR9Xco.eLbhX59K(), i11)) {
                return false;
            }
            return !z10 || eLbhX59K(xR9Xco.zDWsfFRp(), i11);
        }

        public final boolean eLbhX59K(HicDZW[] hicDZWArr, int i10) {
            return hicDZWArr != null && hicDZWArr.length >= i10;
        }

        /* JADX WARN: Code duplicated, block: B:45:0x00ef A[PHI: r14
  0x00ef: PHI (r14v6 us.HicDZW) = (r14v4 us.HicDZW), (r14v9 us.HicDZW), (r14v9 us.HicDZW), (r14v9 us.HicDZW), (r14v9 us.HicDZW) binds: [B:28:0x0091, B:30:0x009d, B:32:0x00a5, B:34:0x00af, B:40:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // p638us.VI3TfJlk
        public Gyx10a eszJ2B0a(Gyx10a gyx10a) {
            HicDZW hicDZWD3penA;
            HicDZW[] hicDZWArrUYRSwDm;
            HicDZW[] hicDZWArrUYRSwDm2;
            int length;
            int i10;
            HicDZW hicDZWOZ7qYn;
            int iJAM6dcNA;
            XbU7b xbU7bRtsRj = null;
            XR9Xco xR9Xco = gyx10a instanceof XR9Xco ? (XR9Xco) gyx10a : null;
            int iMax = Math.max(2, Math.min(16, this.eszJ2B0a));
            if (aXYSYCVY(xR9Xco, iMax, 1 << (iMax - 2), this.aXYSYCVY)) {
                xR9Xco.eszJ2B0a();
                return xR9Xco;
            }
            XR9Xco xR9Xco2 = new XR9Xco();
            if (xR9Xco != null) {
                xR9Xco2.q1ORKN(xR9Xco.eszJ2B0a());
                xR9Xco2.rjljd6i(xR9Xco.aXYSYCVY());
                hicDZWArrUYRSwDm = xR9Xco.eLbhX59K();
                hicDZWArrUYRSwDm2 = xR9Xco.zDWsfFRp();
                hicDZWD3penA = xR9Xco.osx7Pl0E();
            } else {
                hicDZWD3penA = null;
                hicDZWArrUYRSwDm = null;
                hicDZWArrUYRSwDm2 = null;
            }
            int iMin = Math.min(16, Math.max(xR9Xco2.aXYSYCVY(), iMax));
            int i11 = 1 << (iMin - 2);
            int length2 = 0;
            if (hicDZWArrUYRSwDm == null) {
                hicDZWArrUYRSwDm = H8UuVVi.zDWsfFRp;
                length = 0;
            } else {
                length = hicDZWArrUYRSwDm.length;
            }
            if (length < i11) {
                hicDZWArrUYRSwDm = H8UuVVi.uYRSwDm(hicDZWArrUYRSwDm, i11);
                if (i11 == 1) {
                    hicDZWArrUYRSwDm[0] = this.eLbhX59K.eTQUrp();
                } else {
                    if (length == 0) {
                        hicDZWArrUYRSwDm[0] = this.eLbhX59K;
                        i10 = 1;
                    } else {
                        i10 = length;
                    }
                    if (i11 == 2) {
                        hicDZWArrUYRSwDm[1] = this.eLbhX59K.egsKh();
                    } else {
                        HicDZW hicDZWEszJ2B0a = hicDZWArrUYRSwDm[i10 - 1];
                        if (hicDZWD3penA == null) {
                            hicDZWD3penA = hicDZWArrUYRSwDm[0].d3penA();
                            if (hicDZWD3penA.n84TFkA9() || !p638us.RFQ3AA8.uYRSwDm(this.zDWsfFRp) || this.zDWsfFRp.n84TFkA9() < 64 || !((iJAM6dcNA = this.zDWsfFRp.jAM6dcNA()) == 2 || iJAM6dcNA == 3 || iJAM6dcNA == 4)) {
                                hicDZWOZ7qYn = hicDZWD3penA;
                            } else {
                                xbU7bRtsRj = hicDZWD3penA.rtsRj(0);
                                hicDZWOZ7qYn = this.zDWsfFRp.oZ7qYn(hicDZWD3penA.rJCQt16().oyaOvpOs(), hicDZWD3penA.jAM6dcNA().oyaOvpOs());
                                XbU7b xbU7bYxejkub = xbU7bRtsRj.yxejkub();
                                hicDZWEszJ2B0a = hicDZWEszJ2B0a.gA0EO(xbU7bYxejkub).fk0tr(xbU7bYxejkub.zPJpxWz(xbU7bRtsRj));
                                if (length == 0) {
                                    hicDZWArrUYRSwDm[0] = hicDZWEszJ2B0a;
                                }
                            }
                        } else {
                            hicDZWOZ7qYn = hicDZWD3penA;
                        }
                        while (i10 < i11) {
                            hicDZWEszJ2B0a = hicDZWEszJ2B0a.eszJ2B0a(hicDZWOZ7qYn);
                            hicDZWArrUYRSwDm[i10] = hicDZWEszJ2B0a;
                            i10++;
                        }
                    }
                    this.zDWsfFRp.wtGiK9b(hicDZWArrUYRSwDm, length, i11 - length, xbU7bRtsRj);
                }
            }
            if (this.aXYSYCVY) {
                if (hicDZWArrUYRSwDm2 == null) {
                    hicDZWArrUYRSwDm2 = new HicDZW[i11];
                } else {
                    length2 = hicDZWArrUYRSwDm2.length;
                    if (length2 < i11) {
                        hicDZWArrUYRSwDm2 = H8UuVVi.uYRSwDm(hicDZWArrUYRSwDm2, i11);
                    }
                }
                while (length2 < i11) {
                    hicDZWArrUYRSwDm2[length2] = hicDZWArrUYRSwDm[length2].mK94T();
                    length2++;
                }
            }
            xR9Xco2.zPJpxWz(hicDZWArrUYRSwDm);
            xR9Xco2.qLLw0g(hicDZWArrUYRSwDm2);
            xR9Xco2.uTIfLNK0(hicDZWD3penA);
            xR9Xco2.uYRSwDm(iMin);
            return xR9Xco2;
        }
    }

    public static class MY3jR implements VI3TfJlk {
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // p638us.VI3TfJlk
        public Gyx10a eszJ2B0a(Gyx10a gyx10a) {
            XR9Xco xR9Xco = gyx10a instanceof XR9Xco ? (XR9Xco) gyx10a : null;
            if (xR9Xco != null && xR9Xco.aXYSYCVY() == this.eszJ2B0a) {
                xR9Xco.q1ORKN(0);
                return xR9Xco;
            }
            XR9Xco xR9Xco2 = new XR9Xco();
            xR9Xco2.q1ORKN(0);
            xR9Xco2.rjljd6i(this.eszJ2B0a);
            if (xR9Xco != null) {
                xR9Xco2.zPJpxWz(xR9Xco.eLbhX59K());
                xR9Xco2.qLLw0g(xR9Xco.zDWsfFRp());
                xR9Xco2.uTIfLNK0(xR9Xco.osx7Pl0E());
                xR9Xco2.uYRSwDm(xR9Xco.dUI84());
            }
            return xR9Xco2;
        }
    }

    public static class RFQ3AA8 implements VI3TfJlk {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ JQAVH eLbhX59K;
        public final /* synthetic */ XR9Xco eszJ2B0a;

        public RFQ3AA8(XR9Xco xR9Xco, boolean z10, JQAVH jqavh) {
            this.eszJ2B0a = xR9Xco;
            this.aXYSYCVY = z10;
            this.eLbhX59K = jqavh;
        }

        private boolean aXYSYCVY(XR9Xco xR9Xco, int i10, int i11, boolean z10) {
            if (xR9Xco == null || xR9Xco.dUI84() < i10 || !eLbhX59K(xR9Xco.eLbhX59K(), i11)) {
                return false;
            }
            return !z10 || eLbhX59K(xR9Xco.zDWsfFRp(), i11);
        }

        private boolean eLbhX59K(HicDZW[] hicDZWArr, int i10) {
            return hicDZWArr != null && hicDZWArr.length >= i10;
        }

        @Override // p638us.VI3TfJlk
        public Gyx10a eszJ2B0a(Gyx10a gyx10a) {
            XR9Xco xR9Xco = gyx10a instanceof XR9Xco ? (XR9Xco) gyx10a : null;
            int iDUI84 = this.eszJ2B0a.dUI84();
            if (aXYSYCVY(xR9Xco, iDUI84, this.eszJ2B0a.eLbhX59K().length, this.aXYSYCVY)) {
                xR9Xco.eszJ2B0a();
                return xR9Xco;
            }
            XR9Xco xR9Xco2 = new XR9Xco();
            xR9Xco2.q1ORKN(this.eszJ2B0a.ivfTYNl());
            HicDZW hicDZWOsx7Pl0E = this.eszJ2B0a.osx7Pl0E();
            if (hicDZWOsx7Pl0E != null) {
                xR9Xco2.uTIfLNK0(this.eLbhX59K.eszJ2B0a(hicDZWOsx7Pl0E));
            }
            HicDZW[] hicDZWArrELbhX59K = this.eszJ2B0a.eLbhX59K();
            int length = hicDZWArrELbhX59K.length;
            HicDZW[] hicDZWArr = new HicDZW[length];
            for (int i10 = 0; i10 < hicDZWArrELbhX59K.length; i10++) {
                hicDZWArr[i10] = this.eLbhX59K.eszJ2B0a(hicDZWArrELbhX59K[i10]);
            }
            xR9Xco2.zPJpxWz(hicDZWArr);
            xR9Xco2.uYRSwDm(iDUI84);
            if (this.aXYSYCVY) {
                HicDZW[] hicDZWArr2 = new HicDZW[length];
                for (int i11 = 0; i11 < length; i11++) {
                    hicDZWArr2[i11] = hicDZWArr[i11].mK94T();
                }
                xR9Xco2.qLLw0g(hicDZWArr2);
            }
            return xR9Xco2;
        }
    }

    public static byte[] dUI84(int i10, BigInteger bigInteger) {
        if (i10 == 2) {
            return osx7Pl0E(bigInteger);
        }
        if (i10 < 2 || i10 > 8) {
            throw new IllegalArgumentException("'width' must be in the range [2, 8]");
        }
        if (bigInteger.signum() == 0) {
            return aXYSYCVY;
        }
        int iBitLength = bigInteger.bitLength() + 1;
        byte[] bArr = new byte[iBitLength];
        int i11 = 1 << i10;
        int i12 = i11 - 1;
        int i13 = i11 >>> 1;
        int i14 = 0;
        int i15 = 0;
        boolean z10 = false;
        while (i14 <= bigInteger.bitLength()) {
            if (bigInteger.testBit(i14) == z10) {
                i14++;
            } else {
                bigInteger = bigInteger.shiftRight(i14);
                int iIntValue = bigInteger.intValue() & i12;
                if (z10) {
                    iIntValue++;
                }
                z10 = (iIntValue & i13) != 0;
                if (z10) {
                    iIntValue -= i11;
                }
                if (i15 > 0) {
                    i14--;
                }
                int i16 = i15 + i14;
                bArr[i16] = (byte) iIntValue;
                i15 = i16 + 1;
                i14 = i10;
            }
        }
        return iBitLength > i15 ? yxejkub(bArr, i15) : bArr;
    }

    public static void eLbhX59K(HicDZW hicDZW) {
        N1vNRFSd n1vNRFSdRjljd6i = hicDZW.rjljd6i();
        if (n1vNRFSdRjljd6i == null) {
            return;
        }
        BigInteger bigIntegerEImdmIyv = n1vNRFSdRjljd6i.eImdmIyv();
        n1vNRFSdRjljd6i.jdF33N(hicDZW, "bc_wnaf", new MY3jR(Math.min(16, rjljd6i(bigIntegerEImdmIyv == null ? n1vNRFSdRjljd6i.n84TFkA9() + 1 : bigIntegerEImdmIyv.bitLength()) + 3)));
    }

    public static int[] ivfTYNl(int i10, BigInteger bigInteger) {
        if (i10 == 2) {
            return zDWsfFRp(bigInteger);
        }
        if (i10 < 2 || i10 > 16) {
            throw new IllegalArgumentException("'width' must be in the range [2, 16]");
        }
        if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        }
        if (bigInteger.signum() == 0) {
            return eLbhX59K;
        }
        int iBitLength = (bigInteger.bitLength() / i10) + 1;
        int[] iArr = new int[iBitLength];
        int i11 = 1 << i10;
        int i12 = i11 - 1;
        int i13 = i11 >>> 1;
        int i14 = 0;
        int i15 = 0;
        boolean z10 = false;
        while (i14 <= bigInteger.bitLength()) {
            if (bigInteger.testBit(i14) == z10) {
                i14++;
            } else {
                bigInteger = bigInteger.shiftRight(i14);
                int iIntValue = bigInteger.intValue() & i12;
                if (z10) {
                    iIntValue++;
                }
                z10 = (iIntValue & i13) != 0;
                if (z10) {
                    iIntValue -= i11;
                }
                if (i15 > 0) {
                    i14--;
                }
                iArr[i15] = i14 | (iIntValue << 16);
                i14 = i10;
                i15++;
            }
        }
        return iBitLength > i15 ? mTWLV(iArr, i15) : iArr;
    }

    public static int[] mTWLV(int[] iArr, int i10) {
        int[] iArr2 = new int[i10];
        System.arraycopy(iArr, 0, iArr2, 0, i10);
        return iArr2;
    }

    public static int oZ7qYn(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return 0;
        }
        return bigInteger.shiftLeft(1).add(bigInteger).xor(bigInteger).bitCount();
    }

    public static byte[] osx7Pl0E(BigInteger bigInteger) {
        if (bigInteger.signum() == 0) {
            return aXYSYCVY;
        }
        BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
        int iBitLength = bigIntegerAdd.bitLength();
        int i10 = iBitLength - 1;
        byte[] bArr = new byte[i10];
        BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
        int i11 = 1;
        while (i11 < i10) {
            if (bigIntegerXor.testBit(i11)) {
                bArr[i11 - 1] = (byte) (bigInteger.testBit(i11) ? -1 : 1);
                i11++;
            }
            i11++;
        }
        bArr[iBitLength - 2] = 1;
        return bArr;
    }

    public static XR9Xco q1ORKN(HicDZW hicDZW, int i10, boolean z10) {
        N1vNRFSd n1vNRFSdRjljd6i = hicDZW.rjljd6i();
        return (XR9Xco) n1vNRFSdRjljd6i.jdF33N(hicDZW, "bc_wnaf", new AAnYcst(i10, z10, hicDZW, n1vNRFSdRjljd6i));
    }

    public static int qLLw0g(int i10, int[] iArr, int i11) {
        int i12 = 0;
        while (i12 < iArr.length && i10 >= iArr[i12]) {
            i12++;
        }
        return Math.max(2, Math.min(i11, i12 + 2));
    }

    public static int rjljd6i(int i10) {
        return qLLw0g(i10, eszJ2B0a, 16);
    }

    public static XR9Xco uTIfLNK0(HicDZW hicDZW, JQAVH jqavh, XR9Xco xR9Xco, boolean z10) {
        return (XR9Xco) hicDZW.rjljd6i().jdF33N(hicDZW, "bc_wnaf", new RFQ3AA8(xR9Xco, z10, jqavh));
    }

    public static HicDZW[] uYRSwDm(HicDZW[] hicDZWArr, int i10) {
        HicDZW[] hicDZWArr2 = new HicDZW[i10];
        System.arraycopy(hicDZWArr, 0, hicDZWArr2, 0, hicDZWArr.length);
        return hicDZWArr2;
    }

    public static byte[] yxejkub(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return bArr2;
    }

    public static int[] zDWsfFRp(BigInteger bigInteger) {
        if ((bigInteger.bitLength() >>> 16) != 0) {
            throw new IllegalArgumentException("'k' must have bitlength < 2^16");
        }
        if (bigInteger.signum() == 0) {
            return eLbhX59K;
        }
        BigInteger bigIntegerAdd = bigInteger.shiftLeft(1).add(bigInteger);
        int iBitLength = bigIntegerAdd.bitLength();
        int i10 = iBitLength >> 1;
        int[] iArr = new int[i10];
        BigInteger bigIntegerXor = bigIntegerAdd.xor(bigInteger);
        int i11 = iBitLength - 1;
        int i12 = 0;
        int i13 = 1;
        int i14 = 0;
        while (i13 < i11) {
            if (bigIntegerXor.testBit(i13)) {
                iArr[i12] = i14 | ((bigInteger.testBit(i13) ? -1 : 1) << 16);
                i13++;
                i14 = 1;
                i12++;
            } else {
                i14++;
            }
            i13++;
        }
        int i15 = i12 + 1;
        iArr[i12] = 65536 | i14;
        return i10 > i15 ? mTWLV(iArr, i15) : iArr;
    }

    public static int zPJpxWz(int i10, int i11) {
        return qLLw0g(i10, eszJ2B0a, i11);
    }
}
