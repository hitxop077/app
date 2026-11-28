package p726xs;

import Cs.Lx1jI;
import Cs.SFMiYa;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class C7hy1o extends XbU7b.MY3jR {
    public long[] dUI84;

    public C7hy1o(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 409) {
            throw new IllegalArgumentException("x value invalid for SecT409FieldElement");
        }
        this.dUI84 = FOuNY.ivfTYNl(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        long[] jArrELbhX59K = Lx1jI.eLbhX59K();
        FOuNY.eLbhX59K(this.dUI84, jArrELbhX59K);
        return new C7hy1o(jArrELbhX59K);
    }

    @Override // us.XbU7b.MY3jR
    public boolean bsO5Vo() {
        return true;
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        long[] jArrELbhX59K = Lx1jI.eLbhX59K();
        FOuNY.q1ORKN(this.dUI84, jArrELbhX59K);
        return new C7hy1o(jArrELbhX59K);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7hy1o) {
            return Lx1jI.ivfTYNl(this.dUI84, ((C7hy1o) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        long[] jArrELbhX59K = Lx1jI.eLbhX59K();
        FOuNY.eszJ2B0a(this.dUI84, ((C7hy1o) xbU7b).dUI84, jArrELbhX59K);
        return new C7hy1o(jArrELbhX59K);
    }

    public int hashCode() {
        return MY3jR.myMyVU(this.dUI84, 0, 7) ^ 4090087;
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        return eszJ2B0a(xbU7b);
    }

    @Override // p638us.XbU7b
    public XbU7b mTWLV(XbU7b xbU7b, XbU7b xbU7b2) {
        long[] jArr = this.dUI84;
        long[] jArr2 = ((C7hy1o) xbU7b).dUI84;
        long[] jArr3 = ((C7hy1o) xbU7b2).dUI84;
        long[] jArrUTIfLNK0 = SFMiYa.uTIfLNK0(13);
        FOuNY.jAM6dcNA(jArr, jArrUTIfLNK0);
        FOuNY.uYRSwDm(jArr2, jArr3, jArrUTIfLNK0);
        long[] jArrELbhX59K = Lx1jI.eLbhX59K();
        FOuNY.yxejkub(jArrUTIfLNK0, jArrELbhX59K);
        return new C7hy1o(jArrELbhX59K);
    }

    @Override // us.XbU7b.MY3jR
    public XbU7b n84TFkA9() {
        long[] jArrELbhX59K = Lx1jI.eLbhX59K();
        FOuNY.osx7Pl0E(this.dUI84, jArrELbhX59K);
        return new C7hy1o(jArrELbhX59K);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return Lx1jI.osx7Pl0E(this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return p497q7.SFMiYa.ERROR_CODE_409;
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return Lx1jI.zPJpxWz(this.dUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b q1ORKN(XbU7b xbU7b, XbU7b xbU7b2, XbU7b xbU7b3) {
        long[] jArr = this.dUI84;
        long[] jArr2 = ((C7hy1o) xbU7b).dUI84;
        long[] jArr3 = ((C7hy1o) xbU7b2).dUI84;
        long[] jArr4 = ((C7hy1o) xbU7b3).dUI84;
        long[] jArrUTIfLNK0 = SFMiYa.uTIfLNK0(13);
        FOuNY.uYRSwDm(jArr, jArr2, jArrUTIfLNK0);
        FOuNY.uYRSwDm(jArr3, jArr4, jArrUTIfLNK0);
        long[] jArrELbhX59K = Lx1jI.eLbhX59K();
        FOuNY.yxejkub(jArrUTIfLNK0, jArrELbhX59K);
        return new C7hy1o(jArrELbhX59K);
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
        long[] jArrELbhX59K = Lx1jI.eLbhX59K();
        FOuNY.rtsRj(this.dUI84, i10, jArrELbhX59K);
        return new C7hy1o(jArrELbhX59K);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return Lx1jI.dUI84(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return (this.dUI84[0] & 1) != 0;
    }

    @Override // us.XbU7b.MY3jR
    public int sMxPLer() {
        return FOuNY.oyaOvpOs(this.dUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        long[] jArrELbhX59K = Lx1jI.eLbhX59K();
        FOuNY.mTWLV(this.dUI84, jArrELbhX59K);
        return new C7hy1o(jArrELbhX59K);
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        long[] jArrELbhX59K = Lx1jI.eLbhX59K();
        FOuNY.rJCQt16(this.dUI84, jArrELbhX59K);
        return new C7hy1o(jArrELbhX59K);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        return zPJpxWz(xbU7b.dUI84());
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        long[] jArrELbhX59K = Lx1jI.eLbhX59K();
        FOuNY.uTIfLNK0(this.dUI84, ((C7hy1o) xbU7b).dUI84, jArrELbhX59K);
        return new C7hy1o(jArrELbhX59K);
    }

    public C7hy1o(long[] jArr) {
        this.dUI84 = jArr;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        return this;
    }
}
