package Sr;

import Or.AliKj1I;
import Or.PGzD6265;
import Or.RkdvoZ;
import Or.TPlO3;
import Or.XR9Xco;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 implements org.bouncycastle.crypto.O5Z56VT6 {
    public RkdvoZ dUI84;
    public SecureRandom oZ7qYn;

    @Override // org.bouncycastle.crypto.NUIvmoc
    public boolean aXYSYCVY(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3 = new BigInteger(1, wt.MY3jR.sVizei(bArr));
        BigInteger bigIntegerIvfTYNl = this.dUI84.aXYSYCVY().ivfTYNl();
        BigInteger bigInteger4 = p638us.LNd998w.aXYSYCVY;
        if (bigInteger.compareTo(bigInteger4) < 0 || bigInteger.compareTo(bigIntegerIvfTYNl) >= 0 || bigInteger2.compareTo(bigInteger4) < 0 || bigInteger2.compareTo(bigIntegerIvfTYNl) >= 0) {
            return false;
        }
        BigInteger bigIntegerUYRSwDm = wt.AAnYcst.uYRSwDm(bigIntegerIvfTYNl, bigInteger3);
        p638us.HicDZW hicDZWETQUrp = p638us.RFQ3AA8.jAM6dcNA(this.dUI84.aXYSYCVY().aXYSYCVY(), bigInteger2.multiply(bigIntegerUYRSwDm).mod(bigIntegerIvfTYNl), ((AliKj1I) this.dUI84).eLbhX59K(), bigIntegerIvfTYNl.subtract(bigInteger).multiply(bigIntegerUYRSwDm).mod(bigIntegerIvfTYNl)).eTQUrp();
        if (hicDZWETQUrp.n84TFkA9()) {
            return false;
        }
        return hicDZWETQUrp.osx7Pl0E().oyaOvpOs().mod(bigIntegerIvfTYNl).equals(bigInteger);
    }

    public p638us.GU39Hcg eLbhX59K() {
        return new p638us.Lx1jI();
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public BigInteger[] eszJ2B0a(byte[] bArr) {
        BigInteger bigInteger = new BigInteger(1, wt.MY3jR.sVizei(bArr));
        XR9Xco xR9XcoAXYSYCVY = this.dUI84.aXYSYCVY();
        BigInteger bigIntegerIvfTYNl = xR9XcoAXYSYCVY.ivfTYNl();
        BigInteger bigIntegerELbhX59K = ((PGzD6265) this.dUI84).eLbhX59K();
        p638us.GU39Hcg gU39HcgELbhX59K = eLbhX59K();
        while (true) {
            BigInteger bigIntegerIvfTYNl2 = wt.AAnYcst.ivfTYNl(bigIntegerIvfTYNl.bitLength(), this.oZ7qYn);
            BigInteger bigInteger2 = p638us.LNd998w.eszJ2B0a;
            if (!bigIntegerIvfTYNl2.equals(bigInteger2)) {
                BigInteger bigIntegerMod = gU39HcgELbhX59K.eszJ2B0a(xR9XcoAXYSYCVY.aXYSYCVY(), bigIntegerIvfTYNl2).eTQUrp().osx7Pl0E().oyaOvpOs().mod(bigIntegerIvfTYNl);
                if (bigIntegerMod.equals(bigInteger2)) {
                    continue;
                } else {
                    BigInteger bigIntegerMod2 = bigIntegerIvfTYNl2.multiply(bigInteger).add(bigIntegerELbhX59K.multiply(bigIntegerMod)).mod(bigIntegerIvfTYNl);
                    if (!bigIntegerMod2.equals(bigInteger2)) {
                        return new BigInteger[]{bigIntegerMod, bigIntegerMod2};
                    }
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
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(JmXmcSi.eLbhX59K("ECGOST3410", this.dUI84, z10));
    }
}
