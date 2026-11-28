package p638us;

import Cs.SFMiYa;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends AAnYcst {
    @Override // p638us.AAnYcst
    public HicDZW eLbhX59K(HicDZW hicDZW, BigInteger bigInteger) {
        N1vNRFSd n1vNRFSdRjljd6i = hicDZW.rjljd6i();
        int iEszJ2B0a = VVpVRy.eszJ2B0a(n1vNRFSdRjljd6i);
        if (bigInteger.bitLength() > iEszJ2B0a) {
            throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
        }
        Bv3FS bv3FSAXYSYCVY = VVpVRy.aXYSYCVY(hicDZW);
        W7Cnq5 w7Cnq5EszJ2B0a = bv3FSAXYSYCVY.eszJ2B0a();
        int iELbhX59K = bv3FSAXYSYCVY.eLbhX59K();
        int i10 = ((iEszJ2B0a + iELbhX59K) - 1) / iELbhX59K;
        HicDZW hicDZWBsO5Vo = n1vNRFSdRjljd6i.bsO5Vo();
        int i11 = iELbhX59K * i10;
        int[] iArrRJCQt16 = SFMiYa.rJCQt16(i11, bigInteger);
        int i12 = i11 - 1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = 0;
            for (int i15 = i12 - i13; i15 >= 0; i15 -= i10) {
                int i16 = iArrRJCQt16[i15 >>> 5] >>> (i15 & 31);
                i14 = ((i14 ^ (i16 >>> 1)) << 1) ^ i16;
            }
            hicDZWBsO5Vo = hicDZWBsO5Vo.f4bPf(w7Cnq5EszJ2B0a.eszJ2B0a(i14));
        }
        return hicDZWBsO5Vo.eszJ2B0a(bv3FSAXYSYCVY.aXYSYCVY());
    }
}
