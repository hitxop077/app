package At;

import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.cert.CertSelector;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p211gr.AliKj1I;
import p696wr.H8UuVVi;
import p696wr.IMpOqqn;
import p696wr.LksRT6;
import wt.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements CertSelector, VI3TfJlk {
    public final IMpOqqn njNibPNp;

    public MY3jR(AliKj1I aliKj1I) {
        this.njNibPNp = IMpOqqn.dUI84(aliKj1I);
    }

    public int aXYSYCVY() {
        if (this.njNibPNp.qLLw0g() != null) {
            return this.njNibPNp.qLLw0g().ivfTYNl().ceTXybVl();
        }
        return -1;
    }

    @Override // java.security.cert.CertSelector
    public Object clone() {
        return new MY3jR((AliKj1I) this.njNibPNp.toASN1Primitive());
    }

    public Principal[] eLbhX59K() {
        if (this.njNibPNp.ivfTYNl() != null) {
            return oZ7qYn(this.njNibPNp.ivfTYNl());
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof MY3jR) {
            return this.njNibPNp.equals(((MY3jR) obj).njNibPNp);
        }
        return false;
    }

    public String eszJ2B0a() {
        if (this.njNibPNp.qLLw0g() != null) {
            return this.njNibPNp.qLLw0g().zDWsfFRp().zDWsfFRp().d3penA();
        }
        return null;
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public final Object[] ivfTYNl(H8UuVVi[] h8UuVViArr) {
        ArrayList arrayList = new ArrayList(h8UuVViArr.length);
        for (int i10 = 0; i10 != h8UuVViArr.length; i10++) {
            if (h8UuVViArr[i10].qLLw0g() == 4) {
                try {
                    arrayList.add(new X500Principal(h8UuVViArr[i10].dUI84().toASN1Primitive().getEncoded()));
                } catch (IOException unused) {
                    throw new RuntimeException("badly formed Name object");
                }
            }
        }
        return arrayList.toArray(new Object[arrayList.size()]);
    }

    @Override // wt.VI3TfJlk
    public boolean match(Object obj) {
        if (obj instanceof X509Certificate) {
            return match((Certificate) obj);
        }
        return false;
    }

    public final Principal[] oZ7qYn(LksRT6 lksRT6) {
        Object[] objArrIvfTYNl = ivfTYNl(lksRT6.qLLw0g());
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != objArrIvfTYNl.length; i10++) {
            Object obj = objArrIvfTYNl[i10];
            if (obj instanceof Principal) {
                arrayList.add(obj);
            }
        }
        return (Principal[]) arrayList.toArray(new Principal[arrayList.size()]);
    }

    public byte[] osx7Pl0E() {
        if (this.njNibPNp.qLLw0g() != null) {
            return this.njNibPNp.qLLw0g().q1ORKN().wtGiK9b();
        }
        return null;
    }

    public BigInteger rjljd6i() {
        if (this.njNibPNp.zDWsfFRp() != null) {
            return this.njNibPNp.zDWsfFRp().qLLw0g().ceTXybVl();
        }
        return null;
    }

    public Principal[] zDWsfFRp() {
        if (this.njNibPNp.zDWsfFRp() != null) {
            return oZ7qYn(this.njNibPNp.zDWsfFRp().dUI84());
        }
        return null;
    }

    public final boolean zPJpxWz(p487ps.N1vNRFSd n1vNRFSd, LksRT6 lksRT6) {
        H8UuVVi[] h8UuVViArrQLLw0g = lksRT6.qLLw0g();
        for (int i10 = 0; i10 != h8UuVViArrQLLw0g.length; i10++) {
            H8UuVVi h8UuVVi = h8UuVViArrQLLw0g[i10];
            if (h8UuVVi.qLLw0g() == 4) {
                try {
                    if (new p487ps.N1vNRFSd(h8UuVVi.dUI84().toASN1Primitive().getEncoded()).equals(n1vNRFSd)) {
                        return true;
                    }
                } catch (IOException unused) {
                    continue;
                }
            }
        }
        return false;
    }

    @Override // java.security.cert.CertSelector
    public boolean match(Certificate certificate) throws NoSuchAlgorithmException, NoSuchProviderException {
        if (!(certificate instanceof X509Certificate)) {
            return false;
        }
        X509Certificate x509Certificate = (X509Certificate) certificate;
        try {
            if (this.njNibPNp.zDWsfFRp() != null) {
                return this.njNibPNp.zDWsfFRp().qLLw0g().myMyVU(x509Certificate.getSerialNumber()) && zPJpxWz(p487ps.RFQ3AA8.eszJ2B0a(x509Certificate), this.njNibPNp.zDWsfFRp().dUI84());
            }
            if (this.njNibPNp.ivfTYNl() != null && zPJpxWz(p487ps.RFQ3AA8.aXYSYCVY(x509Certificate), this.njNibPNp.ivfTYNl())) {
                return true;
            }
            if (this.njNibPNp.qLLw0g() != null) {
                MessageDigest messageDigest = MessageDigest.getInstance(eszJ2B0a(), BouncyCastleProvider.PROVIDER_NAME);
                int iAXYSYCVY = aXYSYCVY();
                if (iAXYSYCVY == 0) {
                    messageDigest.update(certificate.getPublicKey().getEncoded());
                } else if (iAXYSYCVY == 1) {
                    messageDigest.update(certificate.getEncoded());
                }
                wt.MY3jR.eLbhX59K(messageDigest.digest(), osx7Pl0E());
            }
            return false;
        } catch (CertificateEncodingException | Exception unused) {
        }
    }
}
