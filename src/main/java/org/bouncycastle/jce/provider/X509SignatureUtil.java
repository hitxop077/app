package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import p211gr.AliKj1I;
import p211gr.Gyx10a;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p211gr.XbU7b;
import p273is.AAnYcst;
import p334kr.MY3jR;
import p486pr.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
class X509SignatureUtil {
    private static final Gyx10a derNull = ROakya.vo5p9AUA;

    private static String getDigestAlgName(JmXmcSi jmXmcSi) {
        if (SFMiYa.ajI4U.mTWLV(jmXmcSi)) {
            return "MD5";
        }
        if (AAnYcst.rjljd6i.mTWLV(jmXmcSi)) {
            return "SHA1";
        }
        if (p427nr.AAnYcst.osx7Pl0E.mTWLV(jmXmcSi)) {
            return "SHA224";
        }
        if (p427nr.AAnYcst.eLbhX59K.mTWLV(jmXmcSi)) {
            return "SHA256";
        }
        if (p427nr.AAnYcst.zDWsfFRp.mTWLV(jmXmcSi)) {
            return "SHA384";
        }
        if (p427nr.AAnYcst.ivfTYNl.mTWLV(jmXmcSi)) {
            return "SHA512";
        }
        if (p546rr.AAnYcst.eLbhX59K.mTWLV(jmXmcSi)) {
            return "RIPEMD128";
        }
        if (p546rr.AAnYcst.aXYSYCVY.mTWLV(jmXmcSi)) {
            return "RIPEMD160";
        }
        if (p546rr.AAnYcst.zDWsfFRp.mTWLV(jmXmcSi)) {
            return "RIPEMD256";
        }
        return MY3jR.aXYSYCVY.mTWLV(jmXmcSi) ? "GOST3411" : jmXmcSi.d3penA();
    }

    public static String getSignatureName(p696wr.AAnYcst aAnYcst) {
        XbU7b xbU7bQLLw0g = aAnYcst.qLLw0g();
        if (xbU7bQLLw0g != null && !derNull.yxejkub(xbU7bQLLw0g)) {
            if (aAnYcst.zDWsfFRp().mTWLV(SFMiYa.ydGaB1bU)) {
                return getDigestAlgName(p486pr.JmXmcSi.ivfTYNl(xbU7bQLLw0g).zDWsfFRp().zDWsfFRp()) + "withRSAandMGF1";
            }
            if (aAnYcst.zDWsfFRp().mTWLV(p725xr.SFMiYa.cC1u7)) {
                return getDigestAlgName(JmXmcSi.sgXstV(AliKj1I.egsKh(xbU7bQLLw0g).ceTXybVl(0))) + "withECDSA";
            }
        }
        return aAnYcst.zDWsfFRp().d3penA();
    }

    public static void setSignatureParameters(Signature signature, XbU7b xbU7b) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (xbU7b == null || derNull.yxejkub(xbU7b)) {
            return;
        }
        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());
        try {
            algorithmParameters.init(xbU7b.toASN1Primitive().getEncoded());
            if (signature.getAlgorithm().endsWith("MGF1")) {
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
