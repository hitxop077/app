package org.bouncycastle.crypto.generators;

import Or.Qq2TyU2J;
import java.security.SecureRandom;
import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg implements org.bouncycastle.crypto.RFQ3AA8 {
    public SecureRandom dUI84;

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public void eszJ2B0a(ItX6BnZf itX6BnZf) {
        this.dUI84 = itX6BnZf.eszJ2B0a();
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("Ed448KeyGen", 224, null, org.bouncycastle.crypto.SFMiYa.KEYGEN));
    }

    @Override // org.bouncycastle.crypto.RFQ3AA8
    public org.bouncycastle.crypto.AAnYcst generateKeyPair() {
        Qq2TyU2J qq2TyU2J = new Qq2TyU2J(this.dUI84);
        return new org.bouncycastle.crypto.AAnYcst(qq2TyU2J.aXYSYCVY(), qq2TyU2J);
    }
}
