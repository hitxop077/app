package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import Or.UjGBKKw;
import com.paytm.network.utils.RedirectTrail;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHGenParameterSpec;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.generators.JQAVH;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAlgorithmParameterGeneratorSpi;

/* JADX INFO: loaded from: classes5.dex */
public class AlgorithmParameterGeneratorSpi extends BaseAlgorithmParameterGeneratorSpi {
    protected SecureRandom random;
    protected int strength = RedirectTrail.MAX_SERIALIZED_LEN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4121l = 0;

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public AlgorithmParameters engineGenerateParameters() {
        JQAVH jqavh = new JQAVH();
        SecureRandom secureRandom = this.random;
        if (secureRandom != null) {
            jqavh.aXYSYCVY(this.strength, 20, secureRandom);
        } else {
            jqavh.aXYSYCVY(this.strength, 20, Gyx10a.zDWsfFRp());
        }
        UjGBKKw ujGBKKwEszJ2B0a = jqavh.eszJ2B0a();
        try {
            AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("ElGamal");
            algorithmParametersCreateParametersInstance.init(new DHParameterSpec(ujGBKKwEszJ2B0a.eLbhX59K(), ujGBKKwEszJ2B0a.eszJ2B0a(), this.f4121l));
            return algorithmParametersCreateParametersInstance;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public void engineInit(int i10, SecureRandom secureRandom) {
        this.strength = i10;
        this.random = secureRandom;
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        if (!(algorithmParameterSpec instanceof DHGenParameterSpec)) {
            throw new InvalidAlgorithmParameterException("DH parameter generator requires a DHGenParameterSpec for initialisation");
        }
        DHGenParameterSpec dHGenParameterSpec = (DHGenParameterSpec) algorithmParameterSpec;
        this.strength = dHGenParameterSpec.getPrimeSize();
        this.f4121l = dHGenParameterSpec.getExponentSize();
        this.random = secureRandom;
    }
}
