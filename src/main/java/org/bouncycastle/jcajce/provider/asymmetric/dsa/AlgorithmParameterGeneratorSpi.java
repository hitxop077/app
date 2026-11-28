package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import Er.IMpOqqn;
import Or.VI3TfJlk;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.generators.N1vNRFSd;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAlgorithmParameterGeneratorSpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.PrimeCertaintyCalculator;

/* JADX INFO: loaded from: classes5.dex */
public class AlgorithmParameterGeneratorSpi extends BaseAlgorithmParameterGeneratorSpi {
    protected VI3TfJlk params;
    protected SecureRandom random;
    protected int strength = EmiUtil.EMI_PLAN_REQUEST_CODE;

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public AlgorithmParameters engineGenerateParameters() {
        N1vNRFSd n1vNRFSd = this.strength <= 1024 ? new N1vNRFSd() : new N1vNRFSd(IMpOqqn.mTWLV());
        if (this.random == null) {
            this.random = Gyx10a.zDWsfFRp();
        }
        int defaultCertainty = PrimeCertaintyCalculator.getDefaultCertainty(this.strength);
        int i10 = this.strength;
        if (i10 == 1024) {
            VI3TfJlk vI3TfJlk = new VI3TfJlk(RedirectTrail.MAX_SERIALIZED_LEN, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, defaultCertainty, this.random);
            this.params = vI3TfJlk;
            n1vNRFSd.q1ORKN(vI3TfJlk);
        } else if (i10 > 1024) {
            VI3TfJlk vI3TfJlk2 = new VI3TfJlk(i10, 256, defaultCertainty, this.random);
            this.params = vI3TfJlk2;
            n1vNRFSd.q1ORKN(vI3TfJlk2);
        } else {
            n1vNRFSd.qLLw0g(i10, defaultCertainty, this.random);
        }
        Or.Gyx10a gyx10aZDWsfFRp = n1vNRFSd.zDWsfFRp();
        try {
            AlgorithmParameters algorithmParametersCreateParametersInstance = createParametersInstance("DSA");
            algorithmParametersCreateParametersInstance.init(new DSAParameterSpec(gyx10aZDWsfFRp.aXYSYCVY(), gyx10aZDWsfFRp.eLbhX59K(), gyx10aZDWsfFRp.eszJ2B0a()));
            return algorithmParametersCreateParametersInstance;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public void engineInit(int i10, SecureRandom secureRandom) {
        if (i10 < 512 || i10 > 3072) {
            throw new InvalidParameterException("strength must be from 512 - 3072");
        }
        if (i10 <= 1024 && i10 % 64 != 0) {
            throw new InvalidParameterException("strength must be a multiple of 64 below 1024 bits.");
        }
        if (i10 > 1024 && i10 % RedirectTrail.MAX_SERIALIZED_LEN != 0) {
            throw new InvalidParameterException("strength must be a multiple of 1024 above 1024 bits.");
        }
        this.strength = i10;
        this.random = secureRandom;
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("No supported AlgorithmParameterSpec for DSA parameter generation.");
    }
}
