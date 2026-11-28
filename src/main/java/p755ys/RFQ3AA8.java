package p755ys;

import java.math.BigInteger;
import p638us.Gyx10a;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RFQ3AA8 {

    public static class MY3jR implements VI3TfJlk {
        public final /* synthetic */ HicDZW aXYSYCVY;
        public final /* synthetic */ p755ys.MY3jR eszJ2B0a;

        public MY3jR(p755ys.MY3jR mY3jR, HicDZW hicDZW) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = hicDZW;
        }

        public final boolean aXYSYCVY(AAnYcst aAnYcst, p755ys.MY3jR mY3jR) {
            return (aAnYcst == null || aAnYcst.eszJ2B0a() != mY3jR || aAnYcst.aXYSYCVY() == null) ? false : true;
        }

        @Override // p638us.VI3TfJlk
        public Gyx10a eszJ2B0a(Gyx10a gyx10a) {
            AAnYcst aAnYcst = gyx10a instanceof AAnYcst ? (AAnYcst) gyx10a : null;
            if (aXYSYCVY(aAnYcst, this.eszJ2B0a)) {
                return aAnYcst;
            }
            HicDZW hicDZWEszJ2B0a = this.eszJ2B0a.eLbhX59K().eszJ2B0a(this.aXYSYCVY);
            AAnYcst aAnYcst2 = new AAnYcst();
            aAnYcst2.eLbhX59K(this.eszJ2B0a);
            aAnYcst2.zDWsfFRp(hicDZWEszJ2B0a);
            return aAnYcst2;
        }
    }

    public static BigInteger[] aXYSYCVY(W7Cnq5 w7Cnq5, BigInteger bigInteger) {
        int iAXYSYCVY = w7Cnq5.aXYSYCVY();
        BigInteger bigIntegerEszJ2B0a = eszJ2B0a(bigInteger, w7Cnq5.eLbhX59K(), iAXYSYCVY);
        BigInteger bigIntegerEszJ2B0a2 = eszJ2B0a(bigInteger, w7Cnq5.zDWsfFRp(), iAXYSYCVY);
        return new BigInteger[]{bigInteger.subtract(bigIntegerEszJ2B0a.multiply(w7Cnq5.ivfTYNl()).add(bigIntegerEszJ2B0a2.multiply(w7Cnq5.dUI84()))), bigIntegerEszJ2B0a.multiply(w7Cnq5.osx7Pl0E()).add(bigIntegerEszJ2B0a2.multiply(w7Cnq5.oZ7qYn())).negate()};
    }

    public static HicDZW eLbhX59K(p755ys.MY3jR mY3jR, HicDZW hicDZW) {
        return ((AAnYcst) hicDZW.rjljd6i().jdF33N(hicDZW, "bc_endo", new MY3jR(mY3jR, hicDZW))).aXYSYCVY();
    }

    public static BigInteger eszJ2B0a(BigInteger bigInteger, BigInteger bigInteger2, int i10) {
        boolean z10 = bigInteger2.signum() < 0;
        BigInteger bigIntegerMultiply = bigInteger.multiply(bigInteger2.abs());
        boolean zTestBit = bigIntegerMultiply.testBit(i10 - 1);
        BigInteger bigIntegerShiftRight = bigIntegerMultiply.shiftRight(i10);
        if (zTestBit) {
            bigIntegerShiftRight = bigIntegerShiftRight.add(LNd998w.aXYSYCVY);
        }
        return z10 ? bigIntegerShiftRight.negate() : bigIntegerShiftRight;
    }
}
