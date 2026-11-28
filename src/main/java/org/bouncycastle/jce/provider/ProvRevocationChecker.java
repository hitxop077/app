package org.bouncycastle.jce.provider;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.PKIXRevocationChecker;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p211gr.JmXmcSi;
import p273is.AAnYcst;
import p334kr.MY3jR;
import p335ks.SFMiYa;
import p335ks.U080F;
import p457os.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
class ProvRevocationChecker extends PKIXRevocationChecker implements SFMiYa {
    private static final int DEFAULT_OCSP_MAX_RESPONSE_SIZE = 32768;
    private static final int DEFAULT_OCSP_TIMEOUT = 15000;
    private static final Map oids;
    private final ProvCrlRevocationChecker crlChecker;
    private final RFQ3AA8 helper;
    private final ProvOcspRevocationChecker ocspChecker;
    private U080F parameters;

    static {
        HashMap map = new HashMap();
        oids = map;
        map.put(new JmXmcSi("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        map.put(p486pr.SFMiYa.m7KrVcu, "SHA224WITHRSA");
        map.put(p486pr.SFMiYa.aNB31q, "SHA256WITHRSA");
        map.put(p486pr.SFMiYa.fIz14cTt, "SHA384WITHRSA");
        map.put(p486pr.SFMiYa.sVizei, "SHA512WITHRSA");
        map.put(MY3jR.uYRSwDm, "GOST3411WITHGOST3410");
        map.put(MY3jR.yxejkub, "GOST3411WITHECGOST3410");
        map.put(p304js.MY3jR.rjljd6i, "GOST3411-2012-256WITHECGOST3410-2012-256");
        map.put(p304js.MY3jR.zPJpxWz, "GOST3411-2012-512WITHECGOST3410-2012-512");
        map.put(Ur.MY3jR.zDWsfFRp, "SHA1WITHPLAIN-ECDSA");
        map.put(Ur.MY3jR.ivfTYNl, "SHA224WITHPLAIN-ECDSA");
        map.put(Ur.MY3jR.osx7Pl0E, "SHA256WITHPLAIN-ECDSA");
        map.put(Ur.MY3jR.dUI84, "SHA384WITHPLAIN-ECDSA");
        map.put(Ur.MY3jR.oZ7qYn, "SHA512WITHPLAIN-ECDSA");
        map.put(Ur.MY3jR.rjljd6i, "RIPEMD160WITHPLAIN-ECDSA");
        map.put(Xr.MY3jR.rtsRj, "SHA1WITHCVC-ECDSA");
        map.put(Xr.MY3jR.oyaOvpOs, "SHA224WITHCVC-ECDSA");
        map.put(Xr.MY3jR.n84TFkA9, "SHA256WITHCVC-ECDSA");
        map.put(Xr.MY3jR.bsO5Vo, "SHA384WITHCVC-ECDSA");
        map.put(Xr.MY3jR.sMxPLer, "SHA512WITHCVC-ECDSA");
        map.put(p061bs.MY3jR.eszJ2B0a, "XMSS");
        map.put(p061bs.MY3jR.aXYSYCVY, "XMSSMT");
        map.put(new JmXmcSi("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        map.put(new JmXmcSi("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        map.put(new JmXmcSi("1.2.840.10040.4.3"), "SHA1WITHDSA");
        map.put(p725xr.SFMiYa.bxY7oY, "SHA1WITHECDSA");
        map.put(p725xr.SFMiYa.ahGz5t, "SHA224WITHECDSA");
        map.put(p725xr.SFMiYa.sisiEl, "SHA256WITHECDSA");
        map.put(p725xr.SFMiYa.ziEMq, "SHA384WITHECDSA");
        map.put(p725xr.SFMiYa.vOPeUOp, "SHA512WITHECDSA");
        map.put(AAnYcst.qLLw0g, "SHA1WITHRSA");
        map.put(AAnYcst.zPJpxWz, "SHA1WITHDSA");
        map.put(p427nr.AAnYcst.akPTh9t, "SHA224WITHDSA");
        map.put(p427nr.AAnYcst.oqgjooY, "SHA256WITHDSA");
    }

    public ProvRevocationChecker(RFQ3AA8 rfq3aa8) {
        this.helper = rfq3aa8;
        this.crlChecker = new ProvCrlRevocationChecker(rfq3aa8);
        this.ocspChecker = new ProvOcspRevocationChecker(this, rfq3aa8);
    }

    private boolean hasOption(PKIXRevocationChecker.Option option) {
        return getOptions().contains(option);
    }

    @Override // java.security.cert.PKIXCertPathChecker
    public void check(Certificate certificate, Collection<String> collection) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certificate;
        if (!hasOption(PKIXRevocationChecker.Option.ONLY_END_ENTITY) || x509Certificate.getBasicConstraints() == -1) {
            if (hasOption(PKIXRevocationChecker.Option.PREFER_CRLS)) {
                try {
                    this.crlChecker.check(certificate);
                    return;
                } catch (RecoverableCertPathValidatorException e10) {
                    if (hasOption(PKIXRevocationChecker.Option.NO_FALLBACK)) {
                        throw e10;
                    }
                    this.ocspChecker.check(certificate);
                    return;
                }
            }
            try {
                this.ocspChecker.check(certificate);
            } catch (RecoverableCertPathValidatorException e11) {
                if (hasOption(PKIXRevocationChecker.Option.NO_FALLBACK)) {
                    throw e11;
                }
                this.crlChecker.check(certificate);
            }
        }
    }

    @Override // java.security.cert.PKIXRevocationChecker
    public List<CertPathValidatorException> getSoftFailExceptions() {
        return this.ocspChecker.getSoftFailExceptions();
    }

    @Override // java.security.cert.PKIXCertPathChecker
    public Set<String> getSupportedExtensions() {
        return null;
    }

    @Override // java.security.cert.PKIXCertPathChecker, java.security.cert.CertPathChecker
    public void init(boolean z10) throws CertPathValidatorException {
        this.parameters = null;
        this.crlChecker.init(z10);
        this.ocspChecker.init(z10);
    }

    @Override // p335ks.SFMiYa
    public void initialize(U080F u080f) {
        this.parameters = u080f;
        this.crlChecker.initialize(u080f);
        this.ocspChecker.initialize(u080f);
    }

    @Override // java.security.cert.PKIXCertPathChecker, java.security.cert.CertPathChecker
    public boolean isForwardCheckingSupported() {
        return false;
    }

    public void setParameter(String str, Object obj) {
    }
}
