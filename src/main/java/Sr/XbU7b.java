package Sr;

import Or.AliKj1I;
import Or.PGzD6265;
import Or.RkdvoZ;
import Or.TPlO3;
import Or.XR9Xco;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b implements p638us.LNd998w, org.bouncycastle.crypto.O5Z56VT6 {
    public final RFQ3AA8 dUI84;
    public RkdvoZ oZ7qYn;
    public SecureRandom rjljd6i;

    public XbU7b() {
        this.dUI84 = new NUIvmoc();
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public boolean aXYSYCVY(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigIntegerRJCQt16;
        p638us.XbU7b xbU7bIvfTYNl;
        XR9Xco xR9XcoAXYSYCVY = this.oZ7qYn.aXYSYCVY();
        BigInteger bigIntegerIvfTYNl = xR9XcoAXYSYCVY.ivfTYNl();
        BigInteger bigIntegerELbhX59K = eLbhX59K(bigIntegerIvfTYNl, bArr);
        BigInteger bigInteger3 = p638us.LNd998w.aXYSYCVY;
        if (bigInteger.compareTo(bigInteger3) < 0 || bigInteger.compareTo(bigIntegerIvfTYNl) >= 0 || bigInteger2.compareTo(bigInteger3) < 0 || bigInteger2.compareTo(bigIntegerIvfTYNl) >= 0) {
            return false;
        }
        BigInteger bigIntegerUYRSwDm = wt.AAnYcst.uYRSwDm(bigIntegerIvfTYNl, bigInteger2);
        p638us.HicDZW hicDZWJAM6dcNA = p638us.RFQ3AA8.jAM6dcNA(xR9XcoAXYSYCVY.aXYSYCVY(), bigIntegerELbhX59K.multiply(bigIntegerUYRSwDm).mod(bigIntegerIvfTYNl), ((AliKj1I) this.oZ7qYn).eLbhX59K(), bigInteger.multiply(bigIntegerUYRSwDm).mod(bigIntegerIvfTYNl));
        if (hicDZWJAM6dcNA.n84TFkA9()) {
            return false;
        }
        p638us.N1vNRFSd n1vNRFSdRjljd6i = hicDZWJAM6dcNA.rjljd6i();
        if (n1vNRFSdRjljd6i == null || (bigIntegerRJCQt16 = n1vNRFSdRjljd6i.rJCQt16()) == null || bigIntegerRJCQt16.compareTo(p638us.LNd998w.osx7Pl0E) > 0 || (xbU7bIvfTYNl = ivfTYNl(n1vNRFSdRjljd6i.jAM6dcNA(), hicDZWJAM6dcNA)) == null || xbU7bIvfTYNl.rjljd6i()) {
            return hicDZWJAM6dcNA.eTQUrp().osx7Pl0E().oyaOvpOs().mod(bigIntegerIvfTYNl).equals(bigInteger);
        }
        p638us.XbU7b xbU7bRJCQt16 = hicDZWJAM6dcNA.rJCQt16();
        while (n1vNRFSdRjljd6i.eTQUrp(bigInteger)) {
            if (n1vNRFSdRjljd6i.uYRSwDm(bigInteger).zPJpxWz(xbU7bIvfTYNl).equals(xbU7bRJCQt16)) {
                return true;
            }
            bigInteger = bigInteger.add(bigIntegerIvfTYNl);
        }
        return false;
    }

    public BigInteger eLbhX59K(BigInteger bigInteger, byte[] bArr) {
        int iBitLength = bigInteger.bitLength();
        int length = bArr.length * 8;
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        return iBitLength < length ? bigInteger2.shiftRight(length - iBitLength) : bigInteger2;
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public BigInteger[] eszJ2B0a(byte[] bArr) {
        XR9Xco xR9XcoAXYSYCVY = this.oZ7qYn.aXYSYCVY();
        BigInteger bigIntegerIvfTYNl = xR9XcoAXYSYCVY.ivfTYNl();
        BigInteger bigIntegerELbhX59K = eLbhX59K(bigIntegerIvfTYNl, bArr);
        BigInteger bigIntegerELbhX59K2 = ((PGzD6265) this.oZ7qYn).eLbhX59K();
        if (this.dUI84.eLbhX59K()) {
            this.dUI84.zDWsfFRp(bigIntegerIvfTYNl, bigIntegerELbhX59K2, bArr);
        } else {
            this.dUI84.eszJ2B0a(bigIntegerIvfTYNl, this.rjljd6i);
        }
        p638us.GU39Hcg gU39HcgZDWsfFRp = zDWsfFRp();
        while (true) {
            BigInteger bigIntegerAXYSYCVY = this.dUI84.aXYSYCVY();
            BigInteger bigIntegerMod = gU39HcgZDWsfFRp.eszJ2B0a(xR9XcoAXYSYCVY.aXYSYCVY(), bigIntegerAXYSYCVY).eTQUrp().osx7Pl0E().oyaOvpOs().mod(bigIntegerIvfTYNl);
            BigInteger bigInteger = p638us.LNd998w.eszJ2B0a;
            if (!bigIntegerMod.equals(bigInteger)) {
                BigInteger bigIntegerMod2 = wt.AAnYcst.uTIfLNK0(bigIntegerIvfTYNl, bigIntegerAXYSYCVY).multiply(bigIntegerELbhX59K.add(bigIntegerELbhX59K2.multiply(bigIntegerMod))).mod(bigIntegerIvfTYNl);
                if (!bigIntegerMod2.equals(bigInteger)) {
                    return new BigInteger[]{bigIntegerMod, bigIntegerMod2};
                }
            }
        }
    }

    @Override // org.bouncycastle.crypto.O5Z56VT6
    public BigInteger getOrder() {
        return this.oZ7qYn.aXYSYCVY().ivfTYNl();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    @Override // org.bouncycastle.crypto.NUIvmoc
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        RkdvoZ rkdvoZ;
        SecureRandom secureRandomAXYSYCVY;
        boolean z11;
        if (z10) {
            if (jqavh instanceof TPlO3) {
                TPlO3 tPlO3 = (TPlO3) jqavh;
                this.oZ7qYn = (PGzD6265) tPlO3.eszJ2B0a();
                secureRandomAXYSYCVY = tPlO3.aXYSYCVY();
            } else {
                rkdvoZ = (PGzD6265) jqavh;
            }
            org.bouncycastle.crypto.Gyx10a.eszJ2B0a(JmXmcSi.eLbhX59K("ECDSA", this.oZ7qYn, z10));
            if (z10 || this.dUI84.eLbhX59K()) {
                z11 = false;
            } else {
                z11 = true;
            }
            this.rjljd6i = osx7Pl0E(z11, secureRandomAXYSYCVY);
        }
        rkdvoZ = (AliKj1I) jqavh;
        this.oZ7qYn = rkdvoZ;
        secureRandomAXYSYCVY = null;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(JmXmcSi.eLbhX59K("ECDSA", this.oZ7qYn, z10));
        if (z10) {
            z11 = false;
        } else {
            z11 = false;
        }
        this.rjljd6i = osx7Pl0E(z11, secureRandomAXYSYCVY);
    }

    public p638us.XbU7b ivfTYNl(int i10, p638us.HicDZW hicDZW) {
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3 || i10 == 4) {
                return hicDZW.rtsRj(0).yxejkub();
            }
            if (i10 != 6 && i10 != 7) {
                return null;
            }
        }
        return hicDZW.rtsRj(0);
    }

    public SecureRandom osx7Pl0E(boolean z10, SecureRandom secureRandom) {
        if (z10) {
            return org.bouncycastle.crypto.Gyx10a.ivfTYNl(secureRandom);
        }
        return null;
    }

    public p638us.GU39Hcg zDWsfFRp() {
        return new p638us.Lx1jI();
    }

    public XbU7b(RFQ3AA8 rfq3aa8) {
        this.dUI84 = rfq3aa8;
    }
}
