package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p181fs.W7Cnq5;
import p211gr.AliKj1I;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.RkdvoZ;
import p211gr.U080F;
import p211gr.VI3TfJlk;
import p211gr.XbU7b;
import p211gr.ZKBAd;
import p335ks.LNd998w;
import p366ls.MY3jR;
import p457os.RFQ3AA8;
import p667vr.N1vNRFSd;
import p696wr.AAnYcst;
import p696wr.GMtmhHQ;
import p696wr.H8UuVVi;
import p696wr.JQAVH;
import p696wr.SFMiYa;
import p696wr.XR9Xco;
import p696wr.YcaGN;
import wt.AXWzg4r;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
abstract class X509CertificateImpl extends X509Certificate implements MY3jR {
    protected JQAVH basicConstraints;
    protected RFQ3AA8 bcHelper;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected SFMiYa f4128c;
    protected boolean[] keyUsage;
    protected String sigAlgName;
    protected byte[] sigAlgParams;

    public X509CertificateImpl(RFQ3AA8 rfq3aa8, SFMiYa sFMiYa, JQAVH jqavh, boolean[] zArr, String str, byte[] bArr) {
        this.bcHelper = rfq3aa8;
        this.f4128c = sFMiYa;
        this.basicConstraints = jqavh;
        this.keyUsage = zArr;
        this.sigAlgName = str;
        this.sigAlgParams = bArr;
    }

