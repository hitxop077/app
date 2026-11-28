package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import Or.AliKj1I;
import Or.H8UuVVi;
import Or.IMpOqqn;
import Or.LksRT6;
import Or.PGzD6265;
import Or.XR9Xco;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p211gr.JmXmcSi;
import p304js.MY3jR;
import p334kr.AAnYcst;
import p428ns.XbU7b;
import p577ss.LNd998w;
import p577ss.N1vNRFSd;
import p725xr.GU39Hcg;

/* JADX INFO: loaded from: classes5.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {
    String algorithm;
    Object ecParams;
    ECKeyPairGenerator engine;
    boolean initialised;
    LksRT6 param;
    SecureRandom random;
    int strength;

    public KeyPairGeneratorSpi() {
        super("ECGOST3410-2012");
        this.ecParams = null;
        this.engine = new ECKeyPairGenerator();
        this.algorithm = "ECGOST3410-2012";
        this.strength = 239;
        this.random = null;
        this.initialised = false;
    }

    private void init(XbU7b xbU7b, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        GU39Hcg gU39HcgQLLw0g = AAnYcst.qLLw0g(xbU7b.ivfTYNl());
        if (gU39HcgQLLw0g == null) {
            throw new InvalidAlgorithmParameterException("unknown curve: " + xbU7b.ivfTYNl());
        }
        this.ecParams = new LNd998w(AAnYcst.q1ORKN(xbU7b.ivfTYNl()), gU39HcgQLLw0g.zDWsfFRp(), gU39HcgQLLw0g.ivfTYNl(), gU39HcgQLLw0g.q1ORKN(), gU39HcgQLLw0g.dUI84(), gU39HcgQLLw0g.yxejkub());
        LksRT6 lksRT6 = new LksRT6(new H8UuVVi(new IMpOqqn(xbU7b.ivfTYNl(), gU39HcgQLLw0g), xbU7b.ivfTYNl(), xbU7b.aXYSYCVY(), xbU7b.eLbhX59K()), secureRandom);
        this.param = lksRT6;
        this.engine.eszJ2B0a(lksRT6);
        this.initialised = true;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public KeyPair generateKeyPair() {
        if (!this.initialised) {
            throw new IllegalStateException("EC Key Pair Generator not initialised");
        }
        org.bouncycastle.crypto.AAnYcst aAnYcstGenerateKeyPair = this.engine.generateKeyPair();
        AliKj1I aliKj1I = (AliKj1I) aAnYcstGenerateKeyPair.aXYSYCVY();
        PGzD6265 pGzD6265 = (PGzD6265) aAnYcstGenerateKeyPair.eszJ2B0a();
        Object obj = this.ecParams;
        if (obj instanceof N1vNRFSd) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = new BCECGOST3410_2012PublicKey(this.algorithm, aliKj1I, n1vNRFSd);
            return new KeyPair(bCECGOST3410_2012PublicKey, new BCECGOST3410_2012PrivateKey(this.algorithm, pGzD6265, bCECGOST3410_2012PublicKey, n1vNRFSd));
        }
        if (obj == null) {
            return new KeyPair(new BCECGOST3410_2012PublicKey(this.algorithm, aliKj1I), new BCECGOST3410_2012PrivateKey(this.algorithm, pGzD6265));
        }
        ECParameterSpec eCParameterSpec = (ECParameterSpec) obj;
        BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey2 = new BCECGOST3410_2012PublicKey(this.algorithm, aliKj1I, eCParameterSpec);
        return new KeyPair(bCECGOST3410_2012PublicKey2, new BCECGOST3410_2012PrivateKey(this.algorithm, pGzD6265, bCECGOST3410_2012PublicKey2, eCParameterSpec));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(int i10, SecureRandom secureRandom) {
        this.strength = i10;
        this.random = secureRandom;
        Object obj = this.ecParams;
        if (obj == null) {
            throw new InvalidParameterException("unknown key size.");
        }
        try {
            initialize((ECGenParameterSpec) obj, secureRandom);
        } catch (InvalidAlgorithmParameterException unused) {
            throw new InvalidParameterException("key size not configurable.");
        }
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec instanceof XbU7b) {
            init((XbU7b) algorithmParameterSpec, secureRandom);
            return;
        }
        if (algorithmParameterSpec instanceof N1vNRFSd) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) algorithmParameterSpec;
            this.ecParams = algorithmParameterSpec;
            LksRT6 lksRT6 = new LksRT6(new XR9Xco(n1vNRFSd.eszJ2B0a(), n1vNRFSd.aXYSYCVY(), n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K()), secureRandom);
            this.param = lksRT6;
            this.engine.eszJ2B0a(lksRT6);
            this.initialised = true;
            return;
        }
        if (algorithmParameterSpec instanceof ECParameterSpec) {
            ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
            this.ecParams = algorithmParameterSpec;
            p638us.N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
            LksRT6 lksRT7 = new LksRT6(new XR9Xco(n1vNRFSdConvertCurve, EC5Util.convertPoint(n1vNRFSdConvertCurve, eCParameterSpec.getGenerator()), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor())), secureRandom);
            this.param = lksRT7;
            this.engine.eszJ2B0a(lksRT7);
            this.initialised = true;
            return;
        }
        boolean z10 = algorithmParameterSpec instanceof ECGenParameterSpec;
        if (z10 || (algorithmParameterSpec instanceof p577ss.AAnYcst)) {
            String name = z10 ? ((ECGenParameterSpec) algorithmParameterSpec).getName() : ((p577ss.AAnYcst) algorithmParameterSpec).eszJ2B0a();
            JmXmcSi jmXmcSiUYRSwDm = AAnYcst.uYRSwDm(name);
            if (jmXmcSiUYRSwDm.mTWLV(MY3jR.mTWLV) || jmXmcSiUYRSwDm.mTWLV(MY3jR.rJCQt16) || jmXmcSiUYRSwDm.mTWLV(MY3jR.jAM6dcNA)) {
                init(new XbU7b(AAnYcst.uYRSwDm(name), null), secureRandom);
                return;
            } else {
                init(new XbU7b(name), secureRandom);
                return;
            }
        }
        if (algorithmParameterSpec == null) {
            ProviderConfiguration providerConfiguration = BouncyCastleProvider.CONFIGURATION;
            if (providerConfiguration.getEcImplicitlyCa() != null) {
                N1vNRFSd ecImplicitlyCa = providerConfiguration.getEcImplicitlyCa();
                this.ecParams = algorithmParameterSpec;
                LksRT6 lksRT8 = new LksRT6(new XR9Xco(ecImplicitlyCa.eszJ2B0a(), ecImplicitlyCa.aXYSYCVY(), ecImplicitlyCa.zDWsfFRp(), ecImplicitlyCa.eLbhX59K()), secureRandom);
                this.param = lksRT8;
                this.engine.eszJ2B0a(lksRT8);
                this.initialised = true;
                return;
            }
        }
        if (algorithmParameterSpec == null && BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa() == null) {
            throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
        }
        throw new InvalidAlgorithmParameterException("parameter object not a ECParameterSpec: " + algorithmParameterSpec.getClass().getName());
    }
}
