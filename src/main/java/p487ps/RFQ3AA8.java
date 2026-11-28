package p487ps;

import java.io.IOException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import p211gr.RkdvoZ;
import p696wr.CWlPQz9u;
import p696wr.ZQB7k;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RFQ3AA8 {
    public static N1vNRFSd aXYSYCVY(X509Certificate x509Certificate) throws CertificateEncodingException {
        try {
            return new N1vNRFSd(ZQB7k.yxejkub(CWlPQz9u.zDWsfFRp(RkdvoZ.sMxPLer(x509Certificate.getTBSCertificate())).dUI84()));
        } catch (IOException e10) {
            throw new CertificateEncodingException(e10.toString());
        }
    }

    public static N1vNRFSd eszJ2B0a(X509Certificate x509Certificate) throws CertificateEncodingException {
        try {
            return new N1vNRFSd(ZQB7k.yxejkub(CWlPQz9u.zDWsfFRp(RkdvoZ.sMxPLer(x509Certificate.getTBSCertificate())).ivfTYNl()));
        } catch (IOException e10) {
            throw new CertificateEncodingException(e10.toString());
        }
    }
}
