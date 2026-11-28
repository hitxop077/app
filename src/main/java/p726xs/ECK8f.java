package p726xs;

import Cs.LNd998w;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class ECK8f extends XbU7b.MY3jR {
    public long[] dUI84;

    public ECK8f(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            throw new IllegalArgumentException("x value invalid for SecT113FieldElement");
        }
        this.dUI84 = Kuh1mAB7.ivfTYNl(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        long[] jArrDUI84 = LNd998w.dUI84();
        Kuh1mAB7.eLbhX59K(this.dUI84, jArrDUI84);
        return new ECK8f(jArrDUI84);
    }

    @Override // us.XbU7b.MY3jR
    public boolean bsO5Vo() {
        return true;
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        long[] jArrDUI84 = LNd998w.dUI84();
        Kuh1mAB7.zPJpxWz(this.dUI84, jArrDUI84);
        return new ECK8f(jArrDUI84);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ECK8f) {
            return LNd998w.qLLw0g(this.dUI84, ((ECK8f) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        long[] jArrDUI84 = LNd998w.dUI84();
        Kuh1mAB7.eszJ2B0a(this.dUI84, ((ECK8f) xbU7b).dUI84, jArrDUI84);
        return new ECK8f(jArrDUI84);
    }

    public int hashCode() {
        return MY3jR.myMyVU(this.dUI84, 0, 2) ^ 113009;
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        return eszJ2B0a(xbU7b);
    }

    @Override // p638us.XbU7b
    public XbU7b mTWLV(XbU7b xbU7b, XbU7b xbU7b2) {
        long[] jArr = this.dUI84;
        long[] jArr2 = ((ECK8f) xbU7b).dUI84;
        long[] jArr3 = ((ECK8f) xbU7b2).dUI84;
        long[] jArrRjljd6i = LNd998w.rjljd6i();
        Kuh1mAB7.mTWLV(jArr, jArrRjljd6i);
        Kuh1mAB7.q1ORKN(jArr2, jArr3, jArrRjljd6i);
        long[] jArrDUI84 = LNd998w.dUI84();
        Kuh1mAB7.uTIfLNK0(jArrRjljd6i, jArrDUI84);
        return new ECK8f(jArrDUI84);
    }

    @Override // us.XbU7b.MY3jR
    public XbU7b n84TFkA9() {
        long[] jArrDUI84 = LNd998w.dUI84();
        Kuh1mAB7.osx7Pl0E(this.dUI84, jArrDUI84);
        return new ECK8f(jArrDUI84);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return LNd998w.mTWLV(this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return 113;
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return LNd998w.eImdmIyv(this.dUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b q1ORKN(XbU7b xbU7b, XbU7b xbU7b2, XbU7b xbU7b3) {
        long[] jArr = this.dUI84;
        long[] jArr2 = ((ECK8f) xbU7b).dUI84;
        long[] jArr3 = ((ECK8f) xbU7b2).dUI84;
        long[] jArr4 = ((ECK8f) xbU7b3).dUI84;
        long[] jArrRjljd6i = LNd998w.rjljd6i();
        Kuh1mAB7.q1ORKN(jArr, jArr2, jArrRjljd6i);
        Kuh1mAB7.q1ORKN(jArr3, jArr4, jArrRjljd6i);
        long[] jArrDUI84 = LNd998w.dUI84();
        Kuh1mAB7.uTIfLNK0(jArrRjljd6i, jArrDUI84);
        return new ECK8f(jArrDUI84);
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
        long[] jArrDUI84 = LNd998w.dUI84();
        Kuh1mAB7.rJCQt16(this.dUI84, i10, jArrDUI84);
        return new ECK8f(jArrDUI84);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return LNd998w.jAM6dcNA(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return (this.dUI84[0] & 1) != 0;
    }

    @Override // us.XbU7b.MY3jR
    public int sMxPLer() {
        return Kuh1mAB7.jAM6dcNA(this.dUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        long[] jArrDUI84 = LNd998w.dUI84();
        Kuh1mAB7.uYRSwDm(this.dUI84, jArrDUI84);
        return new ECK8f(jArrDUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        long[] jArrDUI84 = LNd998w.dUI84();
        Kuh1mAB7.yxejkub(this.dUI84, jArrDUI84);
        return new ECK8f(jArrDUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        return zPJpxWz(xbU7b.dUI84());
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        long[] jArrDUI84 = LNd998w.dUI84();
        Kuh1mAB7.qLLw0g(this.dUI84, ((ECK8f) xbU7b).dUI84, jArrDUI84);
        return new ECK8f(jArrDUI84);
    }

    public ECK8f(long[] jArr) {
        this.dUI84 = jArr;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        return this;
    }
}
