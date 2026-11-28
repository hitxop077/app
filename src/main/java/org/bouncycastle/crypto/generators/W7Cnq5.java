package org.bouncycastle.crypto.generators;

import Or.GMtmhHQ;
import java.security.SecureRandom;
import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 implements org.bouncycastle.crypto.RFQ3AA8 {
    public SecureRandom dUI84;

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public void eszJ2B0a(ItX6BnZf itX6BnZf) {
        this.dUI84 = itX6BnZf.eszJ2B0a();
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("Ed25519KeyGen", 128, null, org.bouncycastle.crypto.SFMiYa.KEYGEN));
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public org.bouncycastle.crypto.AAnYcst generateKeyPair() {
        GMtmhHQ gMtmhHQ = new GMtmhHQ(this.dUI84);
        return new org.bouncycastle.crypto.AAnYcst(gMtmhHQ.aXYSYCVY(), gMtmhHQ);
    }
}
