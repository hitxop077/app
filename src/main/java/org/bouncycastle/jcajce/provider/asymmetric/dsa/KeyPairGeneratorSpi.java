package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import Er.IMpOqqn;
import Or.NUIvmoc;
import Or.O5Z56VT6;
import Or.SFMiYa;
import Or.VI3TfJlk;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import java.util.Hashtable;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.bouncycastle.crypto.AAnYcst;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.generators.LNd998w;
import org.bouncycastle.crypto.generators.N1vNRFSd;
import org.bouncycastle.jcajce.provider.asymmetric.util.PrimeCertaintyCalculator;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import wt.HicDZW;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {
    LNd998w engine;
    boolean initialised;
    SFMiYa param;
    SecureRandom random;
    int strength;
    private static Hashtable params = new Hashtable();
    private static Object lock = new Object();

    public KeyPairGeneratorSpi() {
        super("DSA");
        this.engine = new LNd998w();
        this.strength = EmiUtil.EMI_PLAN_REQUEST_CODE;
        this.random = Gyx10a.zDWsfFRp();
        this.initialised = false;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public KeyPair generateKeyPair() {
        N1vNRFSd n1vNRFSd;
        int i10;
        SecureRandom secureRandom;
        if (!this.initialised) {
            Integer numIvfTYNl = HicDZW.ivfTYNl(this.strength);
            if (params.containsKey(numIvfTYNl)) {
                this.param = (SFMiYa) params.get(numIvfTYNl);
            } else {
                synchronized (lock) {
                    try {
                        if (params.containsKey(numIvfTYNl)) {
                            this.param = (SFMiYa) params.get(numIvfTYNl);
                        } else {
                            int defaultCertainty = PrimeCertaintyCalculator.getDefaultCertainty(this.strength);
                            int i11 = this.strength;
                            if (i11 == 1024) {
                                n1vNRFSd = new N1vNRFSd();
                                if (U080F.zDWsfFRp("org.bouncycastle.dsa.FIPS186-2for1024bits")) {
                                    i10 = this.strength;
                                    secureRandom = this.random;
                                    n1vNRFSd.qLLw0g(i10, defaultCertainty, secureRandom);
                                } else {
                                    n1vNRFSd.q1ORKN(new VI3TfJlk(RedirectTrail.MAX_SERIALIZED_LEN, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, defaultCertainty, this.random));
                                }
                            } else if (i11 > 1024) {
                                VI3TfJlk vI3TfJlk = new VI3TfJlk(i11, 256, defaultCertainty, this.random);
                                n1vNRFSd = new N1vNRFSd(IMpOqqn.mTWLV());
                                n1vNRFSd.q1ORKN(vI3TfJlk);
                            } else {
                                n1vNRFSd = new N1vNRFSd();
                                i10 = this.strength;
                                secureRandom = this.random;
                                n1vNRFSd.qLLw0g(i10, defaultCertainty, secureRandom);
                            }
                            SFMiYa sFMiYa = new SFMiYa(this.random, n1vNRFSd.zDWsfFRp());
                            this.param = sFMiYa;
                            params.put(numIvfTYNl, sFMiYa);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.engine.eszJ2B0a(this.param);
            this.initialised = true;
        }
        AAnYcst aAnYcstGenerateKeyPair = this.engine.generateKeyPair();
        return new KeyPair(new BCDSAPublicKey((O5Z56VT6) aAnYcstGenerateKeyPair.aXYSYCVY()), new BCDSAPrivateKey((NUIvmoc) aAnYcstGenerateKeyPair.eszJ2B0a()));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(int i10, SecureRandom secureRandom) {
        boolean z10;
        if (i10 < 512 || i10 > 4096 || ((i10 < 1024 && i10 % 64 != 0) || (i10 >= 1024 && i10 % RedirectTrail.MAX_SERIALIZED_LEN != 0))) {
            throw new InvalidParameterException("strength must be from 512 - 4096 and a multiple of 1024 above 1024");
        }
        DSAParameterSpec dSADefaultParameters = BouncyCastleProvider.CONFIGURATION.getDSADefaultParameters(i10);
        if (dSADefaultParameters != null) {
            SFMiYa sFMiYa = new SFMiYa(secureRandom, new Or.Gyx10a(dSADefaultParameters.getP(), dSADefaultParameters.getQ(), dSADefaultParameters.getG()));
            this.param = sFMiYa;
            this.engine.eszJ2B0a(sFMiYa);
            z10 = true;
        } else {
            this.strength = i10;
            this.random = secureRandom;
            z10 = false;
        }
        this.initialised = z10;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof DSAParameterSpec)) {
            throw new InvalidAlgorithmParameterException("parameter object not a DSAParameterSpec");
        }
        DSAParameterSpec dSAParameterSpec = (DSAParameterSpec) algorithmParameterSpec;
        SFMiYa sFMiYa = new SFMiYa(secureRandom, new Or.Gyx10a(dSAParameterSpec.getP(), dSAParameterSpec.getQ(), dSAParameterSpec.getG()));
        this.param = sFMiYa;
        this.engine.eszJ2B0a(sFMiYa);
        this.initialised = true;
    }
}
