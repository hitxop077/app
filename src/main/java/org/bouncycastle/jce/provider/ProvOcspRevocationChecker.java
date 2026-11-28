package org.bouncycastle.jce.provider;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.Extension;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.Bv3FS;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p211gr.VI3TfJlk;
import p211gr.XbU7b;
import p211gr.ZKBAd;
import p273is.AAnYcst;
import p334kr.MY3jR;
import p335ks.SFMiYa;
import p335ks.U080F;
import p456or.HicDZW;
import p456or.JQAVH;
import p456or.Lx1jI;
import p457os.LNd998w;
import p457os.RFQ3AA8;
import p637ur.N1vNRFSd;
import p696wr.GU39Hcg;
import p696wr.H8UuVVi;
import p696wr.ItX6BnZf;
import p696wr.Jg4Z0Io9;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
class ProvOcspRevocationChecker implements SFMiYa {
    private static final int DEFAULT_OCSP_MAX_RESPONSE_SIZE = 32768;
    private static final int DEFAULT_OCSP_TIMEOUT = 15000;
    private static final Map oids;
    private final RFQ3AA8 helper;
    private boolean isEnabledOCSP;
    private String ocspURL;
    private U080F parameters;
    private final ProvRevocationChecker parent;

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

    public ProvOcspRevocationChecker(ProvRevocationChecker provRevocationChecker, RFQ3AA8 rfq3aa8) {
        this.parent = provRevocationChecker;
        this.helper = rfq3aa8;
    }

    private static byte[] calcKeyHash(MessageDigest messageDigest, PublicKey publicKey) {
        return messageDigest.digest(O0DWnU.ivfTYNl(publicKey.getEncoded()).dUI84().wtGiK9b());
    }

    private p456or.AAnYcst createCertID(p456or.AAnYcst aAnYcst, p696wr.SFMiYa sFMiYa, VI3TfJlk vI3TfJlk) throws CertPathValidatorException {
        return createCertID(aAnYcst.zDWsfFRp(), sFMiYa, vI3TfJlk);
    }

    private p696wr.SFMiYa extractCert() throws CertPathValidatorException {
        try {
            return p696wr.SFMiYa.dUI84(this.parameters.zDWsfFRp().getEncoded());
        } catch (Exception e10) {
            throw new CertPathValidatorException("cannot process signing cert: " + e10.getMessage(), e10, this.parameters.eszJ2B0a(), this.parameters.aXYSYCVY());
        }
    }

    private static String getDigestName(JmXmcSi jmXmcSi) {
        String strAXYSYCVY = LNd998w.aXYSYCVY(jmXmcSi);
        int iIndexOf = strAXYSYCVY.indexOf(45);
        if (iIndexOf <= 0 || strAXYSYCVY.startsWith("SHA3")) {
            return strAXYSYCVY;
        }
        return strAXYSYCVY.substring(0, iIndexOf) + strAXYSYCVY.substring(iIndexOf + 1);
    }

