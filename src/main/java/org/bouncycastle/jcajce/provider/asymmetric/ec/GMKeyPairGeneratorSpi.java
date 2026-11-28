package org.bouncycastle.jcajce.provider.asymmetric.ec;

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
import java.util.Hashtable;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p577ss.AAnYcst;
import p577ss.LNd998w;
import p577ss.N1vNRFSd;
import p725xr.GU39Hcg;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public abstract class GMKeyPairGeneratorSpi extends KeyPairGenerator {

    public static class BaseSM2 extends GMKeyPairGeneratorSpi {
        private static Hashtable ecParameters;
        String algorithm;
        ProviderConfiguration configuration;
        Object ecParams;
        ECKeyPairGenerator engine;
        boolean initialised;
        LksRT6 param;
        SecureRandom random;
        int strength;

        static {
            Hashtable hashtable = new Hashtable();
            ecParameters = hashtable;
            hashtable.put(HicDZW.ivfTYNl(192), new AAnYcst("prime192v1"));
            ecParameters.put(HicDZW.ivfTYNl(239), new AAnYcst("prime239v1"));
            ecParameters.put(HicDZW.ivfTYNl(256), new AAnYcst("prime256v1"));
            ecParameters.put(HicDZW.ivfTYNl(224), new AAnYcst("P-224"));
            ecParameters.put(HicDZW.ivfTYNl(384), new AAnYcst("P-384"));
            ecParameters.put(HicDZW.ivfTYNl(521), new AAnYcst("P-521"));
        }

        public BaseSM2() {
            super("EC");
            this.engine = new ECKeyPairGenerator();
            this.ecParams = null;
            this.strength = 239;
            this.random = Gyx10a.zDWsfFRp();
            this.initialised = false;
            this.algorithm = "EC";
            this.configuration = BouncyCastleProvider.CONFIGURATION;
        }

        public LksRT6 createKeyGenParamsBC(N1vNRFSd n1vNRFSd, SecureRandom secureRandom) {
            return new LksRT6(new XR9Xco(n1vNRFSd.eszJ2B0a(), n1vNRFSd.aXYSYCVY(), n1vNRFSd.zDWsfFRp(), n1vNRFSd.eLbhX59K()), secureRandom);
        }

        public LksRT6 createKeyGenParamsJCE(ECParameterSpec eCParameterSpec, SecureRandom secureRandom) {
            GU39Hcg domainParametersFromName;
            if ((eCParameterSpec instanceof LNd998w) && (domainParametersFromName = ECUtils.getDomainParametersFromName(((LNd998w) eCParameterSpec).eLbhX59K(), this.configuration)) != null) {
                return createKeyGenParamsJCE(domainParametersFromName, secureRandom);
            }
            p638us.N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
            return new LksRT6(new XR9Xco(n1vNRFSdConvertCurve, EC5Util.convertPoint(n1vNRFSdConvertCurve, eCParameterSpec.getGenerator()), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor())), secureRandom);
        }

        @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
        public KeyPair generateKeyPair() {
            if (!this.initialised) {
                initialize(this.strength, new SecureRandom());
            }
            org.bouncycastle.crypto.AAnYcst aAnYcstGenerateKeyPair = this.engine.generateKeyPair();
            AliKj1I aliKj1I = (AliKj1I) aAnYcstGenerateKeyPair.aXYSYCVY();
            PGzD6265 pGzD6265 = (PGzD6265) aAnYcstGenerateKeyPair.eszJ2B0a();
            Object obj = this.ecParams;
            if (obj instanceof N1vNRFSd) {
                N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
                BCECPublicKey bCECPublicKey = new BCECPublicKey(this.algorithm, aliKj1I, n1vNRFSd, this.configuration);
                return new KeyPair(bCECPublicKey, new BCECPrivateKey(this.algorithm, pGzD6265, bCECPublicKey, n1vNRFSd, this.configuration));
            }
            if (obj == null) {
                return new KeyPair(new BCECPublicKey(this.algorithm, aliKj1I, this.configuration), new BCECPrivateKey(this.algorithm, pGzD6265, this.configuration));
            }
            ECParameterSpec eCParameterSpec = (ECParameterSpec) obj;
            BCECPublicKey bCECPublicKey2 = new BCECPublicKey(this.algorithm, aliKj1I, eCParameterSpec, this.configuration);
            return new KeyPair(bCECPublicKey2, new BCECPrivateKey(this.algorithm, pGzD6265, bCECPublicKey2, eCParameterSpec, this.configuration));
        }

        @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
        public void initialize(int i10, SecureRandom secureRandom) {
            this.strength = i10;
            this.random = secureRandom;
            AAnYcst aAnYcst = (AAnYcst) ecParameters.get(HicDZW.ivfTYNl(i10));
            if (aAnYcst == null) {
                throw new InvalidParameterException("unknown key size.");
            }
            try {
                initialize(aAnYcst, secureRandom);
            } catch (InvalidAlgorithmParameterException unused) {
                throw new InvalidParameterException("key size not configurable.");
            }
        }

        public void initializeNamedCurve(String str, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            GU39Hcg domainParametersFromName = ECUtils.getDomainParametersFromName(str, this.configuration);
            if (domainParametersFromName != null) {
                this.ecParams = new LNd998w(str, domainParametersFromName.zDWsfFRp(), domainParametersFromName.ivfTYNl(), domainParametersFromName.q1ORKN(), domainParametersFromName.dUI84(), null);
                this.param = createKeyGenParamsJCE(domainParametersFromName, secureRandom);
            } else {
                throw new InvalidAlgorithmParameterException("unknown curve name: " + str);
            }
        }

        public BaseSM2(String str, ProviderConfiguration providerConfiguration) {
            super(str);
            this.engine = new ECKeyPairGenerator();
            this.ecParams = null;
            this.strength = 239;
            this.random = Gyx10a.zDWsfFRp();
            this.initialised = false;
            this.algorithm = str;
            this.configuration = providerConfiguration;
        }

        public LksRT6 createKeyGenParamsJCE(GU39Hcg gU39Hcg, SecureRandom secureRandom) {
            return new LksRT6(new XR9Xco(gU39Hcg.zDWsfFRp(), gU39Hcg.ivfTYNl(), gU39Hcg.q1ORKN(), gU39Hcg.dUI84()), secureRandom);
        }

        @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
        public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            String strEszJ2B0a;
            LksRT6 lksRT6CreateKeyGenParamsJCE;
            N1vNRFSd ecImplicitlyCa;
            if (algorithmParameterSpec != null) {
                if (algorithmParameterSpec instanceof N1vNRFSd) {
                    this.ecParams = algorithmParameterSpec;
                    ecImplicitlyCa = (N1vNRFSd) algorithmParameterSpec;
                } else if (algorithmParameterSpec instanceof ECParameterSpec) {
                    this.ecParams = algorithmParameterSpec;
                    lksRT6CreateKeyGenParamsJCE = createKeyGenParamsJCE((ECParameterSpec) algorithmParameterSpec, secureRandom);
                    this.param = lksRT6CreateKeyGenParamsJCE;
                } else {
                    if (algorithmParameterSpec instanceof ECGenParameterSpec) {
                        strEszJ2B0a = ((ECGenParameterSpec) algorithmParameterSpec).getName();
                    } else if (algorithmParameterSpec instanceof AAnYcst) {
                        strEszJ2B0a = ((AAnYcst) algorithmParameterSpec).eszJ2B0a();
                    } else {
                        String nameFrom = ECUtil.getNameFrom(algorithmParameterSpec);
                        if (nameFrom == null) {
                            throw new InvalidAlgorithmParameterException("invalid parameterSpec: " + algorithmParameterSpec);
                        }
                        initializeNamedCurve(nameFrom, secureRandom);
                    }
                    initializeNamedCurve(strEszJ2B0a, secureRandom);
                }
                this.engine.eszJ2B0a(this.param);
                this.initialised = true;
            }
            ecImplicitlyCa = this.configuration.getEcImplicitlyCa();
            if (ecImplicitlyCa == null) {
                throw new InvalidAlgorithmParameterException("null parameter passed but no implicitCA set");
            }
            this.ecParams = null;
            lksRT6CreateKeyGenParamsJCE = createKeyGenParamsBC(ecImplicitlyCa, secureRandom);
            this.param = lksRT6CreateKeyGenParamsJCE;
            this.engine.eszJ2B0a(this.param);
            this.initialised = true;
        }
    }

    public static class SM2 extends BaseSM2 {
        public SM2() {
            super("SM2", BouncyCastleProvider.CONFIGURATION);
        }
    }

    public GMKeyPairGeneratorSpi(String str) {
        super(str);
    }
}
