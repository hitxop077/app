package p488pt;

import Zs.LNd998w;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.ItX6BnZf;
import p486pr.VI3TfJlk;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static byte[] aXYSYCVY(VI3TfJlk vI3TfJlk) {
        try {
            return vI3TfJlk.eLbhX59K(ASN1Encoding.DER);
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] eLbhX59K(Or.AAnYcst aAnYcst) {
        if (aAnYcst.eszJ2B0a()) {
            throw new IllegalArgumentException("private key found");
        }
        try {
            return zDWsfFRp(LNd998w.eszJ2B0a(aAnYcst));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] eszJ2B0a(Or.AAnYcst aAnYcst, ItX6BnZf itX6BnZf) {
        if (!aAnYcst.eszJ2B0a()) {
            throw new IllegalArgumentException("public key found");
        }
        try {
            return aXYSYCVY(Zs.AAnYcst.eszJ2B0a(aAnYcst, itX6BnZf));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] zDWsfFRp(O0DWnU o0DWnU) {
        try {
            return o0DWnU.eLbhX59K(ASN1Encoding.DER);
        } catch (Exception unused) {
            return null;
        }
    }
}
