package org.bouncycastle.jcajce.provider.asymmetric.dh;

import Or.Bv3FS;
import Or.JQAVH;
import Or.Lx1jI;
import Or.XbU7b;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import javax.crypto.spec.DHParameterSpec;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.generators.DHBasicKeyPairGenerator;
import org.bouncycastle.crypto.generators.DHParametersGenerator;
import org.bouncycastle.jcajce.provider.asymmetric.util.PrimeCertaintyCalculator;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p428ns.AAnYcst;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {
    DHBasicKeyPairGenerator engine;
    boolean initialised;
    XbU7b param;
    SecureRandom random;
    int strength;
    private static Hashtable params = new Hashtable();
    private static Object lock = new Object();

    public KeyPairGeneratorSpi() {
        super("DH");
        this.engine = new DHBasicKeyPairGenerator();
        this.strength = EmiUtil.EMI_PLAN_REQUEST_CODE;
        this.random = Gyx10a.zDWsfFRp();
        this.initialised = false;
    }

    private XbU7b convertParams(SecureRandom secureRandom, DHParameterSpec dHParameterSpec) {
        return dHParameterSpec instanceof AAnYcst ? new XbU7b(secureRandom, ((AAnYcst) dHParameterSpec).eszJ2B0a()) : new XbU7b(secureRandom, new JQAVH(dHParameterSpec.getP(), dHParameterSpec.getG(), null, dHParameterSpec.getL()));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public KeyPair generateKeyPair() {
        XbU7b xbU7bConvertParams;
        if (!this.initialised) {
            Integer numIvfTYNl = HicDZW.ivfTYNl(this.strength);
            if (params.containsKey(numIvfTYNl)) {
                xbU7bConvertParams = (XbU7b) params.get(numIvfTYNl);
            } else {
                DHParameterSpec dHDefaultParameters = BouncyCastleProvider.CONFIGURATION.getDHDefaultParameters(this.strength);
                if (dHDefaultParameters != null) {
                    xbU7bConvertParams = convertParams(this.random, dHDefaultParameters);
                } else {
                    synchronized (lock) {
                        try {
                            if (params.containsKey(numIvfTYNl)) {
                                this.param = (XbU7b) params.get(numIvfTYNl);
                            } else {
                                DHParametersGenerator dHParametersGenerator = new DHParametersGenerator();
                                int i10 = this.strength;
                                dHParametersGenerator.aXYSYCVY(i10, PrimeCertaintyCalculator.getDefaultCertainty(i10), this.random);
                                XbU7b xbU7b = new XbU7b(this.random, dHParametersGenerator.eszJ2B0a());
                                this.param = xbU7b;
                                params.put(numIvfTYNl, xbU7b);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                this.engine.eszJ2B0a(this.param);
                this.initialised = true;
            }
            this.param = xbU7bConvertParams;
            this.engine.eszJ2B0a(this.param);
            this.initialised = true;
        }
        org.bouncycastle.crypto.AAnYcst aAnYcstGenerateKeyPair = this.engine.generateKeyPair();
        return new KeyPair(new BCDHPublicKey((Bv3FS) aAnYcstGenerateKeyPair.aXYSYCVY()), new BCDHPrivateKey((Lx1jI) aAnYcstGenerateKeyPair.eszJ2B0a()));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(int i10, SecureRandom secureRandom) {
        this.strength = i10;
        this.random = secureRandom;
        this.initialised = false;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof DHParameterSpec)) {
            throw new InvalidAlgorithmParameterException("parameter object not a DHParameterSpec");
        }
        try {
            XbU7b xbU7bConvertParams = convertParams(secureRandom, (DHParameterSpec) algorithmParameterSpec);
            this.param = xbU7bConvertParams;
            this.engine.eszJ2B0a(xbU7bConvertParams);
            this.initialised = true;
        } catch (IllegalArgumentException e10) {
            throw new InvalidAlgorithmParameterException(e10.getMessage(), e10);
        }
    }
}
