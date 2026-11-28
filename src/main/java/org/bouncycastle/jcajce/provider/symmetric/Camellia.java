package org.bouncycastle.jcajce.provider.symmetric;

import Gr.JQAVH;
import Gr.Lx1jI;
import Gr.UjGBKKw;
import Jr.VVpVRy;
import Kr.NUIvmoc;
import Kr.RFQ3AA8;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.HicDZW;
import org.bouncycastle.crypto.N1vNRFSd;
import org.bouncycastle.crypto.generators.AXWzg4r;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import p211gr.JmXmcSi;
import p243hs.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public final class Camellia {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.random == null) {
                this.random = Gyx10a.zDWsfFRp();
            }
            this.random.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("Camellia");
                algorithmParametersCreateParametersInstance.init(new IvParameterSpec(bArr));
                return algorithmParametersCreateParametersInstance;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for Camellia parameter generation.");
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "Camellia IV";
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super(new RFQ3AA8(new JQAVH()), 128);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new BlockCipherProvider() { // from class: org.bouncycastle.jcajce.provider.symmetric.Camellia.ECB.1
                @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
                public N1vNRFSd get() {
                    return new JQAVH();
                }
            });
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new Jr.N1vNRFSd(new NUIvmoc(new JQAVH())));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("Camellia", null);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            this(256);
        }

        public KeyGen(int i10) {
            super("Camellia", i10, new HicDZW());
        }
    }

    public static class KeyGen128 extends KeyGen {
        public KeyGen128() {
            super(128);
        }
    }

    public static class KeyGen192 extends KeyGen {
        public KeyGen192() {
            super(192);
        }
    }

    public static class KeyGen256 extends KeyGen {
        public KeyGen256() {
            super(256);
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {
        private static final String PREFIX = Camellia.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb2 = new StringBuilder();
            String str = PREFIX;
            sb2.append(str);
            sb2.append("$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameters.CAMELLIA", sb2.toString());
            JmXmcSi jmXmcSi = MY3jR.eszJ2B0a;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters", jmXmcSi, "CAMELLIA");
            JmXmcSi jmXmcSi2 = MY3jR.aXYSYCVY;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters", jmXmcSi2, "CAMELLIA");
            JmXmcSi jmXmcSi3 = MY3jR.eLbhX59K;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters", jmXmcSi3, "CAMELLIA");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator.CAMELLIA", str + "$AlgParamGen");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi, "CAMELLIA");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi2, "CAMELLIA");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi3, "CAMELLIA");
            configurableProvider.addAlgorithm("Cipher.CAMELLIA", str + "$ECB");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi, str + "$CBC");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi2, str + "$CBC");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi3, str + "$CBC");
            configurableProvider.addAlgorithm("Cipher.CAMELLIARFC3211WRAP", str + "$RFC3211Wrap");
            configurableProvider.addAlgorithm("Cipher.CAMELLIAWRAP", str + "$Wrap");
            JmXmcSi jmXmcSi4 = MY3jR.zDWsfFRp;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi4, "CAMELLIAWRAP");
            JmXmcSi jmXmcSi5 = MY3jR.ivfTYNl;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi5, "CAMELLIAWRAP");
            JmXmcSi jmXmcSi6 = MY3jR.osx7Pl0E;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi6, "CAMELLIAWRAP");
            configurableProvider.addAlgorithm("SecretKeyFactory.CAMELLIA", str + "$KeyFactory");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi, "CAMELLIA");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi2, "CAMELLIA");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi3, "CAMELLIA");
            configurableProvider.addAlgorithm("KeyGenerator.CAMELLIA", str + "$KeyGen");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi4, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi5, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi6, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi2, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi3, str + "$KeyGen256");
            addGMacAlgorithm(configurableProvider, "CAMELLIA", str + "$GMAC", str + "$KeyGen");
            addPoly1305Algorithm(configurableProvider, "CAMELLIA", str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new VVpVRy(new JQAVH()));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-Camellia", 256, new AXWzg4r());
        }
    }

    public static class RFC3211Wrap extends BaseWrapCipher {
        public RFC3211Wrap() {
            super(new UjGBKKw(new JQAVH()), 16);
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            super(new Lx1jI());
        }
    }

    private Camellia() {
    }
}
