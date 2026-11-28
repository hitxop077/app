package p726xs;

import Cs.GU39Hcg;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class BcXKTU extends XbU7b.MY3jR {
    public long[] dUI84;

    public BcXKTU(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.dUI84 = CPitRVD.ivfTYNl(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        CPitRVD.eLbhX59K(this.dUI84, jArrZPJpxWz);
        return new BcXKTU(jArrZPJpxWz);
    }

    @Override // us.XbU7b.MY3jR
    public boolean bsO5Vo() {
        return true;
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        CPitRVD.q1ORKN(this.dUI84, jArrZPJpxWz);
        return new BcXKTU(jArrZPJpxWz);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BcXKTU) {
            return GU39Hcg.yxejkub(this.dUI84, ((BcXKTU) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        CPitRVD.eszJ2B0a(this.dUI84, ((BcXKTU) xbU7b).dUI84, jArrZPJpxWz);
        return new BcXKTU(jArrZPJpxWz);
    }

    public int hashCode() {
        return MY3jR.myMyVU(this.dUI84, 0, 4) ^ 1930015;
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        return eszJ2B0a(xbU7b);
    }

    @Override // p638us.XbU7b
    public XbU7b mTWLV(XbU7b xbU7b, XbU7b xbU7b2) {
        long[] jArr = this.dUI84;
        long[] jArr2 = ((BcXKTU) xbU7b).dUI84;
        long[] jArr3 = ((BcXKTU) xbU7b2).dUI84;
        long[] jArrQ1ORKN = GU39Hcg.q1ORKN();
        CPitRVD.jAM6dcNA(jArr, jArrQ1ORKN);
        CPitRVD.uYRSwDm(jArr2, jArr3, jArrQ1ORKN);
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        CPitRVD.yxejkub(jArrQ1ORKN, jArrZPJpxWz);
        return new BcXKTU(jArrZPJpxWz);
    }

    @Override // us.XbU7b.MY3jR
    public XbU7b n84TFkA9() {
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        CPitRVD.osx7Pl0E(this.dUI84, jArrZPJpxWz);
        return new BcXKTU(jArrZPJpxWz);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return GU39Hcg.n84TFkA9(this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return 193;
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return GU39Hcg.sgXstV(this.dUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b q1ORKN(XbU7b xbU7b, XbU7b xbU7b2, XbU7b xbU7b3) {
        long[] jArr = this.dUI84;
        long[] jArr2 = ((BcXKTU) xbU7b).dUI84;
        long[] jArr3 = ((BcXKTU) xbU7b2).dUI84;
        long[] jArr4 = ((BcXKTU) xbU7b3).dUI84;
        long[] jArrQ1ORKN = GU39Hcg.q1ORKN();
        CPitRVD.uYRSwDm(jArr, jArr2, jArrQ1ORKN);
        CPitRVD.uYRSwDm(jArr3, jArr4, jArrQ1ORKN);
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        CPitRVD.yxejkub(jArrQ1ORKN, jArrZPJpxWz);
        return new BcXKTU(jArrZPJpxWz);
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
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        CPitRVD.rtsRj(this.dUI84, i10, jArrZPJpxWz);
        return new BcXKTU(jArrZPJpxWz);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return GU39Hcg.sMxPLer(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return (this.dUI84[0] & 1) != 0;
    }

    @Override // us.XbU7b.MY3jR
    public int sMxPLer() {
        return CPitRVD.oyaOvpOs(this.dUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        CPitRVD.mTWLV(this.dUI84, jArrZPJpxWz);
        return new BcXKTU(jArrZPJpxWz);
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        CPitRVD.rJCQt16(this.dUI84, jArrZPJpxWz);
        return new BcXKTU(jArrZPJpxWz);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        return zPJpxWz(xbU7b.dUI84());
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        long[] jArrZPJpxWz = GU39Hcg.zPJpxWz();
        CPitRVD.uTIfLNK0(this.dUI84, ((BcXKTU) xbU7b).dUI84, jArrZPJpxWz);
        return new BcXKTU(jArrZPJpxWz);
    }

    public BcXKTU(long[] jArr) {
        this.dUI84 = jArr;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        return this;
    }
}