    public static URI getOcspResponderURI(X509Certificate x509Certificate) {
        byte[] extensionValue = x509Certificate.getExtensionValue(Jg4Z0Io9.jac3rpKK.d3penA());
        if (extensionValue == null) {
            return null;
        }
        p696wr.MY3jR[] mY3jRArrIvfTYNl = GU39Hcg.dUI84(p211gr.Jg4Z0Io9.fk0tr(extensionValue).egsKh()).ivfTYNl();
        for (int i10 = 0; i10 != mY3jRArrIvfTYNl.length; i10++) {
            p696wr.MY3jR mY3jR = mY3jRArrIvfTYNl[i10];
            if (p696wr.MY3jR.zYD7SXW6.mTWLV(mY3jR.ivfTYNl())) {
                H8UuVVi h8UuVViZDWsfFRp = mY3jR.zDWsfFRp();
                if (h8UuVViZDWsfFRp.qLLw0g() == 6) {
                    try {
                        return new URI(((ZKBAd) h8UuVViZDWsfFRp.dUI84()).getString());
                    } catch (URISyntaxException unused) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private static String getSignatureName(p696wr.AAnYcst aAnYcst) {
        XbU7b xbU7bQLLw0g = aAnYcst.qLLw0g();
        if (xbU7bQLLw0g == null || ROakya.vo5p9AUA.yxejkub(xbU7bQLLw0g) || !aAnYcst.zDWsfFRp().mTWLV(p486pr.SFMiYa.ydGaB1bU)) {
            Map map = oids;
            boolean zContainsKey = map.containsKey(aAnYcst.zDWsfFRp());
            JmXmcSi jmXmcSiZDWsfFRp = aAnYcst.zDWsfFRp();
            return zContainsKey ? (String) map.get(jmXmcSiZDWsfFRp) : jmXmcSiZDWsfFRp.d3penA();
        }
        return getDigestName(p486pr.JmXmcSi.ivfTYNl(xbU7bQLLw0g).zDWsfFRp().zDWsfFRp()) + "WITHRSAANDMGF1";
    }

    private static X509Certificate getSignerCert(p456or.MY3jR mY3jR, X509Certificate x509Certificate, X509Certificate x509Certificate2, RFQ3AA8 rfq3aa8) throws NoSuchAlgorithmException, NoSuchProviderException {
        HicDZW hicDZWIvfTYNl = mY3jR.q1ORKN().ivfTYNl();
        byte[] bArrIvfTYNl = hicDZWIvfTYNl.ivfTYNl();
        if (bArrIvfTYNl != null) {
            MessageDigest messageDigestELbhX59K = rfq3aa8.eLbhX59K("SHA1");
            if (x509Certificate2 != null && wt.MY3jR.eLbhX59K(bArrIvfTYNl, calcKeyHash(messageDigestELbhX59K, x509Certificate2.getPublicKey()))) {
                return x509Certificate2;
            }
            if (x509Certificate == null || !wt.MY3jR.eLbhX59K(bArrIvfTYNl, calcKeyHash(messageDigestELbhX59K, x509Certificate.getPublicKey()))) {
                return null;
            }
            return x509Certificate;
        }
        N1vNRFSd n1vNRFSd = p667vr.AAnYcst.yiLiUsMh;
        p637ur.RFQ3AA8 rfq3aa8DUI84 = p637ur.RFQ3AA8.dUI84(n1vNRFSd, hicDZWIvfTYNl.dUI84());
        if (x509Certificate2 != null && rfq3aa8DUI84.equals(p637ur.RFQ3AA8.dUI84(n1vNRFSd, x509Certificate2.getSubjectX500Principal().getEncoded()))) {
            return x509Certificate2;
        }
        if (x509Certificate == null || !rfq3aa8DUI84.equals(p637ur.RFQ3AA8.dUI84(n1vNRFSd, x509Certificate.getSubjectX500Principal().getEncoded()))) {
            return null;
        }
        return x509Certificate;
    }

    private static boolean responderMatches(HicDZW hicDZW, X509Certificate x509Certificate, RFQ3AA8 rfq3aa8) throws NoSuchAlgorithmException, NoSuchProviderException {
        byte[] bArrIvfTYNl = hicDZW.ivfTYNl();
        if (bArrIvfTYNl != null) {
            return wt.MY3jR.eLbhX59K(bArrIvfTYNl, calcKeyHash(rfq3aa8.eLbhX59K("SHA1"), x509Certificate.getPublicKey()));
        }
        N1vNRFSd n1vNRFSd = p667vr.AAnYcst.yiLiUsMh;
        return p637ur.RFQ3AA8.dUI84(n1vNRFSd, hicDZW.dUI84()).equals(p637ur.RFQ3AA8.dUI84(n1vNRFSd, x509Certificate.getSubjectX500Principal().getEncoded()));
    }

    public static boolean validatedOcspResponse(p456or.MY3jR mY3jR, U080F u080f, byte[] bArr, X509Certificate x509Certificate, RFQ3AA8 rfq3aa8) throws CertPathValidatorException {
        try {
            AliKj1I aliKj1IZDWsfFRp = mY3jR.zDWsfFRp();
            Signature signatureCreateSignature = rfq3aa8.createSignature(getSignatureName(mY3jR.qLLw0g()));
            X509Certificate signerCert = getSignerCert(mY3jR, u080f.zDWsfFRp(), x509Certificate, rfq3aa8);
            if (signerCert == null && aliKj1IZDWsfFRp == null) {
                throw new CertPathValidatorException("OCSP responder certificate not found");
            }
            if (signerCert != null) {
                signatureCreateSignature.initVerify(signerCert.getPublicKey());
            } else {
                X509Certificate x509Certificate2 = (X509Certificate) rfq3aa8.zDWsfFRp("X.509").generateCertificate(new ByteArrayInputStream(aliKj1IZDWsfFRp.ceTXybVl(0).toASN1Primitive().getEncoded()));
                x509Certificate2.verify(u080f.zDWsfFRp().getPublicKey());
                x509Certificate2.checkValidity(u080f.ivfTYNl());
                if (!responderMatches(mY3jR.q1ORKN().ivfTYNl(), x509Certificate2, rfq3aa8)) {
                    throw new CertPathValidatorException("responder certificate does not match responderID", null, u080f.eszJ2B0a(), u080f.aXYSYCVY());
                }
                List<String> extendedKeyUsage = x509Certificate2.getExtendedKeyUsage();
                if (extendedKeyUsage == null || !extendedKeyUsage.contains(ItX6BnZf.ca3iT.zDWsfFRp())) {
                    throw new CertPathValidatorException("responder certificate not valid for signing OCSP responses", null, u080f.eszJ2B0a(), u080f.aXYSYCVY());
                }
                signatureCreateSignature.initVerify(x509Certificate2);
            }
            signatureCreateSignature.update(mY3jR.q1ORKN().eLbhX59K(ASN1Encoding.DER));
            if (!signatureCreateSignature.verify(mY3jR.dUI84().ceTXybVl())) {
                return false;
            }
            if (bArr != null && !wt.MY3jR.eLbhX59K(bArr, mY3jR.q1ORKN().dUI84().zDWsfFRp(p456or.LNd998w.eLbhX59K).dUI84().egsKh())) {
                throw new CertPathValidatorException("nonce mismatch in OCSP response", null, u080f.eszJ2B0a(), u080f.aXYSYCVY());
            }
            return true;
        } catch (IOException e10) {
            throw new CertPathValidatorException("OCSP response failure: " + e10.getMessage(), e10, u080f.eszJ2B0a(), u080f.aXYSYCVY());
        } catch (CertPathValidatorException e11) {
            throw e11;
        } catch (GeneralSecurityException e12) {
            throw new CertPathValidatorException("OCSP response failure: " + e12.getMessage(), e12, u080f.eszJ2B0a(), u080f.aXYSYCVY());
        }
    }

    @Override // p335ks.SFMiYa
    public void check(Certificate certificate) throws CertPathValidatorException {
        byte[] bArr;
        boolean z10;
        X509Certificate x509Certificate = (X509Certificate) certificate;
        Map<X509Certificate, byte[]> ocspResponses = this.parent.getOcspResponses();
        URI ocspResponder = this.parent.getOcspResponder();
        if (ocspResponder == null) {
            if (this.ocspURL != null) {
                try {
                    ocspResponder = new URI(this.ocspURL);
                } catch (URISyntaxException e10) {
                    throw new CertPathValidatorException("configuration error: " + e10.getMessage(), e10, this.parameters.eszJ2B0a(), this.parameters.aXYSYCVY());
                }
            } else {
                ocspResponder = getOcspResponderURI(x509Certificate);
            }
        }
        URI uri = ocspResponder;
        if (ocspResponses.get(x509Certificate) != null || uri == null) {
            List<Extension> ocspExtensions = this.parent.getOcspExtensions();
            bArr = null;
            for (int i10 = 0; i10 != ocspExtensions.size(); i10++) {
                Extension extension = ocspExtensions.get(i10);
                byte[] value = extension.getValue();
                if (p456or.LNd998w.eLbhX59K.d3penA().equals(extension.getId())) {
                    bArr = value;
                }
            }
            z10 = false;
        } else {
            if (this.ocspURL == null && this.parent.getOcspResponder() == null && !this.isEnabledOCSP) {
                throw new RecoverableCertPathValidatorException("OCSP disabled by \"ocsp.enable\" setting", null, this.parameters.eszJ2B0a(), this.parameters.aXYSYCVY());
            }
            try {
                ocspResponses.put(x509Certificate, OcspCache.getOcspResponse(createCertID(new p696wr.AAnYcst(AAnYcst.rjljd6i), extractCert(), new VI3TfJlk(x509Certificate.getSerialNumber())), this.parameters, uri, this.parent.getOcspResponderCert(), this.parent.getOcspExtensions(), this.helper).getEncoded());
                z10 = true;
                bArr = null;
            } catch (IOException e11) {
                throw new CertPathValidatorException("unable to encode OCSP response", e11, this.parameters.eszJ2B0a(), this.parameters.aXYSYCVY());
            }
        }
        if (ocspResponses.isEmpty()) {
            throw new RecoverableCertPathValidatorException("no OCSP response found for any certificate", null, this.parameters.eszJ2B0a(), this.parameters.aXYSYCVY());
        }
        p456or.XbU7b xbU7bZDWsfFRp = p456or.XbU7b.zDWsfFRp(ocspResponses.get(x509Certificate));
        VI3TfJlk vI3TfJlk = new VI3TfJlk(x509Certificate.getSerialNumber());
        if (xbU7bZDWsfFRp == null) {
            throw new RecoverableCertPathValidatorException("no OCSP response found for certificate", null, this.parameters.eszJ2B0a(), this.parameters.aXYSYCVY());
        }
        if (xbU7bZDWsfFRp.dUI84().ivfTYNl() != 0) {
            throw new CertPathValidatorException("OCSP response failed: " + xbU7bZDWsfFRp.dUI84().dUI84(), null, this.parameters.eszJ2B0a(), this.parameters.aXYSYCVY());
        }
        JQAVH jqavhIvfTYNl = JQAVH.ivfTYNl(xbU7bZDWsfFRp.ivfTYNl());
        if (jqavhIvfTYNl.qLLw0g().mTWLV(p456or.LNd998w.aXYSYCVY)) {
            try {
                p456or.MY3jR mY3jRIvfTYNl = p456or.MY3jR.ivfTYNl(jqavhIvfTYNl.dUI84().egsKh());
                if (!z10 && !validatedOcspResponse(mY3jRIvfTYNl, this.parameters, bArr, this.parent.getOcspResponderCert(), this.helper)) {
                    return;
                }
                AliKj1I aliKj1IQLLw0g = Lx1jI.zDWsfFRp(mY3jRIvfTYNl.q1ORKN()).qLLw0g();
                p456or.AAnYcst aAnYcstCreateCertID = null;
                for (int i11 = 0; i11 != aliKj1IQLLw0g.size(); i11++) {
                    p456or.SFMiYa sFMiYaDUI84 = p456or.SFMiYa.dUI84(aliKj1IQLLw0g.ceTXybVl(i11));
                    if (vI3TfJlk.mTWLV(sFMiYaDUI84.zDWsfFRp().dUI84())) {
                        Bv3FS bv3FSQLLw0g = sFMiYaDUI84.qLLw0g();
                        if (bv3FSQLLw0g != null && this.parameters.ivfTYNl().after(bv3FSQLLw0g.ceTXybVl())) {
                            throw new p517qs.AAnYcst("OCSP response expired");
                        }
                        if (aAnYcstCreateCertID == null || !aAnYcstCreateCertID.zDWsfFRp().equals(sFMiYaDUI84.zDWsfFRp().zDWsfFRp())) {
                            aAnYcstCreateCertID = createCertID(sFMiYaDUI84.zDWsfFRp(), extractCert(), vI3TfJlk);
                        }
                        if (aAnYcstCreateCertID.equals(sFMiYaDUI84.zDWsfFRp())) {
                            if (sFMiYaDUI84.ivfTYNl().dUI84() == 0) {
                                return;
                            }
                            if (sFMiYaDUI84.ivfTYNl().dUI84() != 1) {
                                throw new CertPathValidatorException("certificate revoked, details unknown", null, this.parameters.eszJ2B0a(), this.parameters.aXYSYCVY());
                            }
                            p456or.Bv3FS bv3FSIvfTYNl = p456or.Bv3FS.ivfTYNl(sFMiYaDUI84.ivfTYNl().ivfTYNl());
                            throw new CertPathValidatorException("certificate revoked, reason=(" + bv3FSIvfTYNl.dUI84() + "), date=" + bv3FSIvfTYNl.qLLw0g().ceTXybVl(), null, this.parameters.eszJ2B0a(), this.parameters.aXYSYCVY());
                        }
                    }
                }
            } catch (CertPathValidatorException e12) {
                throw e12;
            } catch (Exception e13) {
                throw new CertPathValidatorException("unable to process OCSP response", e13, this.parameters.eszJ2B0a(), this.parameters.aXYSYCVY());
            }
        }
    }

    public List<CertPathValidatorException> getSoftFailExceptions() {
        return null;
    }

    public Set<String> getSupportedExtensions() {
        return null;
    }

    public void init(boolean z10) throws CertPathValidatorException {
        if (z10) {
            throw new CertPathValidatorException("forward checking not supported");
        }
        this.parameters = null;
        this.isEnabledOCSP = wt.U080F.zDWsfFRp("ocsp.enable");
        this.ocspURL = wt.U080F.eLbhX59K("ocsp.responderURL");
    }

    @Override // p335ks.SFMiYa
    public void initialize(U080F u080f) {
        this.parameters = u080f;
        this.isEnabledOCSP = wt.U080F.zDWsfFRp("ocsp.enable");
        this.ocspURL = wt.U080F.eLbhX59K("ocsp.responderURL");
    }

    public boolean isForwardCheckingSupported() {
        return false;
    }

    private p456or.AAnYcst createCertID(p696wr.AAnYcst aAnYcst, p696wr.SFMiYa sFMiYa, VI3TfJlk vI3TfJlk) throws CertPathValidatorException {
        try {
            MessageDigest messageDigestELbhX59K = this.helper.eLbhX59K(LNd998w.aXYSYCVY(aAnYcst.zDWsfFRp()));
            return new p456or.AAnYcst(aAnYcst, new BcXKTU(messageDigestELbhX59K.digest(sFMiYa.c1pvtY().eLbhX59K(ASN1Encoding.DER))), new BcXKTU(messageDigestELbhX59K.digest(sFMiYa.eImdmIyv().dUI84().wtGiK9b())), vI3TfJlk);
        } catch (Exception e10) {
            throw new CertPathValidatorException("problem creating ID: " + e10, e10);
        }
    }

    public void setParameter(String str, Object obj) {
    }
}
