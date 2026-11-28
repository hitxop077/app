package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.BufferedOutputStream;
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
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import kotlin.io.ConstantsKt;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AliKj1I;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.RkdvoZ;
import p211gr.XbU7b;
import p335ks.LNd998w;
import p457os.RFQ3AA8;
import p487ps.N1vNRFSd;
import p696wr.AAnYcst;
import p696wr.FsJiNjAN;
import p696wr.LksRT6;
import p696wr.QLaNltKD;
import p696wr.SFMiYa;
import p696wr.U080F;
import p696wr.XR9Xco;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
abstract class X509CRLImpl extends X509CRL {
    protected RFQ3AA8 bcHelper;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected U080F f4127c;
    protected boolean isIndirect;
    protected String sigAlgName;
    protected byte[] sigAlgParams;

    public X509CRLImpl(RFQ3AA8 rfq3aa8, U080F u080f, String str, byte[] bArr, boolean z10) {
        this.bcHelper = rfq3aa8;
        this.f4127c = u080f;
        this.sigAlgName = str;
        this.sigAlgParams = bArr;
        this.isIndirect = z10;
    }

    private void checkSignature(PublicKey publicKey, Signature signature, XbU7b xbU7b, byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        if (!X509SignatureUtil.areEquivalentAlgorithms(this.f4127c.yxejkub(), this.f4127c.mTWLV().yxejkub())) {
            throw new CRLException("Signature algorithm on CertificateList does not match TbsCertList.");
        }
        X509SignatureUtil.setSignatureParameters(signature, xbU7b);
        signature.initVerify(publicKey);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(p397ms.RFQ3AA8.eszJ2B0a(signature), ConstantsKt.MINIMUM_BLOCK_SIZE);
            this.f4127c.mTWLV().aXYSYCVY(bufferedOutputStream, ASN1Encoding.DER);
            bufferedOutputStream.close();
            if (!signature.verify(bArr)) {
                throw new SignatureException("CRL does not verify with supplied public key.");
            }
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    private void doVerify(PublicKey publicKey, SignatureCreator signatureCreator) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException, NoSuchProviderException {
        if (!this.f4127c.yxejkub().equals(this.f4127c.mTWLV().yxejkub())) {
            throw new CRLException("Signature algorithm on CertificateList does not match TBSCertList.");
        }
        int i10 = 0;
        if ((publicKey instanceof LNd998w) && X509SignatureUtil.isCompositeAlgorithm(this.f4127c.yxejkub())) {
            List<PublicKey> publicKeys = ((LNd998w) publicKey).getPublicKeys();
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(this.f4127c.yxejkub().qLLw0g());
            AliKj1I aliKj1IEgsKh2 = AliKj1I.egsKh(this.f4127c.q1ORKN().ceTXybVl());
            boolean z10 = false;
            while (i10 != publicKeys.size()) {
                if (publicKeys.get(i10) != null) {
                    AAnYcst aAnYcstDUI84 = AAnYcst.dUI84(aliKj1IEgsKh.ceTXybVl(i10));
                    try {
                        checkSignature(publicKeys.get(i10), signatureCreator.createSignature(X509SignatureUtil.getSignatureName(aAnYcstDUI84)), aAnYcstDUI84.qLLw0g(), p211gr.AAnYcst.egsKh(aliKj1IEgsKh2.ceTXybVl(i10)).ceTXybVl());
                        e = null;
                        z10 = true;
                    } catch (SignatureException e10) {
                        e = e10;
                    }
                    if (e != null) {
                        throw e;
                    }
                }
                i10++;
            }
            if (!z10) {
                throw new InvalidKeyException("no matching key found");
            }
            return;
        }
        if (!X509SignatureUtil.isCompositeAlgorithm(this.f4127c.yxejkub())) {
            Signature signatureCreateSignature = signatureCreator.createSignature(getSigAlgName());
            byte[] bArr = this.sigAlgParams;
            if (bArr == null) {
                checkSignature(publicKey, signatureCreateSignature, null, getSignature());
                return;
            }
            try {
                checkSignature(publicKey, signatureCreateSignature, RkdvoZ.sMxPLer(bArr), getSignature());
                return;
            } catch (IOException e11) {
                throw new SignatureException("cannot decode signature parameters: " + e11.getMessage());
            }
        }
        AliKj1I aliKj1IEgsKh3 = AliKj1I.egsKh(this.f4127c.yxejkub().qLLw0g());
        AliKj1I aliKj1IEgsKh4 = AliKj1I.egsKh(this.f4127c.q1ORKN().ceTXybVl());
        boolean z11 = false;
        while (i10 != aliKj1IEgsKh4.size()) {
            AAnYcst aAnYcstDUI85 = AAnYcst.dUI84(aliKj1IEgsKh3.ceTXybVl(i10));
            try {
                checkSignature(publicKey, signatureCreator.createSignature(X509SignatureUtil.getSignatureName(aAnYcstDUI85)), aAnYcstDUI85.qLLw0g(), p211gr.AAnYcst.egsKh(aliKj1IEgsKh4.ceTXybVl(i10)).ceTXybVl());
                e = null;
                z11 = true;
            } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
                e = null;
            } catch (SignatureException e12) {
                e = e12;
            }
            if (e != null) {
                throw e;
            }
            i10++;
        }
        if (!z11) {
            throw new InvalidKeyException("no matching key found");
        }
    }

