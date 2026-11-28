package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHPrivateKeySpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import p211gr.JmXmcSi;
import p273is.AAnYcst;
import p486pr.SFMiYa;
import p486pr.VI3TfJlk;
import p547rs.N1vNRFSd;
import p547rs.XbU7b;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {
    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        return keySpec instanceof DHPrivateKeySpec ? new BCElGamalPrivateKey((DHPrivateKeySpec) keySpec) : super.engineGeneratePrivate(keySpec);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        return keySpec instanceof DHPublicKeySpec ? new BCElGamalPublicKey((DHPublicKeySpec) keySpec) : super.engineGeneratePublic(keySpec);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (cls.isAssignableFrom(DHPrivateKeySpec.class) && (key instanceof DHPrivateKey)) {
            DHPrivateKey dHPrivateKey = (DHPrivateKey) key;
            return new DHPrivateKeySpec(dHPrivateKey.getX(), dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG());
        }
        if (!cls.isAssignableFrom(DHPublicKeySpec.class) || !(key instanceof DHPublicKey)) {
            return super.engineGetKeySpec(key, cls);
        }
        DHPublicKey dHPublicKey = (DHPublicKey) key;
        return new DHPublicKeySpec(dHPublicKey.getY(), dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG());
    }

    @Override // java.security.KeyFactorySpi
    public Key engineTranslateKey(Key key) throws InvalidKeyException {
        if (key instanceof DHPublicKey) {
            return new BCElGamalPublicKey((DHPublicKey) key);
        }
        if (key instanceof DHPrivateKey) {
            return new BCElGamalPrivateKey((DHPrivateKey) key);
        }
        if (key instanceof XbU7b) {
            return new BCElGamalPublicKey((XbU7b) key);
        }
        if (key instanceof N1vNRFSd) {
            return new BCElGamalPrivateKey((N1vNRFSd) key);
        }
        throw new InvalidKeyException("key type unknown");
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PrivateKey generatePrivate(VI3TfJlk vI3TfJlk) throws IOException {
        JmXmcSi jmXmcSiZDWsfFRp = vI3TfJlk.qLLw0g().zDWsfFRp();
        if (jmXmcSiZDWsfFRp.mTWLV(SFMiYa.gOqrBax)) {
            return new BCElGamalPrivateKey(vI3TfJlk);
        }
        if (jmXmcSiZDWsfFRp.mTWLV(p725xr.SFMiYa.csdTuPIG)) {
            return new BCElGamalPrivateKey(vI3TfJlk);
        }
        if (jmXmcSiZDWsfFRp.mTWLV(AAnYcst.q1ORKN)) {
            return new BCElGamalPrivateKey(vI3TfJlk);
        }
        throw new IOException("algorithm identifier " + jmXmcSiZDWsfFRp + " in key not recognised");
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PublicKey generatePublic(O0DWnU o0DWnU) throws IOException {
        JmXmcSi jmXmcSiZDWsfFRp = o0DWnU.zDWsfFRp().zDWsfFRp();
        if (jmXmcSiZDWsfFRp.mTWLV(SFMiYa.gOqrBax)) {
            return new BCElGamalPublicKey(o0DWnU);
        }
        if (jmXmcSiZDWsfFRp.mTWLV(p725xr.SFMiYa.csdTuPIG)) {
            return new BCElGamalPublicKey(o0DWnU);
        }
        if (jmXmcSiZDWsfFRp.mTWLV(AAnYcst.q1ORKN)) {
            return new BCElGamalPublicKey(o0DWnU);
        }
        throw new IOException("algorithm identifier " + jmXmcSiZDWsfFRp + " in key not recognised");
    }
}
