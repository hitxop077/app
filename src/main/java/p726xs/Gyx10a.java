package p726xs;

import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37"));
    public int[] dUI84;

    public Gyx10a(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192K1FieldElement");
        }
        this.dUI84 = VI3TfJlk.eLbhX59K(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        VI3TfJlk.aXYSYCVY(this.dUI84, iArrOZ7qYn);
        return new Gyx10a(iArrOZ7qYn);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        VI3TfJlk.zDWsfFRp(this.dUI84, iArrOZ7qYn);
        return new Gyx10a(iArrOZ7qYn);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Gyx10a) {
            return Cs.XbU7b.uTIfLNK0(this.dUI84, ((Gyx10a) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        VI3TfJlk.eszJ2B0a(this.dUI84, ((Gyx10a) xbU7b).dUI84, iArrOZ7qYn);
        return new Gyx10a(iArrOZ7qYn);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 6);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        VI3TfJlk.yxejkub(this.dUI84, ((Gyx10a) xbU7b).dUI84, iArrOZ7qYn);
        return new Gyx10a(iArrOZ7qYn);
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
        VI3TfJlk.oZ7qYn(this.dUI84, iArrOZ7qYn);
        return new Gyx10a(iArrOZ7qYn);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (Cs.XbU7b.n84TFkA9(iArr) || Cs.XbU7b.rtsRj(iArr)) {
            return this;
        }
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        VI3TfJlk.uTIfLNK0(iArr, iArrOZ7qYn);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn, iArr, iArrOZ7qYn);
        int[] iArrOZ7qYn2 = Cs.XbU7b.oZ7qYn();
        VI3TfJlk.uTIfLNK0(iArrOZ7qYn, iArrOZ7qYn2);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn2, iArr, iArrOZ7qYn2);
        int[] iArrOZ7qYn3 = Cs.XbU7b.oZ7qYn();
        VI3TfJlk.uYRSwDm(iArrOZ7qYn2, 3, iArrOZ7qYn3);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn3, iArrOZ7qYn2, iArrOZ7qYn3);
        VI3TfJlk.uYRSwDm(iArrOZ7qYn3, 2, iArrOZ7qYn3);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn3, iArrOZ7qYn, iArrOZ7qYn3);
        VI3TfJlk.uYRSwDm(iArrOZ7qYn3, 8, iArrOZ7qYn);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn, iArrOZ7qYn3, iArrOZ7qYn);
        VI3TfJlk.uYRSwDm(iArrOZ7qYn, 3, iArrOZ7qYn3);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn3, iArrOZ7qYn2, iArrOZ7qYn3);
        int[] iArrOZ7qYn4 = Cs.XbU7b.oZ7qYn();
        VI3TfJlk.uYRSwDm(iArrOZ7qYn3, 16, iArrOZ7qYn4);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn4, iArrOZ7qYn, iArrOZ7qYn4);
        VI3TfJlk.uYRSwDm(iArrOZ7qYn4, 35, iArrOZ7qYn);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn, iArrOZ7qYn4, iArrOZ7qYn);
        VI3TfJlk.uYRSwDm(iArrOZ7qYn, 70, iArrOZ7qYn4);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn4, iArrOZ7qYn, iArrOZ7qYn4);
        VI3TfJlk.uYRSwDm(iArrOZ7qYn4, 19, iArrOZ7qYn);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn, iArrOZ7qYn3, iArrOZ7qYn);
        VI3TfJlk.uYRSwDm(iArrOZ7qYn, 20, iArrOZ7qYn);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn, iArrOZ7qYn3, iArrOZ7qYn);
        VI3TfJlk.uYRSwDm(iArrOZ7qYn, 4, iArrOZ7qYn);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn, iArrOZ7qYn2, iArrOZ7qYn);
        VI3TfJlk.uYRSwDm(iArrOZ7qYn, 6, iArrOZ7qYn);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn, iArrOZ7qYn2, iArrOZ7qYn);
        VI3TfJlk.uTIfLNK0(iArrOZ7qYn, iArrOZ7qYn);
        VI3TfJlk.uTIfLNK0(iArrOZ7qYn, iArrOZ7qYn2);
        if (Cs.XbU7b.uTIfLNK0(iArr, iArrOZ7qYn2)) {
            return new Gyx10a(iArrOZ7qYn);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        VI3TfJlk.uTIfLNK0(this.dUI84, iArrOZ7qYn);
        return new Gyx10a(iArrOZ7qYn);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        VI3TfJlk.zDWsfFRp(((Gyx10a) xbU7b).dUI84, iArrOZ7qYn);
        VI3TfJlk.osx7Pl0E(iArrOZ7qYn, this.dUI84, iArrOZ7qYn);
        return new Gyx10a(iArrOZ7qYn);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrOZ7qYn = Cs.XbU7b.oZ7qYn();
        VI3TfJlk.osx7Pl0E(this.dUI84, ((Gyx10a) xbU7b).dUI84, iArrOZ7qYn);
        return new Gyx10a(iArrOZ7qYn);
    }

    public Gyx10a(int[] iArr) {
        this.dUI84 = iArr;
    }
}
