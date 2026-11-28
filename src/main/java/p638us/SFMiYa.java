package p638us;

import java.math.BigInteger;
import p755ys.LNd998w;
import p755ys.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa extends AAnYcst {
    public final LNd998w aXYSYCVY;
    public final N1vNRFSd eszJ2B0a;

    public SFMiYa(N1vNRFSd n1vNRFSd, LNd998w lNd998w) {
        if (n1vNRFSd == null || n1vNRFSd.eImdmIyv() == null) {
            throw new IllegalArgumentException("Need curve with known group order");
        }
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = lNd998w;
    }

    @Override // p638us.AAnYcst
    public HicDZW eLbhX59K(HicDZW hicDZW, BigInteger bigInteger) {
        if (!this.eszJ2B0a.uTIfLNK0(hicDZW.rjljd6i())) {
            throw new IllegalStateException();
        }
        BigInteger[] bigIntegerArrEszJ2B0a = this.aXYSYCVY.eszJ2B0a(bigInteger.mod(hicDZW.rjljd6i().eImdmIyv()));
        BigInteger bigInteger2 = bigIntegerArrEszJ2B0a[0];
        BigInteger bigInteger3 = bigIntegerArrEszJ2B0a[1];
        return this.aXYSYCVY.aXYSYCVY() ? RFQ3AA8.ivfTYNl(this.aXYSYCVY, hicDZW, bigInteger2, bigInteger3) : RFQ3AA8.zDWsfFRp(hicDZW, bigInteger2, RFQ3AA8.eLbhX59K(this.aXYSYCVY, hicDZW), bigInteger3);
    }
}
