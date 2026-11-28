package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import Or.Gyx10a;
import Or.NUIvmoc;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;
import p211gr.JmXmcSi;
import p273is.AAnYcst;
import p696wr.O0DWnU;
import p725xr.SFMiYa;
import wt.MY3jR;
import wt.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class DSAUtil {
    public static final JmXmcSi[] dsaOids = {SFMiYa.pVONR3, AAnYcst.zPJpxWz, SFMiYa.quq9gmL};

    public static String generateKeyFingerprint(BigInteger bigInteger, DSAParams dSAParams) {
        return new W7Cnq5(MY3jR.jAM6dcNA(bigInteger.toByteArray(), dSAParams.getP().toByteArray(), dSAParams.getQ().toByteArray(), dSAParams.getG().toByteArray())).toString();
    }

    public static Or.AAnYcst generatePrivateKeyParameter(PrivateKey privateKey) throws InvalidKeyException {
        if (!(privateKey instanceof DSAPrivateKey)) {
            throw new InvalidKeyException("can't identify DSA private key.");
        }
        DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) privateKey;
        return new NUIvmoc(dSAPrivateKey.getX(), new Gyx10a(dSAPrivateKey.getParams().getP(), dSAPrivateKey.getParams().getQ(), dSAPrivateKey.getParams().getG()));
    }

    public static Or.AAnYcst generatePublicKeyParameter(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof BCDSAPublicKey) {
            return ((BCDSAPublicKey) publicKey).engineGetKeyParameters();
        }
        if (publicKey instanceof DSAPublicKey) {
            return new BCDSAPublicKey((DSAPublicKey) publicKey).engineGetKeyParameters();
        }
        try {
            return new BCDSAPublicKey(O0DWnU.ivfTYNl(publicKey.getEncoded())).engineGetKeyParameters();
        } catch (Exception unused) {
            throw new InvalidKeyException("can't identify DSA public key: " + publicKey.getClass().getName());
        }
    }

    public static boolean isDsaOid(JmXmcSi jmXmcSi) {
        int i10 = 0;
        while (true) {
            JmXmcSi[] jmXmcSiArr = dsaOids;
            if (i10 == jmXmcSiArr.length) {
                return false;
            }
            if (jmXmcSi.mTWLV(jmXmcSiArr[i10])) {
                return true;
            }
            i10++;
        }
    }

    public static Gyx10a toDSAParameters(DSAParams dSAParams) {
        if (dSAParams != null) {
            return new Gyx10a(dSAParams.getP(), dSAParams.getQ(), dSAParams.getG());
        }
        return null;
    }
}
