package p726xs;

import Cs.SFMiYa;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class BgOcqi extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("01FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF"));
    public int[] dUI84;

    public BgOcqi(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP521R1FieldElement");
        }
        this.dUI84 = CWlPQz9u.eLbhX59K(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(17);
        CWlPQz9u.aXYSYCVY(this.dUI84, iArrQ1ORKN);
        return new BgOcqi(iArrQ1ORKN);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(17);
        CWlPQz9u.osx7Pl0E(this.dUI84, iArrQ1ORKN);
        return new BgOcqi(iArrQ1ORKN);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BgOcqi) {
            return SFMiYa.mTWLV(17, this.dUI84, ((BgOcqi) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(17);
        CWlPQz9u.eszJ2B0a(this.dUI84, ((BgOcqi) xbU7b).dUI84, iArrQ1ORKN);
        return new BgOcqi(iArrQ1ORKN);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 17);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(17);
        CWlPQz9u.jAM6dcNA(this.dUI84, ((BgOcqi) xbU7b).dUI84, iArrQ1ORKN);
        return new BgOcqi(iArrQ1ORKN);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return SFMiYa.mK94T(17, this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return oZ7qYn.bitLength();
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return SFMiYa.jNLC3lHE(17, this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return SFMiYa.eTQUrp(17, this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return SFMiYa.rtsRj(this.dUI84, 0) == 1;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(17);
        CWlPQz9u.zPJpxWz(this.dUI84, iArrQ1ORKN);
        return new BgOcqi(iArrQ1ORKN);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (SFMiYa.eTQUrp(17, iArr) || SFMiYa.mK94T(17, iArr)) {
            return this;
        }
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(33);
        int[] iArrQ1ORKN2 = SFMiYa.q1ORKN(17);
        int[] iArrQ1ORKN3 = SFMiYa.q1ORKN(17);
        CWlPQz9u.rJCQt16(iArr, 519, iArrQ1ORKN2, iArrQ1ORKN);
        CWlPQz9u.mTWLV(iArrQ1ORKN2, iArrQ1ORKN3, iArrQ1ORKN);
        if (SFMiYa.mTWLV(17, iArr, iArrQ1ORKN3)) {
            return new BgOcqi(iArrQ1ORKN2);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(17);
        CWlPQz9u.yxejkub(this.dUI84, iArrQ1ORKN);
        return new BgOcqi(iArrQ1ORKN);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(17);
        CWlPQz9u.osx7Pl0E(((BgOcqi) xbU7b).dUI84, iArrQ1ORKN);
        CWlPQz9u.oZ7qYn(iArrQ1ORKN, this.dUI84, iArrQ1ORKN);
        return new BgOcqi(iArrQ1ORKN);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(17);
        CWlPQz9u.oZ7qYn(this.dUI84, ((BgOcqi) xbU7b).dUI84, iArrQ1ORKN);
        return new BgOcqi(iArrQ1ORKN);
    }

    public BgOcqi(int[] iArr) {
        this.dUI84 = iArr;
    }
}
