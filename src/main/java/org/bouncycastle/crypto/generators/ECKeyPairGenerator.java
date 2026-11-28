package org.bouncycastle.crypto.generators;

import Or.AliKj1I;
import Or.LksRT6;
import Or.PGzD6265;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class ECKeyPairGenerator implements org.bouncycastle.crypto.RFQ3AA8, p638us.LNd998w {
    public final String dUI84;
    public Or.XR9Xco oZ7qYn;
    public SecureRandom rjljd6i;

    public ECKeyPairGenerator() {
        this("ECKeyGen");
    }

    public p638us.GU39Hcg aXYSYCVY() {
        return new p638us.Lx1jI();
    }

    public boolean eLbhX59K(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger.compareTo(p638us.LNd998w.aXYSYCVY) < 0 || bigInteger.compareTo(bigInteger2) >= 0;
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public void eszJ2B0a(ItX6BnZf itX6BnZf) {
        LksRT6 lksRT6 = (LksRT6) itX6BnZf;
        this.rjljd6i = lksRT6.eszJ2B0a();
        Or.XR9Xco xR9XcoELbhX59K = lksRT6.eLbhX59K();
        this.oZ7qYn = xR9XcoELbhX59K;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst(this.dUI84, Dr.MY3jR.aXYSYCVY(xR9XcoELbhX59K.eszJ2B0a()), lksRT6.eLbhX59K(), org.bouncycastle.crypto.SFMiYa.KEYGEN));
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public org.bouncycastle.crypto.AAnYcst generateKeyPair() {
        BigInteger bigIntegerIvfTYNl = this.oZ7qYn.ivfTYNl();
        int iBitLength = bigIntegerIvfTYNl.bitLength();
        int i10 = iBitLength >>> 2;
        while (true) {
            BigInteger bigIntegerIvfTYNl2 = wt.AAnYcst.ivfTYNl(iBitLength, this.rjljd6i);
            if (!eLbhX59K(bigIntegerIvfTYNl2, bigIntegerIvfTYNl) && p638us.H8UuVVi.oZ7qYn(bigIntegerIvfTYNl2) >= i10) {
                return new org.bouncycastle.crypto.AAnYcst(new AliKj1I(aXYSYCVY().eszJ2B0a(this.oZ7qYn.aXYSYCVY(), bigIntegerIvfTYNl2), this.oZ7qYn), new PGzD6265(bigIntegerIvfTYNl2, this.oZ7qYn));
            }
        }
    }

    public ECKeyPairGenerator(String str) {
        this.dUI84 = str;
    }
}
