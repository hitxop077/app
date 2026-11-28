package p726xs;

import Cs.RFQ3AA8;
import Cs.SFMiYa;
import Cs.W7Cnq5;
import java.math.BigInteger;
import p638us.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class AliKj1I extends XbU7b.AAnYcst {
    public static final BigInteger oZ7qYn = new BigInteger(1, xt.XbU7b.aXYSYCVY("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF000000000000000000000001"));
    public int[] dUI84;

    public AliKj1I(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(oZ7qYn) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP224R1FieldElement");
        }
        this.dUI84 = PGzD6265.zDWsfFRp(bigInteger);
    }

    public static void bsO5Vo(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5) {
        W7Cnq5.osx7Pl0E(iArr, iArr4);
        int[] iArrDUI84 = W7Cnq5.dUI84();
        int[] iArrDUI85 = W7Cnq5.dUI84();
        for (int i10 = 0; i10 < 7; i10++) {
            W7Cnq5.osx7Pl0E(iArr2, iArrDUI84);
            W7Cnq5.osx7Pl0E(iArr3, iArrDUI85);
            int i11 = 1 << i10;
            while (true) {
                i11--;
                if (i11 >= 0) {
                    sMxPLer(iArr2, iArr3, iArr4, iArr5);
                }
            }
            n84TFkA9(iArr, iArrDUI84, iArrDUI85, iArr2, iArr3, iArr4, iArr5);
        }
    }

    public static boolean c1pvtY(int[] iArr) {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        int[] iArrDUI85 = W7Cnq5.dUI84();
        W7Cnq5.osx7Pl0E(iArr, iArrDUI84);
        for (int i10 = 0; i10 < 7; i10++) {
            W7Cnq5.osx7Pl0E(iArrDUI84, iArrDUI85);
            PGzD6265.yxejkub(iArrDUI84, 1 << i10, iArrDUI84);
            PGzD6265.dUI84(iArrDUI84, iArrDUI85, iArrDUI84);
        }
        PGzD6265.yxejkub(iArrDUI84, 95, iArrDUI84);
        return W7Cnq5.yxejkub(iArrDUI84);
    }

    public static boolean eImdmIyv(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        W7Cnq5.osx7Pl0E(iArr2, iArrDUI84);
        int[] iArrDUI85 = W7Cnq5.dUI84();
        iArrDUI85[0] = 1;
        int[] iArrDUI86 = W7Cnq5.dUI84();
        bsO5Vo(iArr, iArrDUI84, iArrDUI85, iArrDUI86, iArr3);
        int[] iArrDUI87 = W7Cnq5.dUI84();
        int[] iArrDUI88 = W7Cnq5.dUI84();
        for (int i10 = 1; i10 < 96; i10++) {
            W7Cnq5.osx7Pl0E(iArrDUI84, iArrDUI87);
            W7Cnq5.osx7Pl0E(iArrDUI85, iArrDUI88);
            sMxPLer(iArrDUI84, iArrDUI85, iArrDUI86, iArr3);
            if (W7Cnq5.mTWLV(iArrDUI84)) {
                PGzD6265.ivfTYNl(iArrDUI88, iArr3);
                PGzD6265.dUI84(iArr3, iArrDUI87, iArr3);
                return true;
            }
        }
        return false;
    }

    public static void n84TFkA9(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, int[] iArr7) {
        PGzD6265.dUI84(iArr5, iArr3, iArr7);
        PGzD6265.dUI84(iArr7, iArr, iArr7);
        PGzD6265.dUI84(iArr4, iArr2, iArr6);
        PGzD6265.eszJ2B0a(iArr6, iArr7, iArr6);
        PGzD6265.dUI84(iArr4, iArr3, iArr7);
        W7Cnq5.osx7Pl0E(iArr6, iArr4);
        PGzD6265.dUI84(iArr5, iArr2, iArr5);
        PGzD6265.eszJ2B0a(iArr5, iArr7, iArr5);
        PGzD6265.uYRSwDm(iArr5, iArr6);
        PGzD6265.dUI84(iArr6, iArr, iArr6);
    }

    public static void sMxPLer(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        PGzD6265.dUI84(iArr2, iArr, iArr2);
        PGzD6265.jAM6dcNA(iArr2, iArr2);
        PGzD6265.uYRSwDm(iArr, iArr4);
        PGzD6265.eszJ2B0a(iArr3, iArr4, iArr);
        PGzD6265.dUI84(iArr3, iArr4, iArr3);
        PGzD6265.uTIfLNK0(SFMiYa.aNB31q(7, iArr3, 2, 0), iArr3);
    }

    @Override // p638us.XbU7b
    public XbU7b aXYSYCVY() {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        PGzD6265.aXYSYCVY(this.dUI84, iArrDUI84);
        return new AliKj1I(iArrDUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b dUI84() {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        PGzD6265.ivfTYNl(this.dUI84, iArrDUI84);
        return new AliKj1I(iArrDUI84);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AliKj1I) {
            return W7Cnq5.zPJpxWz(this.dUI84, ((AliKj1I) obj).dUI84);
        }
        return false;
    }

    @Override // p638us.XbU7b
    public XbU7b eszJ2B0a(XbU7b xbU7b) {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        PGzD6265.eszJ2B0a(this.dUI84, ((AliKj1I) xbU7b).dUI84, iArrDUI84);
        return new AliKj1I(iArrDUI84);
    }

    public int hashCode() {
        return oZ7qYn.hashCode() ^ MY3jR.f4bPf(this.dUI84, 0, 7);
    }

    @Override // p638us.XbU7b
    public XbU7b jAM6dcNA(XbU7b xbU7b) {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        PGzD6265.rJCQt16(this.dUI84, ((AliKj1I) xbU7b).dUI84, iArrDUI84);
        return new AliKj1I(iArrDUI84);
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
        PGzD6265.rjljd6i(this.dUI84, iArrDUI84);
        return new AliKj1I(iArrDUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b uYRSwDm() {
        int[] iArr = this.dUI84;
        if (W7Cnq5.mTWLV(iArr) || W7Cnq5.yxejkub(iArr)) {
            return this;
        }
        int[] iArrDUI84 = W7Cnq5.dUI84();
        PGzD6265.rjljd6i(iArr, iArrDUI84);
        int[] iArrJAM6dcNA = RFQ3AA8.jAM6dcNA(PGzD6265.eszJ2B0a);
        int[] iArrDUI85 = W7Cnq5.dUI84();
        if (!c1pvtY(iArr)) {
            return null;
        }
        while (!eImdmIyv(iArrDUI84, iArrJAM6dcNA, iArrDUI85)) {
            PGzD6265.aXYSYCVY(iArrJAM6dcNA, iArrJAM6dcNA);
        }
        PGzD6265.uYRSwDm(iArrDUI85, iArrJAM6dcNA);
        if (W7Cnq5.zPJpxWz(iArr, iArrJAM6dcNA)) {
            return new AliKj1I(iArrDUI85);
        }
        return null;
    }

    @Override // p638us.XbU7b
    public XbU7b yxejkub() {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        PGzD6265.uYRSwDm(this.dUI84, iArrDUI84);
        return new AliKj1I(iArrDUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b zDWsfFRp(XbU7b xbU7b) {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        PGzD6265.ivfTYNl(((AliKj1I) xbU7b).dUI84, iArrDUI84);
        PGzD6265.dUI84(iArrDUI84, this.dUI84, iArrDUI84);
        return new AliKj1I(iArrDUI84);
    }

    @Override // p638us.XbU7b
    public XbU7b zPJpxWz(XbU7b xbU7b) {
        int[] iArrDUI84 = W7Cnq5.dUI84();
        PGzD6265.dUI84(this.dUI84, ((AliKj1I) xbU7b).dUI84, iArrDUI84);
        return new AliKj1I(iArrDUI84);
    }

    public AliKj1I(int[] iArr) {
        this.dUI84 = iArr;
    }
}
