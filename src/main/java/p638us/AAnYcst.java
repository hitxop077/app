package p638us;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst implements GU39Hcg {
    public HicDZW aXYSYCVY(HicDZW hicDZW) {
        return RFQ3AA8.aXYSYCVY(hicDZW);
    }

    public abstract HicDZW eLbhX59K(HicDZW hicDZW, BigInteger bigInteger);

    @Override // p638us.GU39Hcg
    public HicDZW eszJ2B0a(HicDZW hicDZW, BigInteger bigInteger) {
        int iSignum = bigInteger.signum();
        if (iSignum == 0 || hicDZW.n84TFkA9()) {
            return hicDZW.rjljd6i().bsO5Vo();
        }
        HicDZW hicDZWELbhX59K = eLbhX59K(hicDZW, bigInteger.abs());
        if (iSignum <= 0) {
            hicDZWELbhX59K = hicDZWELbhX59K.mK94T();
        }
        return aXYSYCVY(hicDZWELbhX59K);
    }
}
