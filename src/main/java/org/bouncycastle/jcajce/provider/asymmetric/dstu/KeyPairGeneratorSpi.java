package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import Or.AliKj1I;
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
import org.bouncycastle.crypto.AAnYcst;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.generators.XbU7b;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p211gr.JmXmcSi;
import p576sr.RFQ3AA8;
import p577ss.LNd998w;
import p577ss.N1vNRFSd;

/* JADX INFO: loaded from: classes5.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {
    String algorithm;
    Object ecParams;
    ECKeyPairGenerator engine;
    boolean initialised;
    LksRT6 param;
    SecureRandom random;

    public KeyPairGeneratorSpi() {
        super("DSTU4145");
        this.ecParams = null;
        this.engine = new XbU7b();
        this.algorithm = "DSTU4145";
        this.random = null;
        this.initialised = false;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public KeyPair generateKeyPair() {
        if (!this.initialised) {
            throw new IllegalStateException("DSTU Key Pair Generator not initialised");
        }
        AAnYcst aAnYcstGenerateKeyPair = this.engine.generateKeyPair();
        AliKj1I aliKj1I = (AliKj1I) aAnYcstGenerateKeyPair.aXYSYCVY();
        PGzD6265 pGzD6265 = (PGzD6265) aAnYcstGenerateKeyPair.eszJ2B0a();
        Object obj = this.ecParams;
        if (obj instanceof N1vNRFSd) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            BCDSTU4145PublicKey bCDSTU4145PublicKey = new BCDSTU4145PublicKey(this.algorithm, aliKj1I, n1vNRFSd);
            return new KeyPair(bCDSTU4145PublicKey, new BCDSTU4145PrivateKey(this.algorithm, pGzD6265, bCDSTU4145PublicKey, n1vNRFSd));
        }
        if (obj == null) {
            return new KeyPair(new BCDSTU4145PublicKey(this.algorithm, aliKj1I), new BCDSTU4145PrivateKey(this.algorithm, pGzD6265));
        }
        ECParameterSpec eCParameterSpec = (ECParameterSpec) obj;
        BCDSTU4145PublicKey bCDSTU4145PublicKey2 = new BCDSTU4145PublicKey(this.algorithm, aliKj1I, eCParameterSpec);
        return new KeyPair(bCDSTU4145PublicKey2, new BCDSTU4145PrivateKey(this.algorithm, pGzD6265, bCDSTU4145PublicKey2, eCParameterSpec));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(int i10, SecureRandom secureRandom) {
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
        LksRT6 lksRT6;
        LksRT6 lksRT7;
        if (!(algorithmParameterSpec instanceof N1vNRFSd)) {
            if (algorithmParameterSpec instanceof ECParameterSpec) {
                ECParameterSpec eCParameterSpec = (ECParameterSpec) algorithmParameterSpec;
                this.ecParams = algorithmParameterSpec;
                p638us.N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
                lksRT6 = new LksRT6(new XR9Xco(n1vNRFSdConvertCurve, EC5Util.convertPoint(n1vNRFSdConvertCurve, eCParameterSpec.getGenerator()), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor())), secureRandom);
            } else {
                boolean z10 = algorithmParameterSpec instanceof ECGenParameterSpec;
                if (!z10 && !(algorithmParameterSpec instanceof p577ss.AAnYcst)) {
                    if (algorithmParameterSpec == null) {
                        ProviderConfiguration providerConfiguration = BouncyCastleProvider.CONFIGURATION;
                        if (providerConfiguration.getEcImplicitlyCa() != null) {
                            N1vNRFSd ecImplicitlyCa = providerConfiguration.getEcImplicitlyCa();
                            this.ecParams = algorithmParameterSpec;
                            lksRT7 = new LksRT6(new XR9Xco(ecImplicitlyCa.eszJ2B0a(), ecImplicitlyCa.aXYSYCVY(), ecImplicitlyCa.zDWsfFRp(), ecImplicitlyCa.eLbhX59K()), secureRandom);
                        }
                    }
                    if (algorithmParameterSpec == null && BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa() == null) {
                        throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
                    }
                    throw new InvalidAlgorithmParameterException("parameter object not a ECParameterSpec: " + algorithmParameterSpec.getClass().getName());
                }
                String name = z10 ? ((ECGenParameterSpec) algorithmParameterSpec).getName() : ((p577ss.AAnYcst) algorithmParameterSpec).eszJ2B0a();
                XR9Xco xR9XcoEszJ2B0a = RFQ3AA8.eszJ2B0a(new JmXmcSi(name));
                if (xR9XcoEszJ2B0a == null) {
                    throw new InvalidAlgorithmParameterException("unknown curve name: " + name);
                }
                LNd998w lNd998w = new LNd998w(name, xR9XcoEszJ2B0a.eszJ2B0a(), xR9XcoEszJ2B0a.aXYSYCVY(), xR9XcoEszJ2B0a.ivfTYNl(), xR9XcoEszJ2B0a.eLbhX59K(), xR9XcoEszJ2B0a.osx7Pl0E());
                this.ecParams = lNd998w;
                LNd998w lNd998w2 = lNd998w;
                p638us.N1vNRFSd n1vNRFSdConvertCurve2 = EC5Util.convertCurve(lNd998w2.getCurve());
                lksRT6 = new LksRT6(new XR9Xco(n1vNRFSdConvertCurve2, EC5Util.convertPoint(n1vNRFSdConvertCurve2, lNd998w2.getGenerator()), lNd998w2.getOrder(), BigInteger.valueOf(lNd998w2.getCofactor())), secureRandom);
            }
            this.param = lksRT6;
            this.engine.eszJ2B0a(lksRT6);
            this.initialised = true;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) algorithmParameterSpec;
        this.ecParams = algorithmParameterSpec;
        lksRT7 = new LksRT6(new XR9Xco(n1vNRFSd.eszJ2B0a(), n1vNRFSd.aXYSYCVY(), n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K()), secureRandom);
        this.param = lksRT7;
        this.engine.eszJ2B0a(lksRT7);
        this.initialised = true;
    }
}
