package Sr;

import Or.AliKj1I;
import Or.PGzD6265;
import Or.RkdvoZ;
import Or.TPlO3;
import Or.XR9Xco;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd implements org.bouncycastle.crypto.O5Z56VT6 {
    public static final BigInteger rjljd6i = BigInteger.valueOf(1);
    public RkdvoZ dUI84;
    public SecureRandom oZ7qYn;

    public static BigInteger dUI84(BigInteger bigInteger, int i10) {
        return bigInteger.bitLength() > i10 ? bigInteger.mod(rjljd6i.shiftLeft(i10)) : bigInteger;
    }

    public static BigInteger ivfTYNl(BigInteger bigInteger, SecureRandom secureRandom) {
        return wt.AAnYcst.ivfTYNl(bigInteger.bitLength() - 1, secureRandom);
    }

    public static p638us.XbU7b osx7Pl0E(p638us.N1vNRFSd n1vNRFSd, byte[] bArr) {
        return n1vNRFSd.uYRSwDm(dUI84(new BigInteger(1, wt.MY3jR.sVizei(bArr)), n1vNRFSd.n84TFkA9()));
    }

    public static BigInteger zDWsfFRp(BigInteger bigInteger, p638us.XbU7b xbU7b) {
        return dUI84(xbU7b.oyaOvpOs(), bigInteger.bitLength() - 1);
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public boolean aXYSYCVY(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger.signum() > 0 && bigInteger2.signum() > 0) {
            XR9Xco xR9XcoAXYSYCVY = this.dUI84.aXYSYCVY();
            BigInteger bigIntegerIvfTYNl = xR9XcoAXYSYCVY.ivfTYNl();
            if (bigInteger.compareTo(bigIntegerIvfTYNl) < 0 && bigInteger2.compareTo(bigIntegerIvfTYNl) < 0) {
                p638us.N1vNRFSd n1vNRFSdEszJ2B0a = xR9XcoAXYSYCVY.eszJ2B0a();
                p638us.XbU7b xbU7bOsx7Pl0E = osx7Pl0E(n1vNRFSdEszJ2B0a, bArr);
                if (xbU7bOsx7Pl0E.rjljd6i()) {
                    xbU7bOsx7Pl0E = n1vNRFSdEszJ2B0a.uYRSwDm(rjljd6i);
                }
                p638us.HicDZW hicDZWETQUrp = p638us.RFQ3AA8.jAM6dcNA(xR9XcoAXYSYCVY.aXYSYCVY(), bigInteger2, ((AliKj1I) this.dUI84).eLbhX59K(), bigInteger).eTQUrp();
                if (!hicDZWETQUrp.n84TFkA9() && zDWsfFRp(bigIntegerIvfTYNl, xbU7bOsx7Pl0E.zPJpxWz(hicDZWETQUrp.osx7Pl0E())).compareTo(bigInteger) == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public p638us.GU39Hcg eLbhX59K() {
        return new p638us.Lx1jI();
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public BigInteger[] eszJ2B0a(byte[] bArr) {
        XR9Xco xR9XcoAXYSYCVY = this.dUI84.aXYSYCVY();
        p638us.N1vNRFSd n1vNRFSdEszJ2B0a = xR9XcoAXYSYCVY.eszJ2B0a();
        p638us.XbU7b xbU7bOsx7Pl0E = osx7Pl0E(n1vNRFSdEszJ2B0a, bArr);
        if (xbU7bOsx7Pl0E.rjljd6i()) {
            xbU7bOsx7Pl0E = n1vNRFSdEszJ2B0a.uYRSwDm(rjljd6i);
        }
        BigInteger bigIntegerIvfTYNl = xR9XcoAXYSYCVY.ivfTYNl();
        BigInteger bigIntegerELbhX59K = ((PGzD6265) this.dUI84).eLbhX59K();
        p638us.GU39Hcg gU39HcgELbhX59K = eLbhX59K();
        while (true) {
            BigInteger bigIntegerIvfTYNl2 = ivfTYNl(bigIntegerIvfTYNl, this.oZ7qYn);
            p638us.XbU7b xbU7bOsx7Pl0E2 = gU39HcgELbhX59K.eszJ2B0a(xR9XcoAXYSYCVY.aXYSYCVY(), bigIntegerIvfTYNl2).eTQUrp().osx7Pl0E();
            if (!xbU7bOsx7Pl0E2.rjljd6i()) {
                BigInteger bigIntegerZDWsfFRp = zDWsfFRp(bigIntegerIvfTYNl, xbU7bOsx7Pl0E.zPJpxWz(xbU7bOsx7Pl0E2));
                if (bigIntegerZDWsfFRp.signum() != 0) {
                    BigInteger bigIntegerMod = bigIntegerZDWsfFRp.multiply(bigIntegerELbhX59K).add(bigIntegerIvfTYNl2).mod(bigIntegerIvfTYNl);
                    if (bigIntegerMod.signum() != 0) {
                        return new BigInteger[]{bigIntegerZDWsfFRp, bigIntegerMod};
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // org.bouncycastle.crypto.O5Z56VT6
    public BigInteger getOrder() {
        return this.dUI84.aXYSYCVY().ivfTYNl();
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        RkdvoZ rkdvoZ;
        if (z10) {
            if (jqavh instanceof TPlO3) {
                TPlO3 tPlO3 = (TPlO3) jqavh;
                this.oZ7qYn = tPlO3.aXYSYCVY();
                jqavh = tPlO3.eszJ2B0a();
            } else {
                this.oZ7qYn = org.bouncycastle.crypto.Gyx10a.zDWsfFRp();
            }
            rkdvoZ = (PGzD6265) jqavh;
        } else {
            rkdvoZ = (AliKj1I) jqavh;
        }
        this.dUI84 = rkdvoZ;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(JmXmcSi.eLbhX59K("DSTU4145", this.dUI84, z10));
    }
}
