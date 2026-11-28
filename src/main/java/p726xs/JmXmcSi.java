package p726xs;

import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class JmXmcSi extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"));
    public int[] dUI84;

    public JmXmcSi(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192R1FieldElement");
        }
        this.dUI84 = AXWzg4r.zDWsfFRp(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        AXWzg4r.aXYSYCVY(this.dUI84, iArrOZ7qYn);
        return new JmXmcSi(iArrOZ7qYn);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        AXWzg4r.ivfTYNl(this.dUI84, iArrOZ7qYn);
        return new JmXmcSi(iArrOZ7qYn);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JmXmcSi) {
            return Cs.XbU7b.uTIfLNK0(this.dUI84, ((JmXmcSi) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        AXWzg4r.eszJ2B0a(this.dUI84, ((JmXmcSi) xbU7b).dUI84, iArrOZ7qYn);
        return new JmXmcSi(iArrOZ7qYn);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 6);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        AXWzg4r.rJCQt16(this.dUI84, ((JmXmcSi) xbU7b).dUI84, iArrOZ7qYn);
        return new JmXmcSi(iArrOZ7qYn);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return Cs.XbU7b.rtsRj(this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return oZ7qYn.bitLength();
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return Cs.XbU7b.egsKh(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return Cs.XbU7b.n84TFkA9(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return Cs.XbU7b.mTWLV(this.dUI84, 0) == 1;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        AXWzg4r.rjljd6i(this.dUI84, iArrOZ7qYn);
        return new JmXmcSi(iArrOZ7qYn);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (Cs.XbU7b.n84TFkA9(iArr) || Cs.XbU7b.rtsRj(iArr)) {
            return this;
        }
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        int[] iArrOZ7qYn2 = Cs.XbU7b.oZ7qYn();
        AXWzg4r.uYRSwDm(iArr, iArrOZ7qYn);
        AXWzg4r.dUI84(iArrOZ7qYn, iArr, iArrOZ7qYn);
        AXWzg4r.yxejkub(iArrOZ7qYn, 2, iArrOZ7qYn2);
        AXWzg4r.dUI84(iArrOZ7qYn2, iArrOZ7qYn, iArrOZ7qYn2);
        AXWzg4r.yxejkub(iArrOZ7qYn2, 4, iArrOZ7qYn);
        AXWzg4r.dUI84(iArrOZ7qYn, iArrOZ7qYn2, iArrOZ7qYn);
        AXWzg4r.yxejkub(iArrOZ7qYn, 8, iArrOZ7qYn2);
        AXWzg4r.dUI84(iArrOZ7qYn2, iArrOZ7qYn, iArrOZ7qYn2);
        AXWzg4r.yxejkub(iArrOZ7qYn2, 16, iArrOZ7qYn);
        AXWzg4r.dUI84(iArrOZ7qYn, iArrOZ7qYn2, iArrOZ7qYn);
        AXWzg4r.yxejkub(iArrOZ7qYn, 32, iArrOZ7qYn2);
        AXWzg4r.dUI84(iArrOZ7qYn2, iArrOZ7qYn, iArrOZ7qYn2);
        AXWzg4r.yxejkub(iArrOZ7qYn2, 64, iArrOZ7qYn);
        AXWzg4r.dUI84(iArrOZ7qYn, iArrOZ7qYn2, iArrOZ7qYn);
        AXWzg4r.yxejkub(iArrOZ7qYn, 62, iArrOZ7qYn);
        AXWzg4r.uYRSwDm(iArrOZ7qYn, iArrOZ7qYn2);
        if (Cs.XbU7b.uTIfLNK0(iArr, iArrOZ7qYn2)) {
            return new JmXmcSi(iArrOZ7qYn);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        AXWzg4r.uYRSwDm(this.dUI84, iArrOZ7qYn);
        return new JmXmcSi(iArrOZ7qYn);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        AXWzg4r.ivfTYNl(((JmXmcSi) xbU7b).dUI84, iArrOZ7qYn);
        AXWzg4r.dUI84(iArrOZ7qYn, this.dUI84, iArrOZ7qYn);
        return new JmXmcSi(iArrOZ7qYn);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        AXWzg4r.dUI84(this.dUI84, ((JmXmcSi) xbU7b).dUI84, iArrOZ7qYn);
        return new JmXmcSi(iArrOZ7qYn);
    }

    public JmXmcSi(int[] iArr) {
        this.dUI84 = iArr;
    }
}
