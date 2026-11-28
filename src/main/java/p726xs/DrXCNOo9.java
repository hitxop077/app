package p726xs;

import Cs.SFMiYa;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class DrXCNOo9 extends XbU7b.MY3jR {
    public long[] dUI84;

    public DrXCNOo9(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            throw new IllegalArgumentException("x value invalid for SecT131FieldElement");
        }
        this.dUI84 = ZnYtB8l.ivfTYNl(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
        ZnYtB8l.eLbhX59K(this.dUI84, jArrRjljd6i);
        return new DrXCNOo9(jArrRjljd6i);
    }

    @Override // us.XbU7b.MY3jR
    public boolean bsO5Vo() {
        return true;
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
        ZnYtB8l.qLLw0g(this.dUI84, jArrRjljd6i);
        return new DrXCNOo9(jArrRjljd6i);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof DrXCNOo9) {
            return Cs.XbU7b.uYRSwDm(this.dUI84, ((DrXCNOo9) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
        ZnYtB8l.eszJ2B0a(this.dUI84, ((DrXCNOo9) xbU7b).dUI84, jArrRjljd6i);
        return new DrXCNOo9(jArrRjljd6i);
    }

    public int hashCode() {
        return MY3jR.myMyVU(this.dUI84, 0, 3) ^ 131832;
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        return eszJ2B0a(xbU7b);
    }

    @Override // p638us.XbU7b
    public XbU7b mTWLV(XbU7b xbU7b, XbU7b xbU7b2) {
        long[] jArr = this.dUI84;
        long[] jArr2 = ((DrXCNOo9) xbU7b).dUI84;
        long[] jArr3 = ((DrXCNOo9) xbU7b2).dUI84;
        long[] jArrUTIfLNK0 = SFMiYa.uTIfLNK0(5);
        ZnYtB8l.rJCQt16(jArr, jArrUTIfLNK0);
        ZnYtB8l.uTIfLNK0(jArr2, jArr3, jArrUTIfLNK0);
        long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
        ZnYtB8l.uYRSwDm(jArrUTIfLNK0, jArrRjljd6i);
        return new DrXCNOo9(jArrRjljd6i);
    }

    @Override // us.XbU7b.MY3jR
    public XbU7b n84TFkA9() {
        long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
        ZnYtB8l.osx7Pl0E(this.dUI84, jArrRjljd6i);
        return new DrXCNOo9(jArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return Cs.XbU7b.oyaOvpOs(this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return 131;
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return Cs.XbU7b.ceTXybVl(this.dUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b q1ORKN(XbU7b xbU7b, XbU7b xbU7b2, XbU7b xbU7b3) {
        long[] jArr = this.dUI84;
        long[] jArr2 = ((DrXCNOo9) xbU7b).dUI84;
        long[] jArr3 = ((DrXCNOo9) xbU7b2).dUI84;
        long[] jArr4 = ((DrXCNOo9) xbU7b3).dUI84;
        long[] jArrUTIfLNK0 = SFMiYa.uTIfLNK0(5);
        ZnYtB8l.uTIfLNK0(jArr, jArr2, jArrUTIfLNK0);
        ZnYtB8l.uTIfLNK0(jArr3, jArr4, jArrUTIfLNK0);
        long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
        ZnYtB8l.uYRSwDm(jArrUTIfLNK0, jArrRjljd6i);
        return new DrXCNOo9(jArrRjljd6i);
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
        long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
        ZnYtB8l.jAM6dcNA(this.dUI84, i10, jArrRjljd6i);
        return new DrXCNOo9(jArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return Cs.XbU7b.bsO5Vo(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return (this.dUI84[0] & 1) != 0;
    }

    @Override // us.XbU7b.MY3jR
    public int sMxPLer() {
        return ZnYtB8l.rtsRj(this.dUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
        ZnYtB8l.yxejkub(this.dUI84, jArrRjljd6i);
        return new DrXCNOo9(jArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
        ZnYtB8l.mTWLV(this.dUI84, jArrRjljd6i);
        return new DrXCNOo9(jArrRjljd6i);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        return zPJpxWz(xbU7b.dUI84());
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        long[] jArrRjljd6i = Cs.XbU7b.rjljd6i();
        ZnYtB8l.q1ORKN(this.dUI84, ((DrXCNOo9) xbU7b).dUI84, jArrRjljd6i);
        return new DrXCNOo9(jArrRjljd6i);
    }

    public DrXCNOo9(long[] jArr) {
        this.dUI84 = jArr;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        return this;
    }
}
