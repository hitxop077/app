package org.bouncycastle.jcajce.provider.asymmetric.dh;

import Or.JQAVH;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHGenParameterSpec;
import javax.crypto.spec.DHParameterSpec;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.generators.DHParametersGenerator;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAlgorithmParameterGeneratorSpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.PrimeCertaintyCalculator;

/* JADX INFO: loaded from: classes5.dex */
public class AlgorithmParameterGeneratorSpi extends BaseAlgorithmParameterGeneratorSpi {
    protected SecureRandom random;
    protected int strength = EmiUtil.EMI_PLAN_REQUEST_CODE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4109l = 0;

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public AlgorithmParameters engineGenerateParameters() {
        DHParametersGenerator dHParametersGenerator = new DHParametersGenerator();
        dHParametersGenerator.aXYSYCVY(this.strength, PrimeCertaintyCalculator.getDefaultCertainty(this.strength), Gyx10a.ivfTYNl(this.random));
        JQAVH jqavhEszJ2B0a = dHParametersGenerator.eszJ2B0a();
        try {
            AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("DH");
            algorithmParametersCreateParametersInstance.init(new DHParameterSpec(jqavhEszJ2B0a.osx7Pl0E(), jqavhEszJ2B0a.aXYSYCVY(), this.f4109l));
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
        this.f4109l = dHGenParameterSpec.getExponentSize();
        this.random = secureRandom;
    }
}