    private Set getExtensionOIDs(boolean z10) {
        XR9Xco xR9XcoZDWsfFRp;
        if (getVersion() != 2 || (xR9XcoZDWsfFRp = this.f4127c.mTWLV().zDWsfFRp()) == null) {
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

    public static byte[] getExtensionOctets(U080F u080f, String str) {
        Jg4Z0Io9 extensionValue = getExtensionValue(u080f, str);
        if (extensionValue != null) {
            return extensionValue.egsKh();
        }
        return null;
    }

    public static Jg4Z0Io9 getExtensionValue(U080F u080f, String str) {
        p696wr.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        XR9Xco xR9XcoZDWsfFRp = u080f.mTWLV().zDWsfFRp();
        if (xR9XcoZDWsfFRp == null || (jg4Z0Io9ZDWsfFRp = xR9XcoZDWsfFRp.zDWsfFRp(new JmXmcSi(str))) == null) {
            return null;
        }
        return jg4Z0Io9ZDWsfFRp.dUI84();
    }

    private Set loadCRLEntries() {
        p696wr.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        HashSet hashSet = new HashSet();
        Enumeration enumerationQLLw0g = this.f4127c.qLLw0g();
        p637ur.RFQ3AA8 rfq3aa8IvfTYNl = null;
        while (enumerationQLLw0g.hasMoreElements()) {
            QLaNltKD.AAnYcst aAnYcst = (QLaNltKD.AAnYcst) enumerationQLLw0g.nextElement();
            hashSet.add(new X509CRLEntryObject(aAnYcst, this.isIndirect, rfq3aa8IvfTYNl));
            if (this.isIndirect && aAnYcst.q1ORKN() && (jg4Z0Io9ZDWsfFRp = aAnYcst.zDWsfFRp().zDWsfFRp(p696wr.Jg4Z0Io9.ytgMq)) != null) {
                rfq3aa8IvfTYNl = p637ur.RFQ3AA8.ivfTYNl(LksRT6.dUI84(jg4Z0Io9ZDWsfFRp.q1ORKN()).qLLw0g()[0].dUI84());
            }
        }
        return hashSet;
    }

    @Override // java.security.cert.X509Extension
    public Set getCriticalExtensionOIDs() {
        return getExtensionOIDs(true);
    }

    @Override // java.security.cert.X509CRL
    public Principal getIssuerDN() {
        return new N1vNRFSd(p637ur.RFQ3AA8.ivfTYNl(this.f4127c.ivfTYNl().toASN1Primitive()));
    }

    @Override // java.security.cert.X509CRL
    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.f4127c.ivfTYNl().getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509CRL
    public Date getNextUpdate() {
        FsJiNjAN fsJiNjANDUI84 = this.f4127c.dUI84();
        if (fsJiNjANDUI84 == null) {
            return null;
        }
        return fsJiNjANDUI84.zDWsfFRp();
    }

    @Override // java.security.cert.X509Extension
    public Set getNonCriticalExtensionOIDs() {
        return getExtensionOIDs(false);
    }

    @Override // java.security.cert.X509CRL
    public X509CRLEntry getRevokedCertificate(BigInteger bigInteger) {
        p696wr.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        Enumeration enumerationQLLw0g = this.f4127c.qLLw0g();
        p637ur.RFQ3AA8 rfq3aa8IvfTYNl = null;
        while (enumerationQLLw0g.hasMoreElements()) {
            QLaNltKD.AAnYcst aAnYcst = (QLaNltKD.AAnYcst) enumerationQLLw0g.nextElement();
            if (aAnYcst.qLLw0g().myMyVU(bigInteger)) {
                return new X509CRLEntryObject(aAnYcst, this.isIndirect, rfq3aa8IvfTYNl);
            }
            if (this.isIndirect && aAnYcst.q1ORKN() && (jg4Z0Io9ZDWsfFRp = aAnYcst.zDWsfFRp().zDWsfFRp(p696wr.Jg4Z0Io9.ytgMq)) != null) {
                rfq3aa8IvfTYNl = p637ur.RFQ3AA8.ivfTYNl(LksRT6.dUI84(jg4Z0Io9ZDWsfFRp.q1ORKN()).qLLw0g()[0].dUI84());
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
        return this.f4127c.yxejkub().zDWsfFRp().d3penA();
    }

    @Override // java.security.cert.X509CRL
    public byte[] getSigAlgParams() {
        return MY3jR.oZ7qYn(this.sigAlgParams);
    }

    @Override // java.security.cert.X509CRL
    public byte[] getSignature() {
        return this.f4127c.q1ORKN().ceTXybVl();
    }

    @Override // java.security.cert.X509CRL
    public byte[] getTBSCertList() throws CRLException {
        try {
            return this.f4127c.mTWLV().eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new CRLException(e10.toString());
        }
    }

    @Override // java.security.cert.X509CRL
    public Date getThisUpdate() {
        return this.f4127c.sMxPLer().zDWsfFRp();
    }

    @Override // java.security.cert.X509CRL
    public int getVersion() {
        return this.f4127c.c1pvtY();
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        Set criticalExtensionOIDs = getCriticalExtensionOIDs();
        if (criticalExtensionOIDs == null) {
            return false;
        }
        criticalExtensionOIDs.remove(p696wr.Jg4Z0Io9.sRtu3PUY.d3penA());
        criticalExtensionOIDs.remove(p696wr.Jg4Z0Io9.cOkM2.d3penA());
        return !criticalExtensionOIDs.isEmpty();
    }

    @Override // java.security.cert.CRL
    public boolean isRevoked(Certificate certificate) {
        p637ur.RFQ3AA8 rfq3aa8QLLw0g;
        p696wr.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        if (!certificate.getType().equals("X.509")) {
            throw new IllegalArgumentException("X.509 CRL used with non X.509 Cert");
        }
        Enumeration enumerationQLLw0g = this.f4127c.qLLw0g();
        p637ur.RFQ3AA8 rfq3aa8IvfTYNl = this.f4127c.ivfTYNl();
        if (enumerationQLLw0g.hasMoreElements()) {
            X509Certificate x509Certificate = (X509Certificate) certificate;
            BigInteger serialNumber = x509Certificate.getSerialNumber();
            while (enumerationQLLw0g.hasMoreElements()) {
                QLaNltKD.AAnYcst aAnYcstIvfTYNl = QLaNltKD.AAnYcst.ivfTYNl(enumerationQLLw0g.nextElement());
                if (this.isIndirect && aAnYcstIvfTYNl.q1ORKN() && (jg4Z0Io9ZDWsfFRp = aAnYcstIvfTYNl.zDWsfFRp().zDWsfFRp(p696wr.Jg4Z0Io9.ytgMq)) != null) {
                    rfq3aa8IvfTYNl = p637ur.RFQ3AA8.ivfTYNl(LksRT6.dUI84(jg4Z0Io9ZDWsfFRp.q1ORKN()).qLLw0g()[0].dUI84());
                }
                if (aAnYcstIvfTYNl.qLLw0g().myMyVU(serialNumber)) {
                    if (certificate instanceof X509Certificate) {
                        rfq3aa8QLLw0g = p637ur.RFQ3AA8.ivfTYNl(x509Certificate.getIssuerX500Principal().getEncoded());
                    } else {
                        try {
                            rfq3aa8QLLw0g = SFMiYa.dUI84(certificate.getEncoded()).qLLw0g();
                        } catch (CertificateEncodingException e10) {
                            throw new IllegalArgumentException("Cannot process certificate: " + e10.getMessage());
                        }
                    }
                    return rfq3aa8IvfTYNl.equals(rfq3aa8QLLw0g);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0081  */
    /* JADX WARN: Code duplicated, block: B:16:0x00b7 A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:14:0x00af, B:16:0x00b7, B:17:0x00c8, B:18:0x00cb, B:19:0x00cf, B:21:0x00d7, B:22:0x00f9, B:23:0x00fd, B:25:0x0105, B:26:0x010e, B:28:0x0116, B:29:0x011f, B:31:0x0127, B:32:0x0130), top: B:43:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:19:0x00cf A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:14:0x00af, B:16:0x00b7, B:17:0x00c8, B:18:0x00cb, B:19:0x00cf, B:21:0x00d7, B:22:0x00f9, B:23:0x00fd, B:25:0x0105, B:26:0x010e, B:28:0x0116, B:29:0x011f, B:31:0x0127, B:32:0x0130), top: B:43:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:21:0x00d7 A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:14:0x00af, B:16:0x00b7, B:17:0x00c8, B:18:0x00cb, B:19:0x00cf, B:21:0x00d7, B:22:0x00f9, B:23:0x00fd, B:25:0x0105, B:26:0x010e, B:28:0x0116, B:29:0x011f, B:31:0x0127, B:32:0x0130), top: B:43:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00fd A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:14:0x00af, B:16:0x00b7, B:17:0x00c8, B:18:0x00cb, B:19:0x00cf, B:21:0x00d7, B:22:0x00f9, B:23:0x00fd, B:25:0x0105, B:26:0x010e, B:28:0x0116, B:29:0x011f, B:31:0x0127, B:32:0x0130), top: B:43:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0105 A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:14:0x00af, B:16:0x00b7, B:17:0x00c8, B:18:0x00cb, B:19:0x00cf, B:21:0x00d7, B:22:0x00f9, B:23:0x00fd, B:25:0x0105, B:26:0x010e, B:28:0x0116, B:29:0x011f, B:31:0x0127, B:32:0x0130), top: B:43:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:26:0x010e A[Catch: Exception -> 0x0143, TryCatch #0 {Exception -> 0x0143, blocks: (B:14:0x00af, B:16:0x00b7, B:17:0x00c8, B:18:0x00cb, B:19:0x00cf, B:21:0x00d7, B:22:0x00f9, B:23:0x00fd, B:25:0x0105, B:26:0x010e, B:28:0x0116, B:29:0x011f, B:31:0x0127, B:32:0x0130), top: B:43:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0091 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:34:0x0143
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // java.security.cert.CRL
    public java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.toString():java.lang.String");
    }

    @Override // java.security.cert.X509CRL
    public void verify(PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException, NoSuchProviderException {
        doVerify(publicKey, new SignatureCreator() { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.1
            @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
            public Signature createSignature(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
                try {
                    return X509CRLImpl.this.bcHelper.createSignature(str);
                } catch (Exception unused) {
                    return Signature.getInstance(str);
                }
            }
        });
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String str) {
        Jg4Z0Io9 extensionValue = getExtensionValue(this.f4127c, str);
        if (extensionValue == null) {
            return null;
        }
        try {
            return extensionValue.getEncoded();
        } catch (Exception e10) {
            throw new IllegalStateException("error parsing " + e10.toString());
        }
    }

    @Override // java.security.cert.X509CRL
    public void verify(PublicKey publicKey, final String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException, NoSuchProviderException {
        doVerify(publicKey, new SignatureCreator() { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.2
            @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
            public Signature createSignature(String str2) throws NoSuchAlgorithmException, NoSuchProviderException {
                String str3 = str;
                return str3 != null ? Signature.getInstance(str2, str3) : Signature.getInstance(str2);
            }
        });
    }

    @Override // java.security.cert.X509CRL
    public void verify(PublicKey publicKey, final Provider provider) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        try {
            doVerify(publicKey, new SignatureCreator() { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CRLImpl.3
                @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
                public Signature createSignature(String str) throws NoSuchAlgorithmException, NoSuchProviderException {
                    return provider != null ? Signature.getInstance(X509CRLImpl.this.getSigAlgName(), provider) : Signature.getInstance(X509CRLImpl.this.getSigAlgName());
                }
            });
        } catch (NoSuchProviderException e10) {
            throw new NoSuchAlgorithmException("provider issue: " + e10.getMessage());
        }
    }
}
