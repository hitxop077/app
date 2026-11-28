package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p211gr.JmXmcSi;
import p272ir.MY3jR;
import p367lt.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class NTRU {
    private static final String PREFIX = "org.bouncycastle.pqc.jcajce.provider.ntru.";

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("KeyFactory.NTRU", "org.bouncycastle.pqc.jcajce.provider.ntru.NTRUKeyFactorySpi");
            configurableProvider.addAlgorithm("KeyPairGenerator.NTRU", "org.bouncycastle.pqc.jcajce.provider.ntru.NTRUKeyPairGeneratorSpi");
            configurableProvider.addAlgorithm("KeyGenerator.NTRU", "org.bouncycastle.pqc.jcajce.provider.ntru.NTRUKeyGeneratorSpi");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Alg.Alias.KeyGenerator.");
            JmXmcSi jmXmcSi = MY3jR.rFPiQv6;
            sb2.append(jmXmcSi);
            configurableProvider.addAlgorithm(sb2.toString(), "NTRU");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Alg.Alias.KeyGenerator.");
            JmXmcSi jmXmcSi2 = MY3jR.lfkSI;
            sb3.append(jmXmcSi2);
            configurableProvider.addAlgorithm(sb3.toString(), "NTRU");
            StringBuilder sb4 = new StringBuilder();
            sb4.append("Alg.Alias.KeyGenerator.");
            JmXmcSi jmXmcSi3 = MY3jR.nuVNgEgU;
            sb4.append(jmXmcSi3);
            configurableProvider.addAlgorithm(sb4.toString(), "NTRU");
            StringBuilder sb5 = new StringBuilder();
            sb5.append("Alg.Alias.KeyGenerator.");
            JmXmcSi jmXmcSi4 = MY3jR.xh7Miikf;
            sb5.append(jmXmcSi4);
            configurableProvider.addAlgorithm(sb5.toString(), "NTRU");
            StringBuilder sb6 = new StringBuilder();
            sb6.append("Alg.Alias.KeyGenerator.");
            JmXmcSi jmXmcSi5 = MY3jR.yFlnvGrD;
            sb6.append(jmXmcSi5);
            configurableProvider.addAlgorithm(sb6.toString(), "NTRU");
            StringBuilder sb7 = new StringBuilder();
            sb7.append("Alg.Alias.KeyGenerator.");
            JmXmcSi jmXmcSi6 = MY3jR.jG8vLKI;
            sb7.append(jmXmcSi6);
            configurableProvider.addAlgorithm(sb7.toString(), "NTRU");
            StringBuilder sb8 = new StringBuilder();
            sb8.append("Alg.Alias.KeyGenerator.");
            JmXmcSi jmXmcSi7 = MY3jR.roOlr;
            sb8.append(jmXmcSi7);
            configurableProvider.addAlgorithm(sb8.toString(), "NTRU");
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            configurableProvider.addAlgorithm("Cipher.NTRU", "org.bouncycastle.pqc.jcajce.provider.ntru.NTRUCipherSpi$Base");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher." + jmXmcSi, "NTRU");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher." + jmXmcSi2, "NTRU");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher." + jmXmcSi3, "NTRU");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher." + jmXmcSi4, "NTRU");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher." + jmXmcSi5, "NTRU");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher." + jmXmcSi6, "NTRU");
            configurableProvider.addAlgorithm("Alg.Alias.Cipher." + jmXmcSi7, "NTRU");
            registerOid(configurableProvider, jmXmcSi, "NTRU", rfq3aa8);
            registerOid(configurableProvider, jmXmcSi2, "NTRU", rfq3aa8);
            registerOid(configurableProvider, jmXmcSi3, "NTRU", rfq3aa8);
            registerOid(configurableProvider, jmXmcSi4, "NTRU", rfq3aa8);
            registerOid(configurableProvider, jmXmcSi5, "NTRU", rfq3aa8);
            registerOid(configurableProvider, jmXmcSi6, "NTRU", rfq3aa8);
            registerOid(configurableProvider, jmXmcSi7, "NTRU", rfq3aa8);
        }
    }
}
