package p726xs;

import Cs.LNd998w;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF"));
    public int[] dUI84;

    public RFQ3AA8(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP128R1FieldElement");
        }
        this.dUI84 = AAnYcst.zDWsfFRp(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrOsx7Pl0E = LNd998w.osx7Pl0E();
        AAnYcst.aXYSYCVY(this.dUI84, iArrOsx7Pl0E);
        return new RFQ3AA8(iArrOsx7Pl0E);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrOsx7Pl0E = LNd998w.osx7Pl0E();
        AAnYcst.ivfTYNl(this.dUI84, iArrOsx7Pl0E);
        return new RFQ3AA8(iArrOsx7Pl0E);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RFQ3AA8) {
            return LNd998w.zPJpxWz(this.dUI84, ((RFQ3AA8) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrOsx7Pl0E = LNd998w.osx7Pl0E();
        AAnYcst.eszJ2B0a(this.dUI84, ((RFQ3AA8) xbU7b).dUI84, iArrOsx7Pl0E);
        return new RFQ3AA8(iArrOsx7Pl0E);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 4);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrOsx7Pl0E = LNd998w.osx7Pl0E();
        AAnYcst.rJCQt16(this.dUI84, ((RFQ3AA8) xbU7b).dUI84, iArrOsx7Pl0E);
        return new RFQ3AA8(iArrOsx7Pl0E);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return LNd998w.yxejkub(this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return oZ7qYn.bitLength();
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return LNd998w.c1pvtY(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return LNd998w.rJCQt16(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return LNd998w.uTIfLNK0(this.dUI84, 0) == 1;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        int[] iArrOsx7Pl0E = LNd998w.osx7Pl0E();
        AAnYcst.rjljd6i(this.dUI84, iArrOsx7Pl0E);
        return new RFQ3AA8(iArrOsx7Pl0E);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (LNd998w.rJCQt16(iArr) || LNd998w.yxejkub(iArr)) {
            return this;
        }
        int[] iArrOsx7Pl0E = LNd998w.osx7Pl0E();
        AAnYcst.uYRSwDm(iArr, iArrOsx7Pl0E);
        AAnYcst.dUI84(iArrOsx7Pl0E, iArr, iArrOsx7Pl0E);
        int[] iArrOsx7Pl0E2 = LNd998w.osx7Pl0E();
        AAnYcst.yxejkub(iArrOsx7Pl0E, 2, iArrOsx7Pl0E2);
        AAnYcst.dUI84(iArrOsx7Pl0E2, iArrOsx7Pl0E, iArrOsx7Pl0E2);
        int[] iArrOsx7Pl0E3 = LNd998w.osx7Pl0E();
        AAnYcst.yxejkub(iArrOsx7Pl0E2, 4, iArrOsx7Pl0E3);
        AAnYcst.dUI84(iArrOsx7Pl0E3, iArrOsx7Pl0E2, iArrOsx7Pl0E3);
        AAnYcst.yxejkub(iArrOsx7Pl0E3, 2, iArrOsx7Pl0E2);
        AAnYcst.dUI84(iArrOsx7Pl0E2, iArrOsx7Pl0E, iArrOsx7Pl0E2);
        AAnYcst.yxejkub(iArrOsx7Pl0E2, 10, iArrOsx7Pl0E);
        AAnYcst.dUI84(iArrOsx7Pl0E, iArrOsx7Pl0E2, iArrOsx7Pl0E);
        AAnYcst.yxejkub(iArrOsx7Pl0E, 10, iArrOsx7Pl0E3);
        AAnYcst.dUI84(iArrOsx7Pl0E3, iArrOsx7Pl0E2, iArrOsx7Pl0E3);
        AAnYcst.uYRSwDm(iArrOsx7Pl0E3, iArrOsx7Pl0E2);
        AAnYcst.dUI84(iArrOsx7Pl0E2, iArr, iArrOsx7Pl0E2);
        AAnYcst.yxejkub(iArrOsx7Pl0E2, 95, iArrOsx7Pl0E2);
        AAnYcst.uYRSwDm(iArrOsx7Pl0E2, iArrOsx7Pl0E3);
        if (LNd998w.zPJpxWz(iArr, iArrOsx7Pl0E3)) {
            return new RFQ3AA8(iArrOsx7Pl0E2);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrOsx7Pl0E = LNd998w.osx7Pl0E();
        AAnYcst.uYRSwDm(this.dUI84, iArrOsx7Pl0E);
        return new RFQ3AA8(iArrOsx7Pl0E);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrOsx7Pl0E = LNd998w.osx7Pl0E();
        AAnYcst.ivfTYNl(((RFQ3AA8) xbU7b).dUI84, iArrOsx7Pl0E);
        AAnYcst.dUI84(iArrOsx7Pl0E, this.dUI84, iArrOsx7Pl0E);
        return new RFQ3AA8(iArrOsx7Pl0E);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrOsx7Pl0E = LNd998w.osx7Pl0E();
        AAnYcst.dUI84(this.dUI84, ((RFQ3AA8) xbU7b).dUI84, iArrOsx7Pl0E);
        return new RFQ3AA8(iArrOsx7Pl0E);
    }

    public RFQ3AA8(int[] iArr) {
        this.dUI84 = iArr;
    }
}
