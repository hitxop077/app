package p726xs;

import Cs.N1vNRFSd;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73"));
    public int[] dUI84;

    public VVpVRy(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R2FieldElement");
        }
        this.dUI84 = Bv3FS.eLbhX59K(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        Bv3FS.aXYSYCVY(this.dUI84, iArrZDWsfFRp);
        return new VVpVRy(iArrZDWsfFRp);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        Bv3FS.zDWsfFRp(this.dUI84, iArrZDWsfFRp);
        return new VVpVRy(iArrZDWsfFRp);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof VVpVRy) {
            return N1vNRFSd.osx7Pl0E(this.dUI84, ((VVpVRy) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        Bv3FS.eszJ2B0a(this.dUI84, ((VVpVRy) xbU7b).dUI84, iArrZDWsfFRp);
        return new VVpVRy(iArrZDWsfFRp);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 5);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        Bv3FS.yxejkub(this.dUI84, ((VVpVRy) xbU7b).dUI84, iArrZDWsfFRp);
        return new VVpVRy(iArrZDWsfFRp);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return N1vNRFSd.zPJpxWz(this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return oZ7qYn.bitLength();
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return N1vNRFSd.n84TFkA9(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return N1vNRFSd.qLLw0g(this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return N1vNRFSd.oZ7qYn(this.dUI84, 0) == 1;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        Bv3FS.oZ7qYn(this.dUI84, iArrZDWsfFRp);
        return new VVpVRy(iArrZDWsfFRp);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (N1vNRFSd.qLLw0g(iArr) || N1vNRFSd.zPJpxWz(iArr)) {
            return this;
        }
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        Bv3FS.uTIfLNK0(iArr, iArrZDWsfFRp);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp, iArr, iArrZDWsfFRp);
        int[] iArrZDWsfFRp2 = N1vNRFSd.zDWsfFRp();
        Bv3FS.uTIfLNK0(iArrZDWsfFRp, iArrZDWsfFRp2);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp2, iArr, iArrZDWsfFRp2);
        int[] iArrZDWsfFRp3 = N1vNRFSd.zDWsfFRp();
        Bv3FS.uTIfLNK0(iArrZDWsfFRp2, iArrZDWsfFRp3);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp3, iArr, iArrZDWsfFRp3);
        int[] iArrZDWsfFRp4 = N1vNRFSd.zDWsfFRp();
        Bv3FS.uYRSwDm(iArrZDWsfFRp3, 3, iArrZDWsfFRp4);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp4, iArrZDWsfFRp2, iArrZDWsfFRp4);
        Bv3FS.uYRSwDm(iArrZDWsfFRp4, 7, iArrZDWsfFRp3);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp3, iArrZDWsfFRp4, iArrZDWsfFRp3);
        Bv3FS.uYRSwDm(iArrZDWsfFRp3, 3, iArrZDWsfFRp4);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp4, iArrZDWsfFRp2, iArrZDWsfFRp4);
        int[] iArrZDWsfFRp5 = N1vNRFSd.zDWsfFRp();
        Bv3FS.uYRSwDm(iArrZDWsfFRp4, 14, iArrZDWsfFRp5);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp5, iArrZDWsfFRp3, iArrZDWsfFRp5);
        Bv3FS.uYRSwDm(iArrZDWsfFRp5, 31, iArrZDWsfFRp3);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp3, iArrZDWsfFRp5, iArrZDWsfFRp3);
        Bv3FS.uYRSwDm(iArrZDWsfFRp3, 62, iArrZDWsfFRp5);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp5, iArrZDWsfFRp3, iArrZDWsfFRp5);
        Bv3FS.uYRSwDm(iArrZDWsfFRp5, 3, iArrZDWsfFRp3);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp3, iArrZDWsfFRp2, iArrZDWsfFRp3);
        Bv3FS.uYRSwDm(iArrZDWsfFRp3, 18, iArrZDWsfFRp3);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp3, iArrZDWsfFRp4, iArrZDWsfFRp3);
        Bv3FS.uYRSwDm(iArrZDWsfFRp3, 2, iArrZDWsfFRp3);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp3, iArr, iArrZDWsfFRp3);
        Bv3FS.uYRSwDm(iArrZDWsfFRp3, 3, iArrZDWsfFRp3);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp3, iArrZDWsfFRp, iArrZDWsfFRp3);
        Bv3FS.uYRSwDm(iArrZDWsfFRp3, 6, iArrZDWsfFRp3);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp3, iArrZDWsfFRp2, iArrZDWsfFRp3);
        Bv3FS.uYRSwDm(iArrZDWsfFRp3, 2, iArrZDWsfFRp3);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp3, iArr, iArrZDWsfFRp3);
        Bv3FS.uTIfLNK0(iArrZDWsfFRp3, iArrZDWsfFRp);
        if (N1vNRFSd.osx7Pl0E(iArr, iArrZDWsfFRp)) {
            return new VVpVRy(iArrZDWsfFRp3);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        Bv3FS.uTIfLNK0(this.dUI84, iArrZDWsfFRp);
        return new VVpVRy(iArrZDWsfFRp);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        Bv3FS.zDWsfFRp(((VVpVRy) xbU7b).dUI84, iArrZDWsfFRp);
        Bv3FS.osx7Pl0E(iArrZDWsfFRp, this.dUI84, iArrZDWsfFRp);
        return new VVpVRy(iArrZDWsfFRp);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        Bv3FS.osx7Pl0E(this.dUI84, ((VVpVRy) xbU7b).dUI84, iArrZDWsfFRp);
        return new VVpVRy(iArrZDWsfFRp);
    }

    public VVpVRy(int[] iArr) {
        this.dUI84 = iArr;
    }
}
