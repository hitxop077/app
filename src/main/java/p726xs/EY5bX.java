package p726xs;

import Cs.GU39Hcg;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class EY5bX extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFC2F"));
    public int[] dUI84;

    public EY5bX(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256K1FieldElement");
        }
        this.dUI84 = ZKBAd.eLbhX59K(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        ZKBAd.aXYSYCVY(this.dUI84, iArrRjljd6i);
        return new EY5bX(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        ZKBAd.zDWsfFRp(this.dUI84, iArrRjljd6i);
        return new EY5bX(iArrRjljd6i);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EY5bX) {
            return GU39Hcg.uYRSwDm(this.dUI84, ((EY5bX) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        ZKBAd.eszJ2B0a(this.dUI84, ((EY5bX) xbU7b).dUI84, iArrRjljd6i);
        return new EY5bX(iArrRjljd6i);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 8);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        ZKBAd.rJCQt16(this.dUI84, ((EY5bX) xbU7b).dUI84, iArrRjljd6i);
        return new EY5bX(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return GU39Hcg.oyaOvpOs(this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return oZ7qYn.bitLength();
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return GU39Hcg.myMyVU(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return GU39Hcg.bsO5Vo(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return GU39Hcg.rJCQt16(this.dUI84, 0) == 1;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        ZKBAd.rjljd6i(this.dUI84, iArrRjljd6i);
        return new EY5bX(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (GU39Hcg.bsO5Vo(iArr) || GU39Hcg.oyaOvpOs(iArr)) {
            return this;
        }
        int[] iArrQLLw0g = GU39Hcg.qLLw0g();
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        ZKBAd.yxejkub(iArr, iArrRjljd6i, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i, iArr, iArrRjljd6i, iArrQLLw0g);
        int[] iArrRjljd6i2 = GU39Hcg.rjljd6i();
        ZKBAd.yxejkub(iArrRjljd6i, iArrRjljd6i2, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i2, iArr, iArrRjljd6i2, iArrQLLw0g);
        int[] iArrRjljd6i3 = GU39Hcg.rjljd6i();
        ZKBAd.mTWLV(iArrRjljd6i2, 3, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i3, iArrRjljd6i2, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.mTWLV(iArrRjljd6i3, 3, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i3, iArrRjljd6i2, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.mTWLV(iArrRjljd6i3, 2, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i3, iArrRjljd6i, iArrRjljd6i3, iArrQLLw0g);
        int[] iArrRjljd6i4 = GU39Hcg.rjljd6i();
        ZKBAd.mTWLV(iArrRjljd6i3, 11, iArrRjljd6i4, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i4, iArrRjljd6i3, iArrRjljd6i4, iArrQLLw0g);
        ZKBAd.mTWLV(iArrRjljd6i4, 22, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i3, iArrRjljd6i4, iArrRjljd6i3, iArrQLLw0g);
        int[] iArrRjljd6i5 = GU39Hcg.rjljd6i();
        ZKBAd.mTWLV(iArrRjljd6i3, 44, iArrRjljd6i5, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i5, iArrRjljd6i3, iArrRjljd6i5, iArrQLLw0g);
        int[] iArrRjljd6i6 = GU39Hcg.rjljd6i();
        ZKBAd.mTWLV(iArrRjljd6i5, 88, iArrRjljd6i6, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i6, iArrRjljd6i5, iArrRjljd6i6, iArrQLLw0g);
        ZKBAd.mTWLV(iArrRjljd6i6, 44, iArrRjljd6i5, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i5, iArrRjljd6i3, iArrRjljd6i5, iArrQLLw0g);
        ZKBAd.mTWLV(iArrRjljd6i5, 3, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i3, iArrRjljd6i2, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.mTWLV(iArrRjljd6i3, 23, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i3, iArrRjljd6i4, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.mTWLV(iArrRjljd6i3, 6, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.dUI84(iArrRjljd6i3, iArrRjljd6i, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.mTWLV(iArrRjljd6i3, 2, iArrRjljd6i3, iArrQLLw0g);
        ZKBAd.yxejkub(iArrRjljd6i3, iArrRjljd6i, iArrQLLw0g);
        if (GU39Hcg.uYRSwDm(iArr, iArrRjljd6i)) {
            return new EY5bX(iArrRjljd6i3);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        ZKBAd.uYRSwDm(this.dUI84, iArrRjljd6i);
        return new EY5bX(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        ZKBAd.zDWsfFRp(((EY5bX) xbU7b).dUI84, iArrRjljd6i);
        ZKBAd.osx7Pl0E(iArrRjljd6i, this.dUI84, iArrRjljd6i);
        return new EY5bX(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        ZKBAd.osx7Pl0E(this.dUI84, ((EY5bX) xbU7b).dUI84, iArrRjljd6i);
        return new EY5bX(iArrRjljd6i);
    }

    public EY5bX(int[] iArr) {
        this.dUI84 = iArr;
    }
}
