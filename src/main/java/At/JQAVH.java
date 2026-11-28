package At;

import java.security.cert.X509Certificate;
import org.bouncycastle.jce.provider.X509CertificateObject;
import p696wr.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH {
    public X509Certificate aXYSYCVY;
    public X509Certificate eLbhX59K;
    public final p457os.RFQ3AA8 eszJ2B0a = new p457os.MY3jR();

    public JQAVH(VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk.zDWsfFRp() != null) {
            this.aXYSYCVY = new X509CertificateObject(vI3TfJlk.zDWsfFRp());
        }
        if (vI3TfJlk.dUI84() != null) {
            this.eLbhX59K = new X509CertificateObject(vI3TfJlk.dUI84());
        }
    }

    public X509Certificate aXYSYCVY() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj == null || !(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        X509Certificate x509Certificate = this.aXYSYCVY;
        if (x509Certificate != null) {
            zEquals = x509Certificate.equals(jqavh.aXYSYCVY);
        } else {
            zEquals = jqavh.aXYSYCVY == null;
        }
        X509Certificate x509Certificate2 = this.eLbhX59K;
        X509Certificate x509Certificate3 = jqavh.eLbhX59K;
        if (x509Certificate2 != null) {
            zEquals2 = x509Certificate2.equals(x509Certificate3);
        } else {
            zEquals2 = x509Certificate3 == null;
        }
        return zEquals && zEquals2;
    }

    public X509Certificate eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        X509Certificate x509Certificate = this.aXYSYCVY;
        int iHashCode = x509Certificate != null ? (-1) ^ x509Certificate.hashCode() : -1;
        X509Certificate x509Certificate2 = this.eLbhX59K;
        if (x509Certificate2 != null) {
            return x509Certificate2.hashCode() ^ (iHashCode * 17);
        }
        return iHashCode;
    }
}
