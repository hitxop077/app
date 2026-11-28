package At;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AliKj1I;
import p211gr.JmXmcSi;
import p696wr.Jg4Z0Io9;
import p696wr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class U080F implements XbU7b {
    public Date gmzPK;
    public p696wr.XbU7b njNibPNp;
    public Date vo5p9AUA;

    public U080F(InputStream inputStream) {
        this(osx7Pl0E(inputStream));
    }

    public static p696wr.XbU7b osx7Pl0E(InputStream inputStream) throws IOException {
        try {
            return p696wr.XbU7b.ivfTYNl(new p211gr.U080F(inputStream).uTIfLNK0());
        } catch (IOException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new IOException("exception decoding certificate structure: " + e11.toString());
        }
    }

    @Override // At.XbU7b
    public LNd998w[] aXYSYCVY(String str) {
        AliKj1I aliKj1IIvfTYNl = this.njNibPNp.zDWsfFRp().ivfTYNl();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != aliKj1IIvfTYNl.size(); i10++) {
            LNd998w lNd998w = new LNd998w(aliKj1IIvfTYNl.ceTXybVl(i10));
            if (lNd998w.zDWsfFRp().equals(str)) {
                arrayList.add(lNd998w);
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (LNd998w[]) arrayList.toArray(new LNd998w[arrayList.size()]);
    }

    @Override // At.XbU7b
    public void checkValidity(Date date) throws CertificateNotYetValidException, CertificateExpiredException {
        if (date.after(getNotAfter())) {
            throw new CertificateExpiredException("certificate expired on " + getNotAfter());
        }
        if (date.before(ivfTYNl())) {
            throw new CertificateNotYetValidException("certificate not valid till " + ivfTYNl());
        }
    }

    @Override // At.XbU7b
    public AAnYcst eLbhX59K() {
        return new AAnYcst(this.njNibPNp.zDWsfFRp().yxejkub());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        try {
            return wt.MY3jR.eLbhX59K(getEncoded(), ((XbU7b) obj).getEncoded());
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // At.XbU7b
    public MY3jR eszJ2B0a() {
        return new MY3jR((AliKj1I) this.njNibPNp.zDWsfFRp().qLLw0g().toASN1Primitive());
    }

    @Override // java.security.cert.X509Extension
    public Set getCriticalExtensionOIDs() {
        return zDWsfFRp(true);
    }

    @Override // At.XbU7b
    public byte[] getEncoded() {
        return this.njNibPNp.getEncoded();
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String str) {
        Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        XR9Xco xR9XcoDUI84 = this.njNibPNp.zDWsfFRp().dUI84();
        if (xR9XcoDUI84 == null || (jg4Z0Io9ZDWsfFRp = xR9XcoDUI84.zDWsfFRp(new JmXmcSi(str))) == null) {
            return null;
        }
        try {
            return jg4Z0Io9ZDWsfFRp.dUI84().eLbhX59K(ASN1Encoding.DER);
        } catch (Exception e10) {
            throw new RuntimeException("error encoding " + e10.toString());
        }
    }

    @Override // java.security.cert.X509Extension
    public Set getNonCriticalExtensionOIDs() {
        return zDWsfFRp(false);
    }

    @Override // At.XbU7b
    public Date getNotAfter() {
        return this.gmzPK;
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        return (criticalExtensionOIDs == null || criticalExtensionOIDs.isEmpty()) ? false : true;
    }

    public int hashCode() {
        try {
            return wt.MY3jR.z3luKc(getEncoded());
        } catch (IOException unused) {
            return 0;
        }
    }

    public Date ivfTYNl() {
        return this.vo5p9AUA;
    }

    public final Set zDWsfFRp(boolean z10) {
        XR9Xco xR9XcoDUI84 = this.njNibPNp.zDWsfFRp().dUI84();
        if (xR9XcoDUI84 == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Enumeration enumerationQLLw0g = xR9XcoDUI84.qLLw0g();
        while (enumerationQLLw0g.hasMoreElements()) {
            JmXmcSi jmXmcSi = (JmXmcSi) enumerationQLLw0g.nextElement();
            if (xR9XcoDUI84.zDWsfFRp(jmXmcSi).yxejkub() == z10) {
                hashSet.add(jmXmcSi.d3penA());
            }
        }
        return hashSet;
    }

    public U080F(p696wr.XbU7b xbU7b) throws IOException {
        this.njNibPNp = xbU7b;
        try {
            this.gmzPK = xbU7b.zDWsfFRp().zDWsfFRp().ivfTYNl().ceTXybVl();
            this.vo5p9AUA = xbU7b.zDWsfFRp().zDWsfFRp().dUI84().ceTXybVl();
        } catch (ParseException unused) {
            throw new IOException("invalid data structure in certificate!");
        }
    }

    public U080F(byte[] bArr) {
        this(new ByteArrayInputStream(bArr));
    }
}
