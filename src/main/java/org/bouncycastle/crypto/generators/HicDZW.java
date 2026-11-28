package org.bouncycastle.crypto.generators;

import Or.QChIE25g;
import Or.RNKsLmd;
import Or.UjGBKKw;
import Or.UvR31Td;
import java.math.BigInteger;
import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW implements org.bouncycastle.crypto.RFQ3AA8 {
    public RNKsLmd dUI84;

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public void eszJ2B0a(ItX6BnZf itX6BnZf) {
        RNKsLmd rNKsLmd = (RNKsLmd) itX6BnZf;
        this.dUI84 = rNKsLmd;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("ElGamalKeyGen", Dr.MY3jR.eszJ2B0a(rNKsLmd.eLbhX59K().eLbhX59K()), this.dUI84.eLbhX59K(), org.bouncycastle.crypto.SFMiYa.KEYGEN));
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public org.bouncycastle.crypto.AAnYcst generateKeyPair() {
        DHKeyGeneratorHelper dHKeyGeneratorHelper = DHKeyGeneratorHelper.eszJ2B0a;
        UjGBKKw ujGBKKwELbhX59K = this.dUI84.eLbhX59K();
        Or.JQAVH jqavh = new Or.JQAVH(ujGBKKwELbhX59K.eLbhX59K(), ujGBKKwELbhX59K.eszJ2B0a(), null, ujGBKKwELbhX59K.aXYSYCVY());
        BigInteger bigIntegerEszJ2B0a = dHKeyGeneratorHelper.eszJ2B0a(jqavh, this.dUI84.eszJ2B0a());
        return new org.bouncycastle.crypto.AAnYcst(new UvR31Td(dHKeyGeneratorHelper.aXYSYCVY(jqavh, bigIntegerEszJ2B0a), ujGBKKwELbhX59K), new QChIE25g(bigIntegerEszJ2B0a, ujGBKKwELbhX59K));
    }
}
