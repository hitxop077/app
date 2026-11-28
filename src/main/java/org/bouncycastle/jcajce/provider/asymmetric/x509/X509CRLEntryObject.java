package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRLException;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.GU39Hcg;
import p211gr.JmXmcSi;
import p211gr.U080F;
import p607tr.MY3jR;
import p637ur.RFQ3AA8;
import p696wr.H8UuVVi;
import p696wr.Jg4Z0Io9;
import p696wr.LksRT6;
import p696wr.QLaNltKD;
import p696wr.VVpVRy;
import p696wr.XR9Xco;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
class X509CRLEntryObject extends X509CRLEntry {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QLaNltKD.AAnYcst f4126c;
    private RFQ3AA8 certificateIssuer;
    private volatile int hashValue;
    private volatile boolean hashValueSet;

    public X509CRLEntryObject(QLaNltKD.AAnYcst aAnYcst) {
        this.f4126c = aAnYcst;
        this.certificateIssuer = null;
    }

    private Jg4Z0Io9 getExtension(JmXmcSi jmXmcSi) {
        XR9Xco xR9XcoZDWsfFRp = this.f4126c.zDWsfFRp();
        if (xR9XcoZDWsfFRp != null) {
            return xR9XcoZDWsfFRp.zDWsfFRp(jmXmcSi);
        }
        return null;
    }

