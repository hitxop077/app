package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class DHBasicKeyPairGenerator implements org.bouncycastle.crypto.RFQ3AA8 {
    public Or.XbU7b dUI84;

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public void eszJ2B0a(ItX6BnZf itX6BnZf) {
        Or.XbU7b xbU7b = (Or.XbU7b) itX6BnZf;
        this.dUI84 = xbU7b;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("DHBasicKeyGen", Dr.MY3jR.eszJ2B0a(xbU7b.eLbhX59K().osx7Pl0E()), this.dUI84.eLbhX59K(), org.bouncycastle.crypto.SFMiYa.KEYGEN));
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public org.bouncycastle.crypto.AAnYcst generateKeyPair() {
        DHKeyGeneratorHelper dHKeyGeneratorHelper = DHKeyGeneratorHelper.eszJ2B0a;
        Or.JQAVH jqavhELbhX59K = this.dUI84.eLbhX59K();
        BigInteger bigIntegerEszJ2B0a = dHKeyGeneratorHelper.eszJ2B0a(jqavhELbhX59K, this.dUI84.eszJ2B0a());
        return new org.bouncycastle.crypto.AAnYcst(new Or.Bv3FS(dHKeyGeneratorHelper.aXYSYCVY(jqavhELbhX59K, bigIntegerEszJ2B0a), jqavhELbhX59K), new Or.Lx1jI(bigIntegerEszJ2B0a, jqavhELbhX59K));
    }
}
