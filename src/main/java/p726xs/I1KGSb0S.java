package p726xs;

import Cs.GU39Hcg;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class I1KGSb0S extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFF00000001000000000000000000000000FFFFFFFFFFFFFFFFFFFFFFFF"));
    public int[] dUI84;

    public I1KGSb0S(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP256R1FieldElement");
        }
        this.dUI84 = RNKsLmd.zDWsfFRp(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        RNKsLmd.aXYSYCVY(this.dUI84, iArrRjljd6i);
        return new I1KGSb0S(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        RNKsLmd.ivfTYNl(this.dUI84, iArrRjljd6i);
        return new I1KGSb0S(iArrRjljd6i);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof I1KGSb0S) {
            return GU39Hcg.uYRSwDm(this.dUI84, ((I1KGSb0S) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        RNKsLmd.eszJ2B0a(this.dUI84, ((I1KGSb0S) xbU7b).dUI84, iArrRjljd6i);
        return new I1KGSb0S(iArrRjljd6i);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 8);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        RNKsLmd.rtsRj(this.dUI84, ((I1KGSb0S) xbU7b).dUI84, iArrRjljd6i);
        return new I1KGSb0S(iArrRjljd6i);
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
        RNKsLmd.zPJpxWz(this.dUI84, iArrRjljd6i);
        return new I1KGSb0S(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (GU39Hcg.bsO5Vo(iArr) || GU39Hcg.oyaOvpOs(iArr)) {
            return this;
        }
        int[] iArrQLLw0g = GU39Hcg.qLLw0g();
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        int[] iArrRjljd6i2 = GU39Hcg.rjljd6i();
        RNKsLmd.mTWLV(iArr, iArrRjljd6i, iArrQLLw0g);
        RNKsLmd.oZ7qYn(iArrRjljd6i, iArr, iArrRjljd6i, iArrQLLw0g);
        RNKsLmd.rJCQt16(iArrRjljd6i, 2, iArrRjljd6i2, iArrQLLw0g);
        RNKsLmd.oZ7qYn(iArrRjljd6i2, iArrRjljd6i, iArrRjljd6i2, iArrQLLw0g);
        RNKsLmd.rJCQt16(iArrRjljd6i2, 4, iArrRjljd6i, iArrQLLw0g);
        RNKsLmd.oZ7qYn(iArrRjljd6i, iArrRjljd6i2, iArrRjljd6i, iArrQLLw0g);
        RNKsLmd.rJCQt16(iArrRjljd6i, 8, iArrRjljd6i2, iArrQLLw0g);
        RNKsLmd.oZ7qYn(iArrRjljd6i2, iArrRjljd6i, iArrRjljd6i2, iArrQLLw0g);
        RNKsLmd.rJCQt16(iArrRjljd6i2, 16, iArrRjljd6i, iArrQLLw0g);
        RNKsLmd.oZ7qYn(iArrRjljd6i, iArrRjljd6i2, iArrRjljd6i, iArrQLLw0g);
        RNKsLmd.rJCQt16(iArrRjljd6i, 32, iArrRjljd6i, iArrQLLw0g);
        RNKsLmd.oZ7qYn(iArrRjljd6i, iArr, iArrRjljd6i, iArrQLLw0g);
        RNKsLmd.rJCQt16(iArrRjljd6i, 96, iArrRjljd6i, iArrQLLw0g);
        RNKsLmd.oZ7qYn(iArrRjljd6i, iArr, iArrRjljd6i, iArrQLLw0g);
        RNKsLmd.rJCQt16(iArrRjljd6i, 94, iArrRjljd6i, iArrQLLw0g);
        RNKsLmd.mTWLV(iArrRjljd6i, iArrRjljd6i2, iArrQLLw0g);
        if (GU39Hcg.uYRSwDm(iArr, iArrRjljd6i2)) {
            return new I1KGSb0S(iArrRjljd6i);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        RNKsLmd.yxejkub(this.dUI84, iArrRjljd6i);
        return new I1KGSb0S(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        RNKsLmd.ivfTYNl(((I1KGSb0S) xbU7b).dUI84, iArrRjljd6i);
        RNKsLmd.dUI84(iArrRjljd6i, this.dUI84, iArrRjljd6i);
        return new I1KGSb0S(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        RNKsLmd.dUI84(this.dUI84, ((I1KGSb0S) xbU7b).dUI84, iArrRjljd6i);
        return new I1KGSb0S(iArrRjljd6i);
    }

    public I1KGSb0S(int[] iArr) {
        this.dUI84 = iArr;
    }
}
