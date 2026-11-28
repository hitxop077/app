package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import Or.QChIE25g;
import Or.RNKsLmd;
import Or.UjGBKKw;
import Or.UvR31Td;
import com.paytm.network.utils.RedirectTrail;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.AAnYcst;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.generators.HicDZW;
import org.bouncycastle.crypto.generators.JQAVH;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* JADX INFO: loaded from: classes5.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {
    int certainty;
    HicDZW engine;
    boolean initialised;
    RNKsLmd param;
    SecureRandom random;
    int strength;

    public KeyPairGeneratorSpi() {
        super("ElGamal");
        this.engine = new HicDZW();
        this.strength = RedirectTrail.MAX_SERIALIZED_LEN;
        this.certainty = 20;
        this.random = Gyx10a.zDWsfFRp();
        this.initialised = false;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public KeyPair generateKeyPair() {
        RNKsLmd rNKsLmd;
        if (!this.initialised) {
            DHParameterSpec dHDefaultParameters = BouncyCastleProvider.CONFIGURATION.getDHDefaultParameters(this.strength);
            if (dHDefaultParameters != null) {
                rNKsLmd = new RNKsLmd(this.random, new UjGBKKw(dHDefaultParameters.getP(), dHDefaultParameters.getG(), dHDefaultParameters.getL()));
            } else {
                JQAVH jqavh = new JQAVH();
                jqavh.aXYSYCVY(this.strength, this.certainty, this.random);
                rNKsLmd = new RNKsLmd(this.random, jqavh.eszJ2B0a());
            }
            this.param = rNKsLmd;
            this.engine.eszJ2B0a(this.param);
            this.initialised = true;
        }
        AAnYcst aAnYcstGenerateKeyPair = this.engine.generateKeyPair();
        return new KeyPair(new BCElGamalPublicKey((UvR31Td) aAnYcstGenerateKeyPair.aXYSYCVY()), new BCElGamalPrivateKey((QChIE25g) aAnYcstGenerateKeyPair.eszJ2B0a()));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(int i10, SecureRandom secureRandom) {
        this.strength = i10;
        this.random = secureRandom;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        RNKsLmd rNKsLmd;
        boolean z10 = algorithmParameterSpec instanceof p577ss.HicDZW;
        if (!z10 && !(algorithmParameterSpec instanceof DHParameterSpec)) {
            throw new InvalidAlgorithmParameterException("parameter object not a DHParameterSpec or an ElGamalParameterSpec");
        }
        if (z10) {
            p577ss.HicDZW hicDZW = (p577ss.HicDZW) algorithmParameterSpec;
            rNKsLmd = new RNKsLmd(secureRandom, new UjGBKKw(hicDZW.aXYSYCVY(), hicDZW.eszJ2B0a()));
        } else {
            DHParameterSpec dHParameterSpec = (DHParameterSpec) algorithmParameterSpec;
            rNKsLmd = new RNKsLmd(secureRandom, new UjGBKKw(dHParameterSpec.getP(), dHParameterSpec.getG(), dHParameterSpec.getL()));
        }
        this.param = rNKsLmd;
        this.engine.eszJ2B0a(this.param);
        this.initialised = true;
    }
}
