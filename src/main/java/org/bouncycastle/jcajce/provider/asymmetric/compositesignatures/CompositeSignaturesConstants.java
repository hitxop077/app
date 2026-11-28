package org.bouncycastle.jcajce.provider.asymmetric.compositesignatures;

import java.util.HashMap;
import java.util.Map;
import p181fs.RFQ3AA8;
import p211gr.JmXmcSi;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CompositeSignaturesConstants {
    public static final HashMap<JmXmcSi, CompositeName> ASN1IdentifierAlgorithmNameMap;
    public static final HashMap<JmXmcSi, CompositeName> ASN1IdentifierCompositeNameMap;
    public static final HashMap<CompositeName, JmXmcSi> compositeNameASN1IdentifierMap;
    public static final JmXmcSi[] supportedIdentifiers;

    public enum CompositeName {
        MLDSA44_RSA2048_PSS_SHA256("MLDSA44-RSA2048-PSS-SHA256"),
        MLDSA44_RSA2048_PKCS15_SHA256("MLDSA44-RSA2048-PKCS15-SHA256"),
        MLDSA44_Ed25519_SHA512("MLDSA44-Ed25519-SHA512"),
        MLDSA44_ECDSA_P256_SHA256("MLDSA44-ECDSA-P256-SHA256"),
        MLDSA44_ECDSA_brainpoolP256r1_SHA256("MLDSA44-ECDSA-brainpoolP256r1-SHA256"),
        MLDSA65_RSA3072_PSS_SHA512("MLDSA65-RSA3072-PSS-SHA512"),
        MLDSA65_RSA3072_PKCS15_SHA512("MLDSA65-RSA3072-PKCS15-SHA512"),
        MLDSA65_ECDSA_brainpoolP256r1_SHA512("MLDSA65-ECDSA-brainpoolP256r1-SHA512"),
        MLDSA65_ECDSA_P256_SHA512("MLDSA65-ECDSA-P256-SHA512"),
        MLDSA65_Ed25519_SHA512("MLDSA65-Ed25519-SHA512"),
        MLDSA87_ECDSA_P384_SHA512("MLDSA87-ECDSA-P384-SHA512"),
        MLDSA87_ECDSA_brainpoolP384r1_SHA512("MLDSA87-ECDSA-brainpoolP384r1-SHA512"),
        MLDSA87_Ed448_SHA512("MLDSA87-Ed448-SHA512"),
        Falcon512_ECDSA_P256_SHA256("Falcon512-ECDSA-P256-SHA256"),
        Falcon512_ECDSA_brainpoolP256r1_SHA256("Falcon512-ECDSA-brainpoolP256r1-SHA256"),
        Falcon512_Ed25519_SHA512("Falcon512-Ed25519-SHA512");


        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final String f4108id;

        CompositeName(String str) {
            this.f4108id = str;
        }

        public String getId() {
            return this.f4108id;
        }
    }

    static {
        JmXmcSi jmXmcSi = RFQ3AA8.hOK23P5;
        JmXmcSi jmXmcSi2 = RFQ3AA8.yiLiUsMh;
        JmXmcSi jmXmcSi3 = RFQ3AA8.gOqrBax;
        JmXmcSi jmXmcSi4 = RFQ3AA8.bzHsCEa;
        JmXmcSi jmXmcSi5 = RFQ3AA8.jNLC3lHE;
        JmXmcSi jmXmcSi6 = RFQ3AA8.kOOHmYh;
        JmXmcSi jmXmcSi7 = RFQ3AA8.wZvYQ;
        JmXmcSi jmXmcSi8 = RFQ3AA8.akPTh9t;
        JmXmcSi jmXmcSi9 = RFQ3AA8.oqgjooY;
        JmXmcSi jmXmcSi10 = RFQ3AA8.htsFy;
        JmXmcSi jmXmcSi11 = RFQ3AA8.dhljW;
        JmXmcSi jmXmcSi12 = RFQ3AA8.pXVfQS;
        JmXmcSi jmXmcSi13 = RFQ3AA8.baBvqf;
        JmXmcSi jmXmcSi14 = RFQ3AA8.zlPyDfl;
        JmXmcSi jmXmcSi15 = RFQ3AA8.oFBLnx7;
        JmXmcSi jmXmcSi16 = RFQ3AA8.gbFHS2;
        supportedIdentifiers = new JmXmcSi[]{jmXmcSi, jmXmcSi2, jmXmcSi3, jmXmcSi4, jmXmcSi5, jmXmcSi6, jmXmcSi7, jmXmcSi8, jmXmcSi9, jmXmcSi10, jmXmcSi11, jmXmcSi12, jmXmcSi13, jmXmcSi14, jmXmcSi15, jmXmcSi16};
        HashMap<CompositeName, JmXmcSi> map = new HashMap<>();
        compositeNameASN1IdentifierMap = map;
        map.put(CompositeName.MLDSA44_RSA2048_PSS_SHA256, jmXmcSi);
        map.put(CompositeName.MLDSA44_RSA2048_PKCS15_SHA256, jmXmcSi2);
        map.put(CompositeName.MLDSA44_ECDSA_P256_SHA256, jmXmcSi4);
        map.put(CompositeName.MLDSA44_ECDSA_brainpoolP256r1_SHA256, jmXmcSi5);
        map.put(CompositeName.MLDSA44_Ed25519_SHA512, jmXmcSi3);
        map.put(CompositeName.MLDSA65_RSA3072_PSS_SHA512, jmXmcSi6);
        map.put(CompositeName.MLDSA65_RSA3072_PKCS15_SHA512, jmXmcSi7);
        map.put(CompositeName.MLDSA65_ECDSA_P256_SHA512, jmXmcSi8);
        map.put(CompositeName.MLDSA65_ECDSA_brainpoolP256r1_SHA512, jmXmcSi9);
        map.put(CompositeName.MLDSA65_Ed25519_SHA512, jmXmcSi10);
        map.put(CompositeName.MLDSA87_ECDSA_P384_SHA512, jmXmcSi11);
        map.put(CompositeName.MLDSA87_ECDSA_brainpoolP384r1_SHA512, jmXmcSi12);
        map.put(CompositeName.MLDSA87_Ed448_SHA512, jmXmcSi13);
        map.put(CompositeName.Falcon512_ECDSA_P256_SHA256, jmXmcSi14);
        map.put(CompositeName.Falcon512_ECDSA_brainpoolP256r1_SHA256, jmXmcSi15);
        map.put(CompositeName.Falcon512_Ed25519_SHA512, jmXmcSi16);
        ASN1IdentifierCompositeNameMap = new HashMap<>();
        for (Map.Entry<CompositeName, JmXmcSi> entry : map.entrySet()) {
            ASN1IdentifierCompositeNameMap.put(entry.getValue(), entry.getKey());
        }
        ASN1IdentifierAlgorithmNameMap = new HashMap<>();
        for (JmXmcSi jmXmcSi17 : supportedIdentifiers) {
            ASN1IdentifierAlgorithmNameMap.put(jmXmcSi17, ASN1IdentifierCompositeNameMap.get(jmXmcSi17));
        }
    }

    private CompositeSignaturesConstants() {
    }
}
