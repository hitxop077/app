package p697ws;

import Cs.GU39Hcg;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF"));
    public int[] dUI84;

    public RFQ3AA8(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        this.dUI84 = AAnYcst.zDWsfFRp(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        AAnYcst.aXYSYCVY(this.dUI84, iArrRjljd6i);
        return new RFQ3AA8(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        AAnYcst.ivfTYNl(this.dUI84, iArrRjljd6i);
        return new RFQ3AA8(iArrRjljd6i);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RFQ3AA8) {
            return GU39Hcg.uYRSwDm(this.dUI84, ((RFQ3AA8) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        AAnYcst.eszJ2B0a(this.dUI84, ((RFQ3AA8) xbU7b).dUI84, iArrRjljd6i);
        return new RFQ3AA8(iArrRjljd6i);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 8);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        AAnYcst.rJCQt16(this.dUI84, ((RFQ3AA8) xbU7b).dUI84, iArrRjljd6i);
        return new RFQ3AA8(iArrRjljd6i);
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
        AAnYcst.rjljd6i(this.dUI84, iArrRjljd6i);
        return new RFQ3AA8(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (GU39Hcg.bsO5Vo(iArr) || GU39Hcg.oyaOvpOs(iArr)) {
            return this;
        }
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        AAnYcst.uYRSwDm(iArr, iArrRjljd6i);
        AAnYcst.dUI84(iArrRjljd6i, iArr, iArrRjljd6i);
        int[] iArrRjljd6i2 = GU39Hcg.rjljd6i();
        AAnYcst.yxejkub(iArrRjljd6i, 2, iArrRjljd6i2);
        AAnYcst.dUI84(iArrRjljd6i2, iArrRjljd6i, iArrRjljd6i2);
        int[] iArrRjljd6i3 = GU39Hcg.rjljd6i();
        AAnYcst.yxejkub(iArrRjljd6i2, 2, iArrRjljd6i3);
        AAnYcst.dUI84(iArrRjljd6i3, iArrRjljd6i, iArrRjljd6i3);
        AAnYcst.yxejkub(iArrRjljd6i3, 6, iArrRjljd6i);
        AAnYcst.dUI84(iArrRjljd6i, iArrRjljd6i3, iArrRjljd6i);
        int[] iArrRjljd6i4 = GU39Hcg.rjljd6i();
        AAnYcst.yxejkub(iArrRjljd6i, 12, iArrRjljd6i4);
        AAnYcst.dUI84(iArrRjljd6i4, iArrRjljd6i, iArrRjljd6i4);
        AAnYcst.yxejkub(iArrRjljd6i4, 6, iArrRjljd6i);
        AAnYcst.dUI84(iArrRjljd6i, iArrRjljd6i3, iArrRjljd6i);
        AAnYcst.uYRSwDm(iArrRjljd6i, iArrRjljd6i3);
        AAnYcst.dUI84(iArrRjljd6i3, iArr, iArrRjljd6i3);
        AAnYcst.yxejkub(iArrRjljd6i3, 31, iArrRjljd6i4);
        AAnYcst.dUI84(iArrRjljd6i4, iArrRjljd6i3, iArrRjljd6i);
        AAnYcst.yxejkub(iArrRjljd6i4, 32, iArrRjljd6i4);
        AAnYcst.dUI84(iArrRjljd6i4, iArrRjljd6i, iArrRjljd6i4);
        AAnYcst.yxejkub(iArrRjljd6i4, 62, iArrRjljd6i4);
        AAnYcst.dUI84(iArrRjljd6i4, iArrRjljd6i, iArrRjljd6i4);
        AAnYcst.yxejkub(iArrRjljd6i4, 4, iArrRjljd6i4);
        AAnYcst.dUI84(iArrRjljd6i4, iArrRjljd6i2, iArrRjljd6i4);
        AAnYcst.yxejkub(iArrRjljd6i4, 32, iArrRjljd6i4);
        AAnYcst.dUI84(iArrRjljd6i4, iArr, iArrRjljd6i4);
        AAnYcst.yxejkub(iArrRjljd6i4, 62, iArrRjljd6i4);
        AAnYcst.uYRSwDm(iArrRjljd6i4, iArrRjljd6i2);
        if (GU39Hcg.uYRSwDm(iArr, iArrRjljd6i2)) {
            return new RFQ3AA8(iArrRjljd6i4);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        AAnYcst.uYRSwDm(this.dUI84, iArrRjljd6i);
        return new RFQ3AA8(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        AAnYcst.ivfTYNl(((RFQ3AA8) xbU7b).dUI84, iArrRjljd6i);
        AAnYcst.dUI84(iArrRjljd6i, this.dUI84, iArrRjljd6i);
        return new RFQ3AA8(iArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrRjljd6i = GU39Hcg.rjljd6i();
        AAnYcst.dUI84(this.dUI84, ((RFQ3AA8) xbU7b).dUI84, iArrRjljd6i);
        return new RFQ3AA8(iArrRjljd6i);
    }

    public RFQ3AA8(int[] iArr) {
        this.dUI84 = iArr;
    }
}
