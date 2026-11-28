package org.bouncycastle.crypto.generators;

import Or.BgOcqi;
import Or.CWlPQz9u;
import Or.FsJiNjAN;
import Or.QLaNltKD;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS implements org.bouncycastle.crypto.RFQ3AA8 {
    public QLaNltKD dUI84;

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public void eszJ2B0a(ItX6BnZf itX6BnZf) {
        QLaNltKD qLaNltKD = (QLaNltKD) itX6BnZf;
        this.dUI84 = qLaNltKD;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("GOST3410KeyGen", Dr.MY3jR.eszJ2B0a(qLaNltKD.eLbhX59K().aXYSYCVY()), this.dUI84.eLbhX59K(), org.bouncycastle.crypto.SFMiYa.KEYGEN));
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public org.bouncycastle.crypto.AAnYcst generateKeyPair() {
        CWlPQz9u cWlPQz9uELbhX59K = this.dUI84.eLbhX59K();
        SecureRandom secureRandomEszJ2B0a = this.dUI84.eszJ2B0a();
        BigInteger bigIntegerELbhX59K = cWlPQz9uELbhX59K.eLbhX59K();
        BigInteger bigIntegerAXYSYCVY = cWlPQz9uELbhX59K.aXYSYCVY();
        BigInteger bigIntegerEszJ2B0a = cWlPQz9uELbhX59K.eszJ2B0a();
        while (true) {
            BigInteger bigIntegerIvfTYNl = wt.AAnYcst.ivfTYNl(256, secureRandomEszJ2B0a);
            if (bigIntegerIvfTYNl.signum() >= 1 && bigIntegerIvfTYNl.compareTo(bigIntegerELbhX59K) < 0 && p638us.H8UuVVi.oZ7qYn(bigIntegerIvfTYNl) >= 64) {
                return new org.bouncycastle.crypto.AAnYcst(new FsJiNjAN(bigIntegerEszJ2B0a.modPow(bigIntegerIvfTYNl, bigIntegerAXYSYCVY), cWlPQz9uELbhX59K), new BgOcqi(bigIntegerIvfTYNl, cWlPQz9uELbhX59K));
            }
        }
    }
}
