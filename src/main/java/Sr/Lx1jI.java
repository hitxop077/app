package Sr;

import Or.BgOcqi;
import Or.CWlPQz9u;
import Or.FsJiNjAN;
import Or.TPlO3;
import Or.YcaGN;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI implements org.bouncycastle.crypto.O5Z56VT6 {
    public YcaGN dUI84;
    public SecureRandom oZ7qYn;

    @Override // org.bouncycastle.crypto.NUIvmoc
    public boolean aXYSYCVY(byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) {
        BigInteger bigInteger3 = new BigInteger(1, wt.MY3jR.sVizei(bArr));
        CWlPQz9u cWlPQz9uAXYSYCVY = this.dUI84.aXYSYCVY();
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        if (bigIntegerValueOf.compareTo(bigInteger) >= 0 || cWlPQz9uAXYSYCVY.eLbhX59K().compareTo(bigInteger) <= 0 || bigIntegerValueOf.compareTo(bigInteger2) >= 0 || cWlPQz9uAXYSYCVY.eLbhX59K().compareTo(bigInteger2) <= 0) {
            return false;
        }
        BigInteger bigIntegerModPow = bigInteger3.modPow(cWlPQz9uAXYSYCVY.eLbhX59K().subtract(new BigInteger("2")), cWlPQz9uAXYSYCVY.eLbhX59K());
        return cWlPQz9uAXYSYCVY.eszJ2B0a().modPow(bigInteger2.multiply(bigIntegerModPow).mod(cWlPQz9uAXYSYCVY.eLbhX59K()), cWlPQz9uAXYSYCVY.aXYSYCVY()).multiply(((FsJiNjAN) this.dUI84).eLbhX59K().modPow(cWlPQz9uAXYSYCVY.eLbhX59K().subtract(bigInteger).multiply(bigIntegerModPow).mod(cWlPQz9uAXYSYCVY.eLbhX59K()), cWlPQz9uAXYSYCVY.aXYSYCVY())).mod(cWlPQz9uAXYSYCVY.aXYSYCVY()).mod(cWlPQz9uAXYSYCVY.eLbhX59K()).equals(bigInteger);
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public BigInteger[] eszJ2B0a(byte[] bArr) {
        BigInteger bigIntegerIvfTYNl;
        BigInteger bigInteger = new BigInteger(1, wt.MY3jR.sVizei(bArr));
        CWlPQz9u cWlPQz9uAXYSYCVY = this.dUI84.aXYSYCVY();
        do {
            bigIntegerIvfTYNl = wt.AAnYcst.ivfTYNl(cWlPQz9uAXYSYCVY.eLbhX59K().bitLength(), this.oZ7qYn);
        } while (bigIntegerIvfTYNl.compareTo(cWlPQz9uAXYSYCVY.eLbhX59K()) >= 0);
        BigInteger bigIntegerMod = cWlPQz9uAXYSYCVY.eszJ2B0a().modPow(bigIntegerIvfTYNl, cWlPQz9uAXYSYCVY.aXYSYCVY()).mod(cWlPQz9uAXYSYCVY.eLbhX59K());
        return new BigInteger[]{bigIntegerMod, bigIntegerIvfTYNl.multiply(bigInteger).add(((BgOcqi) this.dUI84).eLbhX59K().multiply(bigIntegerMod)).mod(cWlPQz9uAXYSYCVY.eLbhX59K())};
    }

    @Override // org.bouncycastle.crypto.O5Z56VT6
    public BigInteger getOrder() {
        return this.dUI84.aXYSYCVY().eLbhX59K();
    }

    @Override // org.bouncycastle.crypto.NUIvmoc
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        YcaGN ycaGN;
        if (z10) {
            if (jqavh instanceof TPlO3) {
                TPlO3 tPlO3 = (TPlO3) jqavh;
                this.oZ7qYn = tPlO3.aXYSYCVY();
                jqavh = tPlO3.eszJ2B0a();
            } else {
                this.oZ7qYn = org.bouncycastle.crypto.Gyx10a.zDWsfFRp();
            }
            ycaGN = (BgOcqi) jqavh;
        } else {
            ycaGN = (FsJiNjAN) jqavh;
        }
        this.dUI84 = ycaGN;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(JmXmcSi.zDWsfFRp("GOST3410", this.dUI84, z10));
    }
}
