package p726xs;

import Cs.HicDZW;
import Cs.SFMiYa;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class FtzTzIH2 extends XbU7b.MY3jR {
    public long[] dUI84;

    public FtzTzIH2(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.dUI84 = IGmZk.ivfTYNl(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        long[] jArrELbhX59K = HicDZW.eLbhX59K();
        IGmZk.eLbhX59K(this.dUI84, jArrELbhX59K);
        return new FtzTzIH2(jArrELbhX59K);
    }

    @Override // us.XbU7b.MY3jR
    public boolean bsO5Vo() {
        return true;
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        long[] jArrELbhX59K = HicDZW.eLbhX59K();
        IGmZk.q1ORKN(this.dUI84, jArrELbhX59K);
        return new FtzTzIH2(jArrELbhX59K);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FtzTzIH2) {
            return HicDZW.ivfTYNl(this.dUI84, ((FtzTzIH2) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        long[] jArrELbhX59K = HicDZW.eLbhX59K();
        IGmZk.eszJ2B0a(this.dUI84, ((FtzTzIH2) xbU7b).dUI84, jArrELbhX59K);
        return new FtzTzIH2(jArrELbhX59K);
    }

    public int hashCode() {
        return MY3jR.myMyVU(this.dUI84, 0, 5) ^ 2831275;
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        return eszJ2B0a(xbU7b);
    }

    @Override // p638us.XbU7b
    public XbU7b mTWLV(XbU7b xbU7b, XbU7b xbU7b2) {
        long[] jArr = this.dUI84;
        long[] jArr2 = ((FtzTzIH2) xbU7b).dUI84;
        long[] jArr3 = ((FtzTzIH2) xbU7b2).dUI84;
        long[] jArrUTIfLNK0 = SFMiYa.uTIfLNK0(9);
        IGmZk.jAM6dcNA(jArr, jArrUTIfLNK0);
        IGmZk.uYRSwDm(jArr2, jArr3, jArrUTIfLNK0);
        long[] jArrELbhX59K = HicDZW.eLbhX59K();
        IGmZk.yxejkub(jArrUTIfLNK0, jArrELbhX59K);
        return new FtzTzIH2(jArrELbhX59K);
    }

    @Override // us.XbU7b.MY3jR
    public XbU7b n84TFkA9() {
        long[] jArrELbhX59K = HicDZW.eLbhX59K();
        IGmZk.osx7Pl0E(this.dUI84, jArrELbhX59K);
        return new FtzTzIH2(jArrELbhX59K);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return HicDZW.osx7Pl0E(this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return p497q7.SFMiYa.FINISH_ACTIVITY;
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return HicDZW.oZ7qYn(this.dUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b q1ORKN(XbU7b xbU7b, XbU7b xbU7b2, XbU7b xbU7b3) {
        long[] jArr = this.dUI84;
        long[] jArr2 = ((FtzTzIH2) xbU7b).dUI84;
        long[] jArr3 = ((FtzTzIH2) xbU7b2).dUI84;
        long[] jArr4 = ((FtzTzIH2) xbU7b3).dUI84;
        long[] jArrUTIfLNK0 = SFMiYa.uTIfLNK0(9);
        IGmZk.uYRSwDm(jArr, jArr2, jArrUTIfLNK0);
        IGmZk.uYRSwDm(jArr3, jArr4, jArrUTIfLNK0);
        long[] jArrELbhX59K = HicDZW.eLbhX59K();
        IGmZk.yxejkub(jArrUTIfLNK0, jArrELbhX59K);
        return new FtzTzIH2(jArrELbhX59K);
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
        long[] jArrELbhX59K = HicDZW.eLbhX59K();
        IGmZk.rtsRj(this.dUI84, i10, jArrELbhX59K);
        return new FtzTzIH2(jArrELbhX59K);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return HicDZW.dUI84(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return (this.dUI84[0] & 1) != 0;
    }

    @Override // us.XbU7b.MY3jR
    public int sMxPLer() {
        return IGmZk.oyaOvpOs(this.dUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        long[] jArrELbhX59K = HicDZW.eLbhX59K();
        IGmZk.mTWLV(this.dUI84, jArrELbhX59K);
        return new FtzTzIH2(jArrELbhX59K);
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        long[] jArrELbhX59K = HicDZW.eLbhX59K();
        IGmZk.rJCQt16(this.dUI84, jArrELbhX59K);
        return new FtzTzIH2(jArrELbhX59K);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        return zPJpxWz(xbU7b.dUI84());
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        long[] jArrELbhX59K = HicDZW.eLbhX59K();
        IGmZk.uTIfLNK0(this.dUI84, ((FtzTzIH2) xbU7b).dUI84, jArrELbhX59K);
        return new FtzTzIH2(jArrELbhX59K);
    }

    public FtzTzIH2(long[] jArr) {
        this.dUI84 = jArr;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        return this;
    }
}
