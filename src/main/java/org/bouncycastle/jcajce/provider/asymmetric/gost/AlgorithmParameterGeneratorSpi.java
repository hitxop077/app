package org.bouncycastle.jcajce.provider.asymmetric.gost;

import Or.CWlPQz9u;
import com.paytm.network.utils.RedirectTrail;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.generators.VVpVRy;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAlgorithmParameterGeneratorSpi;
import p577ss.Bv3FS;
import p577ss.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class AlgorithmParameterGeneratorSpi extends BaseAlgorithmParameterGeneratorSpi {
    protected SecureRandom random;
    protected int strength = RedirectTrail.MAX_SERIALIZED_LEN;

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public AlgorithmParameters engineGenerateParameters() {
        VVpVRy vVpVRy = new VVpVRy();
        SecureRandom secureRandom = this.random;
        if (secureRandom != null) {
            vVpVRy.aXYSYCVY(this.strength, 2, secureRandom);
        } else {
            vVpVRy.aXYSYCVY(this.strength, 2, Gyx10a.zDWsfFRp());
        }
        CWlPQz9u cWlPQz9uEszJ2B0a = vVpVRy.eszJ2B0a();
        try {
            AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("GOST3410");
            algorithmParametersCreateParametersInstance.init(new Bv3FS(new SFMiYa(cWlPQz9uEszJ2B0a.aXYSYCVY(), cWlPQz9uEszJ2B0a.eLbhX59K(), cWlPQz9uEszJ2B0a.eszJ2B0a())));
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
        throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for GOST3410 parameter generation.");
    }
}
