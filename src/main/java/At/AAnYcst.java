package At;

import java.io.IOException;
import java.security.Principal;
import java.security.cert.CertSelector;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import javax.security.auth.x500.X500Principal;
import p696wr.H8UuVVi;
import p696wr.Kuh1mAB7;
import p696wr.LksRT6;
import wt.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements CertSelector, VI3TfJlk {
    public final p211gr.XbU7b njNibPNp;

    public AAnYcst(p696wr.RFQ3AA8 rfq3aa8) {
        this.njNibPNp = rfq3aa8.ivfTYNl();
    }

    public Principal[] aXYSYCVY() {
        Object[] objArrEszJ2B0a = eszJ2B0a();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != objArrEszJ2B0a.length; i10++) {
            Object obj = objArrEszJ2B0a[i10];
            if (obj instanceof Principal) {
                arrayList.add(obj);
            }
        }
        return (Principal[]) arrayList.toArray(new Principal[arrayList.size()]);
    }

    @Override // java.security.cert.CertSelector
    public Object clone() {
        return new AAnYcst(p696wr.RFQ3AA8.zDWsfFRp(this.njNibPNp));
    }

    public final boolean eLbhX59K(X500Principal x500Principal, LksRT6 lksRT6) {
        H8UuVVi[] h8UuVViArrQLLw0g = lksRT6.qLLw0g();
        for (int i10 = 0; i10 != h8UuVViArrQLLw0g.length; i10++) {
            H8UuVVi h8UuVVi = h8UuVViArrQLLw0g[i10];
            if (h8UuVVi.qLLw0g() == 4) {
                try {
                    if (new X500Principal(h8UuVVi.dUI84().toASN1Primitive().getEncoded()).equals(x500Principal)) {
                        return true;
                    }
                } catch (IOException unused) {
                    continue;
                }
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AAnYcst) {
            return this.njNibPNp.equals(((AAnYcst) obj).njNibPNp);
        }
        return false;
    }

    public final Object[] eszJ2B0a() {
        p211gr.XbU7b xbU7b = this.njNibPNp;
        H8UuVVi[] h8UuVViArrQLLw0g = (xbU7b instanceof Kuh1mAB7 ? ((Kuh1mAB7) xbU7b).qLLw0g() : (LksRT6) xbU7b).qLLw0g();
        ArrayList arrayList = new ArrayList(h8UuVViArrQLLw0g.length);
        for (int i10 = 0; i10 != h8UuVViArrQLLw0g.length; i10++) {
            if (h8UuVViArrQLLw0g[i10].qLLw0g() == 4) {
                try {
                    arrayList.add(new X500Principal(h8UuVViArrQLLw0g[i10].dUI84().toASN1Primitive().getEncoded()));
                } catch (IOException unused) {
                    throw new RuntimeException("badly formed Name object");
                }
            }
        }
        return arrayList.toArray(new Object[arrayList.size()]);
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // wt.VI3TfJlk
    public boolean match(Object obj) {
        if (obj instanceof X509Certificate) {
            return match((Certificate) obj);
        }
        return false;
    }

    @Override // java.security.cert.CertSelector
    public boolean match(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            return false;
        }
        X509Certificate x509Certificate = (X509Certificate) certificate;
        p211gr.XbU7b xbU7b = this.njNibPNp;
        if (xbU7b instanceof Kuh1mAB7) {
            Kuh1mAB7 kuh1mAB7 = (Kuh1mAB7) xbU7b;
            if (kuh1mAB7.zDWsfFRp() != null) {
                return kuh1mAB7.zDWsfFRp().qLLw0g().myMyVU(x509Certificate.getSerialNumber()) && eLbhX59K(x509Certificate.getIssuerX500Principal(), kuh1mAB7.zDWsfFRp().dUI84());
            }
            if (eLbhX59K(x509Certificate.getSubjectX500Principal(), kuh1mAB7.qLLw0g())) {
                return true;
            }
        } else {
            if (eLbhX59K(x509Certificate.getSubjectX500Principal(), (LksRT6) xbU7b)) {
                return true;
            }
        }
        return false;
    }
}
