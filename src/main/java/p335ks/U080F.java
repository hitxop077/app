package p335ks;

import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.X509Certificate;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class U080F {
    public final Date aXYSYCVY;
    public final CertPath eLbhX59K;
    public final NUIvmoc eszJ2B0a;
    public final X509Certificate ivfTYNl;
    public final PublicKey osx7Pl0E;
    public final int zDWsfFRp;

    public U080F(NUIvmoc nUIvmoc, Date date, CertPath certPath, int i10, X509Certificate x509Certificate, PublicKey publicKey) {
        this.eszJ2B0a = nUIvmoc;
        this.aXYSYCVY = date;
        this.eLbhX59K = certPath;
        this.zDWsfFRp = i10;
        this.ivfTYNl = x509Certificate;
        this.osx7Pl0E = publicKey;
    }

    public int aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public NUIvmoc eLbhX59K() {
        return this.eszJ2B0a;
    }

    public CertPath eszJ2B0a() {
        return this.eLbhX59K;
    }

    public Date ivfTYNl() {
        return new Date(this.aXYSYCVY.getTime());
    }

    public PublicKey osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public X509Certificate zDWsfFRp() {
        return this.ivfTYNl;
    }
}
