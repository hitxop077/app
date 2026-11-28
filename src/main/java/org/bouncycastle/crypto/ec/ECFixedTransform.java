package org.bouncycastle.crypto.ec;

import Or.AliKj1I;
import Or.XR9Xco;
import java.math.BigInteger;
import org.bouncycastle.crypto.JQAVH;
import p638us.GU39Hcg;
import p638us.HicDZW;
import p638us.Lx1jI;
import p638us.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class ECFixedTransform implements ECPairFactorTransform {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BigInteger f4105k;
    private AliKj1I key;

    public ECFixedTransform(BigInteger bigInteger) {
        this.f4105k = bigInteger;
    }

    public GU39Hcg createBasePointMultiplier() {
        return new Lx1jI();
    }

    @Override // org.bouncycastle.crypto.ec.ECPairFactorTransform
    public BigInteger getTransformValue() {
        return this.f4105k;
    }

    @Override // org.bouncycastle.crypto.ec.ECPairTransform
    public void init(JQAVH jqavh) {
        if (!(jqavh instanceof AliKj1I)) {
            throw new IllegalArgumentException("ECPublicKeyParameters are required for fixed transform.");
        }
        this.key = (AliKj1I) jqavh;
    }

    @Override // org.bouncycastle.crypto.ec.ECPairTransform
    public ECPair transform(ECPair eCPair) {
        AliKj1I aliKj1I = this.key;
        if (aliKj1I == null) {
            throw new IllegalStateException("ECFixedTransform not initialised");
        }
        XR9Xco xR9XcoAXYSYCVY = aliKj1I.aXYSYCVY();
        BigInteger bigIntegerIvfTYNl = xR9XcoAXYSYCVY.ivfTYNl();
        GU39Hcg gU39HcgCreateBasePointMultiplier = createBasePointMultiplier();
        BigInteger bigIntegerMod = this.f4105k.mod(bigIntegerIvfTYNl);
        HicDZW[] hicDZWArr = {gU39HcgCreateBasePointMultiplier.eszJ2B0a(xR9XcoAXYSYCVY.aXYSYCVY(), bigIntegerMod).eszJ2B0a(RFQ3AA8.eszJ2B0a(xR9XcoAXYSYCVY.eszJ2B0a(), eCPair.getX())), this.key.eLbhX59K().eImdmIyv(bigIntegerMod).eszJ2B0a(RFQ3AA8.eszJ2B0a(xR9XcoAXYSYCVY.eszJ2B0a(), eCPair.getY()))};
        xR9XcoAXYSYCVY.eszJ2B0a().nyeBEo(hicDZWArr);
        return new ECPair(hicDZWArr[0], hicDZWArr[1]);
    }
}
