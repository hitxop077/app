package org.bouncycastle.crypto.generators;

import Or.CPitRVD;
import java.security.SecureRandom;
import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class XR9Xco implements org.bouncycastle.crypto.RFQ3AA8 {
    public SecureRandom dUI84;

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public void eszJ2B0a(ItX6BnZf itX6BnZf) {
        this.dUI84 = itX6BnZf.eszJ2B0a();
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("X25519KeyGen", 128, null, org.bouncycastle.crypto.SFMiYa.KEYGEN));
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public org.bouncycastle.crypto.AAnYcst generateKeyPair() {
        CPitRVD cPitRVD = new CPitRVD(this.dUI84);
        return new org.bouncycastle.crypto.AAnYcst(cPitRVD.aXYSYCVY(), cPitRVD);
    }
}
