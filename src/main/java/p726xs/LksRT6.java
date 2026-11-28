package p726xs;

import Cs.W7Cnq5;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class LksRT6 extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFE56D"));
    public static final int[] rjljd6i = {868209154, -587542221, 579297866, -1014948952, -1470801668, 514782679, -1897982644};
    public int[] dUI84;

    public LksRT6(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224K1FieldElement");
        }
        this.dUI84 = H8UuVVi.eLbhX59K(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        H8UuVVi.aXYSYCVY(this.dUI84, iArrDUI84);
        return new LksRT6(iArrDUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        H8UuVVi.zDWsfFRp(this.dUI84, iArrDUI84);
        return new LksRT6(iArrDUI84);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LksRT6) {
            return W7Cnq5.zPJpxWz(this.dUI84, ((LksRT6) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        H8UuVVi.eszJ2B0a(this.dUI84, ((LksRT6) xbU7b).dUI84, iArrDUI84);
        return new LksRT6(iArrDUI84);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 7);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        H8UuVVi.yxejkub(this.dUI84, ((LksRT6) xbU7b).dUI84, iArrDUI84);
        return new LksRT6(iArrDUI84);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return W7Cnq5.yxejkub(this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return oZ7qYn.bitLength();
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return W7Cnq5.nyeBEo(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return W7Cnq5.mTWLV(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return W7Cnq5.q1ORKN(this.dUI84, 0) == 1;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        H8UuVVi.oZ7qYn(this.dUI84, iArrDUI84);
        return new LksRT6(iArrDUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (W7Cnq5.mTWLV(iArr) || W7Cnq5.yxejkub(iArr)) {
            return this;
        }
        int[] iArrDUI84 = W7Cnq5.dUI84();
        H8UuVVi.uTIfLNK0(iArr, iArrDUI84);
        H8UuVVi.osx7Pl0E(iArrDUI84, iArr, iArrDUI84);
        H8UuVVi.uTIfLNK0(iArrDUI84, iArrDUI84);
        H8UuVVi.osx7Pl0E(iArrDUI84, iArr, iArrDUI84);
        int[] iArrDUI85 = W7Cnq5.dUI84();
        H8UuVVi.uTIfLNK0(iArrDUI84, iArrDUI85);
        H8UuVVi.osx7Pl0E(iArrDUI85, iArr, iArrDUI85);
        int[] iArrDUI86 = W7Cnq5.dUI84();
        H8UuVVi.uYRSwDm(iArrDUI85, 4, iArrDUI86);
        H8UuVVi.osx7Pl0E(iArrDUI86, iArrDUI85, iArrDUI86);
        int[] iArrDUI87 = W7Cnq5.dUI84();
        H8UuVVi.uYRSwDm(iArrDUI86, 3, iArrDUI87);
        H8UuVVi.osx7Pl0E(iArrDUI87, iArrDUI84, iArrDUI87);
        H8UuVVi.uYRSwDm(iArrDUI87, 8, iArrDUI87);
        H8UuVVi.osx7Pl0E(iArrDUI87, iArrDUI86, iArrDUI87);
        H8UuVVi.uYRSwDm(iArrDUI87, 4, iArrDUI86);
        H8UuVVi.osx7Pl0E(iArrDUI86, iArrDUI85, iArrDUI86);
        H8UuVVi.uYRSwDm(iArrDUI86, 19, iArrDUI85);
        H8UuVVi.osx7Pl0E(iArrDUI85, iArrDUI87, iArrDUI85);
        int[] iArrDUI88 = W7Cnq5.dUI84();
        H8UuVVi.uYRSwDm(iArrDUI85, 42, iArrDUI88);
        H8UuVVi.osx7Pl0E(iArrDUI88, iArrDUI85, iArrDUI88);
        H8UuVVi.uYRSwDm(iArrDUI88, 23, iArrDUI85);
        H8UuVVi.osx7Pl0E(iArrDUI85, iArrDUI86, iArrDUI85);
        H8UuVVi.uYRSwDm(iArrDUI85, 84, iArrDUI86);
        H8UuVVi.osx7Pl0E(iArrDUI86, iArrDUI88, iArrDUI86);
        H8UuVVi.uYRSwDm(iArrDUI86, 20, iArrDUI86);
        H8UuVVi.osx7Pl0E(iArrDUI86, iArrDUI87, iArrDUI86);
        H8UuVVi.uYRSwDm(iArrDUI86, 3, iArrDUI86);
        H8UuVVi.osx7Pl0E(iArrDUI86, iArr, iArrDUI86);
        H8UuVVi.uYRSwDm(iArrDUI86, 2, iArrDUI86);
        H8UuVVi.osx7Pl0E(iArrDUI86, iArr, iArrDUI86);
        H8UuVVi.uYRSwDm(iArrDUI86, 4, iArrDUI86);
        H8UuVVi.osx7Pl0E(iArrDUI86, iArrDUI84, iArrDUI86);
        H8UuVVi.uTIfLNK0(iArrDUI86, iArrDUI86);
        H8UuVVi.uTIfLNK0(iArrDUI86, iArrDUI88);
        if (W7Cnq5.zPJpxWz(iArr, iArrDUI88)) {
            return new LksRT6(iArrDUI86);
        }
        H8UuVVi.osx7Pl0E(iArrDUI86, rjljd6i, iArrDUI86);
        H8UuVVi.uTIfLNK0(iArrDUI86, iArrDUI88);
        if (W7Cnq5.zPJpxWz(iArr, iArrDUI88)) {
            return new LksRT6(iArrDUI86);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        H8UuVVi.uTIfLNK0(this.dUI84, iArrDUI84);
        return new LksRT6(iArrDUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        H8UuVVi.zDWsfFRp(((LksRT6) xbU7b).dUI84, iArrDUI84);
        H8UuVVi.osx7Pl0E(iArrDUI84, this.dUI84, iArrDUI84);
        return new LksRT6(iArrDUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        H8UuVVi.osx7Pl0E(this.dUI84, ((LksRT6) xbU7b).dUI84, iArrDUI84);
        return new LksRT6(iArrDUI84);
    }

    public LksRT6(int[] iArr) {
        this.dUI84 = iArr;
    }
}
