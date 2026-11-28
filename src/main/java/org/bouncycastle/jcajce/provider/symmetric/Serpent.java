package org.bouncycastle.jcajce.provider.symmetric;

import Gr.B7egvu;
import Gr.ZTkvew3;
import Jr.VVpVRy;
import Kr.IMpOqqn;
import Kr.NUIvmoc;
import Kr.RFQ3AA8;
import Zr.MY3jR;
import org.bouncycastle.crypto.HicDZW;
import org.bouncycastle.crypto.N1vNRFSd;
import org.bouncycastle.crypto.W7Cnq5;
import org.bouncycastle.crypto.generators.AXWzg4r;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;

/* JADX INFO: loaded from: classes5.dex */
public final class Serpent {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "Serpent IV";
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super(new RFQ3AA8(new ZTkvew3()), 128);
        }
    }

    public static class CFB extends BaseBlockCipher {
        public CFB() {
            super(new W7Cnq5(new Kr.W7Cnq5(new ZTkvew3(), 128)), 128);
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new BlockCipherProvider() { // from class: org.bouncycastle.jcajce.provider.symmetric.Serpent.ECB.1
                @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
                public N1vNRFSd get() {
                    return new ZTkvew3();
                }
            });
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("Serpent", 192, new HicDZW());
        }
    }

    public static class Mappings extends SymmetricAlgorithmProvider {
        private static final String PREFIX = Serpent.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb2 = new StringBuilder();
            String str = PREFIX;
            sb2.append(str);
            sb2.append("$ECB");
            configurableProvider.addAlgorithm("Cipher.Serpent", sb2.toString());
            configurableProvider.addAlgorithm("KeyGenerator.Serpent", str + "$KeyGen");
            configurableProvider.addAlgorithm("AlgorithmParameters.Serpent", str + "$AlgParams");
            configurableProvider.addAlgorithm("Cipher.Tnepres", str + "$TECB");
            configurableProvider.addAlgorithm("KeyGenerator.Tnepres", str + "$TKeyGen");
            configurableProvider.addAlgorithm("AlgorithmParameters.Tnepres", str + "$TAlgParams");
            configurableProvider.addAlgorithm("Cipher", MY3jR.zPJpxWz, str + "$ECB");
            configurableProvider.addAlgorithm("Cipher", MY3jR.uYRSwDm, str + "$ECB");
            configurableProvider.addAlgorithm("Cipher", MY3jR.jAM6dcNA, str + "$ECB");
            configurableProvider.addAlgorithm("Cipher", MY3jR.qLLw0g, str + "$CBC");
            configurableProvider.addAlgorithm("Cipher", MY3jR.yxejkub, str + "$CBC");
            configurableProvider.addAlgorithm("Cipher", MY3jR.rtsRj, str + "$CBC");
            configurableProvider.addAlgorithm("Cipher", MY3jR.uTIfLNK0, str + "$CFB");
            configurableProvider.addAlgorithm("Cipher", MY3jR.rJCQt16, str + "$CFB");
            configurableProvider.addAlgorithm("Cipher", MY3jR.n84TFkA9, str + "$CFB");
            configurableProvider.addAlgorithm("Cipher", MY3jR.q1ORKN, str + "$OFB");
            configurableProvider.addAlgorithm("Cipher", MY3jR.mTWLV, str + "$OFB");
            configurableProvider.addAlgorithm("Cipher", MY3jR.oyaOvpOs, str + "$OFB");
            addGMacAlgorithm(configurableProvider, "SERPENT", str + "$SerpentGMAC", str + "$KeyGen");
            addGMacAlgorithm(configurableProvider, "TNEPRES", str + "$TSerpentGMAC", str + "$TKeyGen");
            addPoly1305Algorithm(configurableProvider, "SERPENT", str + "$Poly1305", str + "$Poly1305KeyGen");
        }
    }

    public static class OFB extends BaseBlockCipher {
        public OFB() {
            super(new W7Cnq5(new IMpOqqn(new ZTkvew3(), 128)), 128);
        }
    }

    public static class Poly1305 extends BaseMac {
        public Poly1305() {
            super(new VVpVRy(new ZTkvew3()));
        }
    }

    public static class Poly1305KeyGen extends BaseKeyGenerator {
        public Poly1305KeyGen() {
            super("Poly1305-Serpent", 256, new AXWzg4r());
        }
    }

    public static class SerpentGMAC extends BaseMac {
        public SerpentGMAC() {
            super(new Jr.N1vNRFSd(new NUIvmoc(new ZTkvew3())));
        }
    }

    public static class TAlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "Tnepres IV";
        }
    }

    public static class TECB extends BaseBlockCipher {
        public TECB() {
            super(new BlockCipherProvider() { // from class: org.bouncycastle.jcajce.provider.symmetric.Serpent.TECB.1
                @Override // org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider
                public N1vNRFSd get() {
                    return new B7egvu();
                }
            });
        }
    }

    public static class TKeyGen extends BaseKeyGenerator {
        public TKeyGen() {
            super("Tnepres", 192, new HicDZW());
        }
    }

    public static class TSerpentGMAC extends BaseMac {
        public TSerpentGMAC() {
            super(new Jr.N1vNRFSd(new NUIvmoc(new B7egvu())));
        }
    }

    private Serpent() {
    }
}