    private Set getExtensionOIDs(boolean z10) {
        XR9Xco xR9XcoZDWsfFRp = this.f4126c.zDWsfFRp();
        if (xR9XcoZDWsfFRp == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Enumeration enumerationQLLw0g = xR9XcoZDWsfFRp.qLLw0g();
        while (enumerationQLLw0g.hasMoreElements()) {
            JmXmcSi jmXmcSi = (JmXmcSi) enumerationQLLw0g.nextElement();
            if (z10 == xR9XcoZDWsfFRp.zDWsfFRp(jmXmcSi).yxejkub()) {
                hashSet.add(jmXmcSi.d3penA());
            }
        }
        return hashSet;
    }

    private RFQ3AA8 loadCertificateIssuer(boolean z10, RFQ3AA8 rfq3aa8) {
        if (!z10) {
            return null;
        }
        Jg4Z0Io9 extension = getExtension(Jg4Z0Io9.ytgMq);
        if (extension == null) {
            return rfq3aa8;
        }
        try {
            H8UuVVi[] h8UuVViArrQLLw0g = LksRT6.dUI84(extension.q1ORKN()).qLLw0g();
            for (int i10 = 0; i10 < h8UuVViArrQLLw0g.length; i10++) {
                if (h8UuVViArrQLLw0g[i10].qLLw0g() == 4) {
                    return RFQ3AA8.ivfTYNl(h8UuVViArrQLLw0g[i10].dUI84());
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // java.security.cert.X509CRLEntry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X509CRLEntryObject)) {
            return super.equals(this);
        }
        X509CRLEntryObject x509CRLEntryObject = (X509CRLEntryObject) obj;
        if (this.hashValueSet && x509CRLEntryObject.hashValueSet && this.hashValue != x509CRLEntryObject.hashValue) {
            return false;
        }
        return this.f4126c.equals(x509CRLEntryObject.f4126c);
    }

    @Override // java.security.cert.X509CRLEntry
    public X500Principal getCertificateIssuer() {
        if (this.certificateIssuer == null) {
            return null;
        }
        try {
            return new X500Principal(this.certificateIssuer.getEncoded());
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.cert.X509Extension
    public Set getCriticalExtensionOIDs() {
        return getExtensionOIDs(true);
    }

    @Override // java.security.cert.X509CRLEntry
    public byte[] getEncoded() throws CRLException {
        try {
            return this.f4126c.eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String str) {
        Jg4Z0Io9 extension = getExtension(new JmXmcSi(str));
        if (extension == null) {
            return null;
        }
        try {
            return extension.dUI84().getEncoded();
        } catch (Exception e10) {
            throw new IllegalStateException("Exception encoding: " + e10.toString());
        }
    }

    @Override // java.security.cert.X509Extension
    public Set getNonCriticalExtensionOIDs() {
        return getExtensionOIDs(false);
    }

    @Override // java.security.cert.X509CRLEntry
    public Date getRevocationDate() {
        return this.f4126c.dUI84().zDWsfFRp();
    }

    @Override // java.security.cert.X509CRLEntry
    public BigInteger getSerialNumber() {
        return this.f4126c.qLLw0g().ceTXybVl();
    }

    @Override // java.security.cert.X509CRLEntry
    public boolean hasExtensions() {
        return this.f4126c.zDWsfFRp() != null;
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        return (criticalExtensionOIDs == null || criticalExtensionOIDs.isEmpty()) ? false : true;
    }

    @Override // java.security.cert.X509CRLEntry
    public int hashCode() {
        if (!this.hashValueSet) {
            this.hashValue = super.hashCode();
            this.hashValueSet = true;
        }
        return this.hashValue;
    }

    @Override // java.security.cert.X509CRLEntry
    public String toString() {
        Object objDUI84;
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        stringBuffer.append("      userCertificate: ");
        stringBuffer.append(getSerialNumber());
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("       revocationDate: ");
        stringBuffer.append(getRevocationDate());
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("       certificateIssuer: ");
        stringBuffer.append(getCertificateIssuer());
        stringBuffer.append(strZDWsfFRp);
        XR9Xco xR9XcoZDWsfFRp = this.f4126c.zDWsfFRp();
        if (xR9XcoZDWsfFRp != null) {
            Enumeration enumerationQLLw0g = xR9XcoZDWsfFRp.qLLw0g();
            if (enumerationQLLw0g.hasMoreElements()) {
                String str = "   crlEntryExtensions:";
                loop0: while (true) {
                    stringBuffer.append(str);
                    while (true) {
                        stringBuffer.append(strZDWsfFRp);
                        while (true) {
                            if (!enumerationQLLw0g.hasMoreElements()) {
                                break loop0;
                            }
                            JmXmcSi jmXmcSi = (JmXmcSi) enumerationQLLw0g.nextElement();
                            Jg4Z0Io9 jg4Z0Io9ZDWsfFRp = xR9XcoZDWsfFRp.zDWsfFRp(jmXmcSi);
                            if (jg4Z0Io9ZDWsfFRp.dUI84() != null) {
                                U080F u080f = new U080F(jg4Z0Io9ZDWsfFRp.dUI84().egsKh());
                                stringBuffer.append("                       critical(");
                                stringBuffer.append(jg4Z0Io9ZDWsfFRp.yxejkub());
                                stringBuffer.append(") ");
                                try {
                                    if (jmXmcSi.mTWLV(Jg4Z0Io9.ca3iT)) {
                                        objDUI84 = VVpVRy.zDWsfFRp(GU39Hcg.fk0tr(u080f.uTIfLNK0()));
                                    } else {
                                        if (jmXmcSi.mTWLV(Jg4Z0Io9.ytgMq)) {
                                            stringBuffer.append("Certificate issuer: ");
                                            objDUI84 = LksRT6.dUI84(u080f.uTIfLNK0());
                                        } else {
                                            stringBuffer.append(jmXmcSi.d3penA());
                                            stringBuffer.append(" value = ");
                                            stringBuffer.append(MY3jR.eLbhX59K(u080f.uTIfLNK0()));
                                        }
                                        stringBuffer.append(strZDWsfFRp);
                                    }
                                    stringBuffer.append(objDUI84);
                                    stringBuffer.append(strZDWsfFRp);
                                } catch (Exception unused) {
                                    stringBuffer.append(jmXmcSi.d3penA());
                                    stringBuffer.append(" value = ");
                                    str = "*****";
                                }
                            }
                        }
                    }
                }
            }
        }
        return stringBuffer.toString();
    }

    public X509CRLEntryObject(QLaNltKD.AAnYcst aAnYcst, boolean z10, RFQ3AA8 rfq3aa8) {
        this.f4126c = aAnYcst;
        this.certificateIssuer = loadCertificateIssuer(z10, rfq3aa8);
    }
}
