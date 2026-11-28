package org.bouncycastle.jcajce.provider.asymmetric.gost;

import Or.BgOcqi;
import Or.CWlPQz9u;
import Or.FsJiNjAN;
import Or.QLaNltKD;
import com.paytm.network.utils.RedirectTrail;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.AAnYcst;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.generators.Bv3FS;
import p334kr.MY3jR;
import p577ss.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class KeyPairGeneratorSpi extends KeyPairGenerator {
    Bv3FS engine;
    p577ss.Bv3FS gost3410Params;
    boolean initialised;
    QLaNltKD param;
    SecureRandom random;
    int strength;

    public KeyPairGeneratorSpi() {
        super("GOST3410");
        this.engine = new Bv3FS();
        this.strength = RedirectTrail.MAX_SERIALIZED_LEN;
        this.random = null;
        this.initialised = false;
    }

    private void init(p577ss.Bv3FS bv3FS, SecureRandom secureRandom) {
        SFMiYa sFMiYaEszJ2B0a = bv3FS.eszJ2B0a();
        QLaNltKD qLaNltKD = new QLaNltKD(secureRandom, new CWlPQz9u(sFMiYaEszJ2B0a.aXYSYCVY(), sFMiYaEszJ2B0a.eLbhX59K(), sFMiYaEszJ2B0a.eszJ2B0a()));
        this.param = qLaNltKD;
        this.engine.eszJ2B0a(qLaNltKD);
        this.initialised = true;
        this.gost3410Params = bv3FS;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public KeyPair generateKeyPair() {
        if (!this.initialised) {
            init(new p577ss.Bv3FS(MY3jR.rJCQt16.d3penA()), Gyx10a.zDWsfFRp());
        }
        AAnYcst aAnYcstGenerateKeyPair = this.engine.generateKeyPair();
        return new KeyPair(new BCGOST3410PublicKey((FsJiNjAN) aAnYcstGenerateKeyPair.aXYSYCVY(), this.gost3410Params), new BCGOST3410PrivateKey((BgOcqi) aAnYcstGenerateKeyPair.eszJ2B0a(), this.gost3410Params));
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(int i10, SecureRandom secureRandom) {
        this.strength = i10;
        this.random = secureRandom;
    }

    @Override // java.security.KeyPairGenerator, java.security.KeyPairGeneratorSpi
    public void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof p577ss.Bv3FS)) {
            throw new InvalidAlgorithmParameterException("parameter object not a GOST3410ParameterSpec");
        }
        init((p577ss.Bv3FS) algorithmParameterSpec, secureRandom);
    }
}
