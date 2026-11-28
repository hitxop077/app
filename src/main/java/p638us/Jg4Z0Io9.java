package p638us;

import java.math.BigInteger;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public class Jg4Z0Io9 extends AAnYcst {
    @Override // p638us.AAnYcst
    public HicDZW eLbhX59K(HicDZW hicDZW, BigInteger bigInteger) {
        HicDZW hicDZWEszJ2B0a;
        XR9Xco xR9XcoQ1ORKN = H8UuVVi.q1ORKN(hicDZW, H8UuVVi.rjljd6i(bigInteger.bitLength()), true);
        HicDZW[] hicDZWArrELbhX59K = xR9XcoQ1ORKN.eLbhX59K();
        HicDZW[] hicDZWArrZDWsfFRp = xR9XcoQ1ORKN.zDWsfFRp();
        int iDUI84 = xR9XcoQ1ORKN.dUI84();
        int[] iArrIvfTYNl = H8UuVVi.ivfTYNl(iDUI84, bigInteger);
        HicDZW hicDZWBsO5Vo = hicDZW.rjljd6i().bsO5Vo();
        int length = iArrIvfTYNl.length;
        if (length > 1) {
            length--;
            int i10 = iArrIvfTYNl[length];
            int i11 = i10 >> 16;
            int i12 = i10 & 65535;
            int iAbs = Math.abs(i11);
            HicDZW[] hicDZWArr = i11 < 0 ? hicDZWArrZDWsfFRp : hicDZWArrELbhX59K;
            if ((iAbs << 2) < (1 << iDUI84)) {
                int iEszJ2B0a = HicDZW.eszJ2B0a(iAbs);
                int i13 = iDUI84 - (32 - iEszJ2B0a);
                hicDZWEszJ2B0a = hicDZWArr[((1 << (iDUI84 - 1)) - 1) >>> 1].eszJ2B0a(hicDZWArr[(((iAbs ^ (1 << (31 - iEszJ2B0a))) << i13) + 1) >>> 1]);
                i12 -= i13;
            } else {
                hicDZWEszJ2B0a = hicDZWArr[iAbs >>> 1];
            }
            hicDZWBsO5Vo = hicDZWEszJ2B0a.ceTXybVl(i12);
        }
        while (length > 0) {
            length--;
            int i14 = iArrIvfTYNl[length];
            int i15 = i14 >> 16;
            hicDZWBsO5Vo = hicDZWBsO5Vo.f4bPf((i15 < 0 ? hicDZWArrZDWsfFRp : hicDZWArrELbhX59K)[Math.abs(i15) >>> 1]).ceTXybVl(i14 & 65535);
        }
        return hicDZWBsO5Vo;
    }
}
