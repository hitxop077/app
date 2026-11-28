package org.bouncycastle.jcajce.provider.symmetric;

import Gr.MY3jR;
import Gr.UjGBKKw;
import Gr.UvR31Td;
import Jr.RFQ3AA8;
import Jr.VVpVRy;
import Kr.IMpOqqn;
import Kr.N1vNRFSd;
import Kr.NUIvmoc;
import Kr.W7Cnq5;
import Kr.XbU7b;
import easypay.manager.Constants;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.crypto.AXWzg4r;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.HicDZW;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.JmXmcSi;
import org.bouncycastle.crypto.PGzD6265;
import org.bouncycastle.crypto.ZKBAd;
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
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;
import p427nr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public final class AES {
    private static final Map<String, String> generalAesAttributes;

    public static class AESCCMMAC extends BaseMac {

        public static class CCMMac implements ZKBAd {
            private final XbU7b ccm;
            private int macLength;

            private CCMMac() {
                this.ccm = N1vNRFSd.oZ7qYn(MY3jR.uYRSwDm());
                this.macLength = 8;
            }

            @Override // org.bouncycastle.crypto.ZKBAd
            public int doFinal(byte[] bArr, int i10) throws IllegalStateException, AXWzg4r {
                try {
                    return this.ccm.doFinal(bArr, 0);
                } catch (PGzD6265 e10) {
                    throw new IllegalStateException("exception on doFinal(): " + e10.toString());
                }
            }

            @Override // org.bouncycastle.crypto.ZKBAd
            public String getAlgorithmName() {
                return this.ccm.getAlgorithmName() + "Mac";
            }

            @Override // org.bouncycastle.crypto.ZKBAd
            public int getMacSize() {
                return this.macLength;
            }

            @Override // org.bouncycastle.crypto.ZKBAd
            public void init(JQAVH jqavh) throws IllegalArgumentException {
                this.ccm.init(true, jqavh);
                this.macLength = this.ccm.eszJ2B0a().length;
            }

            @Override // org.bouncycastle.crypto.ZKBAd
            public void reset() {
                this.ccm.reset();
            }

            @Override // org.bouncycastle.crypto.ZKBAd
            public void update(byte b10) throws IllegalStateException {
                this.ccm.eLbhX59K(b10);
            }

            @Override // org.bouncycastle.crypto.ZKBAd
            public void update(byte[] bArr, int i10, int i11) throws IllegalStateException, AXWzg4r {
                this.ccm.aXYSYCVY(bArr, i10, i11);
            }
        }

        public AESCCMMAC() {
            super(new CCMMac());
        }
    }

    public static class AESCMAC extends BaseMac {
        public AESCMAC() {
            super(new RFQ3AA8(MY3jR.uYRSwDm()));
        }
    }

    public static class AESGMAC extends BaseMac {
        public AESGMAC() {
            super(new Jr.N1vNRFSd(NUIvmoc.uTIfLNK0(MY3jR.uYRSwDm())));
        }
    }

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[16];
            if (this.random == null) {
                this.random = Gyx10a.zDWsfFRp();
            }
            this.random.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance(Constants.ALGTHM_TYPE_AES);
                algorithmParametersCreateParametersInstance.init(new IvParameterSpec(bArr));
                return algorithmParametersCreateParametersInstance;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for AES parameter generation.");
        }
    }

    public static class AlgParamGenCCM extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[12];
            if (this.random == null) {
                this.random = new SecureRandom();
            }
            this.random.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("CCM");
                algorithmParametersCreateParametersInstance.init(new Vr.MY3jR(bArr, 12).getEncoded());
                return algorithmParametersCreateParametersInstance;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for AES parameter generation.");
        }
    }

    public static class AlgParamGenGCM extends BaseAlgorithmParameterGenerator {
        @Override // java.security.AlgorithmParameterGeneratorSpi
        public AlgorithmParameters engineGenerateParameters() {
            byte[] bArr = new byte[12];
            if (this.random == null) {
                this.random = new SecureRandom();
            }
            this.random.nextBytes(bArr);
            try {
                AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("GCM");
                algorithmParametersCreateParametersInstance.init(new Vr.RFQ3AA8(bArr, 16).getEncoded());
                return algorithmParametersCreateParametersInstance;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for AES parameter generation.");
        }
    }

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "AES IV";
        }
    }

    public static class AlgParamsCCM extends BaseAlgorithmParameters {
        private Vr.MY3jR ccmParams;

        @Override // java.security.AlgorithmParametersSpi
        public byte[] engineGetEncoded() throws IOException {
            return this.ccmParams.getEncoded();
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (GcmSpecUtil.isGcmSpec(algorithmParameterSpec)) {
                this.ccmParams = Vr.MY3jR.ivfTYNl(GcmSpecUtil.extractGcmParameters(algorithmParameterSpec));
                return;
            }
            if (algorithmParameterSpec instanceof p428ns.MY3jR) {
                p428ns.MY3jR mY3jR = (p428ns.MY3jR) algorithmParameterSpec;
                this.ccmParams = new Vr.MY3jR(mY3jR.eLbhX59K(), mY3jR.aXYSYCVY() / 8);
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
            this.ccmParams = Vr.MY3jR.ivfTYNl(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (!isASN1FormatString(str)) {
                throw new IOException("unknown format specified");
            }
            this.ccmParams = Vr.MY3jR.ivfTYNl(bArr);
        }
    }

    public static class AlgParamsGCM extends BaseAlgorithmParameters {
        private Vr.RFQ3AA8 gcmParams;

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
                this.gcmParams = new Vr.RFQ3AA8(mY3jR.eLbhX59K(), mY3jR.aXYSYCVY() / 8);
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
            this.gcmParams = Vr.RFQ3AA8.ivfTYNl(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (!isASN1FormatString(str)) {
                throw new IOException("unknown format specified");
            }
            this.gcmParams = Vr.RFQ3AA8.ivfTYNl(bArr);
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super(Kr.RFQ3AA8.oZ7qYn(MY3jR.uYRSwDm()), 128);
        }
    }

    public static class CCM extends BaseBlockCipher {
        public CCM() {
            super((Kr.MY3jR) N1vNRFSd.oZ7qYn(MY3jR.uYRSwDm()), false, 12);
        }
    }

    public static class CFB extends BaseBlockCipher {
        public CFB() {
            super(new JmXmcSi(W7Cnq5.qLLw0g(MY3jR.uYRSwDm(), 128)), 128);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new BlockCipherProvider() { // from class: org.bouncycastle.jcajce.provider.symmetric.AES.ECB.1
                @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
                public org.bouncycastle.crypto.N1vNRFSd get() {
                    return MY3jR.uYRSwDm();
                }
            });
        }
    }

    public static class GCM extends BaseBlockCipher {
        public GCM() {
            super(NUIvmoc.uTIfLNK0(MY3jR.uYRSwDm()));
        }
    }

    public static class KeyFactory extends BaseSecretKeyFactory {
        public KeyFactory() {
            super(Constants.ALGTHM_TYPE_AES, null);
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            this(192);
        }

        public KeyGen(int i10) {
            super(Constants.ALGTHM_TYPE_AES, i10, new HicDZW());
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
        private static final String PREFIX = AES.class.getName();
        private static final String wrongAES128 = "2.16.840.1.101.3.4.2";
        private static final String wrongAES192 = "2.16.840.1.101.3.4.22";
        private static final String wrongAES256 = "2.16.840.1.101.3.4.42";

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb2 = new StringBuilder();
            String str = PREFIX;
            sb2.append(str);
            sb2.append("$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameters.AES", sb2.toString());
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.2", Constants.ALGTHM_TYPE_AES);
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.22", Constants.ALGTHM_TYPE_AES);
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.42", Constants.ALGTHM_TYPE_AES);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Alg.Alias.AlgorithmParameters.");
            p211gr.JmXmcSi jmXmcSi = AAnYcst.eImdmIyv;
            sb3.append(jmXmcSi);
            configurableProvider.addAlgorithm(sb3.toString(), Constants.ALGTHM_TYPE_AES);
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Alg.Alias.AlgorithmParameters.");
            p211gr.JmXmcSi jmXmcSi2 = AAnYcst.egsKh;
            sb4.append(jmXmcSi2);
            configurableProvider.addAlgorithm(sb4.toString(), Constants.ALGTHM_TYPE_AES);
            StringBuilder sb5 = new StringBuilder();
            sb5.append("Alg.Alias.AlgorithmParameters.");
            p211gr.JmXmcSi jmXmcSi3 = AAnYcst.sVizei;
            sb5.append(jmXmcSi3);
            configurableProvider.addAlgorithm(sb5.toString(), Constants.ALGTHM_TYPE_AES);
            configurableProvider.addAlgorithm("AlgorithmParameters.GCM", str + "$AlgParamsGCM");
            StringBuilder sb6 = new StringBuilder();
            sb6.append("Alg.Alias.AlgorithmParameters.");
            p211gr.JmXmcSi jmXmcSi4 = AAnYcst.wtGiK9b;
            sb6.append(jmXmcSi4);
            configurableProvider.addAlgorithm(sb6.toString(), "GCM");
            StringBuilder sb7 = new StringBuilder();
            sb7.append("Alg.Alias.AlgorithmParameters.");
            p211gr.JmXmcSi jmXmcSi5 = AAnYcst.myMyVU;
            sb7.append(jmXmcSi5);
            configurableProvider.addAlgorithm(sb7.toString(), "GCM");
            StringBuilder sb8 = new StringBuilder();
            sb8.append("Alg.Alias.AlgorithmParameters.");
            p211gr.JmXmcSi jmXmcSi6 = AAnYcst.yiLiUsMh;
            sb8.append(jmXmcSi6);
            configurableProvider.addAlgorithm(sb8.toString(), "GCM");
            configurableProvider.addAlgorithm("AlgorithmParameters.CCM", str + "$AlgParamsCCM");
            StringBuilder sb9 = new StringBuilder();
            sb9.append("Alg.Alias.AlgorithmParameters.");
            p211gr.JmXmcSi jmXmcSi7 = AAnYcst.jdF33N;
            sb9.append(jmXmcSi7);
            configurableProvider.addAlgorithm(sb9.toString(), "CCM");
            StringBuilder sb10 = new StringBuilder();
            sb10.append("Alg.Alias.AlgorithmParameters.");
            p211gr.JmXmcSi jmXmcSi8 = AAnYcst.sgXstV;
            sb10.append(jmXmcSi8);
            configurableProvider.addAlgorithm(sb10.toString(), "CCM");
            StringBuilder sb11 = new StringBuilder();
            sb11.append("Alg.Alias.AlgorithmParameters.");
            p211gr.JmXmcSi jmXmcSi9 = AAnYcst.gOqrBax;
            sb11.append(jmXmcSi9);
            configurableProvider.addAlgorithm(sb11.toString(), "CCM");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator.AES", str + "$AlgParamGen");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.2", Constants.ALGTHM_TYPE_AES);
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.22", Constants.ALGTHM_TYPE_AES);
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.42", Constants.ALGTHM_TYPE_AES);
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi, Constants.ALGTHM_TYPE_AES);
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi2, Constants.ALGTHM_TYPE_AES);
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi3, Constants.ALGTHM_TYPE_AES);
            configurableProvider.addAttributes("Cipher.AES", AES.generalAesAttributes);
            configurableProvider.addAlgorithm("Cipher.AES", str + "$ECB");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.2.16.840.1.101.3.4.2", Constants.ALGTHM_TYPE_AES);
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.2.16.840.1.101.3.4.22", Constants.ALGTHM_TYPE_AES);
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.2.16.840.1.101.3.4.42", Constants.ALGTHM_TYPE_AES);
            p211gr.JmXmcSi jmXmcSi10 = AAnYcst.c1pvtY;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi10, str + "$ECB");
            p211gr.JmXmcSi jmXmcSi11 = AAnYcst.z3luKc;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi11, str + "$ECB");
            p211gr.JmXmcSi jmXmcSi12 = AAnYcst.fIz14cTt;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi12, str + "$ECB");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi, str + "$CBC");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi2, str + "$CBC");
            configurableProvider.addAlgorithm("Cipher", jmXmcSi3, str + "$CBC");
            p211gr.JmXmcSi jmXmcSi13 = AAnYcst.mK94T;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi13, str + "$OFB");
            p211gr.JmXmcSi jmXmcSi14 = AAnYcst.ceTXybVl;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi14, str + "$OFB");
            p211gr.JmXmcSi jmXmcSi15 = AAnYcst.m7KrVcu;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi15, str + "$OFB");
            p211gr.JmXmcSi jmXmcSi16 = AAnYcst.eTQUrp;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi16, str + "$CFB");
            p211gr.JmXmcSi jmXmcSi17 = AAnYcst.d3penA;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi17, str + "$CFB");
            p211gr.JmXmcSi jmXmcSi18 = AAnYcst.rrOpSI;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi18, str + "$CFB");
            configurableProvider.addAttributes("Cipher.AESWRAP", AES.generalAesAttributes);
            configurableProvider.addAlgorithm("Cipher.AESWRAP", str + "$Wrap");
            p211gr.JmXmcSi jmXmcSi19 = AAnYcst.nyeBEo;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi19, "AESWRAP");
            p211gr.JmXmcSi jmXmcSi20 = AAnYcst.f4bPf;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi20, "AESWRAP");
            p211gr.JmXmcSi jmXmcSi21 = AAnYcst.hOK23P5;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi21, "AESWRAP");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.AESKW", "AESWRAP");
            configurableProvider.addAttributes("Cipher.AESWRAPPAD", AES.generalAesAttributes);
            configurableProvider.addAlgorithm("Cipher.AESWRAPPAD", str + "$WrapPad");
            p211gr.JmXmcSi jmXmcSi22 = AAnYcst.gA0EO;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi22, "AESWRAPPAD");
            p211gr.JmXmcSi jmXmcSi23 = AAnYcst.ydGaB1bU;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi23, "AESWRAPPAD");
            p211gr.JmXmcSi jmXmcSi24 = AAnYcst.bzHsCEa;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi24, "AESWRAPPAD");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.AESKWP", "AESWRAPPAD");
            configurableProvider.addAlgorithm("Cipher.AESRFC3211WRAP", str + "$RFC3211Wrap");
            configurableProvider.addAlgorithm("Cipher.AESRFC5649WRAP", str + "$RFC5649Wrap");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator.CCM", str + "$AlgParamGenCCM");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi7, "CCM");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi8, "CCM");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi9, "CCM");
            configurableProvider.addAttributes("Cipher.CCM", AES.generalAesAttributes);
            configurableProvider.addAlgorithm("Cipher.CCM", str + "$CCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi7, "CCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi8, "CCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi9, "CCM");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator.GCM", str + "$AlgParamGenGCM");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi4, "GCM");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi5, "GCM");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi6, "GCM");
            configurableProvider.addAttributes("Cipher.GCM", AES.generalAesAttributes);
            configurableProvider.addAlgorithm("Cipher.GCM", str + "$GCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi4, "GCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi5, "GCM");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi6, "GCM");
            configurableProvider.addAlgorithm("KeyGenerator.AES", str + "$KeyGen");
            configurableProvider.addAlgorithm("KeyGenerator.2.16.840.1.101.3.4.2", str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator.2.16.840.1.101.3.4.22", str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator.2.16.840.1.101.3.4.42", str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi10, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi13, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi16, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi11, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi2, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi14, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi17, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi12, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi3, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi15, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi18, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator.AESWRAP", str + "$KeyGen");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi19, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi20, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi21, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi4, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi5, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi6, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi7, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi8, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi9, str + "$KeyGen256");
            configurableProvider.addAlgorithm("KeyGenerator.AESWRAPPAD", str + "$KeyGen");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi22, str + "$KeyGen128");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi23, str + "$KeyGen192");
            configurableProvider.addAlgorithm("KeyGenerator", jmXmcSi24, str + "$KeyGen256");
            configurableProvider.addAlgorithm("Mac.AESCMAC", str + "$AESCMAC");
            configurableProvider.addAlgorithm("Mac.AESCCMMAC", str + "$AESCCMMAC");
            configurableProvider.addAlgorithm("Alg.Alias.Mac." + jmXmcSi7.d3penA(), "AESCCMMAC");
            configurableProvider.addAlgorithm("Alg.Alias.Mac." + jmXmcSi8.d3penA(), "AESCCMMAC");
            configurableProvider.addAlgorithm("Alg.Alias.Mac." + jmXmcSi9.d3penA(), "AESCCMMAC");
            p211gr.JmXmcSi jmXmcSi25 = p272ir.MY3jR.q1ORKN;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi25, "PBEWITHSHAAND128BITAES-CBC-BC");
            p211gr.JmXmcSi jmXmcSi26 = p272ir.MY3jR.uTIfLNK0;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi26, "PBEWITHSHAAND192BITAES-CBC-BC");
            p211gr.JmXmcSi jmXmcSi27 = p272ir.MY3jR.uYRSwDm;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi27, "PBEWITHSHAAND256BITAES-CBC-BC");
            p211gr.JmXmcSi jmXmcSi28 = p272ir.MY3jR.yxejkub;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi28, "PBEWITHSHA256AND128BITAES-CBC-BC");
            p211gr.JmXmcSi jmXmcSi29 = p272ir.MY3jR.mTWLV;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi29, "PBEWITHSHA256AND192BITAES-CBC-BC");
            p211gr.JmXmcSi jmXmcSi30 = p272ir.MY3jR.rJCQt16;
            configurableProvider.addAlgorithm("Alg.Alias.Cipher", jmXmcSi30, "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Cipher.PBEWITHSHAAND128BITAES-CBC-BC", str + "$PBEWithSHA1AESCBC128");
            configurableProvider.addAlgorithm("Cipher.PBEWITHSHAAND192BITAES-CBC-BC", str + "$PBEWithSHA1AESCBC192");
            configurableProvider.addAlgorithm("Cipher.PBEWITHSHAAND256BITAES-CBC-BC", str + "$PBEWithSHA1AESCBC256");
            configurableProvider.addAlgorithm("Cipher.PBEWITHSHA256AND128BITAES-CBC-BC", str + "$PBEWithSHA256AESCBC128");
            configurableProvider.addAlgorithm("Cipher.PBEWITHSHA256AND192BITAES-CBC-BC", str + "$PBEWithSHA256AESCBC192");
            configurableProvider.addAlgorithm("Cipher.PBEWITHSHA256AND256BITAES-CBC-BC", str + "$PBEWithSHA256AESCBC256");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHAAND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHAAND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHAAND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA1AND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-1AND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND128BITAES-CBC-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND192BITAES-CBC-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND256BITAES-CBC-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.PBEWITHSHA-256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Cipher.PBEWITHMD5AND128BITAES-CBC-OPENSSL", str + "$PBEWithAESCBC");
            configurableProvider.addAlgorithm("Cipher.PBEWITHMD5AND192BITAES-CBC-OPENSSL", str + "$PBEWithAESCBC");
            configurableProvider.addAlgorithm("Cipher.PBEWITHMD5AND256BITAES-CBC-OPENSSL", str + "$PBEWithAESCBC");
            configurableProvider.addAlgorithm("SecretKeyFactory.AES", str + "$KeyFactory");
            configurableProvider.addAlgorithm("SecretKeyFactory", AAnYcst.sMxPLer, str + "$KeyFactory");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHMD5AND128BITAES-CBC-OPENSSL", str + "$PBEWithMD5And128BitAESCBCOpenSSL");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHMD5AND192BITAES-CBC-OPENSSL", str + "$PBEWithMD5And192BitAESCBCOpenSSL");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHMD5AND256BITAES-CBC-OPENSSL", str + "$PBEWithMD5And256BitAESCBCOpenSSL");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND128BITAES-CBC-BC", str + "$PBEWithSHAAnd128BitAESBC");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND192BITAES-CBC-BC", str + "$PBEWithSHAAnd192BitAESBC");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHSHAAND256BITAES-CBC-BC", str + "$PBEWithSHAAnd256BitAESBC");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHSHA256AND128BITAES-CBC-BC", str + "$PBEWithSHA256And128BitAESBC");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHSHA256AND192BITAES-CBC-BC", str + "$PBEWithSHA256And192BitAESBC");
            configurableProvider.addAlgorithm("SecretKeyFactory.PBEWITHSHA256AND256BITAES-CBC-BC", str + "$PBEWithSHA256And256BitAESBC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND128BITAES-CBC-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND192BITAES-CBC-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND256BITAES-CBC-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi25, "PBEWITHSHAAND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi26, "PBEWITHSHAAND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi27, "PBEWITHSHAAND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi28, "PBEWITHSHA256AND128BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi29, "PBEWITHSHA256AND192BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.SecretKeyFactory", jmXmcSi30, "PBEWITHSHA256AND256BITAES-CBC-BC");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND128BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND192BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND256BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND128BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND192BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND256BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND128BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND192BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND256BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND128BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND192BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND256BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND128BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND192BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND256BITAES-CBC-BC", "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters." + jmXmcSi25.d3penA(), "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters." + jmXmcSi26.d3penA(), "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters." + jmXmcSi27.d3penA(), "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters." + jmXmcSi28.d3penA(), "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters." + jmXmcSi29.d3penA(), "PKCS12PBE");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters." + jmXmcSi30.d3penA(), "PKCS12PBE");
            addGMacAlgorithm(configurableProvider, Constants.ALGTHM_TYPE_AES, str + "$AESGMAC", str + "$KeyGen128");
            addPoly1305Algorithm(configurableProvider, Constants.ALGTHM_TYPE_AES, str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    public static class OFB extends BaseBlockCipher {
        public OFB() {
            super(new JmXmcSi(new IMpOqqn(MY3jR.uYRSwDm(), 128)), 128);
        }
    }

    public static class PBEWithAESCBC extends BaseBlockCipher {
        public PBEWithAESCBC() {
            super(Kr.RFQ3AA8.oZ7qYn(MY3jR.uYRSwDm()));
        }
    }

    public static class PBEWithMD5And128BitAESCBCOpenSSL extends PBESecretKeyFactory {
        public PBEWithMD5And128BitAESCBCOpenSSL() {
            super("PBEWithMD5And128BitAES-CBC-OpenSSL", null, true, 3, 0, 128, 128);
        }
    }

    public static class PBEWithMD5And192BitAESCBCOpenSSL extends PBESecretKeyFactory {
        public PBEWithMD5And192BitAESCBCOpenSSL() {
            super("PBEWithMD5And192BitAES-CBC-OpenSSL", null, true, 3, 0, 192, 128);
        }
    }

    public static class PBEWithMD5And256BitAESCBCOpenSSL extends PBESecretKeyFactory {
        public PBEWithMD5And256BitAESCBCOpenSSL() {
            super("PBEWithMD5And256BitAES-CBC-OpenSSL", null, true, 3, 0, 256, 128);
        }
    }

    public static class PBEWithSHA1AESCBC128 extends BaseBlockCipher {
        public PBEWithSHA1AESCBC128() {
            super(Kr.RFQ3AA8.oZ7qYn(MY3jR.uYRSwDm()), 2, 1, 128, 16);
        }
    }

    public static class PBEWithSHA1AESCBC192 extends BaseBlockCipher {
        public PBEWithSHA1AESCBC192() {
            super(Kr.RFQ3AA8.oZ7qYn(MY3jR.uYRSwDm()), 2, 1, 192, 16);
        }
    }

    public static class PBEWithSHA1AESCBC256 extends BaseBlockCipher {
        public PBEWithSHA1AESCBC256() {
            super(Kr.RFQ3AA8.oZ7qYn(MY3jR.uYRSwDm()), 2, 1, 256, 16);
        }
    }

    public static class PBEWithSHA256AESCBC128 extends BaseBlockCipher {
        public PBEWithSHA256AESCBC128() {
            super(Kr.RFQ3AA8.oZ7qYn(MY3jR.uYRSwDm()), 2, 4, 128, 16);
        }
    }

    public static class PBEWithSHA256AESCBC192 extends BaseBlockCipher {
        public PBEWithSHA256AESCBC192() {
            super(Kr.RFQ3AA8.oZ7qYn(MY3jR.uYRSwDm()), 2, 4, 192, 16);
        }
    }

    public static class PBEWithSHA256AESCBC256 extends BaseBlockCipher {
        public PBEWithSHA256AESCBC256() {
            super(Kr.RFQ3AA8.oZ7qYn(MY3jR.uYRSwDm()), 2, 4, 256, 16);
        }
    }

    public static class PBEWithSHA256And128BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHA256And128BitAESBC() {
            super("PBEWithSHA256And128BitAES-CBC-BC", null, true, 2, 4, 128, 128);
        }
    }

    public static class PBEWithSHA256And192BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHA256And192BitAESBC() {
            super("PBEWithSHA256And192BitAES-CBC-BC", null, true, 2, 4, 192, 128);
        }
    }

    public static class PBEWithSHA256And256BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHA256And256BitAESBC() {
            super("PBEWithSHA256And256BitAES-CBC-BC", null, true, 2, 4, 256, 128);
        }
    }

    public static class PBEWithSHAAnd128BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHAAnd128BitAESBC() {
            super("PBEWithSHA1And128BitAES-CBC-BC", null, true, 2, 1, 128, 128);
        }
    }

    public static class PBEWithSHAAnd192BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHAAnd192BitAESBC() {
            super("PBEWithSHA1And192BitAES-CBC-BC", null, true, 2, 1, 192, 128);
        }
    }

    public static class PBEWithSHAAnd256BitAESBC extends PBESecretKeyFactory {
        public PBEWithSHAAnd256BitAESBC() {
            super("PBEWithSHA1And256BitAES-CBC-BC", null, true, 2, 1, 256, 128);
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new VVpVRy(MY3jR.uYRSwDm()));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-AES", 256, new org.bouncycastle.crypto.generators.AXWzg4r());
        }
    }

    public static class RFC3211Wrap extends BaseWrapCipher {
        public RFC3211Wrap() {
            super(new UjGBKKw(MY3jR.uYRSwDm()), 16);
        }
    }

    public static class RFC5649Wrap extends BaseWrapCipher {
        public RFC5649Wrap() {
            super(new UvR31Td(MY3jR.uYRSwDm()));
        }
    }

    public static class Wrap extends BaseWrapCipher {
        public Wrap() {
            super(new Gr.AAnYcst());
        }
    }

    public static class WrapPad extends BaseWrapCipher {
        public WrapPad() {
            super(new Gr.RFQ3AA8());
        }
    }

    static {
        HashMap map = new HashMap();
        generalAesAttributes = map;
        map.put("SupportedKeyClasses", "javax.crypto.SecretKey");
        map.put("SupportedKeyFormats", "RAW");
    }

    private AES() {
    }
}
