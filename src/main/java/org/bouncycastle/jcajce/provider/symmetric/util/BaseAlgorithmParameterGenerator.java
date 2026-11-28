package org.bouncycastle.jcajce.provider.symmetric.util;

import com.paytm.network.utils.RedirectTrail;
import java.security.AlgorithmParameterGeneratorSpi;
import java.security.AlgorithmParameters;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import p457os.MY3jR;
import p457os.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseAlgorithmParameterGenerator extends AlgorithmParameterGeneratorSpi {
    protected SecureRandom random;
    private final RFQ3AA8 helper = new MY3jR();
    protected int strength = RedirectTrail.MAX_SERIALIZED_LEN;

    public final AlgorithmParameters createParametersInstance(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
        return this.helper.aXYSYCVY(str);
    }

    @Override // java.security.AlgorithmParameterGeneratorSpi
    public void engineInit(int i10, SecureRandom secureRandom) {
        this.strength = i10;
        this.random = secureRandom;
    }
}
