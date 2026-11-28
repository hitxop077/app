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
public class ECNewRandomnessTransform implements ECPairFactorTransform {
    private AliKj1I key;
    private BigInteger lastK;
    private SecureRandom random;

    public GU39Hcg createBasePointMultiplier() {
        return new Lx1jI();
    }

    @Override // org.bouncycastle.crypto.ec.ECPairFactorTransform
    public BigInteger getTransformValue() {
        return this.lastK;
    }

    @Override // org.bouncycastle.crypto.ec.ECPairTransform
    public void init(JQAVH jqavh) {
        SecureRandom secureRandomZDWsfFRp;
        if (jqavh instanceof TPlO3) {
            TPlO3 tPlO3 = (TPlO3) jqavh;
            if (!(tPlO3.eszJ2B0a() instanceof AliKj1I)) {
                throw new IllegalArgumentException("ECPublicKeyParameters are required for new randomness transform.");
            }
            this.key = (AliKj1I) tPlO3.eszJ2B0a();
            secureRandomZDWsfFRp = tPlO3.aXYSYCVY();
        } else {
            if (!(jqavh instanceof AliKj1I)) {
                throw new IllegalArgumentException("ECPublicKeyParameters are required for new randomness transform.");
            }
            this.key = (AliKj1I) jqavh;
            secureRandomZDWsfFRp = Gyx10a.zDWsfFRp();
        }
        this.random = secureRandomZDWsfFRp;
    }

    @Override // org.bouncycastle.crypto.ec.ECPairTransform
    public ECPair transform(ECPair eCPair) {
        AliKj1I aliKj1I = this.key;
        if (aliKj1I == null) {
            throw new IllegalStateException("ECNewRandomnessTransform not initialised");
        }
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        BigInteger bigIntegerIvfTYNl = xR9XcoAXYSYCVY.ivfTYNl();
        GU39Hcg gU39HcgCreateBasePointMultiplier = createBasePointMultiplier();
        BigInteger bigIntegerGenerateK = ECUtil.generateK(bigIntegerIvfTYNl, this.random);
        HicDZW[] hicDZWArr = {gU39HcgCreateBasePointMultiplier.eszJ2B0a(xR9XcoAXYSYCVY.aXYSYCVY(), bigIntegerGenerateK).eszJ2B0a(RFQ3AA8.eszJ2B0a(xR9XcoAXYSYCVY.eszJ2B0a(), eCPair.getX())), this.key.eLbhX59K().eImdmIyv(bigIntegerGenerateK).eszJ2B0a(RFQ3AA8.eszJ2B0a(xR9XcoAXYSYCVY.eszJ2B0a(), eCPair.getY()))};
        xR9XcoAXYSYCVY.eszJ2B0a().nyeBEo(hicDZWArr);
        this.lastK = bigIntegerGenerateK;
        return new ECPair(hicDZWArr[0], hicDZWArr[1]);
    }
}
