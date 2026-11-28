package p638us;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class LksRT6 extends AAnYcst {

    public static class MY3jR implements VI3TfJlk {
        public final /* synthetic */ byte aXYSYCVY;
        public final /* synthetic */ HicDZW.AAnYcst eszJ2B0a;

        public MY3jR(HicDZW.AAnYcst aAnYcst, byte b10) {
            this.eszJ2B0a = aAnYcst;
            this.aXYSYCVY = b10;
        }

        @Override // p638us.VI3TfJlk
        public Gyx10a eszJ2B0a(Gyx10a gyx10a) {
            if (gyx10a instanceof RkdvoZ) {
                return gyx10a;
            }
            RkdvoZ rkdvoZ = new RkdvoZ();
            rkdvoZ.aXYSYCVY(AXWzg4r.zDWsfFRp(this.eszJ2B0a, this.aXYSYCVY));
            return rkdvoZ;
        }
    }

    public static HicDZW.AAnYcst zDWsfFRp(HicDZW.AAnYcst aAnYcst, byte[] bArr) {
        N1vNRFSd.AAnYcst aAnYcst2 = (N1vNRFSd.AAnYcst) aAnYcst.rjljd6i();
        HicDZW.AAnYcst[] aAnYcstArrEszJ2B0a = ((RkdvoZ) aAnYcst2.jdF33N(aAnYcst, "bc_wtnaf", new MY3jR(aAnYcst, aAnYcst2.yxejkub().oyaOvpOs().byteValue()))).eszJ2B0a();
        HicDZW.AAnYcst[] aAnYcstArr = new HicDZW.AAnYcst[aAnYcstArrEszJ2B0a.length];
        for (int i10 = 0; i10 < aAnYcstArrEszJ2B0a.length; i10++) {
            aAnYcstArr[i10] = (HicDZW.AAnYcst) aAnYcstArrEszJ2B0a[i10].mK94T();
        }
        HicDZW.AAnYcst aAnYcst3 = (HicDZW.AAnYcst) aAnYcst.rjljd6i().bsO5Vo();
        int i11 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i11++;
            byte b10 = bArr[length];
            if (b10 != 0) {
                aAnYcst3 = (HicDZW.AAnYcst) aAnYcst3.myMyVU(i11).eszJ2B0a(b10 > 0 ? aAnYcstArrEszJ2B0a[b10 >>> 1] : aAnYcstArr[(-b10) >>> 1]);
                i11 = 0;
            }
        }
        return i11 > 0 ? aAnYcst3.myMyVU(i11) : aAnYcst3;
    }

    @Override // p638us.AAnYcst
    public HicDZW eLbhX59K(HicDZW hicDZW, BigInteger bigInteger) {
        if (!(hicDZW instanceof HicDZW.AAnYcst)) {
            throw new IllegalArgumentException("Only ECPoint.AbstractF2m can be used in WTauNafMultiplier");
        }
        HicDZW.AAnYcst aAnYcst = (HicDZW.AAnYcst) hicDZW;
        N1vNRFSd.AAnYcst aAnYcst2 = (N1vNRFSd.AAnYcst) aAnYcst.rjljd6i();
        byte bByteValue = aAnYcst2.yxejkub().oyaOvpOs().byteValue();
        byte bELbhX59K = AXWzg4r.eLbhX59K(bByteValue);
        return ivfTYNl(aAnYcst, AXWzg4r.qLLw0g(aAnYcst2, bigInteger, bByteValue, bELbhX59K, (byte) 10), bByteValue, bELbhX59K);
    }

    public final HicDZW.AAnYcst ivfTYNl(HicDZW.AAnYcst aAnYcst, IMpOqqn iMpOqqn, byte b10, byte b11) {
        return zDWsfFRp(aAnYcst, AXWzg4r.uTIfLNK0(b11, iMpOqqn, 4, AXWzg4r.oZ7qYn(b11, 4).intValue(), b10 == 0 ? AXWzg4r.zDWsfFRp : AXWzg4r.osx7Pl0E));
    }
}
