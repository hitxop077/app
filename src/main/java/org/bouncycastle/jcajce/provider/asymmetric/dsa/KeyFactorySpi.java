package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import Or.AAnYcst;
import Or.Gyx10a;
import Or.NUIvmoc;
import Or.O5Z56VT6;
import Tr.RFQ3AA8;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPrivateKeySpec;
import java.security.spec.DSAPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import p211gr.JmXmcSi;
import p428ns.JQAVH;
import p428ns.Lx1jI;
import p486pr.VI3TfJlk;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class KeyFactorySpi extends BaseKeyFactorySpi {
    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof DSAPrivateKeySpec) {
            return new BCDSAPrivateKey((DSAPrivateKeySpec) keySpec);
        }
        if (!(keySpec instanceof JQAVH)) {
            return super.engineGeneratePrivate(keySpec);
        }
        AAnYcst aAnYcstELbhX59K = Tr.AAnYcst.eLbhX59K(((JQAVH) keySpec).getEncoded());
        if (!(aAnYcstELbhX59K instanceof NUIvmoc)) {
            throw new IllegalArgumentException("openssh private key is not dsa privare key");
        }
        NUIvmoc nUIvmoc = (NUIvmoc) aAnYcstELbhX59K;
        return engineGeneratePrivate(new DSAPrivateKeySpec(nUIvmoc.eLbhX59K(), nUIvmoc.aXYSYCVY().aXYSYCVY(), nUIvmoc.aXYSYCVY().eLbhX59K(), nUIvmoc.aXYSYCVY().eszJ2B0a()));
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof DSAPublicKeySpec) {
            try {
                return new BCDSAPublicKey((DSAPublicKeySpec) keySpec);
            } catch (Exception e10) {
                throw new InvalidKeySpecException("invalid KeySpec: " + e10.getMessage()) { // from class: org.bouncycastle.jcajce.provider.asymmetric.dsa.KeyFactorySpi.1
                    @Override // java.lang.Throwable
                    public Throwable getCause() {
                        return e10;
                    }
                };
            }
        }
        if (!(keySpec instanceof Lx1jI)) {
            return super.engineGeneratePublic(keySpec);
        }
        AAnYcst aAnYcstELbhX59K = RFQ3AA8.eLbhX59K(((Lx1jI) keySpec).getEncoded());
        if (!(aAnYcstELbhX59K instanceof O5Z56VT6)) {
            throw new IllegalArgumentException("openssh public key is not dsa public key");
        }
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) aAnYcstELbhX59K;
        return engineGeneratePublic(new DSAPublicKeySpec(o5z56vt6.eLbhX59K(), o5z56vt6.aXYSYCVY().aXYSYCVY(), o5z56vt6.aXYSYCVY().eLbhX59K(), o5z56vt6.aXYSYCVY().eszJ2B0a()));
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi, java.security.KeyFactorySpi
    public KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (cls.isAssignableFrom(DSAPublicKeySpec.class) && (key instanceof DSAPublicKey)) {
            DSAPublicKey dSAPublicKey = (DSAPublicKey) key;
            return new DSAPublicKeySpec(dSAPublicKey.getY(), dSAPublicKey.getParams().getP(), dSAPublicKey.getParams().getQ(), dSAPublicKey.getParams().getG());
        }
        if (cls.isAssignableFrom(DSAPrivateKeySpec.class) && (key instanceof DSAPrivateKey)) {
            DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) key;
            return new DSAPrivateKeySpec(dSAPrivateKey.getX(), dSAPrivateKey.getParams().getP(), dSAPrivateKey.getParams().getQ(), dSAPrivateKey.getParams().getG());
        }
        if (cls.isAssignableFrom(Lx1jI.class) && (key instanceof DSAPublicKey)) {
            DSAPublicKey dSAPublicKey2 = (DSAPublicKey) key;
            try {
                return new Lx1jI(RFQ3AA8.eszJ2B0a(new O5Z56VT6(dSAPublicKey2.getY(), new Gyx10a(dSAPublicKey2.getParams().getP(), dSAPublicKey2.getParams().getQ(), dSAPublicKey2.getParams().getG()))));
            } catch (IOException e10) {
                throw new IllegalArgumentException("unable to produce encoding: " + e10.getMessage());
            }
        }
        if (!cls.isAssignableFrom(JQAVH.class) || !(key instanceof DSAPrivateKey)) {
            return super.engineGetKeySpec(key, cls);
        }
        DSAPrivateKey dSAPrivateKey2 = (DSAPrivateKey) key;
        try {
            return new JQAVH(Tr.AAnYcst.aXYSYCVY(new NUIvmoc(dSAPrivateKey2.getX(), new Gyx10a(dSAPrivateKey2.getParams().getP(), dSAPrivateKey2.getParams().getQ(), dSAPrivateKey2.getParams().getG()))));
        } catch (IOException e11) {
            throw new IllegalArgumentException("unable to produce encoding: " + e11.getMessage());
        }
    }

    @Override // java.security.KeyFactorySpi
    public Key engineTranslateKey(Key key) throws InvalidKeyException {
        if (key instanceof DSAPublicKey) {
            return new BCDSAPublicKey((DSAPublicKey) key);
        }
        if (key instanceof DSAPrivateKey) {
            return new BCDSAPrivateKey((DSAPrivateKey) key);
        }
        throw new InvalidKeyException("key type unknown");
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PrivateKey generatePrivate(VI3TfJlk vI3TfJlk) throws IOException {
        JmXmcSi jmXmcSiZDWsfFRp = vI3TfJlk.qLLw0g().zDWsfFRp();
        if (DSAUtil.isDsaOid(jmXmcSiZDWsfFRp)) {
            return new BCDSAPrivateKey(vI3TfJlk);
        }
        throw new IOException("algorithm identifier " + jmXmcSiZDWsfFRp + " in key not recognised");
    }

    @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PublicKey generatePublic(O0DWnU o0DWnU) throws IOException {
        JmXmcSi jmXmcSiZDWsfFRp = o0DWnU.zDWsfFRp().zDWsfFRp();
        if (DSAUtil.isDsaOid(jmXmcSiZDWsfFRp)) {
            return new BCDSAPublicKey(o0DWnU);
        }
        throw new IOException("algorithm identifier " + jmXmcSiZDWsfFRp + " in key not recognised");
    }
}
