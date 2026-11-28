package org.bouncycastle.jcajce.provider.asymmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p211gr.JmXmcSi;
import p272ir.MY3jR;
import p458ot.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class SPHINCSPlus {
    private static final String PREFIX = "org.bouncycastle.pqc.jcajce.provider.sphincsplus.";

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("KeyFactory.SPHINCSPLUS", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyFactorySpi");
            configurableProvider.addAlgorithm("KeyPairGenerator.SPHINCSPLUS", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi");
            configurableProvider.addAlgorithm("Alg.Alias.KeyFactory.SPHINCS+", "SPHINCSPLUS");
            configurableProvider.addAlgorithm("Alg.Alias.KeyPairGenerator.SPHINCS+", "SPHINCSPLUS");
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHA2-128S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_128s", MY3jR.rD35B);
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHA2-128F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_128f", MY3jR.oZuW0);
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHA2-192S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_192s", MY3jR.h50zL1N);
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHA2-192F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_192f", MY3jR.pwNLHN6);
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHA2-256S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_256s", MY3jR.tV9jQB5);
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHA2-256F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Sha2_256f", MY3jR.xAepMXB);
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHAKE-128S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_128s", MY3jR.hFmLjv);
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHAKE-128F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_128f", MY3jR.sxIF4R1);
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHAKE-192S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_192s", MY3jR.rxiMtKDl);
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHAKE-192F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_192f", MY3jR.elpzZmY);
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHAKE-256S", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_256s", MY3jR.k85yoboL);
            addKeyPairGeneratorAlgorithm(configurableProvider, "SPHINCS+-SHAKE-256F", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SPHINCSPlusKeyPairGeneratorSpi$Shake_256f", MY3jR.jQ1un5PA);
            addSignatureAlgorithm(configurableProvider, "SPHINCSPLUS", "org.bouncycastle.pqc.jcajce.provider.sphincsplus.SignatureSpi$Direct", MY3jR.akPTh9t);
            for (int i10 = 1; i10 <= 36; i10++) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Alg.Alias.Signature.");
                JmXmcSi jmXmcSi = MY3jR.akPTh9t;
                sb2.append(jmXmcSi);
                sb2.append(".");
                sb2.append(i10);
                configurableProvider.addAlgorithm(sb2.toString(), "SPHINCSPLUS");
                configurableProvider.addAlgorithm("Alg.Alias.Signature.OID." + jmXmcSi + "." + i10, "SPHINCSPLUS");
            }
            JmXmcSi[] jmXmcSiArr = {MY3jR.rD35B, MY3jR.oZuW0, MY3jR.hFmLjv, MY3jR.sxIF4R1, MY3jR.h50zL1N, MY3jR.pwNLHN6, MY3jR.rxiMtKDl, MY3jR.elpzZmY, MY3jR.tV9jQB5, MY3jR.xAepMXB, MY3jR.k85yoboL, MY3jR.jQ1un5PA};
            for (int i11 = 0; i11 != 12; i11++) {
                configurableProvider.addAlgorithm("Alg.Alias.Signature." + jmXmcSiArr[i11], "SPHINCSPLUS");
                configurableProvider.addAlgorithm("Alg.Alias.Signature.OID." + jmXmcSiArr[i11], "SPHINCSPLUS");
            }
            configurableProvider.addAlgorithm("Alg.Alias.Signature.SPHINCS+", "SPHINCSPLUS");
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            registerKeyFactoryOid(configurableProvider, MY3jR.oqgjooY, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.htsFy, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.dhljW, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.pXVfQS, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.baBvqf, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.zlPyDfl, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.oFBLnx7, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.gbFHS2, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.supclA, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.cn2fu, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.qCP0O, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.e13FQ6, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.ajI4U, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.yRhi0ouT, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.iQPti, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.rCZ0V, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.pGHyP, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.zgyCN88q, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.ax4dV, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.asrpyB, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.k1RnCK1W, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.pIeOLUO0, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.cNOKsX, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.u4hrVG5i, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.aB0u11, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.sgCXktTD, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.pv6OM, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.nZaGFW, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.rE2D9ww, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.oG3PNj, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.gGesuy64, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.jwHWK, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.r5PETn, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.pfHToxF, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.o2Yc6s8, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.cSo0B, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.rD35B, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.oZuW0, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.h50zL1N, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.pwNLHN6, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.tV9jQB5, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.xAepMXB, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.hFmLjv, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.sxIF4R1, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.rxiMtKDl, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.elpzZmY, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.k85yoboL, "SPHINCSPLUS", rfq3aa8);
            registerKeyFactoryOid(configurableProvider, MY3jR.jQ1un5PA, "SPHINCSPLUS", rfq3aa8);
            registerOidAlgorithmParameters(configurableProvider, MY3jR.akPTh9t, "SPHINCSPLUS");
        }
    }
}
