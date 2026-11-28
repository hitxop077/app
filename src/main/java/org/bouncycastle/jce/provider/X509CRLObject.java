package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.JmXmcSi;
import p487ps.N1vNRFSd;
import p637ur.RFQ3AA8;
import p696wr.AliKj1I;
import p696wr.Jg4Z0Io9;
import p696wr.LksRT6;
import p696wr.QLaNltKD;
import p696wr.SFMiYa;
import p696wr.U080F;
import p696wr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public class X509CRLObject extends X509CRL {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private U080F f4141c;
    private int hashCodeValue;
    private boolean isHashCodeSet = false;
    private boolean isIndirect;
    private String sigAlgName;
    private byte[] sigAlgParams;

    public X509CRLObject(U080F u080f) throws CRLException {
        this.f4141c = u080f;
        try {
            this.sigAlgName = X509SignatureUtil.getSignatureName(u080f.yxejkub());
            if (u080f.yxejkub().qLLw0g() != null) {
                this.sigAlgParams = u080f.yxejkub().qLLw0g().toASN1Primitive().eLbhX59K(ASN1Encoding.DER);
            } else {
                this.sigAlgParams = null;
            }
            this.isIndirect = isIndirectCRL(this);
        } catch (Exception e10) {
            throw new CRLException("CRL contents invalid: " + e10);
        }
    }

    private void doVerify(PublicKey publicKey, Signature signature) throws SignatureException, NoSuchAlgorithmException, InvalidKeyException, CRLException {
        if (!this.f4141c.yxejkub().equals(this.f4141c.mTWLV().yxejkub())) {
            throw new CRLException("Signature algorithm on CertificateList does not match TBSCertList.");
        }
        signature.initVerify(publicKey);
        signature.update(getTBSCertList());
        if (!signature.verify(getSignature())) {
            throw new SignatureException("CRL does not verify with supplied public key.");
        }
    }

    private Set getExtensionOIDs(boolean z10) {
        XR9Xco xR9XcoZDWsfFRp;
        if (getVersion() != 2 || (xR9XcoZDWsfFRp = this.f4141c.mTWLV().zDWsfFRp()) == null) {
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

    public static boolean isIndirectCRL(X509CRL x509crl) throws CRLException {
        try {
            byte[] extensionValue = x509crl.getExtensionValue(Jg4Z0Io9.sRtu3PUY.d3penA());
            return extensionValue != null && AliKj1I.qLLw0g(p211gr.Jg4Z0Io9.fk0tr(extensionValue).egsKh()).yxejkub();
        } catch (Exception e10) {
            throw new ExtCRLException("Exception reading IssuingDistributionPoint", e10);
        }
    }

    private Set loadCRLEntries() {
        Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        HashSet hashSet = new HashSet();
        Enumeration enumerationQLLw0g = this.f4141c.qLLw0g();
        RFQ3AA8 rfq3aa8IvfTYNl = null;
        while (enumerationQLLw0g.hasMoreElements()) {
            QLaNltKD.AAnYcst aAnYcst = (QLaNltKD.AAnYcst) enumerationQLLw0g.nextElement();
            hashSet.add(new X509CRLEntryObject(aAnYcst, this.isIndirect, rfq3aa8IvfTYNl));
            if (this.isIndirect && aAnYcst.q1ORKN() && (jg4Z0Io9ZDWsfFRp = aAnYcst.zDWsfFRp().zDWsfFRp(Jg4Z0Io9.ytgMq)) != null) {
                rfq3aa8IvfTYNl = RFQ3AA8.ivfTYNl(LksRT6.dUI84(jg4Z0Io9ZDWsfFRp.q1ORKN()).qLLw0g()[0].dUI84());
            }
        }
        return hashSet;
    }

    @Override // java.security.cert.X509CRL
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X509CRL)) {
            return false;
        }
        if (!(obj instanceof X509CRLObject)) {
            return super.equals(obj);
        }
        X509CRLObject x509CRLObject = (X509CRLObject) obj;
        if (this.isHashCodeSet && x509CRLObject.isHashCodeSet && x509CRLObject.hashCodeValue != this.hashCodeValue) {
            return false;
        }
        return this.f4141c.equals(x509CRLObject.f4141c);
    }

    @Override // java.security.cert.X509Extension
    public Set getCriticalExtensionOIDs() {
        return getExtensionOIDs(true);
    }

    @Override // java.security.cert.X509CRL
    public byte[] getEncoded() throws CRLException {
        try {
            return this.f4141c.eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String str) {
        Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        XR9Xco xR9XcoZDWsfFRp = this.f4141c.mTWLV().zDWsfFRp();
        if (xR9XcoZDWsfFRp == null || (jg4Z0Io9ZDWsfFRp = xR9XcoZDWsfFRp.zDWsfFRp(new JmXmcSi(str))) == null) {
            return null;
        }
        try {
            return jg4Z0Io9ZDWsfFRp.dUI84().getEncoded();
        } catch (Exception e10) {
            throw new IllegalStateException("error parsing " + e10.toString());
        }
    }

    @Override // java.security.cert.X509CRL
    public Principal getIssuerDN() {
        return new N1vNRFSd(RFQ3AA8.ivfTYNl(this.f4141c.ivfTYNl().toASN1Primitive()));
    }

    @Override // java.security.cert.X509CRL
    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.f4141c.ivfTYNl().getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509CRL
    public Date getNextUpdate() {
        if (this.f4141c.dUI84() != null) {
            return this.f4141c.dUI84().zDWsfFRp();
        }
        return null;
    }

    @Override // java.security.cert.X509Extension
    public Set getNonCriticalExtensionOIDs() {
        return getExtensionOIDs(false);
    }

    @Override // java.security.cert.X509CRL
    public X509CRLEntry getRevokedCertificate(BigInteger bigInteger) {
        Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        Enumeration enumerationQLLw0g = this.f4141c.qLLw0g();
        RFQ3AA8 rfq3aa8IvfTYNl = null;
        while (enumerationQLLw0g.hasMoreElements()) {
            QLaNltKD.AAnYcst aAnYcst = (QLaNltKD.AAnYcst) enumerationQLLw0g.nextElement();
            if (aAnYcst.qLLw0g().myMyVU(bigInteger)) {
                return new X509CRLEntryObject(aAnYcst, this.isIndirect, rfq3aa8IvfTYNl);
            }
            if (this.isIndirect && aAnYcst.q1ORKN() && (jg4Z0Io9ZDWsfFRp = aAnYcst.zDWsfFRp().zDWsfFRp(Jg4Z0Io9.ytgMq)) != null) {
                rfq3aa8IvfTYNl = RFQ3AA8.ivfTYNl(LksRT6.dUI84(jg4Z0Io9ZDWsfFRp.q1ORKN()).qLLw0g()[0].dUI84());
            }
        }
        return null;
    }

    @Override // java.security.cert.X509CRL
    public Set getRevokedCertificates() {
        Set setLoadCRLEntries = loadCRLEntries();
        if (setLoadCRLEntries.isEmpty()) {
            return null;
        }
        return Collections.unmodifiableSet(setLoadCRLEntries);
    }

    @Override // java.security.cert.X509CRL
    public String getSigAlgName() {
        return this.sigAlgName;
    }

    @Override // java.security.cert.X509CRL
    public String getSigAlgOID() {
        return this.f4141c.yxejkub().zDWsfFRp().d3penA();
    }

    @Override // java.security.cert.X509CRL
    public byte[] getSigAlgParams() {
        byte[] bArr = this.sigAlgParams;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    @Override // java.security.cert.X509CRL
    public byte[] getSignature() {
        return this.f4141c.q1ORKN().ceTXybVl();
    }

    @Override // java.security.cert.X509CRL
    public byte[] getTBSCertList() throws CRLException {
        try {
            return this.f4141c.mTWLV().eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    @Override // java.security.cert.X509CRL
    public Date getThisUpdate() {
        return this.f4141c.sMxPLer().zDWsfFRp();
    }

    @Override // java.security.cert.X509CRL
    public int getVersion() {
        return this.f4141c.c1pvtY();
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        if (criticalExtensionOIDs == null) {
            return false;
        }
        criticalExtensionOIDs.remove(RFC3280CertPathUtilities.ISSUING_DISTRIBUTION_POINT);
        criticalExtensionOIDs.remove(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
        return !criticalExtensionOIDs.isEmpty();
    }

    @Override // java.security.cert.X509CRL
    public int hashCode() {
        if (!this.isHashCodeSet) {
            this.isHashCodeSet = true;
            this.hashCodeValue = super.hashCode();
        }
        return this.hashCodeValue;
    }

    @Override // java.security.cert.CRL
    public boolean isRevoked(Certificate certificate) {
        RFQ3AA8 rfq3aa8QLLw0g;
        Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        if (!certificate.getType().equals("X.509")) {
            throw new RuntimeException("X.509 CRL used with non X.509 Cert");
        }
        Enumeration enumerationQLLw0g = this.f4141c.qLLw0g();
        RFQ3AA8 rfq3aa8IvfTYNl = this.f4141c.ivfTYNl();
        if (enumerationQLLw0g != null) {
            X509Certificate x509Certificate = (X509Certificate) certificate;
            BigInteger serialNumber = x509Certificate.getSerialNumber();
            while (enumerationQLLw0g.hasMoreElements()) {
                QLaNltKD.AAnYcst aAnYcstIvfTYNl = QLaNltKD.AAnYcst.ivfTYNl(enumerationQLLw0g.nextElement());
                if (this.isIndirect && aAnYcstIvfTYNl.q1ORKN() && (jg4Z0Io9ZDWsfFRp = aAnYcstIvfTYNl.zDWsfFRp().zDWsfFRp(Jg4Z0Io9.ytgMq)) != null) {
                    rfq3aa8IvfTYNl = RFQ3AA8.ivfTYNl(LksRT6.dUI84(jg4Z0Io9ZDWsfFRp.q1ORKN()).qLLw0g()[0].dUI84());
                }
                if (aAnYcstIvfTYNl.qLLw0g().myMyVU(serialNumber)) {
                    if (certificate instanceof X509Certificate) {
                        rfq3aa8QLLw0g = RFQ3AA8.ivfTYNl(x509Certificate.getIssuerX500Principal().getEncoded());
                    } else {
                        try {
                            rfq3aa8QLLw0g = SFMiYa.dUI84(certificate.getEncoded()).qLLw0g();
                        } catch (CertificateEncodingException unused) {
                            throw new RuntimeException("Cannot process certificate");
                        }
                    }
                    return rfq3aa8IvfTYNl.equals(rfq3aa8QLLw0g);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f7 A[Catch: Exception -> 0x0183, TryCatch #0 {Exception -> 0x0183, blocks: (B:23:0x00ef, B:25:0x00f7, B:26:0x0108, B:27:0x010b, B:28:0x010f, B:30:0x0117, B:31:0x0139, B:32:0x013d, B:34:0x0145, B:35:0x014e, B:37:0x0156, B:38:0x015f, B:40:0x0167, B:41:0x0170), top: B:52:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:28:0x010f A[Catch: Exception -> 0x0183, TryCatch #0 {Exception -> 0x0183, blocks: (B:23:0x00ef, B:25:0x00f7, B:26:0x0108, B:27:0x010b, B:28:0x010f, B:30:0x0117, B:31:0x0139, B:32:0x013d, B:34:0x0145, B:35:0x014e, B:37:0x0156, B:38:0x015f, B:40:0x0167, B:41:0x0170), top: B:52:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0117 A[Catch: Exception -> 0x0183, TryCatch #0 {Exception -> 0x0183, blocks: (B:23:0x00ef, B:25:0x00f7, B:26:0x0108, B:27:0x010b, B:28:0x010f, B:30:0x0117, B:31:0x0139, B:32:0x013d, B:34:0x0145, B:35:0x014e, B:37:0x0156, B:38:0x015f, B:40:0x0167, B:41:0x0170), top: B:52:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:32:0x013d A[Catch: Exception -> 0x0183, TryCatch #0 {Exception -> 0x0183, blocks: (B:23:0x00ef, B:25:0x00f7, B:26:0x0108, B:27:0x010b, B:28:0x010f, B:30:0x0117, B:31:0x0139, B:32:0x013d, B:34:0x0145, B:35:0x014e, B:37:0x0156, B:38:0x015f, B:40:0x0167, B:41:0x0170), top: B:52:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0145 A[Catch: Exception -> 0x0183, TryCatch #0 {Exception -> 0x0183, blocks: (B:23:0x00ef, B:25:0x00f7, B:26:0x0108, B:27:0x010b, B:28:0x010f, B:30:0x0117, B:31:0x0139, B:32:0x013d, B:34:0x0145, B:35:0x014e, B:37:0x0156, B:38:0x015f, B:40:0x0167, B:41:0x0170), top: B:52:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:35:0x014e A[Catch: Exception -> 0x0183, TryCatch #0 {Exception -> 0x0183, blocks: (B:23:0x00ef, B:25:0x00f7, B:26:0x0108, B:27:0x010b, B:28:0x010f, B:30:0x0117, B:31:0x0139, B:32:0x013d, B:34:0x0145, B:35:0x014e, B:37:0x0156, B:38:0x015f, B:40:0x0167, B:41:0x0170), top: B:52:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00d1 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:43:0x0183
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // java.security.cert.CRL
    public java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 433
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.X509CRLObject.toString():java.lang.String");
    }

    @Override // java.security.cert.X509CRL
    public void verify(PublicKey publicKey) throws SignatureException, NoSuchAlgorithmException, InvalidKeyException, CRLException, NoSuchProviderException {
        Signature signature;
        try {
            signature = Signature.getInstance(getSigAlgName(), BouncyCastleProvider.PROVIDER_NAME);
        } catch (Exception unused) {
            signature = Signature.getInstance(getSigAlgName());
        }
        doVerify(publicKey, signature);
    }

    @Override // java.security.cert.X509CRL
    public void verify(PublicKey publicKey, String str) throws SignatureException, NoSuchAlgorithmException, InvalidKeyException, CRLException, NoSuchProviderException {
        doVerify(publicKey, str != null ? Signature.getInstance(getSigAlgName(), str) : Signature.getInstance(getSigAlgName()));
    }

    @Override // java.security.cert.X509CRL
    public void verify(PublicKey publicKey, Provider provider) throws SignatureException, NoSuchAlgorithmException, InvalidKeyException, CRLException {
        doVerify(publicKey, provider != null ? Signature.getInstance(getSigAlgName(), provider) : Signature.getInstance(getSigAlgName()));
    }
}
