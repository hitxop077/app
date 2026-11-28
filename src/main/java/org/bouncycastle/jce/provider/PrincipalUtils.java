package org.bouncycastle.jce.provider;

import At.XbU7b;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import p366ls.MY3jR;
import p637ur.N1vNRFSd;
import p637ur.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
class PrincipalUtils {
    public static RFQ3AA8 getCA(TrustAnchor trustAnchor) {
        return getX500Name(notNull(trustAnchor).getCA());
    }

    private static byte[] getEncoded(X500Principal x500Principal) {
        return notNull(notNull(x500Principal).getEncoded());
    }

    public static RFQ3AA8 getEncodedIssuerPrincipal(Object obj) {
        return obj instanceof X509Certificate ? getIssuerPrincipal((X509Certificate) obj) : getX500Name((X500Principal) ((XbU7b) obj).eLbhX59K().aXYSYCVY()[0]);
    }

    public static RFQ3AA8 getIssuerPrincipal(X509CRL x509crl) {
        return getX500Name(notNull(x509crl).getIssuerX500Principal());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RFQ3AA8 getSubjectPrincipal(X509Certificate x509Certificate) {
        return x509Certificate instanceof MY3jR ? notNull(((MY3jR) x509Certificate).getSubjectX500Name()) : getX500Name(notNull(x509Certificate).getSubjectX500Principal());
    }

    public static RFQ3AA8 getX500Name(X500Principal x500Principal) {
        return notNull(RFQ3AA8.ivfTYNl(getEncoded(x500Principal)));
    }

    private static TrustAnchor notNull(TrustAnchor trustAnchor) {
        if (trustAnchor != null) {
            return trustAnchor;
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RFQ3AA8 getIssuerPrincipal(X509Certificate x509Certificate) {
        return x509Certificate instanceof MY3jR ? notNull(((MY3jR) x509Certificate).getIssuerX500Name()) : getX500Name(notNull(x509Certificate).getIssuerX500Principal());
    }

    public static RFQ3AA8 getX500Name(N1vNRFSd n1vNRFSd, X500Principal x500Principal) {
        return notNull(RFQ3AA8.dUI84(n1vNRFSd, getEncoded(x500Principal)));
    }

    private static X509CRL notNull(X509CRL x509crl) {
        if (x509crl != null) {
            return x509crl;
        }
        throw new IllegalStateException();
    }

    private static X509Certificate notNull(X509Certificate x509Certificate) {
        if (x509Certificate != null) {
            return x509Certificate;
        }
        throw new IllegalStateException();
    }

    private static X500Principal notNull(X500Principal x500Principal) {
        if (x500Principal != null) {
            return x500Principal;
        }
        throw new IllegalStateException();
    }

    private static RFQ3AA8 notNull(RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        throw new IllegalStateException();
    }

    private static byte[] notNull(byte[] bArr) {
        if (bArr != null) {
            return bArr;
        }
        throw new IllegalStateException();
    }
}
