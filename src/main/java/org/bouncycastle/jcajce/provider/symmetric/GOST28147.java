package org.bouncycastle.jcajce.provider.symmetric;

import Gr.Jg4Z0Io9;
import Gr.SFMiYa;
import Gr.XR9Xco;
import Jr.XbU7b;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.IvParameterSpec;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.HicDZW;
import org.bouncycastle.crypto.W7Cnq5;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameterGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p211gr.AliKj1I;
import p211gr.JmXmcSi;
import p211gr.RkdvoZ;
import p334kr.MY3jR;
import p334kr.RFQ3AA8;
import p428ns.LNd998w;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public final class GOST28147 {
    private static Map<JmXmcSi, String> oidMappings = new HashMap();
    private static Map<String, JmXmcSi> nameMappings = new HashMap();

    public static class AlgParamGen extends BaseAlgorithmParameterGenerator {
        byte[] iv = new byte[8];
        byte[] sBox = Jg4Z0Io9.zPJpxWz("E-A");

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public AlgorithmParameters engineGenerateParameters() {
            if (this.random == null) {
                this.random = Gyx10a.zDWsfFRp();
            }
            this.random.nextBytes(this.iv);
            try {
                AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("GOST28147");
                algorithmParametersCreateParametersInstance.init(new LNd998w(this.sBox, this.iv));
                return algorithmParametersCreateParametersInstance;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage());
            }
        }

        @Override // java.security.AlgorithmParameterGeneratorSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
            if (!(algorithmParameterSpec instanceof LNd998w)) {
                throw new InvalidAlgorithmParameterException("parameter spec not supported");
            }
            this.sBox = ((LNd998w) algorithmParameterSpec).eLbhX59K();
        }
    }

    public static class AlgParams extends BaseAlgParams {
        private byte[] iv;
        private JmXmcSi sBox = MY3jR.oZ7qYn;

        @Override // org.bouncycastle.jcajce.provider.symmetric.GOST28147.BaseAlgParams, java.security.AlgorithmParametersSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                this.iv = ((IvParameterSpec) algorithmParameterSpec).getIV();
            } else {
                if (!(algorithmParameterSpec instanceof LNd998w)) {
                    throw new InvalidParameterSpecException("IvParameterSpec required to initialise a IV parameters algorithm parameters object");
                }
                this.iv = ((LNd998w) algorithmParameterSpec).eszJ2B0a();
                try {
                    this.sBox = BaseAlgParams.getSBoxOID(((LNd998w) algorithmParameterSpec).eLbhX59K());
                } catch (IllegalArgumentException e10) {
                    throw new InvalidParameterSpecException(e10.getMessage());
                }
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "GOST 28147 IV Parameters";
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.GOST28147.BaseAlgParams, org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.iv);
            }
            if (cls == LNd998w.class || cls == AlgorithmParameterSpec.class) {
                return new LNd998w(this.sBox, this.iv);
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: " + cls.getName());
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.GOST28147.BaseAlgParams
        public byte[] localGetEncoded() throws IOException {
            return new RFQ3AA8(this.iv, this.sBox).getEncoded();
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.GOST28147.BaseAlgParams
        public void localInit(byte[] bArr) throws IOException {
            RkdvoZ rkdvoZSMxPLer = RkdvoZ.sMxPLer(bArr);
            if (rkdvoZSMxPLer instanceof p211gr.Jg4Z0Io9) {
                this.iv = p211gr.Jg4Z0Io9.fk0tr(rkdvoZSMxPLer).egsKh();
            } else {
                if (!(rkdvoZSMxPLer instanceof AliKj1I)) {
                    throw new IOException("Unable to recognize parameters");
                }
                RFQ3AA8 rfq3aa8DUI84 = RFQ3AA8.dUI84(rkdvoZSMxPLer);
                this.sBox = rfq3aa8DUI84.zDWsfFRp();
                this.iv = rfq3aa8DUI84.ivfTYNl();
            }
        }
    }

    public static abstract class BaseAlgParams extends BaseAlgorithmParameters {
        private byte[] iv;
        private JmXmcSi sBox = MY3jR.oZ7qYn;

        public static JmXmcSi getSBoxOID(String str) {
            JmXmcSi jmXmcSi = str != null ? (JmXmcSi) GOST28147.nameMappings.get(AXWzg4r.q1ORKN(str)) : null;
            if (jmXmcSi != null) {
                return jmXmcSi;
            }
            throw new IllegalArgumentException("Unknown SBOX name: " + str);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() throws IOException {
            return engineGetEncoded("ASN.1");
        }

        @Override // java.security.AlgorithmParametersSpi
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof IvParameterSpec) {
                this.iv = ((IvParameterSpec) algorithmParameterSpec).getIV();
            } else {
                if (!(algorithmParameterSpec instanceof LNd998w)) {
                    throw new InvalidParameterSpecException("IvParameterSpec required to initialise a IV parameters algorithm parameters object");
                }
                this.iv = ((LNd998w) algorithmParameterSpec).eszJ2B0a();
                try {
                    this.sBox = getSBoxOID(((LNd998w) algorithmParameterSpec).eLbhX59K());
                } catch (IllegalArgumentException e10) {
                    throw new InvalidParameterSpecException(e10.getMessage());
                }
            }
        }

        @Override // org.bouncycastle.jcajce.provider.symmetric.util.BaseAlgorithmParameters
        public AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
            if (cls == IvParameterSpec.class) {
                return new IvParameterSpec(this.iv);
            }
            if (cls == LNd998w.class || cls == AlgorithmParameterSpec.class) {
                return new LNd998w(this.sBox, this.iv);
            }
            throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: " + cls.getName());
        }

        public byte[] localGetEncoded() throws IOException {
            return new RFQ3AA8(this.iv, this.sBox).getEncoded();
        }

        public abstract void localInit(byte[] bArr) throws IOException;

        public static JmXmcSi getSBoxOID(byte[] bArr) {
            return getSBoxOID(Jg4Z0Io9.qLLw0g(bArr));
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (isASN1FormatString(str)) {
                return localGetEncoded();
            }
            throw new IOException("Unknown parameter format: " + str);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) throws IOException {
            engineInit(bArr, "ASN.1");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (bArr == null) {
                throw new NullPointerException("Encoded parameters cannot be null");
            }
            if (!isASN1FormatString(str)) {
                throw new IOException("Unknown parameter format: " + str);
            }
            try {
                localInit(bArr);
            } catch (IOException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new IOException("Parameter parsing failed: " + e11.getMessage());
            }
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super(new Kr.RFQ3AA8(new Jg4Z0Io9()), 64);
        }
    }

    public static class CryptoProWrap extends BaseWrapCipher {
        public CryptoProWrap() {
            super(new SFMiYa());
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new Jg4Z0Io9());
        }
    }

    public static class GCFB extends BaseBlockCipher {
        public GCFB() {
            super(new W7Cnq5(new Kr.Gyx10a(new Jg4Z0Io9())), 64);
        }
    }

    public static class GostWrap extends BaseWrapCipher {
        public GostWrap() {
            super(new XR9Xco());
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            this(256);
        }

        public KeyGen(int i10) {
            super("GOST28147", i10, new HicDZW());
        }
    }

    public static class Mac extends BaseMac {
        public Mac() {
            super(new XbU7b());
        }
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX = GOST28147.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb2 = new StringBuilder();
            String str = PREFIX;
            sb2.append(str);
            sb2.append("$ECB");
            configurableProvider.addAlgorithm("Cipher.GOST28147", sb2.toString());
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.GOST", "GOST28147");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.GOST-28147", "GOST28147");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Cipher.");
            JmXmcSi jmXmcSi = MY3jR.osx7Pl0E;
            sb3.append(jmXmcSi);
            configurableProvider.addAlgorithm(sb3.toString(), str + "$GCFB");
            configurableProvider.addAlgorithm("KeyGenerator.GOST28147", str + "$KeyGen");
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator.GOST", "GOST28147");
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator.GOST-28147", "GOST28147");
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator." + jmXmcSi, "GOST28147");
            configurableProvider.addAlgorithm("AlgorithmParameters.GOST28147", str + "$AlgParams");
            configurableProvider.addAlgorithm("AlgorithmParameterGenerator.GOST28147", str + "$AlgParamGen");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters." + jmXmcSi, "GOST28147");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi, "GOST28147");
            configurableProvider.addAlgorithm("Cipher." + MY3jR.ivfTYNl, str + "$CryptoProWrap");
            configurableProvider.addAlgorithm("Cipher." + MY3jR.zDWsfFRp, str + "$GostWrap");
            configurableProvider.addAlgorithm("Mac.GOST28147MAC", str + "$Mac");
            configurableProvider.addAlgorithm("Alg.Alias.Mac.GOST28147", "GOST28147MAC");
        }
    }

    static {
        oidMappings.put(MY3jR.dUI84, "E-TEST");
        Map<JmXmcSi, String> map = oidMappings;
        JmXmcSi jmXmcSi = MY3jR.oZ7qYn;
        map.put(jmXmcSi, "E-A");
        Map<JmXmcSi, String> map2 = oidMappings;
        JmXmcSi jmXmcSi2 = MY3jR.rjljd6i;
        map2.put(jmXmcSi2, "E-B");
        Map<JmXmcSi, String> map3 = oidMappings;
        JmXmcSi jmXmcSi3 = MY3jR.zPJpxWz;
        map3.put(jmXmcSi3, "E-C");
        Map<JmXmcSi, String> map4 = oidMappings;
        JmXmcSi jmXmcSi4 = MY3jR.qLLw0g;
        map4.put(jmXmcSi4, "E-D");
        Map<JmXmcSi, String> map5 = oidMappings;
        JmXmcSi jmXmcSi5 = p304js.MY3jR.sMxPLer;
        map5.put(jmXmcSi5, "PARAM-Z");
        nameMappings.put("E-A", jmXmcSi);
        nameMappings.put("E-B", jmXmcSi2);
        nameMappings.put("E-C", jmXmcSi3);
        nameMappings.put("E-D", jmXmcSi4);
        nameMappings.put("PARAM-Z", jmXmcSi5);
    }

    private GOST28147() {
    }
}
