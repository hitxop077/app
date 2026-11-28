package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import p211gr.JmXmcSi;
import p334kr.MY3jR;
import p486pr.VI3TfJlk;
import p547rs.HicDZW;
import p547rs.JQAVH;
import p577ss.SFMiYa;
import p577ss.U080F;
import p577ss.VVpVRy;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {
    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        return keySpec instanceof VVpVRy ? new BCGOST3410PrivateKey((VVpVRy) keySpec) : super.engineGeneratePrivate(keySpec);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        return keySpec instanceof U080F ? new BCGOST3410PublicKey((U080F) keySpec) : super.engineGeneratePublic(keySpec);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (cls.isAssignableFrom(U080F.class) && (key instanceof JQAVH)) {
            JQAVH jqavh = (JQAVH) key;
            SFMiYa sFMiYaEszJ2B0a = jqavh.getParameters().eszJ2B0a();
            return new U080F(jqavh.getY(), sFMiYaEszJ2B0a.aXYSYCVY(), sFMiYaEszJ2B0a.eLbhX59K(), sFMiYaEszJ2B0a.eszJ2B0a());
        }
        if (!cls.isAssignableFrom(VVpVRy.class) || !(key instanceof HicDZW)) {
            return super.engineGetKeySpec(key, cls);
        }
        HicDZW hicDZW = (HicDZW) key;
        SFMiYa sFMiYaEszJ2B0a2 = hicDZW.getParameters().eszJ2B0a();
        return new VVpVRy(hicDZW.getX(), sFMiYaEszJ2B0a2.aXYSYCVY(), sFMiYaEszJ2B0a2.eLbhX59K(), sFMiYaEszJ2B0a2.eszJ2B0a());
    }

    @Override // java.security.KeyFactorySpi
    public Key engineTranslateKey(Key key) throws InvalidKeyException {
        if (key instanceof JQAVH) {
            return new BCGOST3410PublicKey((JQAVH) key);
        }
        if (key instanceof HicDZW) {
            return new BCGOST3410PrivateKey((HicDZW) key);
        }
        throw new InvalidKeyException("key type unknown");
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PrivateKey generatePrivate(VI3TfJlk vI3TfJlk) throws IOException {
        JmXmcSi jmXmcSiZDWsfFRp = vI3TfJlk.qLLw0g().zDWsfFRp();
        if (jmXmcSiZDWsfFRp.mTWLV(MY3jR.q1ORKN)) {
            return new BCGOST3410PrivateKey(vI3TfJlk);
        }
        throw new IOException("algorithm identifier " + jmXmcSiZDWsfFRp + " in key not recognised");
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PublicKey generatePublic(O0DWnU o0DWnU) throws IOException {
        JmXmcSi jmXmcSiZDWsfFRp = o0DWnU.zDWsfFRp().zDWsfFRp();
        if (jmXmcSiZDWsfFRp.mTWLV(MY3jR.q1ORKN)) {
            return new BCGOST3410PublicKey(o0DWnU);
        }
        throw new IOException("algorithm identifier " + jmXmcSiZDWsfFRp + " in key not recognised");
    }
}
