package org.bouncycastle.jcajce.provider.asymmetric.util;

import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.XbU7b;
import p486pr.VI3TfJlk;
import p696wr.AAnYcst;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class KeyUtil {
    public static byte[] getEncodedPrivateKeyInfo(VI3TfJlk vI3TfJlk) {
        try {
            return vI3TfJlk.eLbhX59K(ASN1Encoding.DER);
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(AAnYcst aAnYcst, XbU7b xbU7b) {
        try {
            return getEncodedSubjectPublicKeyInfo(new O0DWnU(aAnYcst, xbU7b));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedPrivateKeyInfo(AAnYcst aAnYcst, XbU7b xbU7b) {
        try {
            return getEncodedPrivateKeyInfo(new VI3TfJlk(aAnYcst, xbU7b.toASN1Primitive()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(AAnYcst aAnYcst, byte[] bArr) {
        try {
            return getEncodedSubjectPublicKeyInfo(new O0DWnU(aAnYcst, bArr));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(O0DWnU o0DWnU) {
        try {
            return o0DWnU.eLbhX59K(ASN1Encoding.DER);
        } catch (Exception unused) {
            return null;
        }
    }
}
