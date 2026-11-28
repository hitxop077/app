package p638us;

import java.math.BigInteger;
import java.util.Random;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public abstract class XbU7b implements p638us.LNd998w {

    public static abstract class AAnYcst extends XbU7b {
    }

    public static class LNd998w extends AAnYcst {
        public BigInteger dUI84;
        public BigInteger oZ7qYn;
        public BigInteger rjljd6i;

        public LNd998w(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            this.dUI84 = bigInteger;
            this.oZ7qYn = bigInteger2;
            this.rjljd6i = bigInteger3;
        }

        public static BigInteger n84TFkA9(BigInteger bigInteger) {
            int iBitLength = bigInteger.bitLength();
            if (iBitLength < 96 || bigInteger.shiftRight(iBitLength - 64).longValue() != -1) {
                return null;
            }
            return p638us.LNd998w.aXYSYCVY.shiftLeft(iBitLength).subtract(bigInteger);
        }

        @Override // p638us.XbU7b
        public XbU7b aXYSYCVY() {
            BigInteger bigIntegerAdd = this.rjljd6i.add(p638us.LNd998w.aXYSYCVY);
            if (bigIntegerAdd.compareTo(this.dUI84) == 0) {
                bigIntegerAdd = p638us.LNd998w.eszJ2B0a;
            }
            return new LNd998w(this.dUI84, this.oZ7qYn, bigIntegerAdd);
        }

        public final XbU7b bsO5Vo(XbU7b xbU7b) {
            if (xbU7b.yxejkub().equals(this)) {
                return xbU7b;
            }
            return null;
        }

        public BigInteger c1pvtY(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerAdd = bigInteger.add(bigInteger2);
            return bigIntegerAdd.compareTo(this.dUI84) >= 0 ? bigIntegerAdd.subtract(this.dUI84) : bigIntegerAdd;
        }

        @Override // p638us.XbU7b
        public XbU7b dUI84() {
            return new LNd998w(this.dUI84, this.oZ7qYn, eTQUrp(this.rjljd6i));
        }

        public BigInteger eImdmIyv(BigInteger bigInteger) {
            BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(1);
            return bigIntegerShiftLeft.compareTo(this.dUI84) >= 0 ? bigIntegerShiftLeft.subtract(this.dUI84) : bigIntegerShiftLeft;
        }

        public BigInteger eTQUrp(BigInteger bigInteger) {
            return wt.AAnYcst.uTIfLNK0(this.dUI84, bigInteger);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return this.dUI84.equals(lNd998w.dUI84) && this.rjljd6i.equals(lNd998w.rjljd6i);
        }

        @Override // p638us.XbU7b
        public XbU7b eszJ2B0a(XbU7b xbU7b) {
            return new LNd998w(this.dUI84, this.oZ7qYn, c1pvtY(this.rjljd6i, xbU7b.oyaOvpOs()));
        }

        public int hashCode() {
            return this.dUI84.hashCode() ^ this.rjljd6i.hashCode();
        }

        @Override // p638us.XbU7b
        public XbU7b jAM6dcNA(XbU7b xbU7b) {
            return new LNd998w(this.dUI84, this.oZ7qYn, jdF33N(this.rjljd6i, xbU7b.oyaOvpOs()));
        }

        public BigInteger jdF33N(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger2);
            return bigIntegerSubtract.signum() < 0 ? bigIntegerSubtract.add(this.dUI84) : bigIntegerSubtract;
        }

        public BigInteger mK94T(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.dUI84.subtract(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        @Override // p638us.XbU7b
        public XbU7b mTWLV(XbU7b xbU7b, XbU7b xbU7b2) {
            BigInteger bigInteger = this.rjljd6i;
            BigInteger bigIntegerOyaOvpOs = xbU7b.oyaOvpOs();
            BigInteger bigIntegerOyaOvpOs2 = xbU7b2.oyaOvpOs();
            return new LNd998w(this.dUI84, this.oZ7qYn, wtGiK9b(bigInteger.multiply(bigInteger).add(bigIntegerOyaOvpOs.multiply(bigIntegerOyaOvpOs2))));
        }

        public BigInteger nyeBEo(BigInteger bigInteger, BigInteger bigInteger2) {
            return wtGiK9b(bigInteger.multiply(bigInteger2));
        }

        @Override // p638us.XbU7b
        public int osx7Pl0E() {
            return this.dUI84.bitLength();
        }

        @Override // p638us.XbU7b
        public BigInteger oyaOvpOs() {
            return this.rjljd6i;
        }

        @Override // p638us.XbU7b
        public XbU7b q1ORKN(XbU7b xbU7b, XbU7b xbU7b2, XbU7b xbU7b3) {
            BigInteger bigInteger = this.rjljd6i;
            BigInteger bigIntegerOyaOvpOs = xbU7b.oyaOvpOs();
            BigInteger bigIntegerOyaOvpOs2 = xbU7b2.oyaOvpOs();
            BigInteger bigIntegerOyaOvpOs3 = xbU7b3.oyaOvpOs();
            return new LNd998w(this.dUI84, this.oZ7qYn, wtGiK9b(bigInteger.multiply(bigIntegerOyaOvpOs).add(bigIntegerOyaOvpOs2.multiply(bigIntegerOyaOvpOs3))));
        }

        @Override // p638us.XbU7b
        public XbU7b qLLw0g(XbU7b xbU7b, XbU7b xbU7b2, XbU7b xbU7b3) {
            BigInteger bigInteger = this.rjljd6i;
            BigInteger bigIntegerOyaOvpOs = xbU7b.oyaOvpOs();
            BigInteger bigIntegerOyaOvpOs2 = xbU7b2.oyaOvpOs();
            BigInteger bigIntegerOyaOvpOs3 = xbU7b3.oyaOvpOs();
            return new LNd998w(this.dUI84, this.oZ7qYn, wtGiK9b(bigInteger.multiply(bigIntegerOyaOvpOs).subtract(bigIntegerOyaOvpOs2.multiply(bigIntegerOyaOvpOs3))));
        }

        public final BigInteger[] sMxPLer(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            int iBitLength = bigInteger3.bitLength();
            int lowestSetBit = bigInteger3.getLowestSetBit();
            BigInteger bigIntegerNyeBEo = p638us.LNd998w.aXYSYCVY;
            BigInteger bigIntegerWtGiK9b = bigInteger;
            BigInteger bigIntegerNyeBEo2 = bigIntegerNyeBEo;
            BigInteger bigIntegerWtGiK9b2 = p638us.LNd998w.eLbhX59K;
            BigInteger bigIntegerNyeBEo3 = bigIntegerNyeBEo2;
            for (int i10 = iBitLength - 1; i10 >= lowestSetBit + 1; i10--) {
                bigIntegerNyeBEo = nyeBEo(bigIntegerNyeBEo, bigIntegerNyeBEo3);
                if (bigInteger3.testBit(i10)) {
                    bigIntegerNyeBEo3 = nyeBEo(bigIntegerNyeBEo, bigInteger2);
                    bigIntegerNyeBEo2 = nyeBEo(bigIntegerNyeBEo2, bigIntegerWtGiK9b);
                    bigIntegerWtGiK9b2 = wtGiK9b(bigIntegerWtGiK9b.multiply(bigIntegerWtGiK9b2).subtract(bigInteger.multiply(bigIntegerNyeBEo)));
                    bigIntegerWtGiK9b = wtGiK9b(bigIntegerWtGiK9b.multiply(bigIntegerWtGiK9b).subtract(bigIntegerNyeBEo3.shiftLeft(1)));
                } else {
                    BigInteger bigIntegerWtGiK9b3 = wtGiK9b(bigIntegerNyeBEo2.multiply(bigIntegerWtGiK9b2).subtract(bigIntegerNyeBEo));
                    BigInteger bigIntegerWtGiK9b4 = wtGiK9b(bigIntegerWtGiK9b.multiply(bigIntegerWtGiK9b2).subtract(bigInteger.multiply(bigIntegerNyeBEo)));
                    bigIntegerWtGiK9b2 = wtGiK9b(bigIntegerWtGiK9b2.multiply(bigIntegerWtGiK9b2).subtract(bigIntegerNyeBEo.shiftLeft(1)));
                    bigIntegerWtGiK9b = bigIntegerWtGiK9b4;
                    bigIntegerNyeBEo2 = bigIntegerWtGiK9b3;
                    bigIntegerNyeBEo3 = bigIntegerNyeBEo;
                }
            }
            BigInteger bigIntegerNyeBEo4 = nyeBEo(bigIntegerNyeBEo, bigIntegerNyeBEo3);
            BigInteger bigIntegerNyeBEo5 = nyeBEo(bigIntegerNyeBEo4, bigInteger2);
            BigInteger bigIntegerWtGiK9b5 = wtGiK9b(bigIntegerNyeBEo2.multiply(bigIntegerWtGiK9b2).subtract(bigIntegerNyeBEo4));
            BigInteger bigIntegerWtGiK9b6 = wtGiK9b(bigIntegerWtGiK9b.multiply(bigIntegerWtGiK9b2).subtract(bigInteger.multiply(bigIntegerNyeBEo4)));
            BigInteger bigIntegerNyeBEo6 = nyeBEo(bigIntegerNyeBEo4, bigIntegerNyeBEo5);
            for (int i11 = 1; i11 <= lowestSetBit; i11++) {
                bigIntegerWtGiK9b5 = nyeBEo(bigIntegerWtGiK9b5, bigIntegerWtGiK9b6);
                bigIntegerWtGiK9b6 = wtGiK9b(bigIntegerWtGiK9b6.multiply(bigIntegerWtGiK9b6).subtract(bigIntegerNyeBEo6.shiftLeft(1)));
                bigIntegerNyeBEo6 = nyeBEo(bigIntegerNyeBEo6, bigIntegerNyeBEo6);
            }
            return new BigInteger[]{bigIntegerWtGiK9b5, bigIntegerWtGiK9b6};
        }

        @Override // p638us.XbU7b
        public XbU7b uTIfLNK0() {
            if (this.rjljd6i.signum() == 0) {
                return this;
            }
            BigInteger bigInteger = this.dUI84;
            return new LNd998w(bigInteger, this.oZ7qYn, bigInteger.subtract(this.rjljd6i));
        }

        @Override // p638us.XbU7b
        public XbU7b uYRSwDm() {
            if (rjljd6i() || oZ7qYn()) {
                return this;
            }
            if (!this.dUI84.testBit(0)) {
                throw new RuntimeException("not done yet");
            }
            if (this.dUI84.testBit(1)) {
                BigInteger bigIntegerAdd = this.dUI84.shiftRight(2).add(p638us.LNd998w.aXYSYCVY);
                BigInteger bigInteger = this.dUI84;
                return bsO5Vo(new LNd998w(bigInteger, this.oZ7qYn, this.rjljd6i.modPow(bigIntegerAdd, bigInteger)));
            }
            if (this.dUI84.testBit(2)) {
                BigInteger bigIntegerModPow = this.rjljd6i.modPow(this.dUI84.shiftRight(3), this.dUI84);
                BigInteger bigIntegerNyeBEo = nyeBEo(bigIntegerModPow, this.rjljd6i);
                if (nyeBEo(bigIntegerNyeBEo, bigIntegerModPow).equals(p638us.LNd998w.aXYSYCVY)) {
                    return bsO5Vo(new LNd998w(this.dUI84, this.oZ7qYn, bigIntegerNyeBEo));
                }
                return bsO5Vo(new LNd998w(this.dUI84, this.oZ7qYn, nyeBEo(bigIntegerNyeBEo, p638us.LNd998w.eLbhX59K.modPow(this.dUI84.shiftRight(2), this.dUI84))));
            }
            BigInteger bigIntegerShiftRight = this.dUI84.shiftRight(1);
            BigInteger bigIntegerModPow2 = this.rjljd6i.modPow(bigIntegerShiftRight, this.dUI84);
            BigInteger bigInteger2 = p638us.LNd998w.aXYSYCVY;
            if (!bigIntegerModPow2.equals(bigInteger2)) {
                return null;
            }
            BigInteger bigInteger3 = this.rjljd6i;
            BigInteger bigIntegerEImdmIyv = eImdmIyv(eImdmIyv(bigInteger3));
            BigInteger bigIntegerAdd2 = bigIntegerShiftRight.add(bigInteger2);
            BigInteger bigIntegerSubtract = this.dUI84.subtract(bigInteger2);
            Random random = new Random();
            while (true) {
                BigInteger bigInteger4 = new BigInteger(this.dUI84.bitLength(), random);
                if (bigInteger4.compareTo(this.dUI84) < 0 && wtGiK9b(bigInteger4.multiply(bigInteger4).subtract(bigIntegerEImdmIyv)).modPow(bigIntegerShiftRight, this.dUI84).equals(bigIntegerSubtract)) {
                    BigInteger[] bigIntegerArrSMxPLer = sMxPLer(bigInteger4, bigInteger3, bigIntegerAdd2);
                    BigInteger bigInteger5 = bigIntegerArrSMxPLer[0];
                    BigInteger bigInteger6 = bigIntegerArrSMxPLer[1];
                    if (nyeBEo(bigInteger6, bigInteger6).equals(bigIntegerEImdmIyv)) {
                        return new LNd998w(this.dUI84, this.oZ7qYn, mK94T(bigInteger6));
                    }
                    if (!bigInteger5.equals(p638us.LNd998w.aXYSYCVY) && !bigInteger5.equals(bigIntegerSubtract)) {
                        return null;
                    }
                }
            }
        }

        public BigInteger wtGiK9b(BigInteger bigInteger) {
            if (this.oZ7qYn == null) {
                return bigInteger.mod(this.dUI84);
            }
            boolean z10 = bigInteger.signum() < 0;
            if (z10) {
                bigInteger = bigInteger.abs();
            }
            int iBitLength = this.dUI84.bitLength();
            boolean zEquals = this.oZ7qYn.equals(p638us.LNd998w.aXYSYCVY);
            while (bigInteger.bitLength() > iBitLength + 1) {
                BigInteger bigIntegerShiftRight = bigInteger.shiftRight(iBitLength);
                BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(iBitLength));
                if (!zEquals) {
                    bigIntegerShiftRight = bigIntegerShiftRight.multiply(this.oZ7qYn);
                }
                bigInteger = bigIntegerShiftRight.add(bigIntegerSubtract);
            }
            while (bigInteger.compareTo(this.dUI84) >= 0) {
                bigInteger = bigInteger.subtract(this.dUI84);
            }
            return (!z10 || bigInteger.signum() == 0) ? bigInteger : this.dUI84.subtract(bigInteger);
        }

        @Override // p638us.XbU7b
        public XbU7b yxejkub() {
            BigInteger bigInteger = this.dUI84;
            BigInteger bigInteger2 = this.oZ7qYn;
            BigInteger bigInteger3 = this.rjljd6i;
            return new LNd998w(bigInteger, bigInteger2, nyeBEo(bigInteger3, bigInteger3));
        }

        @Override // p638us.XbU7b
        public XbU7b zDWsfFRp(XbU7b xbU7b) {
            return new LNd998w(this.dUI84, this.oZ7qYn, nyeBEo(this.rjljd6i, eTQUrp(xbU7b.oyaOvpOs())));
        }

        @Override // p638us.XbU7b
        public XbU7b zPJpxWz(XbU7b xbU7b) {
            return new LNd998w(this.dUI84, this.oZ7qYn, nyeBEo(this.rjljd6i, xbU7b.oyaOvpOs()));
        }
    }

    public static abstract class MY3jR extends XbU7b {
        public boolean bsO5Vo() {
            return false;
        }

        public XbU7b n84TFkA9() {
            int iOsx7Pl0E = osx7Pl0E();
            if ((iOsx7Pl0E & 1) == 0) {
                throw new IllegalStateException("Half-trace only defined for odd m");
            }
            int i10 = (iOsx7Pl0E + 1) >>> 1;
            int iEszJ2B0a = 31 - HicDZW.eszJ2B0a(i10);
            XbU7b xbU7bEszJ2B0a = this;
            int i11 = 1;
            while (iEszJ2B0a > 0) {
                xbU7bEszJ2B0a = xbU7bEszJ2B0a.rJCQt16(i11 << 1).eszJ2B0a(xbU7bEszJ2B0a);
                iEszJ2B0a--;
                i11 = i10 >>> iEszJ2B0a;
                if ((i11 & 1) != 0) {
                    xbU7bEszJ2B0a = xbU7bEszJ2B0a.rJCQt16(2).eszJ2B0a(this);
                }
            }
            return xbU7bEszJ2B0a;
        }

        public int sMxPLer() {
            int iOsx7Pl0E = osx7Pl0E();
            int iEszJ2B0a = 31 - HicDZW.eszJ2B0a(iOsx7Pl0E);
            XbU7b xbU7bEszJ2B0a = this;
            int i10 = 1;
            while (iEszJ2B0a > 0) {
                xbU7bEszJ2B0a = xbU7bEszJ2B0a.rJCQt16(i10).eszJ2B0a(xbU7bEszJ2B0a);
                iEszJ2B0a--;
                i10 = iOsx7Pl0E >>> iEszJ2B0a;
                if ((i10 & 1) != 0) {
                    xbU7bEszJ2B0a = xbU7bEszJ2B0a.yxejkub().eszJ2B0a(this);
                }
            }
            if (xbU7bEszJ2B0a.rjljd6i()) {
                return 0;
            }
            if (xbU7bEszJ2B0a.oZ7qYn()) {
                return 1;
            }
            throw new IllegalStateException("Internal error in trace calculation");
        }
    }

    public abstract XbU7b aXYSYCVY();

    public abstract XbU7b dUI84();

    public int eLbhX59K() {
        return oyaOvpOs().bitLength();
    }

    public abstract XbU7b eszJ2B0a(XbU7b xbU7b);

    public byte[] ivfTYNl() {
        return wt.AAnYcst.aXYSYCVY((osx7Pl0E() + 7) / 8, oyaOvpOs());
    }

    public abstract XbU7b jAM6dcNA(XbU7b xbU7b);

    public XbU7b mTWLV(XbU7b xbU7b, XbU7b xbU7b2) {
        return yxejkub().eszJ2B0a(xbU7b.zPJpxWz(xbU7b2));
    }

    public boolean oZ7qYn() {
        return eLbhX59K() == 1;
    }

    public abstract int osx7Pl0E();

    public abstract BigInteger oyaOvpOs();

    public XbU7b q1ORKN(XbU7b xbU7b, XbU7b xbU7b2, XbU7b xbU7b3) {
        return zPJpxWz(xbU7b).eszJ2B0a(xbU7b2.zPJpxWz(xbU7b3));
    }

    public XbU7b qLLw0g(XbU7b xbU7b, XbU7b xbU7b2, XbU7b xbU7b3) {
        return zPJpxWz(xbU7b).jAM6dcNA(xbU7b2.zPJpxWz(xbU7b3));
    }

    public XbU7b rJCQt16(int i10) {
        XbU7b xbU7bYxejkub = this;
        for (int i11 = 0; i11 < i10; i11++) {
            xbU7bYxejkub = xbU7bYxejkub.yxejkub();
        }
        return xbU7bYxejkub;
    }

    public boolean rjljd6i() {
        return oyaOvpOs().signum() == 0;
    }

    public boolean rtsRj() {
        return oyaOvpOs().testBit(0);
    }

    public String toString() {
        return oyaOvpOs().toString(16);
    }

    public abstract XbU7b uTIfLNK0();

    public abstract XbU7b uYRSwDm();

    public abstract XbU7b yxejkub();

    public abstract XbU7b zDWsfFRp(XbU7b xbU7b);

    public abstract XbU7b zPJpxWz(XbU7b xbU7b);

    public static class RFQ3AA8 extends MY3jR {
        public int dUI84;
        public int oZ7qYn;
        public int[] rjljd6i;
        public U080F zPJpxWz;

        public RFQ3AA8(int i10, int[] iArr, U080F u080f) {
            this.oZ7qYn = i10;
            this.dUI84 = iArr.length == 1 ? 2 : 3;
            this.rjljd6i = iArr;
            this.zPJpxWz = u080f;
        }

        @Override // p638us.XbU7b
        public XbU7b aXYSYCVY() {
            return new RFQ3AA8(this.oZ7qYn, this.rjljd6i, this.zPJpxWz.zDWsfFRp());
        }

        @Override // p638us.XbU7b
        public XbU7b dUI84() {
            int i10 = this.oZ7qYn;
            int[] iArr = this.rjljd6i;
            return new RFQ3AA8(i10, iArr, this.zPJpxWz.eImdmIyv(i10, iArr));
        }

        @Override // p638us.XbU7b
        public int eLbhX59K() {
            return this.zPJpxWz.uYRSwDm();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return this.oZ7qYn == rfq3aa8.oZ7qYn && this.dUI84 == rfq3aa8.dUI84 && wt.MY3jR.ivfTYNl(this.rjljd6i, rfq3aa8.rjljd6i) && this.zPJpxWz.equals(rfq3aa8.zPJpxWz);
        }

        @Override // p638us.XbU7b
        public XbU7b eszJ2B0a(XbU7b xbU7b) {
            U080F u080f = (U080F) this.zPJpxWz.clone();
            u080f.osx7Pl0E(((RFQ3AA8) xbU7b).zPJpxWz, 0);
            return new RFQ3AA8(this.oZ7qYn, this.rjljd6i, u080f);
        }

        public int hashCode() {
            return (this.zPJpxWz.hashCode() ^ this.oZ7qYn) ^ wt.MY3jR.d3penA(this.rjljd6i);
        }

        @Override // p638us.XbU7b
        public XbU7b jAM6dcNA(XbU7b xbU7b) {
            return eszJ2B0a(xbU7b);
        }

        @Override // p638us.XbU7b
        public XbU7b mTWLV(XbU7b xbU7b, XbU7b xbU7b2) {
            U080F u080f = this.zPJpxWz;
            U080F u080f2 = ((RFQ3AA8) xbU7b).zPJpxWz;
            U080F u080f3 = ((RFQ3AA8) xbU7b2).zPJpxWz;
            U080F u080fSVizei = u080f.sVizei(this.oZ7qYn, this.rjljd6i);
            U080F u080fWtGiK9b = u080f2.wtGiK9b(u080f3, this.oZ7qYn, this.rjljd6i);
            if (u080fSVizei == u080f) {
                u080fSVizei = (U080F) u080fSVizei.clone();
            }
            u080fSVizei.osx7Pl0E(u080fWtGiK9b, 0);
            u080fSVizei.gA0EO(this.oZ7qYn, this.rjljd6i);
            return new RFQ3AA8(this.oZ7qYn, this.rjljd6i, u080fSVizei);
        }

        @Override // p638us.XbU7b
        public boolean oZ7qYn() {
            return this.zPJpxWz.sMxPLer();
        }

        @Override // p638us.XbU7b
        public int osx7Pl0E() {
            return this.oZ7qYn;
        }

        @Override // p638us.XbU7b
        public BigInteger oyaOvpOs() {
            return this.zPJpxWz.yiLiUsMh();
        }

        @Override // p638us.XbU7b
        public XbU7b q1ORKN(XbU7b xbU7b, XbU7b xbU7b2, XbU7b xbU7b3) {
            U080F u080f = this.zPJpxWz;
            U080F u080f2 = ((RFQ3AA8) xbU7b).zPJpxWz;
            U080F u080f3 = ((RFQ3AA8) xbU7b2).zPJpxWz;
            U080F u080f4 = ((RFQ3AA8) xbU7b3).zPJpxWz;
            U080F u080fWtGiK9b = u080f.wtGiK9b(u080f2, this.oZ7qYn, this.rjljd6i);
            U080F u080fWtGiK9b2 = u080f3.wtGiK9b(u080f4, this.oZ7qYn, this.rjljd6i);
            if (u080fWtGiK9b == u080f || u080fWtGiK9b == u080f2) {
                u080fWtGiK9b = (U080F) u080fWtGiK9b.clone();
            }
            u080fWtGiK9b.osx7Pl0E(u080fWtGiK9b2, 0);
            u080fWtGiK9b.gA0EO(this.oZ7qYn, this.rjljd6i);
            return new RFQ3AA8(this.oZ7qYn, this.rjljd6i, u080fWtGiK9b);
        }

        @Override // p638us.XbU7b
        public XbU7b qLLw0g(XbU7b xbU7b, XbU7b xbU7b2, XbU7b xbU7b3) {
            return q1ORKN(xbU7b, xbU7b2, xbU7b3);
        }

        @Override // p638us.XbU7b
        public XbU7b rJCQt16(int i10) {
            if (i10 < 1) {
                return this;
            }
            int i11 = this.oZ7qYn;
            int[] iArr = this.rjljd6i;
            return new RFQ3AA8(i11, iArr, this.zPJpxWz.nyeBEo(i10, i11, iArr));
        }

        @Override // p638us.XbU7b
        public boolean rjljd6i() {
            return this.zPJpxWz.c1pvtY();
        }

        @Override // p638us.XbU7b
        public boolean rtsRj() {
            return this.zPJpxWz.hOK23P5();
        }

        @Override // p638us.XbU7b
        public XbU7b uYRSwDm() {
            return (this.zPJpxWz.c1pvtY() || this.zPJpxWz.sMxPLer()) ? this : rJCQt16(this.oZ7qYn - 1);
        }

        @Override // p638us.XbU7b
        public XbU7b yxejkub() {
            int i10 = this.oZ7qYn;
            int[] iArr = this.rjljd6i;
            return new RFQ3AA8(i10, iArr, this.zPJpxWz.eTQUrp(i10, iArr));
        }

        @Override // p638us.XbU7b
        public XbU7b zDWsfFRp(XbU7b xbU7b) {
            return zPJpxWz(xbU7b.dUI84());
        }

        @Override // p638us.XbU7b
        public XbU7b zPJpxWz(XbU7b xbU7b) {
            int i10 = this.oZ7qYn;
            int[] iArr = this.rjljd6i;
            return new RFQ3AA8(i10, iArr, this.zPJpxWz.mK94T(((RFQ3AA8) xbU7b).zPJpxWz, i10, iArr));
        }

        @Override // p638us.XbU7b
        public XbU7b uTIfLNK0() {
            return this;
        }
    }
}
