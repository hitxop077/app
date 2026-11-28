package org.bouncycastle.crypto.ec;

import Or.AliKj1I;
import Or.TPlO3;
import Or.XR9Xco;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.JQAVH;
import p638us.GU39Hcg;
import p638us.HicDZW;
import p638us.Lx1jI;
import p638us.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class ECElGamalEncryptor implements ECEncryptor {
    private AliKj1I key;
    private SecureRandom random;

    public GU39Hcg createBasePointMultiplier() {
        return new Lx1jI();
    }

    @Override // org.bouncycastle.crypto.ec.ECEncryptor
    public ECPair encrypt(HicDZW hicDZW) {
        AliKj1I aliKj1I = this.key;
        if (aliKj1I == null) {
            throw new IllegalStateException("ECElGamalEncryptor not initialised");
        }
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        BigInteger bigIntegerGenerateK = ECUtil.generateK(xR9XcoAXYSYCVY.ivfTYNl(), this.random);
        HicDZW[] hicDZWArr = {createBasePointMultiplier().eszJ2B0a(xR9XcoAXYSYCVY.aXYSYCVY(), bigIntegerGenerateK), this.key.eLbhX59K().eImdmIyv(bigIntegerGenerateK).eszJ2B0a(RFQ3AA8.eszJ2B0a(xR9XcoAXYSYCVY.eszJ2B0a(), hicDZW))};
        xR9XcoAXYSYCVY.eszJ2B0a().nyeBEo(hicDZWArr);
        return new ECPair(hicDZWArr[0], hicDZWArr[1]);
    }

    @Override // org.bouncycastle.crypto.ec.ECEncryptor
    public void init(JQAVH jqavh) {
        SecureRandom secureRandomZDWsfFRp;
        if (jqavh instanceof TPlO3) {
            TPlO3 tPlO3 = (TPlO3) jqavh;
            if (!(tPlO3.eszJ2B0a() instanceof AliKj1I)) {
                throw new IllegalArgumentException("ECPublicKeyParameters are required for encryption.");
            }
            this.key = (AliKj1I) tPlO3.eszJ2B0a();
            secureRandomZDWsfFRp = tPlO3.aXYSYCVY();
        } else {
            if (!(jqavh instanceof AliKj1I)) {
                throw new IllegalArgumentException("ECPublicKeyParameters are required for encryption.");
            }
            this.key = (AliKj1I) jqavh;
            secureRandomZDWsfFRp = Gyx10a.zDWsfFRp();
        }
        this.random = secureRandomZDWsfFRp;
    }
}
