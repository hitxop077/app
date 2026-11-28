package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import Or.FtRxP0tp;
import Or.PNhZ1c;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import p211gr.JmXmcSi;
import p486pr.SFMiYa;
import p696wr.AL02fFI;
import wt.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class RSAUtil {
    public static final JmXmcSi[] rsaOids = {SFMiYa.gA0EO, AL02fFI.nMgzJAb, SFMiYa.f4bPf, SFMiYa.ydGaB1bU};

    public static String generateExponentFingerprint(BigInteger bigInteger) {
        return new W7Cnq5(bigInteger.toByteArray(), 32).toString();
    }

    public static String generateKeyFingerprint(BigInteger bigInteger) {
        return new W7Cnq5(bigInteger.toByteArray()).toString();
    }

    public static FtRxP0tp generatePrivateKeyParameter(RSAPrivateKey rSAPrivateKey) {
        if (rSAPrivateKey instanceof BCRSAPrivateKey) {
            return ((BCRSAPrivateKey) rSAPrivateKey).engineGetKeyParameters();
        }
        if (!(rSAPrivateKey instanceof RSAPrivateCrtKey)) {
            return new FtRxP0tp(true, rSAPrivateKey.getModulus(), rSAPrivateKey.getPrivateExponent());
        }
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) rSAPrivateKey;
        return new PNhZ1c(rSAPrivateCrtKey.getModulus(), rSAPrivateCrtKey.getPublicExponent(), rSAPrivateCrtKey.getPrivateExponent(), rSAPrivateCrtKey.getPrimeP(), rSAPrivateCrtKey.getPrimeQ(), rSAPrivateCrtKey.getPrimeExponentP(), rSAPrivateCrtKey.getPrimeExponentQ(), rSAPrivateCrtKey.getCrtCoefficient());
    }

    public static FtRxP0tp generatePublicKeyParameter(RSAPublicKey rSAPublicKey) {
        return rSAPublicKey instanceof BCRSAPublicKey ? ((BCRSAPublicKey) rSAPublicKey).engineGetKeyParameters() : new FtRxP0tp(false, rSAPublicKey.getModulus(), rSAPublicKey.getPublicExponent());
    }

    public static boolean isRsaOid(JmXmcSi jmXmcSi) {
        int i10 = 0;
        while (true) {
            JmXmcSi[] jmXmcSiArr = rsaOids;
            if (i10 == jmXmcSiArr.length) {
                return false;
            }
            if (jmXmcSi.mTWLV(jmXmcSiArr[i10])) {
                return true;
            }
            i10++;
        }
    }
}