    private void checkSignature(PublicKey publicKey, Signature signature, XbU7b xbU7b, byte[] bArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        if (!X509SignatureUtil.areEquivalentAlgorithms(this.f4128c.mTWLV(), this.f4128c.nyeBEo().mTWLV())) {
            throw new CertificateException("signature algorithm in TBS cert not same as outer cert");
        }
        X509SignatureUtil.setSignatureParameters(signature, xbU7b);
        signature.initVerify(publicKey);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(p397ms.RFQ3AA8.eszJ2B0a(signature), ConstantsKt.MINIMUM_BLOCK_SIZE);
            this.f4128c.nyeBEo().aXYSYCVY(bufferedOutputStream, ASN1Encoding.DER);
            bufferedOutputStream.close();
            if (!signature.verify(bArr)) {
                throw new SignatureException("certificate does not verify with supplied key");
            }
        } catch (IOException e10) {
            throw new CertificateEncodingException(e10.toString());
        }
    }

    private void doVerify(PublicKey publicKey, SignatureCreator signatureCreator) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        boolean z10 = publicKey instanceof LNd998w;
        int i10 = 0;
        if (z10 && X509SignatureUtil.isCompositeAlgorithm(this.f4128c.mTWLV())) {
            List<PublicKey> publicKeys = ((LNd998w) publicKey).getPublicKeys();
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(this.f4128c.mTWLV().qLLw0g());
            AliKj1I aliKj1IEgsKh2 = AliKj1I.egsKh(this.f4128c.yxejkub().ceTXybVl());
            boolean z11 = false;
            while (i10 != publicKeys.size()) {
                if (publicKeys.get(i10) != null) {
                    AAnYcst aAnYcstDUI84 = AAnYcst.dUI84(aliKj1IEgsKh.ceTXybVl(i10));
                    try {
                        checkSignature(publicKeys.get(i10), signatureCreator.createSignature(X509SignatureUtil.getSignatureName(aAnYcstDUI84)), aAnYcstDUI84.qLLw0g(), p211gr.AAnYcst.egsKh(aliKj1IEgsKh2.ceTXybVl(i10)).ceTXybVl());
                        e = null;
                        z11 = true;
                    } catch (SignatureException e10) {
                        e = e10;
                    }
                    if (e != null) {
                        throw e;
                    }
                }
                i10++;
            }
            if (!z11) {
                throw new InvalidKeyException("no matching key found");
            }
            return;
        }
        if (!X509SignatureUtil.isCompositeAlgorithm(this.f4128c.mTWLV())) {
            Signature signatureCreateSignature = signatureCreator.createSignature(getSigAlgName());
            if (z10) {
                LNd998w lNd998w = (LNd998w) publicKey;
                if (p181fs.RFQ3AA8.sVizei.mTWLV(lNd998w.getAlgorithmIdentifier())) {
                    List<PublicKey> publicKeys2 = lNd998w.getPublicKeys();
                    while (i10 != publicKeys2.size()) {
                        try {
                            checkSignature(publicKeys2.get(i10), signatureCreateSignature, this.f4128c.mTWLV().qLLw0g(), getSignature());
                            return;
                        } catch (InvalidKeyException unused) {
                            i10++;
                        }
                    }
                    throw new InvalidKeyException("no matching signature found");
                }
            }
            checkSignature(publicKey, signatureCreateSignature, this.f4128c.mTWLV().qLLw0g(), getSignature());
            return;
        }
        AliKj1I aliKj1IEgsKh3 = AliKj1I.egsKh(this.f4128c.mTWLV().qLLw0g());
        AliKj1I aliKj1IEgsKh4 = AliKj1I.egsKh(this.f4128c.yxejkub().ceTXybVl());
        boolean z12 = false;
        while (i10 != aliKj1IEgsKh4.size()) {
            AAnYcst aAnYcstDUI85 = AAnYcst.dUI84(aliKj1IEgsKh3.ceTXybVl(i10));
            try {
                checkSignature(publicKey, signatureCreator.createSignature(X509SignatureUtil.getSignatureName(aAnYcstDUI85)), aAnYcstDUI85.qLLw0g(), p211gr.AAnYcst.egsKh(aliKj1IEgsKh4.ceTXybVl(i10)).ceTXybVl());
                e = null;
                z12 = true;
            } catch (InvalidKeyException | NoSuchAlgorithmException unused2) {
                e = null;
            } catch (SignatureException e11) {
                e = e11;
            }
            if (e != null) {
                throw e;
            }
            i10++;
        }
        if (!z12) {
            throw new InvalidKeyException("no matching key found");
        }
    }

    private static Collection getAlternativeNames(SFMiYa sFMiYa, String str) throws CertificateParsingException {
        Object encoded;
        byte[] extensionOctets = getExtensionOctets(sFMiYa, str);
        if (extensionOctets == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Enumeration enumerationD3penA = AliKj1I.egsKh(extensionOctets).d3penA();
            while (enumerationD3penA.hasMoreElements()) {
                H8UuVVi h8UuVViIvfTYNl = H8UuVVi.ivfTYNl(enumerationD3penA.nextElement());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(HicDZW.ivfTYNl(h8UuVViIvfTYNl.qLLw0g()));
                switch (h8UuVViIvfTYNl.qLLw0g()) {
                    case 0:
                    case 3:
                    case 5:
                        encoded = h8UuVViIvfTYNl.getEncoded();
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    case 1:
                    case 2:
                    case 6:
                        encoded = ((ZKBAd) h8UuVViIvfTYNl.dUI84()).getString();
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    case 4:
                        encoded = p637ur.RFQ3AA8.dUI84(N1vNRFSd.gOqrBax, h8UuVViIvfTYNl.dUI84()).toString();
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    case 7:
                        try {
                            encoded = InetAddress.getByAddress(Jg4Z0Io9.fk0tr(h8UuVViIvfTYNl.dUI84()).egsKh()).getHostAddress();
                            arrayList2.add(encoded);
                            arrayList.add(Collections.unmodifiableList(arrayList2));
                        } catch (UnknownHostException unused) {
                        }
                        break;
                    case 8:
                        encoded = JmXmcSi.sgXstV(h8UuVViIvfTYNl.dUI84()).d3penA();
                        arrayList2.add(encoded);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                        break;
                    default:
                        throw new IOException("Bad tag number: " + h8UuVViIvfTYNl.qLLw0g());
                }
            }
            if (arrayList.size() == 0) {
                return null;
            }
            return Collections.unmodifiableCollection(arrayList);
        } catch (Exception e10) {
            throw new CertificateParsingException(e10.getMessage());
        }
    }

    public static byte[] getExtensionOctets(SFMiYa sFMiYa, String str) {
        Jg4Z0Io9 extensionValue = getExtensionValue(sFMiYa, str);
        if (extensionValue != null) {
            return extensionValue.egsKh();
        }
        return null;
    }

    public static Jg4Z0Io9 getExtensionValue(SFMiYa sFMiYa, String str) {
        p696wr.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        XR9Xco xR9XcoIvfTYNl = sFMiYa.nyeBEo().ivfTYNl();
        if (xR9XcoIvfTYNl == null || (jg4Z0Io9ZDWsfFRp = xR9XcoIvfTYNl.zDWsfFRp(new JmXmcSi(str))) == null) {
            return null;
        }
        return jg4Z0Io9ZDWsfFRp.dUI84();
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity() throws CertificateNotYetValidException, CertificateExpiredException {
        checkValidity(new Date());
    }

    @Override // java.security.cert.X509Certificate
    public int getBasicConstraints() {
        JQAVH jqavh = this.basicConstraints;
        if (jqavh == null || !jqavh.dUI84()) {
            return -1;
        }
        VI3TfJlk vI3TfJlkIvfTYNl = this.basicConstraints.ivfTYNl();
        return vI3TfJlkIvfTYNl == null ? IntCompanionObject.MAX_VALUE : vI3TfJlkIvfTYNl.sgXstV();
    }

    @Override // java.security.cert.X509Extension
    public Set getCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        HashSet hashSet = new HashSet();
        XR9Xco xR9XcoIvfTYNl = this.f4128c.nyeBEo().ivfTYNl();
        if (xR9XcoIvfTYNl == null) {
            return null;
        }
        Enumeration enumerationQLLw0g = xR9XcoIvfTYNl.qLLw0g();
        while (enumerationQLLw0g.hasMoreElements()) {
            JmXmcSi jmXmcSi = (JmXmcSi) enumerationQLLw0g.nextElement();
            if (xR9XcoIvfTYNl.zDWsfFRp(jmXmcSi).yxejkub()) {
                hashSet.add(jmXmcSi.d3penA());
            }
        }
        return hashSet;
    }

    @Override // java.security.cert.X509Certificate
    public List getExtendedKeyUsage() throws CertificateParsingException {
        byte[] extensionOctets = getExtensionOctets(this.f4128c, "2.5.29.37");
        if (extensionOctets == null) {
            return null;
        }
        try {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(RkdvoZ.sMxPLer(extensionOctets));
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 != aliKj1IEgsKh.size(); i10++) {
                arrayList.add(((JmXmcSi) aliKj1IEgsKh.ceTXybVl(i10)).d3penA());
            }
            return Collections.unmodifiableList(arrayList);
        } catch (Exception unused) {
            throw new CertificateParsingException("error processing extended key usage extension");
        }
    }

    @Override // java.security.cert.X509Certificate
    public Collection getIssuerAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(this.f4128c, p696wr.Jg4Z0Io9.dNE3s.d3penA());
    }

    @Override // java.security.cert.X509Certificate
    public Principal getIssuerDN() {
        return new p487ps.N1vNRFSd(this.f4128c.qLLw0g());
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getIssuerUniqueID() {
        p211gr.AAnYcst aAnYcstQ1ORKN = this.f4128c.nyeBEo().q1ORKN();
        if (aAnYcstQ1ORKN == null) {
            return null;
        }
        byte[] bArrWtGiK9b = aAnYcstQ1ORKN.wtGiK9b();
        int length = (bArrWtGiK9b.length * 8) - aAnYcstQ1ORKN.getPadBits();
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 != length; i10++) {
            zArr[i10] = (bArrWtGiK9b[i10 / 8] & (128 >>> (i10 % 8))) != 0;
        }
        return zArr;
    }

    @Override // p366ls.MY3jR
    public p637ur.RFQ3AA8 getIssuerX500Name() {
        return this.f4128c.qLLw0g();
    }

    @Override // java.security.cert.X509Certificate
    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.f4128c.qLLw0g().eLbhX59K(ASN1Encoding.DER));
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getKeyUsage() {
        return wt.MY3jR.yxejkub(this.keyUsage);
    }

    @Override // java.security.cert.X509Extension
    public Set getNonCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        HashSet hashSet = new HashSet();
        XR9Xco xR9XcoIvfTYNl = this.f4128c.nyeBEo().ivfTYNl();
        if (xR9XcoIvfTYNl == null) {
            return null;
        }
        Enumeration enumerationQLLw0g = xR9XcoIvfTYNl.qLLw0g();
        while (enumerationQLLw0g.hasMoreElements()) {
            JmXmcSi jmXmcSi = (JmXmcSi) enumerationQLLw0g.nextElement();
            if (!xR9XcoIvfTYNl.zDWsfFRp(jmXmcSi).yxejkub()) {
                hashSet.add(jmXmcSi.d3penA());
            }
        }
        return hashSet;
    }

    @Override // java.security.cert.X509Certificate
    public Date getNotAfter() {
        return this.f4128c.zDWsfFRp().zDWsfFRp();
    }

    @Override // java.security.cert.X509Certificate
    public Date getNotBefore() {
        return this.f4128c.sMxPLer().zDWsfFRp();
    }

    @Override // java.security.cert.Certificate
    public PublicKey getPublicKey() {
        try {
            return BouncyCastleProvider.getPublicKey(this.f4128c.eImdmIyv());
        } catch (IOException e10) {
            throw wt.XbU7b.eszJ2B0a("failed to recover public key: " + e10.getMessage(), e10);
        }
    }

    @Override // java.security.cert.X509Certificate
    public BigInteger getSerialNumber() {
        return this.f4128c.q1ORKN().ceTXybVl();
    }

    @Override // java.security.cert.X509Certificate
    public String getSigAlgName() {
        return this.sigAlgName;
    }

    @Override // java.security.cert.X509Certificate
    public String getSigAlgOID() {
        return this.f4128c.mTWLV().zDWsfFRp().d3penA();
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSigAlgParams() {
        return wt.MY3jR.oZ7qYn(this.sigAlgParams);
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSignature() {
        return this.f4128c.yxejkub().ceTXybVl();
    }

    @Override // java.security.cert.X509Certificate
    public Collection getSubjectAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(this.f4128c, p696wr.Jg4Z0Io9.pz7TsV.d3penA());
    }

    @Override // java.security.cert.X509Certificate
    public Principal getSubjectDN() {
        return new p487ps.N1vNRFSd(this.f4128c.c1pvtY());
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getSubjectUniqueID() {
        p211gr.AAnYcst aAnYcstNyeBEo = this.f4128c.nyeBEo().nyeBEo();
        if (aAnYcstNyeBEo == null) {
            return null;
        }
        byte[] bArrWtGiK9b = aAnYcstNyeBEo.wtGiK9b();
        int length = (bArrWtGiK9b.length * 8) - aAnYcstNyeBEo.getPadBits();
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 != length; i10++) {
            zArr[i10] = (bArrWtGiK9b[i10 / 8] & (128 >>> (i10 % 8))) != 0;
        }
        return zArr;
    }

    @Override // p366ls.MY3jR
    public p637ur.RFQ3AA8 getSubjectX500Name() {
        return this.f4128c.c1pvtY();
    }

    @Override // java.security.cert.X509Certificate
    public X500Principal getSubjectX500Principal() {
        try {
            return new X500Principal(this.f4128c.c1pvtY().eLbhX59K(ASN1Encoding.DER));
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode subject DN");
        }
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getTBSCertificate() throws CertificateEncodingException {
        try {
            return this.f4128c.nyeBEo().eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new CertificateEncodingException(e10.toString());
        }
    }

    @Override // p366ls.MY3jR
    public YcaGN getTBSCertificateNative() {
        return this.f4128c.nyeBEo();
    }

    @Override // java.security.cert.X509Certificate
    public int getVersion() {
        return this.f4128c.wtGiK9b();
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        XR9Xco xR9XcoIvfTYNl;
        if (getVersion() != 3 || (xR9XcoIvfTYNl = this.f4128c.nyeBEo().ivfTYNl()) == null) {
            return false;
        }
        Enumeration enumerationQLLw0g = xR9XcoIvfTYNl.qLLw0g();
        while (enumerationQLLw0g.hasMoreElements()) {
            JmXmcSi jmXmcSi = (JmXmcSi) enumerationQLLw0g.nextElement();
            if (!jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.fdmP9GD) && !jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.kEFka3) && !jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.nhkrxQ) && !jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.unpHX) && !jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.qLTwSRg) && !jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.sRtu3PUY) && !jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.cOkM2) && !jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.aunfN) && !jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.i2VlO) && !jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.pz7TsV) && !jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.lw3QOa) && xR9XcoIvfTYNl.zDWsfFRp(jmXmcSi).yxejkub()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.cert.Certificate
    public String toString() {
        Object w7Cnq5;
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        stringBuffer.append("  [0]         Version: ");
        stringBuffer.append(getVersion());
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("         SerialNumber: ");
        stringBuffer.append(getSerialNumber());
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("             IssuerDN: ");
        stringBuffer.append(getIssuerDN());
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("           Start Date: ");
        stringBuffer.append(getNotBefore());
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("           Final Date: ");
        stringBuffer.append(getNotAfter());
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("            SubjectDN: ");
        stringBuffer.append(getSubjectDN());
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("           Public Key: ");
        stringBuffer.append(getPublicKey());
        stringBuffer.append(strZDWsfFRp);
        stringBuffer.append("  Signature Algorithm: ");
        stringBuffer.append(getSigAlgName());
        stringBuffer.append(strZDWsfFRp);
        X509SignatureUtil.prettyPrintSignature(getSignature(), stringBuffer, strZDWsfFRp);
        XR9Xco xR9XcoIvfTYNl = this.f4128c.nyeBEo().ivfTYNl();
        if (xR9XcoIvfTYNl != null) {
            Enumeration enumerationQLLw0g = xR9XcoIvfTYNl.qLLw0g();
            if (enumerationQLLw0g.hasMoreElements()) {
                stringBuffer.append("       Extensions: \n");
            }
            while (enumerationQLLw0g.hasMoreElements()) {
                JmXmcSi jmXmcSi = (JmXmcSi) enumerationQLLw0g.nextElement();
                p696wr.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp = xR9XcoIvfTYNl.zDWsfFRp(jmXmcSi);
                if (jg4Z0Io9ZDWsfFRp.dUI84() != null) {
                    U080F u080f = new U080F(jg4Z0Io9ZDWsfFRp.dUI84().egsKh());
                    stringBuffer.append("                       critical(");
                    stringBuffer.append(jg4Z0Io9ZDWsfFRp.yxejkub());
                    stringBuffer.append(") ");
                    try {
                        if (jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.i2VlO)) {
                            w7Cnq5 = JQAVH.zDWsfFRp(u080f.uTIfLNK0());
                        } else if (jmXmcSi.mTWLV(p696wr.Jg4Z0Io9.fdmP9GD)) {
                            w7Cnq5 = GMtmhHQ.zDWsfFRp(u080f.uTIfLNK0());
                        } else if (jmXmcSi.mTWLV(p181fs.RFQ3AA8.aXYSYCVY)) {
                            w7Cnq5 = new p181fs.LNd998w(p211gr.AAnYcst.egsKh(u080f.uTIfLNK0()));
                        } else if (jmXmcSi.mTWLV(p181fs.RFQ3AA8.zDWsfFRp)) {
                            w7Cnq5 = new p181fs.N1vNRFSd(p211gr.SFMiYa.fk0tr(u080f.uTIfLNK0()));
                        } else {
                            if (jmXmcSi.mTWLV(p181fs.RFQ3AA8.qLLw0g)) {
                                w7Cnq5 = new W7Cnq5(p211gr.SFMiYa.fk0tr(u080f.uTIfLNK0()));
                            } else {
                                stringBuffer.append(jmXmcSi.d3penA());
                                stringBuffer.append(" value = ");
                                stringBuffer.append(p607tr.MY3jR.eLbhX59K(u080f.uTIfLNK0()));
                            }
                            stringBuffer.append(strZDWsfFRp);
                        }
                        stringBuffer.append(w7Cnq5);
                        stringBuffer.append(strZDWsfFRp);
                    } catch (Exception unused) {
                        stringBuffer.append(jmXmcSi.d3penA());
                        stringBuffer.append(" value = ");
                        stringBuffer.append("*****");
                        stringBuffer.append(strZDWsfFRp);
                    }
                }
                stringBuffer.append(strZDWsfFRp);
            }
        }
        return stringBuffer.toString();
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        doVerify(publicKey, new SignatureCreator() { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.1
            @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
            public Signature createSignature(String str) throws NoSuchAlgorithmException {
                try {
                    return X509CertificateImpl.this.bcHelper.createSignature(str);
                } catch (Exception unused) {
                    return Signature.getInstance(str);
                }
            }
        });
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity(Date date) throws CertificateNotYetValidException, CertificateExpiredException {
        if (date.getTime() > getNotAfter().getTime()) {
            throw new CertificateExpiredException("certificate expired on " + this.f4128c.zDWsfFRp().dUI84());
        }
        if (date.getTime() >= getNotBefore().getTime()) {
            return;
        }
        throw new CertificateNotYetValidException("certificate not valid till " + this.f4128c.sMxPLer().dUI84());
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String str) {
        Jg4Z0Io9 extensionValue = getExtensionValue(this.f4128c, str);
        if (extensionValue == null) {
            return null;
        }
        try {
            return extensionValue.getEncoded();
        } catch (Exception e10) {
            throw wt.XbU7b.eszJ2B0a("error parsing " + e10.getMessage(), e10);
        }
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey, final String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        doVerify(publicKey, new SignatureCreator() { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.2
            @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
            public Signature createSignature(String str2) throws NoSuchAlgorithmException, NoSuchProviderException {
                String str3 = str;
                return str3 != null ? Signature.getInstance(str2, str3) : Signature.getInstance(str2);
            }
        });
    }

    @Override // java.security.cert.X509Certificate, java.security.cert.Certificate
    public final void verify(PublicKey publicKey, final Provider provider) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        try {
            doVerify(publicKey, new SignatureCreator() { // from class: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.3
                @Override // org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
                public Signature createSignature(String str) throws NoSuchAlgorithmException {
                    Provider provider2 = provider;
                    return provider2 != null ? Signature.getInstance(str, provider2) : Signature.getInstance(str);
                }
            });
        } catch (NoSuchProviderException e10) {
            throw new NoSuchAlgorithmException("provider issue: " + e10.getMessage());
        }
    }
}
