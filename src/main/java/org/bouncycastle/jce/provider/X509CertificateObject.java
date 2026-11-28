package org.bouncycastle.jce.provider;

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
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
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
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p181fs.LNd998w;
import p181fs.W7Cnq5;
import p211gr.AAnYcst;
import p211gr.AliKj1I;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p211gr.RkdvoZ;
import p211gr.U080F;
import p211gr.VI3TfJlk;
import p211gr.XbU7b;
import p211gr.ZKBAd;
import p547rs.Lx1jI;
import p637ur.RFQ3AA8;
import p667vr.N1vNRFSd;
import p696wr.GMtmhHQ;
import p696wr.H8UuVVi;
import p696wr.JQAVH;
import p696wr.SFMiYa;
import p696wr.XR9Xco;
import wt.AXWzg4r;
import wt.HicDZW;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class X509CertificateObject extends X509Certificate implements Lx1jI {
    private Lx1jI attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private JQAVH basicConstraints;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SFMiYa f4142c;
    private int hashValue;
    private boolean hashValueSet;
    private boolean[] keyUsage;

    public X509CertificateObject(SFMiYa sFMiYa) throws CertificateParsingException {
        this.f4142c = sFMiYa;
        try {
            byte[] extensionBytes = getExtensionBytes("2.5.29.19");
            if (extensionBytes != null) {
                this.basicConstraints = JQAVH.zDWsfFRp(RkdvoZ.sMxPLer(extensionBytes));
            }
            try {
                byte[] extensionBytes2 = getExtensionBytes("2.5.29.15");
                if (extensionBytes2 == null) {
                    this.keyUsage = null;
                    return;
                }
                AAnYcst aAnYcstEgsKh = AAnYcst.egsKh(RkdvoZ.sMxPLer(extensionBytes2));
                byte[] bArrWtGiK9b = aAnYcstEgsKh.wtGiK9b();
                int length = (bArrWtGiK9b.length * 8) - aAnYcstEgsKh.getPadBits();
                int i10 = 9;
                if (length >= 9) {
                    i10 = length;
                }
                this.keyUsage = new boolean[i10];
                for (int i11 = 0; i11 != length; i11++) {
                    this.keyUsage[i11] = (bArrWtGiK9b[i11 / 8] & (128 >>> (i11 % 8))) != 0;
                }
            } catch (Exception e10) {
                throw new CertificateParsingException("cannot construct KeyUsage: " + e10);
            }
        } catch (Exception e11) {
            throw new CertificateParsingException("cannot construct BasicConstraints: " + e11);
        }
    }

    private int calculateHashCode() {
        try {
            byte[] encoded = getEncoded();
            int i10 = 0;
            for (int i11 = 1; i11 < encoded.length; i11++) {
                i10 += encoded[i11] * i11;
            }
            return i10;
        } catch (CertificateEncodingException unused) {
            return 0;
        }
    }

    private void checkSignature(PublicKey publicKey, Signature signature) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        if (!isAlgIdEqual(this.f4142c.mTWLV(), this.f4142c.nyeBEo().mTWLV())) {
            throw new CertificateException("signature algorithm in TBS cert not same as outer cert");
        }
        X509SignatureUtil.setSignatureParameters(signature, this.f4142c.mTWLV().qLLw0g());
        signature.initVerify(publicKey);
        signature.update(getTBSCertificate());
        if (!signature.verify(getSignature())) {
            throw new SignatureException("certificate does not verify with supplied key");
        }
    }

    private static Collection getAlternativeNames(byte[] bArr) throws CertificateParsingException {
        Object encoded;
        if (bArr == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Enumeration enumerationD3penA = AliKj1I.egsKh(bArr).d3penA();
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
                        encoded = RFQ3AA8.dUI84(N1vNRFSd.gOqrBax, h8UuVViIvfTYNl.dUI84()).toString();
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

    private byte[] getExtensionBytes(String str) {
        p696wr.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        XR9Xco xR9XcoIvfTYNl = this.f4142c.nyeBEo().ivfTYNl();
        if (xR9XcoIvfTYNl == null || (jg4Z0Io9ZDWsfFRp = xR9XcoIvfTYNl.zDWsfFRp(new JmXmcSi(str))) == null) {
            return null;
        }
        return jg4Z0Io9ZDWsfFRp.dUI84().egsKh();
    }

    private boolean isAlgIdEqual(p696wr.AAnYcst aAnYcst, p696wr.AAnYcst aAnYcst2) {
        if (!aAnYcst.zDWsfFRp().mTWLV(aAnYcst2.zDWsfFRp())) {
            return false;
        }
        if (aAnYcst.qLLw0g() == null) {
            return aAnYcst2.qLLw0g() == null || aAnYcst2.qLLw0g().equals(ROakya.vo5p9AUA);
        }
        if (aAnYcst2.qLLw0g() == null) {
            return aAnYcst.qLLw0g() == null || aAnYcst.qLLw0g().equals(ROakya.vo5p9AUA);
        }
        return aAnYcst.qLLw0g().equals(aAnYcst2.qLLw0g());
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity() throws CertificateNotYetValidException, CertificateExpiredException {
        checkValidity(new Date());
    }

    @Override // java.security.cert.Certificate
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Certificate)) {
            return false;
        }
        try {
            return MY3jR.eLbhX59K(getEncoded(), ((Certificate) obj).getEncoded());
        } catch (CertificateEncodingException unused) {
            return false;
        }
    }

    @Override // p547rs.Lx1jI
    public XbU7b getBagAttribute(JmXmcSi jmXmcSi) {
        return this.attrCarrier.getBagAttribute(jmXmcSi);
    }

    @Override // p547rs.Lx1jI
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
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
        XR9Xco xR9XcoIvfTYNl = this.f4142c.nyeBEo().ivfTYNl();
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

    @Override // java.security.cert.Certificate
    public byte[] getEncoded() throws CertificateEncodingException {
        try {
            return this.f4142c.eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new CertificateEncodingException(e10.toString());
        }
    }

    @Override // java.security.cert.X509Certificate
    public List getExtendedKeyUsage() throws CertificateParsingException {
        byte[] extensionBytes = getExtensionBytes("2.5.29.37");
        if (extensionBytes == null) {
            return null;
        }
        try {
            AliKj1I aliKj1I = (AliKj1I) new U080F(extensionBytes).uTIfLNK0();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 != aliKj1I.size(); i10++) {
                arrayList.add(((JmXmcSi) aliKj1I.ceTXybVl(i10)).d3penA());
            }
            return Collections.unmodifiableList(arrayList);
        } catch (Exception unused) {
            throw new CertificateParsingException("error processing extended key usage extension");
        }
    }

    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(String str) {
        p696wr.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp;
        XR9Xco xR9XcoIvfTYNl = this.f4142c.nyeBEo().ivfTYNl();
        if (xR9XcoIvfTYNl == null || (jg4Z0Io9ZDWsfFRp = xR9XcoIvfTYNl.zDWsfFRp(new JmXmcSi(str))) == null) {
            return null;
        }
        try {
            return jg4Z0Io9ZDWsfFRp.dUI84().getEncoded();
        } catch (Exception e10) {
            throw new IllegalStateException("error parsing " + e10.toString());
        }
    }

    @Override // java.security.cert.X509Certificate
    public Collection getIssuerAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(getExtensionBytes(p696wr.Jg4Z0Io9.dNE3s.d3penA()));
    }

    @Override // java.security.cert.X509Certificate
    public Principal getIssuerDN() {
        return new p487ps.N1vNRFSd(this.f4142c.qLLw0g());
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getIssuerUniqueID() {
        AAnYcst aAnYcstQ1ORKN = this.f4142c.nyeBEo().q1ORKN();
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

    @Override // java.security.cert.X509Certificate
    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.f4142c.qLLw0g().getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getKeyUsage() {
        return this.keyUsage;
    }

    @Override // java.security.cert.X509Extension
    public Set getNonCriticalExtensionOIDs() {
        if (getVersion() != 3) {
            return null;
        }
        HashSet hashSet = new HashSet();
        XR9Xco xR9XcoIvfTYNl = this.f4142c.nyeBEo().ivfTYNl();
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
        return this.f4142c.zDWsfFRp().zDWsfFRp();
    }

    @Override // java.security.cert.X509Certificate
    public Date getNotBefore() {
        return this.f4142c.sMxPLer().zDWsfFRp();
    }

    @Override // java.security.cert.Certificate
    public PublicKey getPublicKey() {
        try {
            return BouncyCastleProvider.getPublicKey(this.f4142c.eImdmIyv());
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.cert.X509Certificate
    public BigInteger getSerialNumber() {
        return this.f4142c.q1ORKN().ceTXybVl();
    }

    @Override // java.security.cert.X509Certificate
    public String getSigAlgName() {
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        if (provider != null) {
            String property = provider.getProperty("Alg.Alias.Signature." + getSigAlgOID());
            if (property != null) {
                return property;
            }
        }
        Provider[] providers = Security.getProviders();
        for (int i10 = 0; i10 != providers.length; i10++) {
            String property2 = providers[i10].getProperty("Alg.Alias.Signature." + getSigAlgOID());
            if (property2 != null) {
                return property2;
            }
        }
        return getSigAlgOID();
    }

    @Override // java.security.cert.X509Certificate
    public String getSigAlgOID() {
        return this.f4142c.mTWLV().zDWsfFRp().d3penA();
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSigAlgParams() {
        if (this.f4142c.mTWLV().qLLw0g() != null) {
            try {
                return this.f4142c.mTWLV().qLLw0g().toASN1Primitive().eLbhX59K(ASN1Encoding.DER);
            } catch (IOException unused) {
            }
        }
        return null;
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getSignature() {
        return this.f4142c.yxejkub().ceTXybVl();
    }

    @Override // java.security.cert.X509Certificate
    public Collection getSubjectAlternativeNames() throws CertificateParsingException {
        return getAlternativeNames(getExtensionBytes(p696wr.Jg4Z0Io9.pz7TsV.d3penA()));
    }

    @Override // java.security.cert.X509Certificate
    public Principal getSubjectDN() {
        return new p487ps.N1vNRFSd(this.f4142c.c1pvtY());
    }

    @Override // java.security.cert.X509Certificate
    public boolean[] getSubjectUniqueID() {
        AAnYcst aAnYcstNyeBEo = this.f4142c.nyeBEo().nyeBEo();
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

    @Override // java.security.cert.X509Certificate
    public X500Principal getSubjectX500Principal() {
        try {
            return new X500Principal(this.f4142c.c1pvtY().getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509Certificate
    public byte[] getTBSCertificate() throws CertificateEncodingException {
        try {
            return this.f4142c.nyeBEo().eLbhX59K(ASN1Encoding.DER);
        } catch (IOException e10) {
            throw new CertificateEncodingException(e10.toString());
        }
    }

    @Override // java.security.cert.X509Certificate
    public int getVersion() {
        return this.f4142c.wtGiK9b();
    }

    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        XR9Xco xR9XcoIvfTYNl;
        if (getVersion() != 3 || (xR9XcoIvfTYNl = this.f4142c.nyeBEo().ivfTYNl()) == null) {
            return false;
        }
        Enumeration enumerationQLLw0g = xR9XcoIvfTYNl.qLLw0g();
        while (enumerationQLLw0g.hasMoreElements()) {
            JmXmcSi jmXmcSi = (JmXmcSi) enumerationQLLw0g.nextElement();
            String strD3penA = jmXmcSi.d3penA();
            if (!strD3penA.equals(RFC3280CertPathUtilities.KEY_USAGE) && !strD3penA.equals(RFC3280CertPathUtilities.CERTIFICATE_POLICIES) && !strD3penA.equals(RFC3280CertPathUtilities.POLICY_MAPPINGS) && !strD3penA.equals(RFC3280CertPathUtilities.INHIBIT_ANY_POLICY) && !strD3penA.equals(RFC3280CertPathUtilities.CRL_DISTRIBUTION_POINTS) && !strD3penA.equals(RFC3280CertPathUtilities.ISSUING_DISTRIBUTION_POINT) && !strD3penA.equals(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR) && !strD3penA.equals(RFC3280CertPathUtilities.POLICY_CONSTRAINTS) && !strD3penA.equals(RFC3280CertPathUtilities.BASIC_CONSTRAINTS) && !strD3penA.equals(RFC3280CertPathUtilities.SUBJECT_ALTERNATIVE_NAME) && !strD3penA.equals(RFC3280CertPathUtilities.NAME_CONSTRAINTS) && xR9XcoIvfTYNl.zDWsfFRp(jmXmcSi).yxejkub()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.cert.Certificate
    public synchronized int hashCode() {
        try {
            if (!this.hashValueSet) {
                this.hashValue = calculateHashCode();
                this.hashValueSet = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.hashValue;
    }

    @Override // p547rs.Lx1jI
    public void setBagAttribute(JmXmcSi jmXmcSi, XbU7b xbU7b) {
        this.attrCarrier.setBagAttribute(jmXmcSi, xbU7b);
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        Signature signature;
        String signatureName = X509SignatureUtil.getSignatureName(this.f4142c.mTWLV());
        try {
            signature = Signature.getInstance(signatureName, BouncyCastleProvider.PROVIDER_NAME);
        } catch (Exception unused) {
            signature = Signature.getInstance(signatureName);
        }
        checkSignature(publicKey, signature);
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity(Date date) throws CertificateNotYetValidException, CertificateExpiredException {
        if (date.getTime() > getNotAfter().getTime()) {
            throw new CertificateExpiredException("certificate expired on " + this.f4142c.zDWsfFRp().dUI84());
        }
        if (date.getTime() >= getNotBefore().getTime()) {
            return;
        }
        throw new CertificateNotYetValidException("certificate not valid till " + this.f4142c.sMxPLer().dUI84());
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
        byte[] signature = getSignature();
        stringBuffer.append("            Signature: ");
        stringBuffer.append(new String(xt.XbU7b.ivfTYNl(signature, 0, 20)));
        stringBuffer.append(strZDWsfFRp);
        int i10 = 20;
        while (i10 < signature.length) {
            int length = signature.length - 20;
            stringBuffer.append("                       ");
            stringBuffer.append(i10 < length ? new String(xt.XbU7b.ivfTYNl(signature, i10, 20)) : new String(xt.XbU7b.ivfTYNl(signature, i10, signature.length - i10)));
            stringBuffer.append(strZDWsfFRp);
            i10 += 20;
        }
        XR9Xco xR9XcoIvfTYNl = this.f4142c.nyeBEo().ivfTYNl();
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
                            w7Cnq5 = new LNd998w((AAnYcst) u080f.uTIfLNK0());
                        } else if (jmXmcSi.mTWLV(p181fs.RFQ3AA8.zDWsfFRp)) {
                            w7Cnq5 = new p181fs.N1vNRFSd((p211gr.SFMiYa) u080f.uTIfLNK0());
                        } else {
                            if (jmXmcSi.mTWLV(p181fs.RFQ3AA8.qLLw0g)) {
                                w7Cnq5 = new W7Cnq5((p211gr.SFMiYa) u080f.uTIfLNK0());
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
                        stringBuffer.append(jGfEYZZVjlBl.vASKumN);
                        stringBuffer.append(strZDWsfFRp);
                    }
                }
                stringBuffer.append(strZDWsfFRp);
            }
        }
        return stringBuffer.toString();
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey, String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        String signatureName = X509SignatureUtil.getSignatureName(this.f4142c.mTWLV());
        checkSignature(publicKey, str != null ? Signature.getInstance(signatureName, str) : Signature.getInstance(signatureName));
    }

    @Override // java.security.cert.X509Certificate, java.security.cert.Certificate
    public final void verify(PublicKey publicKey, Provider provider) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException {
        String signatureName = X509SignatureUtil.getSignatureName(this.f4142c.mTWLV());
        checkSignature(publicKey, provider != null ? Signature.getInstance(signatureName, provider) : Signature.getInstance(signatureName));
    }
}
