package org.bouncycastle.jcajce.provider.asymmetric.x509;

import Yr.MY3jR;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p181fs.RFQ3AA8;
import p211gr.AliKj1I;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p211gr.XbU7b;
import p273is.AAnYcst;
import p457os.LNd998w;
import p725xr.SFMiYa;
import wt.U080F;
import wt.VVpVRy;

/* JADX INFO: loaded from: classes5.dex */
class X509SignatureUtil {
    private static final Map<JmXmcSi, String> algNames;

    static {
        HashMap map = new HashMap();
        algNames = map;
        map.put(MY3jR.zDWsfFRp, "Ed25519");
        map.put(MY3jR.ivfTYNl, "Ed448");
        map.put(AAnYcst.zPJpxWz, "SHA1withDSA");
        map.put(SFMiYa.quq9gmL, "SHA1withDSA");
    }

    public static boolean areEquivalentAlgorithms(p696wr.AAnYcst aAnYcst, p696wr.AAnYcst aAnYcst2) {
        if (!aAnYcst.zDWsfFRp().mTWLV(aAnYcst2.zDWsfFRp())) {
            return false;
        }
        if (U080F.zDWsfFRp("org.bouncycastle.x509.allow_absent_equiv_NULL") && isAbsentOrEmptyParameters(aAnYcst.qLLw0g()) && isAbsentOrEmptyParameters(aAnYcst2.qLLw0g())) {
            return true;
        }
        return VVpVRy.eszJ2B0a(aAnYcst.qLLw0g(), aAnYcst2.qLLw0g());
    }

    private static String findAlgName(JmXmcSi jmXmcSi) {
        String strLookupAlg;
        String strLookupAlg2;
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        if (provider != null && (strLookupAlg2 = lookupAlg(provider, jmXmcSi)) != null) {
            return strLookupAlg2;
        }
        Provider[] providers = Security.getProviders();
        for (int i10 = 0; i10 != providers.length; i10++) {
            Provider provider2 = providers[i10];
            if (provider != provider2 && (strLookupAlg = lookupAlg(provider2, jmXmcSi)) != null) {
                return strLookupAlg;
            }
        }
        return jmXmcSi.d3penA();
    }

    private static String getDigestAlgName(JmXmcSi jmXmcSi) {
        String strAXYSYCVY = LNd998w.aXYSYCVY(jmXmcSi);
        int iIndexOf = strAXYSYCVY.indexOf(45);
        if (iIndexOf <= 0 || strAXYSYCVY.startsWith("SHA3")) {
            return strAXYSYCVY;
        }
        return strAXYSYCVY.substring(0, iIndexOf) + strAXYSYCVY.substring(iIndexOf + 1);
    }

    public static String getSignatureName(p696wr.AAnYcst aAnYcst) {
        StringBuilder sb2;
        String str;
        JmXmcSi jmXmcSiZDWsfFRp = aAnYcst.zDWsfFRp();
        XbU7b xbU7bQLLw0g = aAnYcst.qLLw0g();
        if (!isAbsentOrEmptyParameters(xbU7bQLLw0g)) {
            if (p486pr.SFMiYa.ydGaB1bU.mTWLV(jmXmcSiZDWsfFRp)) {
                p486pr.JmXmcSi jmXmcSiIvfTYNl = p486pr.JmXmcSi.ivfTYNl(xbU7bQLLw0g);
                sb2 = new StringBuilder();
                sb2.append(getDigestAlgName(jmXmcSiIvfTYNl.zDWsfFRp().zDWsfFRp()));
                str = "withRSAandMGF1";
            } else if (SFMiYa.cC1u7.mTWLV(jmXmcSiZDWsfFRp)) {
                AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(xbU7bQLLw0g);
                sb2 = new StringBuilder();
                sb2.append(getDigestAlgName((JmXmcSi) aliKj1IEgsKh.ceTXybVl(0)));
                str = "withECDSA";
            }
            sb2.append(str);
            return sb2.toString();
        }
        String str2 = algNames.get(jmXmcSiZDWsfFRp);
        return str2 != null ? str2 : findAlgName(jmXmcSiZDWsfFRp);
    }

    private static boolean isAbsentOrEmptyParameters(XbU7b xbU7b) {
        return xbU7b == null || ROakya.vo5p9AUA.yxejkub(xbU7b);
    }

    public static boolean isCompositeAlgorithm(p696wr.AAnYcst aAnYcst) {
        return RFQ3AA8.fIz14cTt.mTWLV(aAnYcst.zDWsfFRp());
    }

    private static String lookupAlg(Provider provider, JmXmcSi jmXmcSi) {
        String property = provider.getProperty("Alg.Alias.Signature." + jmXmcSi);
        if (property != null) {
            return property;
        }
        String property2 = provider.getProperty("Alg.Alias.Signature.OID." + jmXmcSi);
        if (property2 != null) {
            return property2;
        }
        return null;
    }

    public static void prettyPrintSignature(byte[] bArr, StringBuffer stringBuffer, String str) {
        int length = bArr.length;
        stringBuffer.append("            Signature: ");
        if (length <= 20) {
            stringBuffer.append(xt.XbU7b.osx7Pl0E(bArr));
            stringBuffer.append(str);
            return;
        }
        stringBuffer.append(xt.XbU7b.dUI84(bArr, 0, 20));
        stringBuffer.append(str);
        int i10 = 20;
        while (i10 < bArr.length) {
            int length2 = bArr.length - 20;
            stringBuffer.append("                       ");
            stringBuffer.append(i10 < length2 ? xt.XbU7b.dUI84(bArr, i10, 20) : xt.XbU7b.dUI84(bArr, i10, bArr.length - i10));
            stringBuffer.append(str);
            i10 += 20;
        }
    }

    public static void setSignatureParameters(Signature signature, XbU7b xbU7b) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (isAbsentOrEmptyParameters(xbU7b)) {
            return;
        }
        String algorithm = signature.getAlgorithm();
        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(algorithm, signature.getProvider());
        try {
            algorithmParameters.init(xbU7b.toASN1Primitive().getEncoded());
            if (algorithm.endsWith("MGF1")) {
                try {
                    signature.setParameter(algorithmParameters.getParameterSpec(PSSParameterSpec.class));
                } catch (GeneralSecurityException e10) {
                    throw new SignatureException("Exception extracting parameters: " + e10.getMessage());
                }
            }
        } catch (IOException e11) {
            throw new SignatureException("IOException decoding parameters: " + e11.getMessage());
        }
    }
}
