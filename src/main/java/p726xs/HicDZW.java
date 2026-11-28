package p726xs;

import Cs.N1vNRFSd;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFF"));
    public int[] dUI84;

    public HicDZW(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP160R1FieldElement");
        }
        this.dUI84 = GU39Hcg.eLbhX59K(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        GU39Hcg.aXYSYCVY(this.dUI84, iArrZDWsfFRp);
        return new HicDZW(iArrZDWsfFRp);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        GU39Hcg.zDWsfFRp(this.dUI84, iArrZDWsfFRp);
        return new HicDZW(iArrZDWsfFRp);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof HicDZW) {
            return N1vNRFSd.osx7Pl0E(this.dUI84, ((HicDZW) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        GU39Hcg.eszJ2B0a(this.dUI84, ((HicDZW) xbU7b).dUI84, iArrZDWsfFRp);
        return new HicDZW(iArrZDWsfFRp);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 5);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        GU39Hcg.yxejkub(this.dUI84, ((HicDZW) xbU7b).dUI84, iArrZDWsfFRp);
        return new HicDZW(iArrZDWsfFRp);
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
        GU39Hcg.oZ7qYn(this.dUI84, iArrZDWsfFRp);
        return new HicDZW(iArrZDWsfFRp);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (N1vNRFSd.qLLw0g(iArr) || N1vNRFSd.zPJpxWz(iArr)) {
            return this;
        }
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        GU39Hcg.uTIfLNK0(iArr, iArrZDWsfFRp);
        GU39Hcg.osx7Pl0E(iArrZDWsfFRp, iArr, iArrZDWsfFRp);
        int[] iArrZDWsfFRp2 = N1vNRFSd.zDWsfFRp();
        GU39Hcg.uYRSwDm(iArrZDWsfFRp, 2, iArrZDWsfFRp2);
        GU39Hcg.osx7Pl0E(iArrZDWsfFRp2, iArrZDWsfFRp, iArrZDWsfFRp2);
        GU39Hcg.uYRSwDm(iArrZDWsfFRp2, 4, iArrZDWsfFRp);
        GU39Hcg.osx7Pl0E(iArrZDWsfFRp, iArrZDWsfFRp2, iArrZDWsfFRp);
        GU39Hcg.uYRSwDm(iArrZDWsfFRp, 8, iArrZDWsfFRp2);
        GU39Hcg.osx7Pl0E(iArrZDWsfFRp2, iArrZDWsfFRp, iArrZDWsfFRp2);
        GU39Hcg.uYRSwDm(iArrZDWsfFRp2, 16, iArrZDWsfFRp);
        GU39Hcg.osx7Pl0E(iArrZDWsfFRp, iArrZDWsfFRp2, iArrZDWsfFRp);
        GU39Hcg.uYRSwDm(iArrZDWsfFRp, 32, iArrZDWsfFRp2);
        GU39Hcg.osx7Pl0E(iArrZDWsfFRp2, iArrZDWsfFRp, iArrZDWsfFRp2);
        GU39Hcg.uYRSwDm(iArrZDWsfFRp2, 64, iArrZDWsfFRp);
        GU39Hcg.osx7Pl0E(iArrZDWsfFRp, iArrZDWsfFRp2, iArrZDWsfFRp);
        GU39Hcg.uTIfLNK0(iArrZDWsfFRp, iArrZDWsfFRp2);
        GU39Hcg.osx7Pl0E(iArrZDWsfFRp2, iArr, iArrZDWsfFRp2);
        GU39Hcg.uYRSwDm(iArrZDWsfFRp2, 29, iArrZDWsfFRp2);
        GU39Hcg.uTIfLNK0(iArrZDWsfFRp2, iArrZDWsfFRp);
        if (N1vNRFSd.osx7Pl0E(iArr, iArrZDWsfFRp)) {
            return new HicDZW(iArrZDWsfFRp2);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        GU39Hcg.uTIfLNK0(this.dUI84, iArrZDWsfFRp);
        return new HicDZW(iArrZDWsfFRp);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        GU39Hcg.zDWsfFRp(((HicDZW) xbU7b).dUI84, iArrZDWsfFRp);
        GU39Hcg.osx7Pl0E(iArrZDWsfFRp, this.dUI84, iArrZDWsfFRp);
        return new HicDZW(iArrZDWsfFRp);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrZDWsfFRp = N1vNRFSd.zDWsfFRp();
        GU39Hcg.osx7Pl0E(this.dUI84, ((HicDZW) xbU7b).dUI84, iArrZDWsfFRp);
        return new HicDZW(iArrZDWsfFRp);
    }

    public HicDZW(int[] iArr) {
        this.dUI84 = iArr;
    }
}
