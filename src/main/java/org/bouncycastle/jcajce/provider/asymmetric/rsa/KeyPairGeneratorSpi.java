package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import Or.FtRxP0tp;
import Or.KpPYc30;
import Or.PNhZ1c;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.generators.JmXmcSi;
import org.bouncycastle.jcajce.provider.asymmetric.util.PrimeCertaintyCalculator;
import p211gr.ROakya;
import p486pr.SFMiYa;
import p696wr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {
    private static final AAnYcst PKCS_ALGID = new AAnYcst(SFMiYa.gA0EO, ROakya.vo5p9AUA);
    private static final AAnYcst PSS_ALGID = new AAnYcst(SFMiYa.ydGaB1bU);
    static final BigInteger defaultPublicExponent = BigInteger.valueOf(65537);
    AAnYcst algId;
    JmXmcSi engine;
    KpPYc30 param;

    public static class PSS extends KeyPairGeneratorSpi {
        public PSS() {
            super("RSASSA-PSS", KeyPairGeneratorSpi.PSS_ALGID);
        }
    }

    public KeyPairGeneratorSpi() {
        this("RSA", PKCS_ALGID);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public KeyPair generateKeyPair() {
        org.bouncycastle.crypto.AAnYcst aAnYcstGenerateKeyPair = this.engine.generateKeyPair();
        return new KeyPair(new BCRSAPublicKey(this.algId, (FtRxP0tp) aAnYcstGenerateKeyPair.aXYSYCVY()), new BCRSAPrivateCrtKey(this.algId, (PNhZ1c) aAnYcstGenerateKeyPair.eszJ2B0a()));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(int i10, SecureRandom secureRandom) {
        KpPYc30 kpPYc30 = new KpPYc30(defaultPublicExponent, secureRandom, i10, PrimeCertaintyCalculator.getDefaultCertainty(i10));
        this.param = kpPYc30;
        this.engine.eszJ2B0a(kpPYc30);
    }

    public KeyPairGeneratorSpi(String str, AAnYcst aAnYcst) {
        super(str);
        this.algId = aAnYcst;
        this.engine = new JmXmcSi();
        KpPYc30 kpPYc30 = new KpPYc30(defaultPublicExponent, Gyx10a.zDWsfFRp(), EmiUtil.EMI_PLAN_REQUEST_CODE, PrimeCertaintyCalculator.getDefaultCertainty(EmiUtil.EMI_PLAN_REQUEST_CODE));
        this.param = kpPYc30;
        this.engine.eszJ2B0a(kpPYc30);
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof RSAKeyGenParameterSpec)) {
            throw new InvalidAlgorithmParameterException("parameter object not a RSAKeyGenParameterSpec");
        }
        RSAKeyGenParameterSpec rSAKeyGenParameterSpec = (RSAKeyGenParameterSpec) algorithmParameterSpec;
        KpPYc30 kpPYc30 = new KpPYc30(rSAKeyGenParameterSpec.getPublicExponent(), secureRandom, rSAKeyGenParameterSpec.getKeysize(), PrimeCertaintyCalculator.getDefaultCertainty(EmiUtil.EMI_PLAN_REQUEST_CODE));
        this.param = kpPYc30;
        this.engine.eszJ2B0a(kpPYc30);
    }
}
