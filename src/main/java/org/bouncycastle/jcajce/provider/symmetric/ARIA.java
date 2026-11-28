package org.bouncycastle.jcajce.provider.symmetric;

import Gr.LNd998w;
import Gr.UjGBKKw;
import Gr.XbU7b;
import Jr.VVpVRy;
import Kr.IMpOqqn;
import Kr.N1vNRFSd;
import Kr.NUIvmoc;
import Vr.MY3jR;
import Vr.RFQ3AA8;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.HicDZW;
import org.bouncycastle.crypto.W7Cnq5;
import org.bouncycastle.crypto.generators.AXWzg4r;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import p211gr.JmXmcSi;

/* JADX INFO: loaded from: classes5.dex */
public final class ARIA {

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.random == null) {
                this.random = Gyx10a.zDWsfFRp();
            }
            this.random.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("ARIA");
                algorithmParametersCreateParametersInstance.init(new IvParameterSpec(bArr));
                return algorithmParametersCreateParametersInstance;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for ARIA parameter generation.");
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "ARIA IV";
        }
    }

    public static class AlgParamsCCM extends BaseAlgorithmParameters {
        private MY3jR ccmParams;

        @Override // java.security.AlgorithmParametersSpi
        public byte[] engineGetEncoded() throws IOException {
            return this.ccmParams.getEncoded();
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (GcmSpecUtil.isGcmSpec(algorithmParameterSpec)) {
                this.ccmParams = MY3jR.ivfTYNl(GcmSpecUtil.extractGcmParameters(algorithmParameterSpec));
                return;
            }
            if (algorithmParameterSpec instanceof p428ns.MY3jR) {
                p428ns.MY3jR mY3jR = (p428ns.MY3jR) algorithmParameterSpec;
                this.ccmParams = new MY3jR(mY3jR.eLbhX59K(), mY3jR.aXYSYCVY() / 8);
            } else {
                throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: " + algorithmParameterSpec.getClass().getName());
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "CCM";
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || GcmSpecUtil.isGcmSpec(cls)) {
                return GcmSpecUtil.gcmSpecExtractable() ? GcmSpecUtil.extractGcmSpec(this.ccmParams.toASN1Primitive()) : new p428ns.MY3jR(this.ccmParams.dUI84(), this.ccmParams.zDWsfFRp() * 8);
            }
            if (cls == p428ns.MY3jR.class) {
                return new p428ns.MY3jR(this.ccmParams.dUI84(), this.ccmParams.zDWsfFRp() * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.ccmParams.dUI84());
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: " + cls.getName());
        }

        @Override // java.security.AlgorithmParametersSpi
        public byte[] engineGetEncoded(String str) throws IOException {
            if (isASN1FormatString(str)) {
                return this.ccmParams.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(byte[] bArr) throws IOException {
            this.ccmParams = MY3jR.ivfTYNl(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (!isASN1FormatString(str)) {
                throw new IOException("unknown format specified");
            }
            this.ccmParams = MY3jR.ivfTYNl(bArr);
        }
    }

    public static class AlgParamsGCM extends BaseAlgorithmParameters {
        private RFQ3AA8 gcmParams;

        @Override // java.security.AlgorithmParametersSpi
        public byte[] engineGetEncoded() throws IOException {
            return this.gcmParams.getEncoded();
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (GcmSpecUtil.isGcmSpec(algorithmParameterSpec)) {
                this.gcmParams = GcmSpecUtil.extractGcmParameters(algorithmParameterSpec);
                return;
            }
            if (algorithmParameterSpec instanceof p428ns.MY3jR) {
                p428ns.MY3jR mY3jR = (p428ns.MY3jR) algorithmParameterSpec;
                this.gcmParams = new RFQ3AA8(mY3jR.eLbhX59K(), mY3jR.aXYSYCVY() / 8);
            } else {
                throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: " + algorithmParameterSpec.getClass().getName());
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "GCM";
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
            if (cls == AlgorithmParameterSpec.class || GcmSpecUtil.isGcmSpec(cls)) {
                return GcmSpecUtil.gcmSpecExtractable() ? GcmSpecUtil.extractGcmSpec(this.gcmParams.toASN1Primitive()) : new p428ns.MY3jR(this.gcmParams.dUI84(), this.gcmParams.zDWsfFRp() * 8);
            }
            if (cls == p428ns.MY3jR.class) {
                return new p428ns.MY3jR(this.gcmParams.dUI84(), this.gcmParams.zDWsfFRp() * 8);
            }
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.gcmParams.dUI84());
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: " + cls.getName());
        }

        @Override // java.security.AlgorithmParametersSpi
        public byte[] engineGetEncoded(String str) throws IOException {
            if (isASN1FormatString(str)) {
                return this.gcmParams.getEncoded();
            }
            throw new IOException("unknown format specified");
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(byte[] bArr) throws IOException {
            this.gcmParams = RFQ3AA8.ivfTYNl(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (!isASN1FormatString(str)) {
                throw new IOException("unknown format specified");
            }
            this.gcmParams = RFQ3AA8.ivfTYNl(bArr);
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super(new Kr.RFQ3AA8(new LNd998w()), 128);
        }
    }

    public static class CCM extends BaseBlockCipher {
        public CCM() {
            super((Kr.MY3jR) new N1vNRFSd(new LNd998w()), false, 12);
        }
    }

    public static class CFB extends BaseBlockCipher {
        public CFB() {
            super(new W7Cnq5(new Kr.W7Cnq5(new LNd998w(), 128)), 128);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new BlockCipherProvider() { // from class: org.bouncycastle.jcajce.provider.symmetric.ARIA.ECB.1
                @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
                public org.bouncycastle.crypto.N1vNRFSd get() {
                    return new LNd998w();
                }
            });
        }
    }

    public static class GCM extends BaseBlockCipher {
        public GCM() {
            super(new NUIvmoc(new LNd998w()));
        }
    }

    public static class GMAC extends BaseMac {
        public GMAC() {
            super(new Jr.N1vNRFSd(new NUIvmoc(new LNd998w())));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super("ARIA", null);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            this(256);
        }

        public KeyGen(int i10) {
            super("ARIA", i10, new HicDZW());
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
        private static final String PREFIX = ARIA.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb2 = new StringBuilder();
            String str = PREFIX;
            sb2.append(str);
            sb2.append("$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameters.ARIA", sb2.toString());
            JmXmcSi jmXmcSi = p212gs.MY3jR.oZ7qYn;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters", jmXmcSi, "ARIA");
            JmXmcSi jmXmcSi2 = p212gs.MY3jR.uTIfLNK0;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters", jmXmcSi2, "ARIA");
            JmXmcSi jmXmcSi3 = p212gs.MY3jR.jAM6dcNA;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters", jmXmcSi3, "ARIA");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator.ARIA", str + "$AlgParamGen");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi, "ARIA");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi2, "ARIA");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi3, "ARIA");
            JmXmcSi jmXmcSi4 = p212gs.MY3jR.zPJpxWz;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi4, "ARIA");
            JmXmcSi jmXmcSi5 = p212gs.MY3jR.yxejkub;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi5, "ARIA");
            JmXmcSi jmXmcSi6 = p212gs.MY3jR.oyaOvpOs;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi6, "ARIA");
            JmXmcSi jmXmcSi7 = p212gs.MY3jR.rjljd6i;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi7, "ARIA");
            JmXmcSi jmXmcSi8 = p212gs.MY3jR.uYRSwDm;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi8, "ARIA");
            JmXmcSi jmXmcSi9 = p212gs.MY3jR.rtsRj;
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator", jmXmcSi9, "ARIA");
            configurableProvider.addAlgorithm("Cipher.ARIA", str + "$ECB");
            JmXmcSi jmXmcSi10 = p212gs.MY3jR.dUI84;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi10, str + "$ECB");
            JmXmcSi jmXmcSi11 = p212gs.MY3jR.q1ORKN;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi11, str + "$ECB");
            JmXmcSi jmXmcSi12 = p212gs.MY3jR.rJCQt16;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi12, str + "$ECB");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi, str + "$CBC");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi2, str + "$CBC");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi3, str + "$CBC");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi7, str + "$CFB");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi8, str + "$CFB");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi9, str + "$CFB");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi4, str + "$OFB");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi5, str + "$OFB");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi6, str + "$OFB");
            configurableProvider.addAlgorithm("Cipher.ARIARFC3211WRAP", str + "$RFC3211Wrap");
            configurableProvider.addAlgorithm("Cipher.ARIAWRAP", str + "$Wrap");
            JmXmcSi jmXmcSi13 = p212gs.MY3jR.egsKh;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi13, "ARIAWRAP");
            JmXmcSi jmXmcSi14 = p212gs.MY3jR.ceTXybVl;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi14, "ARIAWRAP");
            JmXmcSi jmXmcSi15 = p212gs.MY3jR.d3penA;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi15, "ARIAWRAP");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.ARIAKW", "ARIAWRAP");
            configurableProvider.addAlgorithm("Cipher.ARIAWRAPPAD", str + "$WrapPad");
            JmXmcSi jmXmcSi16 = p212gs.MY3jR.f4bPf;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi16, "ARIAWRAPPAD");
            JmXmcSi jmXmcSi17 = p212gs.MY3jR.myMyVU;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi17, "ARIAWRAPPAD");
            JmXmcSi jmXmcSi18 = p212gs.MY3jR.sgXstV;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi18, "ARIAWRAPPAD");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.ARIAKWP", "ARIAWRAPPAD");
            configurableProvider.addAlgorithm("KeyGenerator.ARIA", str + "$KeyGen");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi13, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi14, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi15, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi16, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi17, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi18, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi10, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi11, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi12, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi2, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi3, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi7, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi8, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi9, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi4, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi5, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi6, str + "$KeyGen256");
            JmXmcSi jmXmcSi19 = p212gs.MY3jR.gA0EO;
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi19, str + "$KeyGen128");
            JmXmcSi jmXmcSi20 = p212gs.MY3jR.fk0tr;
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi20, str + "$KeyGen192");
            JmXmcSi jmXmcSi21 = p212gs.MY3jR.z3luKc;
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi21, str + "$KeyGen256");
            JmXmcSi jmXmcSi22 = p212gs.MY3jR.nyeBEo;
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi22, str + "$KeyGen128");
            JmXmcSi jmXmcSi23 = p212gs.MY3jR.wtGiK9b;
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi23, str + "$KeyGen192");
            JmXmcSi jmXmcSi24 = p212gs.MY3jR.jdF33N;
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi24, str + "$KeyGen256");
            configurableProvider.addAlgorithm("SecretKeyFactory.ARIA", str + "$KeyFactory");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi, "ARIA");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi2, "ARIA");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi3, "ARIA");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator.ARIACCM", str + "$AlgParamGen");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi19, "ARIACCM");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi20, "ARIACCM");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi21, "ARIACCM");
            configurableProvider.addAlgorithm("Cipher.ARIACCM", str + "$CCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi19, "CCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi20, "CCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi21, "CCM");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator.ARIAGCM", str + "$AlgParamGen");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi22, "ARIAGCM");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi23, "ARIAGCM");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi24, "ARIAGCM");
            configurableProvider.addAlgorithm("Cipher.ARIAGCM", str + "$GCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi22, "ARIAGCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi23, "ARIAGCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi24, "ARIAGCM");
            addGMacAlgorithm(configurableProvider, "ARIA", str + "$GMAC", str + "$KeyGen");
            addPoly1305Algorithm(configurableProvider, "ARIA", str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    public static class OFB extends BaseBlockCipher {
        public OFB() {
            super(new W7Cnq5(new IMpOqqn(new LNd998w(), 128)), 128);
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new VVpVRy(new LNd998w()));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-ARIA", 256, new AXWzg4r());
        }
    }

    public static class RFC3211Wrap extends BaseWrapCipher {
        public RFC3211Wrap() {
            super(new UjGBKKw(new LNd998w()), 16);
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            super(new Gr.N1vNRFSd());
        }
    }

    public static class WrapPad extends BaseWrapCipher {
        public WrapPad() {
            super(new XbU7b());
        }
    }

    private ARIA() {
    }
}
