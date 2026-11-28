package org.bouncycastle.jcajce.provider.symmetric;

import Gr.AXWzg4r;
import Gr.O5Z56VT6;
import Jr.HicDZW;
import Kr.H8UuVVi;
import Kr.IMpOqqn;
import Kr.LksRT6;
import Kr.RFQ3AA8;
import Kr.XR9Xco;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.io.ConstantsKt;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.N1vNRFSd;
import org.bouncycastle.crypto.W7Cnq5;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import p211gr.JmXmcSi;
import p576sr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class DSTU7624 {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        private final int ivLength;

        public AlgParamGen(int i10) {
            this.ivLength = i10 / 8;
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[this.ivLength];
            if (this.random == null) {
                this.random = Gyx10a.zDWsfFRp();
            }
            this.random.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("DSTU7624");
                algorithmParametersCreateParametersInstance.init(new IvParameterSpec(bArr));
                return algorithmParametersCreateParametersInstance;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DSTU7624 parameter generation.");
        }
    }

    public static class AlgParamGen128 extends AlgParamGen {
        public AlgParamGen128() {
            super(128);
        }
    }

    public static class AlgParamGen256 extends AlgParamGen {
        public AlgParamGen256() {
            super(256);
        }
    }

    public static class AlgParamGen512 extends AlgParamGen {
        public AlgParamGen512() {
            super(ConstantsKt.MINIMUM_BLOCK_SIZE);
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "DSTU7624 IV";
        }
    }

    public static class CBC128 extends BaseBlockCipher {
        public CBC128() {
            super(new RFQ3AA8(new O5Z56VT6(128)), 128);
        }
    }

    public static class CBC256 extends BaseBlockCipher {
        public CBC256() {
            super(new RFQ3AA8(new O5Z56VT6(256)), 256);
        }
    }

    public static class CBC512 extends BaseBlockCipher {
        public CBC512() {
            super(new RFQ3AA8(new O5Z56VT6(ConstantsKt.MINIMUM_BLOCK_SIZE)), ConstantsKt.MINIMUM_BLOCK_SIZE);
        }
    }

    public static class CCM128 extends BaseBlockCipher {
        public CCM128() {
            super(new XR9Xco(new O5Z56VT6(128)));
        }
    }

    public static class CCM256 extends BaseBlockCipher {
        public CCM256() {
            super(new XR9Xco(new O5Z56VT6(256)));
        }
    }

    public static class CCM512 extends BaseBlockCipher {
        public CCM512() {
            super(new XR9Xco(new O5Z56VT6(ConstantsKt.MINIMUM_BLOCK_SIZE)));
        }
    }

    public static class CFB128 extends BaseBlockCipher {
        public CFB128() {
            super(new W7Cnq5(new Kr.W7Cnq5(new O5Z56VT6(128), 128)), 128);
        }
    }

    public static class CFB256 extends BaseBlockCipher {
        public CFB256() {
            super(new W7Cnq5(new Kr.W7Cnq5(new O5Z56VT6(256), 256)), 256);
        }
    }

    public static class CFB512 extends BaseBlockCipher {
        public CFB512() {
            super(new W7Cnq5(new Kr.W7Cnq5(new O5Z56VT6(ConstantsKt.MINIMUM_BLOCK_SIZE), ConstantsKt.MINIMUM_BLOCK_SIZE)), ConstantsKt.MINIMUM_BLOCK_SIZE);
        }
    }

    public static class CTR128 extends BaseBlockCipher {
        public CTR128() {
            super(new W7Cnq5(new H8UuVVi(new O5Z56VT6(128))), 128);
        }
    }

    public static class CTR256 extends BaseBlockCipher {
        public CTR256() {
            super(new W7Cnq5(new H8UuVVi(new O5Z56VT6(256))), 256);
        }
    }

    public static class CTR512 extends BaseBlockCipher {
        public CTR512() {
            super(new W7Cnq5(new H8UuVVi(new O5Z56VT6(ConstantsKt.MINIMUM_BLOCK_SIZE))), ConstantsKt.MINIMUM_BLOCK_SIZE);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new BlockCipherProvider() { // from class: org.bouncycastle.jcajce.provider.symmetric.DSTU7624.ECB.1
                @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
                public N1vNRFSd get() {
                    return new O5Z56VT6(128);
                }
            });
        }
    }

    public static class ECB128 extends BaseBlockCipher {
        public ECB128() {
            super(new O5Z56VT6(128));
        }
    }

    public static class ECB256 extends BaseBlockCipher {
        public ECB256() {
            super(new O5Z56VT6(256));
        }
    }

    public static class ECB512 extends BaseBlockCipher {
        public ECB512() {
            super(new O5Z56VT6(ConstantsKt.MINIMUM_BLOCK_SIZE));
        }
    }

    public static class ECB_128 extends BaseBlockCipher {
        public ECB_128() {
            super(new O5Z56VT6(128));
        }
    }

    public static class ECB_256 extends BaseBlockCipher {
        public ECB_256() {
            super(new O5Z56VT6(256));
        }
    }

    public static class ECB_512 extends BaseBlockCipher {
        public ECB_512() {
            super(new O5Z56VT6(ConstantsKt.MINIMUM_BLOCK_SIZE));
        }
    }

    public static class GCM128 extends BaseBlockCipher {
        public GCM128() {
            super(new LksRT6(new O5Z56VT6(128)));
        }
    }

    public static class GCM256 extends BaseBlockCipher {
        public GCM256() {
            super(new LksRT6(new O5Z56VT6(256)));
        }
    }

    public static class GCM512 extends BaseBlockCipher {
        public GCM512() {
            super(new LksRT6(new O5Z56VT6(ConstantsKt.MINIMUM_BLOCK_SIZE)));
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new HicDZW(new LksRT6(new O5Z56VT6(128)), 128));
        }
    }

    public static class GMAC128 extends BaseMac {
        public GMAC128() {
            super(new HicDZW(new LksRT6(new O5Z56VT6(128)), 128));
        }
    }

    public static class GMAC256 extends BaseMac {
        public GMAC256() {
            super(new HicDZW(new LksRT6(new O5Z56VT6(256)), 256));
        }
    }

    public static class GMAC512 extends BaseMac {
        public GMAC512() {
            super(new HicDZW(new LksRT6(new O5Z56VT6(ConstantsKt.MINIMUM_BLOCK_SIZE)), ConstantsKt.MINIMUM_BLOCK_SIZE));
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            this(256);
        }

        public KeyGen(int i10) {
            super("DSTU7624", i10, new org.bouncycastle.crypto.HicDZW());
        }
    }

    public static class KeyGen128 extends KeyGen {
        public KeyGen128() {
            super(128);
        }
    }

    public static class KeyGen256 extends KeyGen {
        public KeyGen256() {
            super(256);
        }
    }

    public static class KeyGen512 extends KeyGen {
        public KeyGen512() {
            super(ConstantsKt.MINIMUM_BLOCK_SIZE);
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {
        private static final String PREFIX = DSTU7624.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb2 = new StringBuilder();
            String str = PREFIX;
            sb2.append(str);
            sb2.append("$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameters.DSTU7624", sb2.toString());
            JmXmcSi jmXmcSi = XbU7b.bsO5Vo;
            configurableProvider.addAlgorithm("AlgorithmParameters", jmXmcSi, str + "$AlgParams");
            JmXmcSi jmXmcSi2 = XbU7b.sMxPLer;
            configurableProvider.addAlgorithm("AlgorithmParameters", jmXmcSi2, str + "$AlgParams");
            JmXmcSi jmXmcSi3 = XbU7b.c1pvtY;
            configurableProvider.addAlgorithm("AlgorithmParameters", jmXmcSi3, str + "$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator.DSTU7624", str + "$AlgParamGen128");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator", jmXmcSi, str + "$AlgParamGen128");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator", jmXmcSi2, str + "$AlgParamGen256");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator", jmXmcSi3, str + "$AlgParamGen512");
            configurableProvider.addAlgorithm("Cipher.DSTU7624", str + "$ECB_128");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-128", str + "$ECB_128");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-256", str + "$ECB_256");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-512", str + "$ECB_512");
            JmXmcSi jmXmcSi4 = XbU7b.zPJpxWz;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi4, str + "$ECB128");
            JmXmcSi jmXmcSi5 = XbU7b.qLLw0g;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi5, str + "$ECB256");
            JmXmcSi jmXmcSi6 = XbU7b.q1ORKN;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi6, str + "$ECB512");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi, str + "$CBC128");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi2, str + "$CBC256");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi3, str + "$CBC512");
            JmXmcSi jmXmcSi7 = XbU7b.eImdmIyv;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi7, str + "$OFB128");
            JmXmcSi jmXmcSi8 = XbU7b.mK94T;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi8, str + "$OFB256");
            JmXmcSi jmXmcSi9 = XbU7b.eTQUrp;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi9, str + "$OFB512");
            JmXmcSi jmXmcSi10 = XbU7b.mTWLV;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi10, str + "$CFB128");
            JmXmcSi jmXmcSi11 = XbU7b.rJCQt16;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi11, str + "$CFB256");
            JmXmcSi jmXmcSi12 = XbU7b.jAM6dcNA;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi12, str + "$CFB512");
            JmXmcSi jmXmcSi13 = XbU7b.uTIfLNK0;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi13, str + "$CTR128");
            JmXmcSi jmXmcSi14 = XbU7b.uYRSwDm;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi14, str + "$CTR256");
            JmXmcSi jmXmcSi15 = XbU7b.yxejkub;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi15, str + "$CTR512");
            JmXmcSi jmXmcSi16 = XbU7b.gA0EO;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi16, str + "$CCM128");
            JmXmcSi jmXmcSi17 = XbU7b.fk0tr;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi17, str + "$CCM256");
            JmXmcSi jmXmcSi18 = XbU7b.z3luKc;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi18, str + "$CCM512");
            configurableProvider.addAlgorithm("Cipher.DSTU7624KW", str + "$Wrap");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.DSTU7624WRAP", "DSTU7624KW");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-128KW", str + "$Wrap128");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Alg.Alias.Cipher.");
            JmXmcSi jmXmcSi19 = XbU7b.f4bPf;
            sb3.append(jmXmcSi19.d3penA());
            configurableProvider.addAlgorithm(sb3.toString(), "DSTU7624-128KW");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.DSTU7624-128WRAP", "DSTU7624-128KW");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-256KW", str + "$Wrap256");
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Alg.Alias.Cipher.");
            JmXmcSi jmXmcSi20 = XbU7b.myMyVU;
            sb4.append(jmXmcSi20.d3penA());
            configurableProvider.addAlgorithm(sb4.toString(), "DSTU7624-256KW");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.DSTU7624-256WRAP", "DSTU7624-256KW");
            configurableProvider.addAlgorithm("Cipher.DSTU7624-512KW", str + "$Wrap512");
            StringBuilder sb5 = new StringBuilder();
            sb5.append("Alg.Alias.Cipher.");
            JmXmcSi jmXmcSi21 = XbU7b.sgXstV;
            sb5.append(jmXmcSi21.d3penA());
            configurableProvider.addAlgorithm(sb5.toString(), "DSTU7624-512KW");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.DSTU7624-512WRAP", "DSTU7624-512KW");
            configurableProvider.addAlgorithm("Mac.DSTU7624GMAC", str + "$GMAC");
            configurableProvider.addAlgorithm("Mac.DSTU7624-128GMAC", str + "$GMAC128");
            StringBuilder sb6 = new StringBuilder();
            sb6.append("Alg.Alias.Mac.");
            JmXmcSi jmXmcSi22 = XbU7b.nyeBEo;
            sb6.append(jmXmcSi22.d3penA());
            configurableProvider.addAlgorithm(sb6.toString(), "DSTU7624-128GMAC");
            configurableProvider.addAlgorithm("Mac.DSTU7624-256GMAC", str + "$GMAC256");
            StringBuilder sb7 = new StringBuilder();
            sb7.append("Alg.Alias.Mac.");
            JmXmcSi jmXmcSi23 = XbU7b.wtGiK9b;
            sb7.append(jmXmcSi23.d3penA());
            configurableProvider.addAlgorithm(sb7.toString(), "DSTU7624-256GMAC");
            configurableProvider.addAlgorithm("Mac.DSTU7624-512GMAC", str + "$GMAC512");
            StringBuilder sb8 = new StringBuilder();
            sb8.append("Alg.Alias.Mac.");
            JmXmcSi jmXmcSi24 = XbU7b.jdF33N;
            sb8.append(jmXmcSi24.d3penA());
            configurableProvider.addAlgorithm(sb8.toString(), "DSTU7624-512GMAC");
            configurableProvider.addAlgorithm("KeyGenerator.DSTU7624", str + "$KeyGen");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi19, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi20, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi21, str + "$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi4, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi5, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi6, str + "$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi2, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi3, str + "$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi7, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi8, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi9, str + "$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi10, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi11, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi12, str + "$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi13, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi14, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi15, str + "$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi16, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi17, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi18, str + "$KeyGen512");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi22, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi23, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi24, str + "$KeyGen512");
        }
    }

    public static class OFB128 extends BaseBlockCipher {
        public OFB128() {
            super(new W7Cnq5(new IMpOqqn(new O5Z56VT6(128), 128)), 128);
        }
    }

    public static class OFB256 extends BaseBlockCipher {
        public OFB256() {
            super(new W7Cnq5(new IMpOqqn(new O5Z56VT6(256), 256)), 256);
        }
    }

    public static class OFB512 extends BaseBlockCipher {
        public OFB512() {
            super(new W7Cnq5(new IMpOqqn(new O5Z56VT6(ConstantsKt.MINIMUM_BLOCK_SIZE), ConstantsKt.MINIMUM_BLOCK_SIZE)), ConstantsKt.MINIMUM_BLOCK_SIZE);
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            super(new AXWzg4r(128));
        }
    }

    public static class Wrap128 extends BaseWrapCipher {
        public Wrap128() {
            super(new AXWzg4r(128));
        }
    }

    public static class Wrap256 extends BaseWrapCipher {
        public Wrap256() {
            super(new AXWzg4r(256));
        }
    }

    public static class Wrap512 extends BaseWrapCipher {
        public Wrap512() {
            super(new AXWzg4r(ConstantsKt.MINIMUM_BLOCK_SIZE));
        }
    }

    private DSTU7624() {
    }
}
