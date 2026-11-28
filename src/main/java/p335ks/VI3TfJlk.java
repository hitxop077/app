package p335ks;

import java.io.IOException;
import java.security.cert.CertSelector;
import java.security.cert.CertStore;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;
import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
public class VI3TfJlk implements wt.VI3TfJlk {
    public final CertSelector njNibPNp;

    public static class AAnYcst {
        public final CertSelector eszJ2B0a;

        public AAnYcst(CertSelector certSelector) {
            this.eszJ2B0a = (CertSelector) certSelector.clone();
        }

        public VI3TfJlk eszJ2B0a() {
            return new VI3TfJlk(this.eszJ2B0a);
        }
    }

    public static class RFQ3AA8 extends X509CertSelector {
        public final VI3TfJlk njNibPNp;

        public RFQ3AA8(VI3TfJlk vI3TfJlk) {
            this.njNibPNp = vI3TfJlk;
            if (vI3TfJlk.njNibPNp instanceof X509CertSelector) {
                X509CertSelector x509CertSelector = (X509CertSelector) vI3TfJlk.njNibPNp;
                setAuthorityKeyIdentifier(x509CertSelector.getAuthorityKeyIdentifier());
                setBasicConstraints(x509CertSelector.getBasicConstraints());
                setCertificate(x509CertSelector.getCertificate());
                setCertificateValid(x509CertSelector.getCertificateValid());
                setKeyUsage(x509CertSelector.getKeyUsage());
                setMatchAllSubjectAltNames(x509CertSelector.getMatchAllSubjectAltNames());
                setPrivateKeyValid(x509CertSelector.getPrivateKeyValid());
                setSerialNumber(x509CertSelector.getSerialNumber());
                setSubjectKeyIdentifier(x509CertSelector.getSubjectKeyIdentifier());
                setSubjectPublicKey(x509CertSelector.getSubjectPublicKey());
                try {
                    setExtendedKeyUsage(x509CertSelector.getExtendedKeyUsage());
                    setIssuer(x509CertSelector.getIssuerAsBytes());
                    setNameConstraints(x509CertSelector.getNameConstraints());
                    setPathToNames(x509CertSelector.getPathToNames());
                    setPolicy(x509CertSelector.getPolicy());
                    setSubject(x509CertSelector.getSubjectAsBytes());
                    setSubjectAlternativeNames(x509CertSelector.getSubjectAlternativeNames());
                    setSubjectPublicKeyAlgID(x509CertSelector.getSubjectPublicKeyAlgID());
                } catch (IOException e10) {
                    throw new IllegalStateException("base selector invalid: " + e10.getMessage(), e10);
                }
            }
        }

        @Override // java.security.cert.X509CertSelector, java.security.cert.CertSelector
        public boolean match(Certificate certificate) {
            VI3TfJlk vI3TfJlk = this.njNibPNp;
            if (vI3TfJlk == null) {
                return certificate != null;
            }
            return vI3TfJlk.match(certificate);
        }
    }

    public VI3TfJlk(CertSelector certSelector) {
        this.njNibPNp = certSelector;
    }

    public static Collection eLbhX59K(VI3TfJlk vI3TfJlk, CertStore certStore) {
        return certStore.getCertificates(new RFQ3AA8(vI3TfJlk));
    }

    public Certificate aXYSYCVY() {
        CertSelector certSelector = this.njNibPNp;
        if (certSelector instanceof X509CertSelector) {
            return ((X509CertSelector) certSelector).getCertificate();
        }
        return null;
    }

    public Object clone() {
        return new VI3TfJlk(this.njNibPNp);
    }

    @Override // wt.VI3TfJlk
    public boolean match(Certificate certificate) {
        return this.njNibPNp.match(certificate);
    }
}
