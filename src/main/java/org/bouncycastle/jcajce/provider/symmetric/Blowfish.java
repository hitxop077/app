package org.bouncycastle.jcajce.provider.symmetric;

import Gr.W7Cnq5;
import Kr.RFQ3AA8;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import org.bouncycastle.crypto.HicDZW;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseKeyGenerator;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;
import org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import p211gr.JmXmcSi;

/* JADX INFO: loaded from: classes5.dex */
public final class Blowfish {

    public static class AlgParams extends IvAlgorithmParameters {
        @Override // org.bouncycastle.jcajce.provider.symmetric.util.IvAlgorithmParameters, java.security.AlgorithmParametersSpi
        public String engineToString() {
            return "Blowfish IV";
        }
    }

    public static class CBC extends BaseBlockCipher {
        public CBC() {
            super(new RFQ3AA8(new W7Cnq5()), 64);
        }
    }

    public static class CMAC extends BaseMac {
        public CMAC() {
            super(new Jr.RFQ3AA8(new W7Cnq5()));
        }
    }

    public static class ECB extends BaseBlockCipher {
        public ECB() {
            super(new W7Cnq5());
        }
    }

    public static class KeyGen extends BaseKeyGenerator {
        public KeyGen() {
            super("Blowfish", 128, new HicDZW());
        }
    }

    public static class Mappings extends AlgorithmProvider {
        private static final String PREFIX = Blowfish.class.getName();

        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            StringBuilder sb2 = new StringBuilder();
            String str = PREFIX;
            sb2.append(str);
            sb2.append("$CMAC");
            configurableProvider.addAlgorithm("Mac.BLOWFISHCMAC", sb2.toString());
            configurableProvider.addAlgorithm("Cipher.BLOWFISH", str + "$ECB");
            JmXmcSi jmXmcSi = p181fs.RFQ3AA8.eTQUrp;
            configurableProvider.addAlgorithm("Cipher", jmXmcSi, str + "$CBC");
            configurableProvider.addAlgorithm(RMYshdd.VzxQQMQLShMCrME, str + "$KeyGen");
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator", jmXmcSi, "BLOWFISH");
            configurableProvider.addAlgorithm("AlgorithmParameters.BLOWFISH", str + "$AlgParams");
            configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters", jmXmcSi, "BLOWFISH");
        }
    }

    private Blowfish() {
    }
}
