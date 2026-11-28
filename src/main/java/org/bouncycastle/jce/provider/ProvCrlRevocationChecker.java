package org.bouncycastle.jce.provider;

import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Date;
import p335ks.SFMiYa;
import p335ks.U080F;
import p457os.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
class ProvCrlRevocationChecker implements SFMiYa {
    private Date currentDate = null;
    private final RFQ3AA8 helper;
    private U080F params;

    public ProvCrlRevocationChecker(RFQ3AA8 rfq3aa8) {
        this.helper = rfq3aa8;
    }

    @Override // p335ks.SFMiYa
    public void check(Certificate certificate) throws CertPathValidatorException {
        try {
            U080F u080f = this.params;
            RFC3280CertPathUtilities.checkCRLs(u080f, u080f.eLbhX59K(), this.currentDate, this.params.ivfTYNl(), (X509Certificate) certificate, this.params.zDWsfFRp(), this.params.osx7Pl0E(), this.params.eszJ2B0a().getCertificates(), this.helper);
        } catch (AnnotatedException e10) {
            throw new CertPathValidatorException(e10.getMessage(), e10.getCause() != null ? e10.getCause() : e10, this.params.eszJ2B0a(), this.params.aXYSYCVY());
        }
    }

    public void init(boolean z10) throws CertPathValidatorException {
        if (z10) {
            throw new CertPathValidatorException("forward checking not supported");
        }
        this.params = null;
        this.currentDate = new Date();
    }

    @Override // p335ks.SFMiYa
    public void initialize(U080F u080f) {
        this.params = u080f;
        this.currentDate = new Date();
    }

    public void setParameter(String str, Object obj) {
    }
}
