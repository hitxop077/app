package org.bouncycastle.jcajce.provider.asymmetric.ec;

import Or.AAnYcst;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import p211gr.Gyx10a;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p577ss.LNd998w;
import p638us.N1vNRFSd;
import p725xr.GU39Hcg;
import p725xr.JQAVH;
import p725xr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
class ECUtils {
    public static AAnYcst generatePrivateKeyParameter(PrivateKey privateKey) throws InvalidKeyException {
        return privateKey instanceof BCECPrivateKey ? ((BCECPrivateKey) privateKey).engineGetKeyParameters() : ECUtil.generatePrivateKeyParameter(privateKey);
    }

    public static AAnYcst generatePublicKeyParameter(PublicKey publicKey) throws InvalidKeyException {
        return publicKey instanceof BCECPublicKey ? ((BCECPublicKey) publicKey).engineGetKeyParameters() : ECUtil.generatePublicKeyParameter(publicKey);
    }

    public static GU39Hcg getDomainParametersFromGenSpec(ECGenParameterSpec eCGenParameterSpec, ProviderConfiguration providerConfiguration) {
        return getDomainParametersFromName(eCGenParameterSpec.getName(), providerConfiguration);
    }

    public static XbU7b getDomainParametersFromName(ECParameterSpec eCParameterSpec, boolean z10) {
        if (!(eCParameterSpec instanceof LNd998w)) {
            if (eCParameterSpec == null) {
                return new XbU7b((Gyx10a) ROakya.vo5p9AUA);
            }
            N1vNRFSd n1vNRFSdConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
            return new XbU7b(new GU39Hcg(n1vNRFSdConvertCurve, new JQAVH(EC5Util.convertPoint(n1vNRFSdConvertCurve, eCParameterSpec.getGenerator()), z10), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed()));
        }
        LNd998w lNd998w = (LNd998w) eCParameterSpec;
        JmXmcSi namedCurveOid = ECUtil.getNamedCurveOid(lNd998w.eLbhX59K());
        if (namedCurveOid == null) {
            namedCurveOid = new JmXmcSi(lNd998w.eLbhX59K());
        }
        return new XbU7b(namedCurveOid);
    }

    private static JmXmcSi getOID(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt < '0' || cCharAt > '2') {
            return null;
        }
        try {
            return new JmXmcSi(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static GU39Hcg getDomainParametersFromName(String str, ProviderConfiguration providerConfiguration) {
        if (str == null || str.length() < 1) {
            return null;
        }
        int iIndexOf = str.indexOf(32);
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf + 1);
        }
        JmXmcSi oid = getOID(str);
        if (oid == null) {
            return ECUtil.getNamedCurveByName(str);
        }
        GU39Hcg namedCurveByOid = ECUtil.getNamedCurveByOid(oid);
        return (namedCurveByOid != null || providerConfiguration == null) ? namedCurveByOid : (GU39Hcg) providerConfiguration.getAdditionalECParameters().get(oid);
    }
}
