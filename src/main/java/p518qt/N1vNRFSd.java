package p518qt;

import p211gr.JmXmcSi;
import p427nr.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd {
    public static String aXYSYCVY(JmXmcSi jmXmcSi) {
        if (jmXmcSi.mTWLV(AAnYcst.eLbhX59K)) {
            return "SHA256";
        }
        if (jmXmcSi.mTWLV(AAnYcst.ivfTYNl)) {
            return "SHA512";
        }
        if (jmXmcSi.mTWLV(AAnYcst.uTIfLNK0)) {
            return "SHAKE128";
        }
        if (jmXmcSi.mTWLV(AAnYcst.uYRSwDm)) {
            return "SHAKE256";
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + jmXmcSi);
    }

    public static JmXmcSi eszJ2B0a(String str) {
        if (str.equals("SHA-256")) {
            return AAnYcst.eLbhX59K;
        }
        if (str.equals("SHA-512")) {
            return AAnYcst.ivfTYNl;
        }
        if (str.equals("SHAKE128")) {
            return AAnYcst.uTIfLNK0;
        }
        if (str.equals("SHAKE256")) {
            return AAnYcst.uYRSwDm;
        }
        throw new IllegalArgumentException("unrecognized digest: " + str);
    }
}
