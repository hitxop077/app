package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

import Br.W7Cnq5;
import Er.XbU7b;
import Or.AAnYcst;
import Or.CuakH3s9;
import Or.PGzD6265;
import Or.XR9Xco;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.ec.BCECPublicKey;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p547rs.RFQ3AA8;
import p725xr.VVpVRy;

/* JADX INFO: loaded from: classes5.dex */
public class KeyAgreementSpi extends BaseAgreementSpi {
    private static final VVpVRy converter = new VVpVRy();
    private W7Cnq5 agreement;
    private String kaAlgorithm;
    private XR9Xco parameters;
    private byte[] result;

    public static class ECVKO extends KeyAgreementSpi {
        public ECVKO() {
            super("ECGOST3410", new W7Cnq5(new XbU7b()), null);
        }
    }

    public KeyAgreementSpi(String str, W7Cnq5 w7Cnq5, org.bouncycastle.crypto.XR9Xco xR9Xco) {
        super(str, xR9Xco);
        this.kaAlgorithm = str;
        this.agreement = w7Cnq5;
    }

    public static AAnYcst generatePublicKeyParameter(PublicKey publicKey) throws InvalidKeyException {
        return publicKey instanceof BCECPublicKey ? ((BCECGOST3410PublicKey) publicKey).engineGetKeyParameters() : ECUtil.generatePublicKeyParameter(publicKey);
    }

    private static String getSimpleName(Class cls) {
        String name = cls.getName();
        return name.substring(name.lastIndexOf(46) + 1);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public byte[] doCalcSecret() {
        return this.result;
    }

    @Override // javax.crypto.KeyAgreementSpi
    public Key engineDoPhase(Key key, boolean z10) throws IllegalStateException, InvalidKeyException {
        if (this.parameters == null) {
            throw new IllegalStateException(this.kaAlgorithm + " not initialised.");
        }
        if (!z10) {
            throw new IllegalStateException(this.kaAlgorithm + " can only be between two parties.");
        }
        if (!(key instanceof PublicKey)) {
            throw new InvalidKeyException(this.kaAlgorithm + " key agreement requires " + getSimpleName(RFQ3AA8.class) + " for doPhase");
        }
        try {
            this.result = this.agreement.eszJ2B0a(generatePublicKeyParameter((PublicKey) key));
            return null;
        } catch (Exception e10) {
            throw new InvalidKeyException("calculation failed: " + e10.getMessage()) { // from class: org.bouncycastle.jcajce.provider.asymmetric.ecgost.KeyAgreementSpi.1
                @Override // java.lang.Throwable
                public Throwable getCause() {
                    return e10;
                }
            };
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    public void doInitFromKey(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (!(key instanceof PrivateKey)) {
            throw new InvalidKeyException(this.kaAlgorithm + LwAUqfUpxBRxY.EQUMgBAhy + getSimpleName(p547rs.AAnYcst.class) + " for initialisation");
        }
        if (algorithmParameterSpec != null) {
            throw new InvalidAlgorithmParameterException("No algorithm parameters supported");
        }
        PGzD6265 pGzD6265 = (PGzD6265) ECUtil.generatePrivateKeyParameter((PrivateKey) key);
        this.parameters = pGzD6265.aXYSYCVY();
        this.ukmParameters = null;
        this.agreement.aXYSYCVY(new CuakH3s9(pGzD6265, null));
    }
}
