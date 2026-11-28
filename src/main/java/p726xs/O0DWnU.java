package p726xs;

import Cs.SFMiYa;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class O0DWnU extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFF0000000000000000FFFFFFFF"));
    public int[] dUI84;

    public O0DWnU(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP384R1FieldElement");
        }
        this.dUI84 = UvR31Td.ivfTYNl(bigInteger);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(12);
        UvR31Td.eLbhX59K(this.dUI84, iArrQ1ORKN);
        return new O0DWnU(iArrQ1ORKN);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(12);
        UvR31Td.osx7Pl0E(this.dUI84, iArrQ1ORKN);
        return new O0DWnU(iArrQ1ORKN);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof O0DWnU) {
            return SFMiYa.mTWLV(12, this.dUI84, ((O0DWnU) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(12);
        UvR31Td.eszJ2B0a(this.dUI84, ((O0DWnU) xbU7b).dUI84, iArrQ1ORKN);
        return new O0DWnU(iArrQ1ORKN);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 12);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(12);
        UvR31Td.rtsRj(this.dUI84, ((O0DWnU) xbU7b).dUI84, iArrQ1ORKN);
        return new O0DWnU(iArrQ1ORKN);
    }

    @Override // p638us.XbU7b
    public boolean oZ7qYn() {
        return SFMiYa.mK94T(12, this.dUI84);
    }

    @Override // p638us.XbU7b
    public int osx7Pl0E() {
        return oZ7qYn.bitLength();
    }

    @Override // p638us.XbU7b
    public BigInteger oyaOvpOs() {
        return SFMiYa.jNLC3lHE(12, this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rjljd6i() {
        return SFMiYa.eTQUrp(12, this.dUI84);
    }

    @Override // p638us.XbU7b
    public boolean rtsRj() {
        return SFMiYa.rtsRj(this.dUI84, 0) == 1;
    }

    @Override // p638us.XbU7b
    public XbU7b uTIfLNK0() {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(12);
        UvR31Td.zPJpxWz(this.dUI84, iArrQ1ORKN);
        return new O0DWnU(iArrQ1ORKN);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (SFMiYa.eTQUrp(12, iArr) || SFMiYa.mK94T(12, iArr)) {
            return this;
        }
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(24);
        int[] iArrQ1ORKN2 = SFMiYa.q1ORKN(12);
        int[] iArrQ1ORKN3 = SFMiYa.q1ORKN(12);
        int[] iArrQ1ORKN4 = SFMiYa.q1ORKN(12);
        int[] iArrQ1ORKN5 = SFMiYa.q1ORKN(12);
        UvR31Td.mTWLV(iArr, iArrQ1ORKN2, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN2, iArr, iArrQ1ORKN2, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN2, 2, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN3, iArrQ1ORKN2, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.mTWLV(iArrQ1ORKN3, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN3, iArr, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN3, 5, iArrQ1ORKN4, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN4, iArrQ1ORKN3, iArrQ1ORKN4, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN4, 5, iArrQ1ORKN5, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN5, iArrQ1ORKN3, iArrQ1ORKN5, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN5, 15, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN3, iArrQ1ORKN5, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN3, 2, iArrQ1ORKN4, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN2, iArrQ1ORKN4, iArrQ1ORKN2, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN4, 28, iArrQ1ORKN4, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN3, iArrQ1ORKN4, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN3, 60, iArrQ1ORKN4, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN4, iArrQ1ORKN3, iArrQ1ORKN4, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN4, 120, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN3, iArrQ1ORKN4, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN3, 15, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN3, iArrQ1ORKN5, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN3, 33, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN3, iArrQ1ORKN2, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN3, 64, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rjljd6i(iArrQ1ORKN3, iArr, iArrQ1ORKN3, iArrQ1ORKN);
        UvR31Td.rJCQt16(iArrQ1ORKN3, 30, iArrQ1ORKN2, iArrQ1ORKN);
        UvR31Td.mTWLV(iArrQ1ORKN2, iArrQ1ORKN3, iArrQ1ORKN);
        if (SFMiYa.mTWLV(12, iArr, iArrQ1ORKN3)) {
            return new O0DWnU(iArrQ1ORKN2);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(12);
        UvR31Td.yxejkub(this.dUI84, iArrQ1ORKN);
        return new O0DWnU(iArrQ1ORKN);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(12);
        UvR31Td.osx7Pl0E(((O0DWnU) xbU7b).dUI84, iArrQ1ORKN);
        UvR31Td.oZ7qYn(iArrQ1ORKN, this.dUI84, iArrQ1ORKN);
        return new O0DWnU(iArrQ1ORKN);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(12);
        UvR31Td.oZ7qYn(this.dUI84, ((O0DWnU) xbU7b).dUI84, iArrQ1ORKN);
        return new O0DWnU(iArrQ1ORKN);
    }

    public O0DWnU(int[] iArr) {
        this.dUI84 = iArr;
    }
}
