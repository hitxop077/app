package org.bouncycastle.jce.provider;

import At.XbU7b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.net.URI;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateParsingException;
import java.security.cert.PolicyQualifierInfo;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.GU39Hcg;
import p211gr.JmXmcSi;
import p211gr.RkdvoZ;
import p211gr.ZKBAd;
import p335ks.Bv3FS;
import p335ks.U080F;
import p335ks.VI3TfJlk;
import p335ks.VVpVRy;
import p457os.RFQ3AA8;
import p517qs.MY3jR;
import p667vr.N1vNRFSd;
import p696wr.AAnYcst;
import p696wr.AXWzg4r;
import p696wr.H8UuVVi;
import p696wr.HicDZW;
import p696wr.I1KGSb0S;
import p696wr.Jg4Z0Io9;
import p696wr.LksRT6;
import p696wr.Lx1jI;
import p696wr.O0DWnU;
import p696wr.O5Z56VT6;
import wt.Gyx10a;
import wt.NUIvmoc;

/* JADX INFO: loaded from: classes5.dex */
class CertPathValidatorUtilities {
    protected static final String ANY_POLICY = "2.5.29.32.0";
    protected static final int CRL_SIGN = 6;
    protected static final int KEY_CERT_SIGN = 5;
    protected static final String CERTIFICATE_POLICIES = Jg4Z0Io9.kEFka3.d3penA();
    protected static final String BASIC_CONSTRAINTS = Jg4Z0Io9.i2VlO.d3penA();
    protected static final String POLICY_MAPPINGS = Jg4Z0Io9.nhkrxQ.d3penA();
    protected static final String SUBJECT_ALTERNATIVE_NAME = Jg4Z0Io9.pz7TsV.d3penA();
    protected static final String NAME_CONSTRAINTS = Jg4Z0Io9.lw3QOa.d3penA();
    protected static final String KEY_USAGE = Jg4Z0Io9.fdmP9GD.d3penA();
    protected static final String INHIBIT_ANY_POLICY = Jg4Z0Io9.unpHX.d3penA();
    protected static final String ISSUING_DISTRIBUTION_POINT = Jg4Z0Io9.sRtu3PUY.d3penA();
    protected static final String DELTA_CRL_INDICATOR = Jg4Z0Io9.cOkM2.d3penA();
    protected static final String POLICY_CONSTRAINTS = Jg4Z0Io9.aunfN.d3penA();
    protected static final String FRESHEST_CRL = Jg4Z0Io9.c7YX1WU9.d3penA();
    protected static final String CRL_DISTRIBUTION_POINTS = Jg4Z0Io9.qLTwSRg.d3penA();
    protected static final String AUTHORITY_KEY_IDENTIFIER = Jg4Z0Io9.gzG2nSGx.d3penA();
    protected static final String CRL_NUMBER = Jg4Z0Io9.zigsCJW.d3penA();
    protected static final String[] crlReasons = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", SDKConstants.UNKNOWN, "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    public static void checkCRLsNotEmpty(U080F u080f, Set set, Object obj) throws RecoverableCertPathValidatorException {
        if (set.isEmpty()) {
            if (obj instanceof XbU7b) {
                throw new RecoverableCertPathValidatorException("No CRLs found for issuer \"" + ((XbU7b) obj).eLbhX59K().aXYSYCVY()[0] + "\"", null, u080f.eszJ2B0a(), u080f.aXYSYCVY());
            }
            throw new RecoverableCertPathValidatorException("No CRLs found for issuer \"" + N1vNRFSd.gOqrBax.osx7Pl0E(PrincipalUtils.getIssuerPrincipal((X509Certificate) obj)) + "\"", null, u080f.eszJ2B0a(), u080f.aXYSYCVY());
        }
    }

    public static void findCertificates(Set set, VI3TfJlk vI3TfJlk, List list) throws AnnotatedException {
        for (Object obj : list) {
            if (obj instanceof Gyx10a) {
                try {
                    set.addAll(((Gyx10a) obj).getMatches(vI3TfJlk));
                } catch (NUIvmoc e10) {
                    throw new AnnotatedException("Problem while picking certificates from X.509 store.", e10);
                }
            } else {
                try {
                    set.addAll(VI3TfJlk.eLbhX59K(vI3TfJlk, (CertStore) obj));
                } catch (CertStoreException e11) {
                    throw new AnnotatedException("Problem while picking certificates from certificate store.", e11);
                }
            }
        }
    }

    public static Collection findIssuerCerts(X509Certificate x509Certificate, List<CertStore> list, List<Object> list2) throws AnnotatedException {
        byte[] bArrIvfTYNl;
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(PrincipalUtils.getIssuerPrincipal(x509Certificate).getEncoded());
            try {
                byte[] extensionValue = x509Certificate.getExtensionValue(AUTHORITY_KEY_IDENTIFIER);
                if (extensionValue != null && (bArrIvfTYNl = HicDZW.zDWsfFRp(p211gr.Jg4Z0Io9.fk0tr(extensionValue).egsKh()).ivfTYNl()) != null) {
                    x509CertSelector.setSubjectKeyIdentifier(new BcXKTU(bArrIvfTYNl).getEncoded());
                }
            } catch (Exception unused) {
            }
            VI3TfJlk vI3TfJlkEszJ2B0a = new VI3TfJlk.AAnYcst(x509CertSelector).eszJ2B0a();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                findCertificates(linkedHashSet, vI3TfJlkEszJ2B0a, list);
                findCertificates(linkedHashSet, vI3TfJlkEszJ2B0a, list2);
                return linkedHashSet;
            } catch (AnnotatedException e10) {
                throw new AnnotatedException("Issuer certificate cannot be searched.", e10);
            }
        } catch (Exception e11) {
            throw new AnnotatedException("Subject criteria for certificate selector to find issuer certificate could not be set.", e11);
        }
    }

    public static Collection findTargets(p335ks.Gyx10a gyx10a) throws CertPathBuilderException {
        p335ks.NUIvmoc nUIvmocEszJ2B0a = gyx10a.eszJ2B0a();
        VI3TfJlk vI3TfJlkSMxPLer = nUIvmocEszJ2B0a.sMxPLer();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            findCertificates(linkedHashSet, vI3TfJlkSMxPLer, nUIvmocEszJ2B0a.jAM6dcNA());
            findCertificates(linkedHashSet, vI3TfJlkSMxPLer, nUIvmocEszJ2B0a.rJCQt16());
            if (!linkedHashSet.isEmpty()) {
                return linkedHashSet;
            }
            Certificate certificateAXYSYCVY = vI3TfJlkSMxPLer.aXYSYCVY();
            if (certificateAXYSYCVY != null) {
                return Collections.singleton(certificateAXYSYCVY);
            }
            throw new CertPathBuilderException("No certificate found matching targetConstraints.");
        } catch (AnnotatedException e10) {
            throw new MY3jR("Error finding target certificate.", e10);
        }
    }

    public static TrustAnchor findTrustAnchor(X509Certificate x509Certificate, Set set) throws AnnotatedException {
        return findTrustAnchor(x509Certificate, set, null);
    }

    public static List<Object> getAdditionalStoresFromAltNames(byte[] bArr, Map<H8UuVVi, Object> map) throws CertificateParsingException {
        if (bArr == null) {
            return Collections.EMPTY_LIST;
        }
        H8UuVVi[] h8UuVViArrQLLw0g = LksRT6.dUI84(p211gr.Jg4Z0Io9.fk0tr(bArr).egsKh()).qLLw0g();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 != h8UuVViArrQLLw0g.length; i10++) {
            android.support.v4.media.MY3jR.eszJ2B0a(map.get(h8UuVViArrQLLw0g[i10]));
        }
        return arrayList;
    }

    public static List<Bv3FS> getAdditionalStoresFromCRLDistributionPoint(Lx1jI lx1jI, Map<H8UuVVi, Bv3FS> map, Date date, RFQ3AA8 rfq3aa8) throws AnnotatedException {
        if (lx1jI == null) {
            return Collections.EMPTY_LIST;
        }
        try {
            O5Z56VT6[] o5z56vt6ArrZDWsfFRp = lx1jI.zDWsfFRp();
            ArrayList arrayList = new ArrayList();
            for (O5Z56VT6 o5z56vt6 : o5z56vt6ArrZDWsfFRp) {
                AXWzg4r aXWzg4rDUI84 = o5z56vt6.dUI84();
                if (aXWzg4rDUI84 != null && aXWzg4rDUI84.q1ORKN() == 0) {
                    for (H8UuVVi h8UuVVi : LksRT6.dUI84(aXWzg4rDUI84.qLLw0g()).qLLw0g()) {
                        Bv3FS bv3FS = map.get(h8UuVVi);
                        if (bv3FS != null) {
                            arrayList.add(bv3FS);
                        }
                    }
                }
            }
            if (arrayList.isEmpty() && wt.U080F.zDWsfFRp("org.bouncycastle.x509.enableCRLDP")) {
                try {
                    CertificateFactory certificateFactoryZDWsfFRp = rfq3aa8.zDWsfFRp("X.509");
                    for (O5Z56VT6 o5z56vt7 : o5z56vt6ArrZDWsfFRp) {
                        AXWzg4r aXWzg4rDUI85 = o5z56vt7.dUI84();
                        if (aXWzg4rDUI85 != null && aXWzg4rDUI85.q1ORKN() == 0) {
                            for (H8UuVVi h8UuVVi2 : LksRT6.dUI84(aXWzg4rDUI85.qLLw0g()).qLLw0g()) {
                                if (h8UuVVi2.qLLw0g() == 6) {
                                    try {
                                        Bv3FS crl = CrlCache.getCrl(certificateFactoryZDWsfFRp, date, new URI(((ZKBAd) h8UuVVi2.dUI84()).getString()));
                                        if (crl == null) {
                                            break;
                                        }
                                        arrayList.add(crl);
                                        break;
                                    } catch (Exception unused) {
                                        continue;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e10) {
                    throw new AnnotatedException("cannot create certificate factory: " + e10.getMessage(), e10);
                }
            }
            return arrayList;
        } catch (Exception e11) {
            throw new AnnotatedException("Distribution points could not be read.", e11);
        }
    }

    public static AAnYcst getAlgorithmIdentifier(PublicKey publicKey) throws CertPathValidatorException {
        try {
            return O0DWnU.ivfTYNl(publicKey.getEncoded()).zDWsfFRp();
        } catch (Exception e10) {
            throw new p517qs.AAnYcst("Subject public key cannot be decoded.", e10);
        }
    }

    public static void getCRLIssuersFromDistributionPoint(O5Z56VT6 o5z56vt6, Collection collection, X509CRLSelector x509CRLSelector) throws AnnotatedException {
        ArrayList arrayList = new ArrayList();
        if (o5z56vt6.ivfTYNl() != null) {
            H8UuVVi[] h8UuVViArrQLLw0g = o5z56vt6.ivfTYNl().qLLw0g();
            for (int i10 = 0; i10 < h8UuVViArrQLLw0g.length; i10++) {
                if (h8UuVViArrQLLw0g[i10].qLLw0g() == 4) {
                    try {
                        arrayList.add(p637ur.RFQ3AA8.ivfTYNl(h8UuVViArrQLLw0g[i10].dUI84().toASN1Primitive().getEncoded()));
                    } catch (IOException e10) {
                        throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", e10);
                    }
                }
            }
        } else {
            if (o5z56vt6.dUI84() == null) {
                throw new AnnotatedException("CRL issuer is omitted from distribution point but no distributionPoint field present.");
            }
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            try {
                x509CRLSelector.addIssuerName(((p637ur.RFQ3AA8) it3.next()).getEncoded());
            } catch (IOException e11) {
                throw new AnnotatedException("Cannot decode CRL issuer information.", e11);
            }
        }
    }

    public static void getCertStatus(Date date, X509CRL x509crl, Object obj, CertStatus certStatus) throws AnnotatedException {
        X509CRLEntry revokedCertificate;
        GU39Hcg gU39HcgFk0tr;
        try {
            if (X509CRLObject.isIndirectCRL(x509crl)) {
                revokedCertificate = x509crl.getRevokedCertificate(getSerialNumber(obj));
                if (revokedCertificate == null) {
                    return;
                }
                X500Principal certificateIssuer = revokedCertificate.getCertificateIssuer();
                if (!PrincipalUtils.getEncodedIssuerPrincipal(obj).equals(certificateIssuer == null ? PrincipalUtils.getIssuerPrincipal(x509crl) : PrincipalUtils.getX500Name(certificateIssuer))) {
                    return;
                }
            } else if (!PrincipalUtils.getEncodedIssuerPrincipal(obj).equals(PrincipalUtils.getIssuerPrincipal(x509crl)) || (revokedCertificate = x509crl.getRevokedCertificate(getSerialNumber(obj))) == null) {
                return;
            }
            if (!revokedCertificate.hasExtensions()) {
                gU39HcgFk0tr = null;
            } else {
                if (revokedCertificate.hasUnsupportedCriticalExtension()) {
                    throw new AnnotatedException("CRL entry has unsupported critical extensions.");
                }
                try {
                    gU39HcgFk0tr = GU39Hcg.fk0tr(getExtensionValue(revokedCertificate, Jg4Z0Io9.ca3iT.d3penA()));
                } catch (Exception e10) {
                    throw new AnnotatedException("Reason code CRL entry extension could not be decoded.", e10);
                }
            }
            int iCeTXybVl = gU39HcgFk0tr == null ? 0 : gU39HcgFk0tr.ceTXybVl();
            if (date.getTime() >= revokedCertificate.getRevocationDate().getTime() || iCeTXybVl == 0 || iCeTXybVl == 1 || iCeTXybVl == 2 || iCeTXybVl == 10) {
                certStatus.setCertStatus(iCeTXybVl);
                certStatus.setRevocationDate(revokedCertificate.getRevocationDate());
            }
        } catch (CRLException e11) {
            throw new AnnotatedException("Failed check for indirect CRL.", e11);
        }
    }

    public static Set getCompleteCRLs(U080F u080f, O5Z56VT6 o5z56vt6, Object obj, p335ks.NUIvmoc nUIvmoc, Date date) throws AnnotatedException, RecoverableCertPathValidatorException {
        X509CRLSelector x509CRLSelector = new X509CRLSelector();
        try {
            HashSet hashSet = new HashSet();
            hashSet.add(PrincipalUtils.getEncodedIssuerPrincipal(obj));
            getCRLIssuersFromDistributionPoint(o5z56vt6, hashSet, x509CRLSelector);
            if (obj instanceof X509Certificate) {
                x509CRLSelector.setCertificateChecking((X509Certificate) obj);
            }
            Set setFindCRLs = PKIXCRLUtil.findCRLs(new VVpVRy.AAnYcst(x509CRLSelector).oZ7qYn(true).dUI84(), date, nUIvmoc.rJCQt16(), nUIvmoc.uYRSwDm());
            checkCRLsNotEmpty(u080f, setFindCRLs, obj);
            return setFindCRLs;
        } catch (AnnotatedException e10) {
            throw new AnnotatedException("Could not get issuer information from distribution point.", e10);
        }
    }

    public static Set getDeltaCRLs(Date date, X509CRL x509crl, List<CertStore> list, List<Bv3FS> list2, RFQ3AA8 rfq3aa8) throws AnnotatedException {
        X509CRLSelector x509CRLSelector = new X509CRLSelector();
        try {
            x509CRLSelector.addIssuerName(PrincipalUtils.getIssuerPrincipal(x509crl).getEncoded());
            try {
                RkdvoZ extensionValue = getExtensionValue(x509crl, CRL_NUMBER);
                BigInteger bigIntegerEgsKh = extensionValue != null ? p211gr.VI3TfJlk.fk0tr(extensionValue).egsKh() : null;
                try {
                    byte[] extensionValue2 = x509crl.getExtensionValue(ISSUING_DISTRIBUTION_POINT);
                    x509CRLSelector.setMinCRLNumber(bigIntegerEgsKh != null ? bigIntegerEgsKh.add(BigInteger.valueOf(1L)) : null);
                    VVpVRy.AAnYcst aAnYcst = new VVpVRy.AAnYcst(x509CRLSelector);
                    aAnYcst.rjljd6i(extensionValue2);
                    aAnYcst.zPJpxWz(true);
                    aAnYcst.qLLw0g(bigIntegerEgsKh);
                    VVpVRy vVpVRyDUI84 = aAnYcst.dUI84();
                    Set<X509CRL> setFindCRLs = PKIXCRLUtil.findCRLs(vVpVRyDUI84, date, list, list2);
                    if (setFindCRLs.isEmpty() && wt.U080F.zDWsfFRp("org.bouncycastle.x509.enableCRLDP")) {
                        try {
                            CertificateFactory certificateFactoryZDWsfFRp = rfq3aa8.zDWsfFRp("X.509");
                            O5Z56VT6[] o5z56vt6ArrZDWsfFRp = Lx1jI.ivfTYNl(extensionValue2).zDWsfFRp();
                            for (int i10 = 0; i10 < o5z56vt6ArrZDWsfFRp.length; i10++) {
                                AXWzg4r aXWzg4rDUI84 = o5z56vt6ArrZDWsfFRp[i10].dUI84();
                                if (aXWzg4rDUI84 != null && aXWzg4rDUI84.q1ORKN() == 0) {
                                    H8UuVVi[] h8UuVViArrQLLw0g = LksRT6.dUI84(aXWzg4rDUI84.qLLw0g()).qLLw0g();
                                    for (int i11 = 0; i11 < h8UuVViArrQLLw0g.length; i11++) {
                                        H8UuVVi h8UuVVi = h8UuVViArrQLLw0g[i10];
                                        if (h8UuVVi.qLLw0g() == 6) {
                                            try {
                                                Bv3FS crl = CrlCache.getCrl(certificateFactoryZDWsfFRp, date, new URI(((ZKBAd) h8UuVVi.dUI84()).getString()));
                                                if (crl == null) {
                                                    break;
                                                }
                                                setFindCRLs = PKIXCRLUtil.findCRLs(vVpVRyDUI84, date, Collections.EMPTY_LIST, Collections.singletonList(crl));
                                                break;
                                            } catch (Exception unused) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Exception e10) {
                            throw new AnnotatedException("cannot create certificate factory: " + e10.getMessage(), e10);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    for (X509CRL x509crl2 : setFindCRLs) {
                        if (isDeltaCRL(x509crl2)) {
                            hashSet.add(x509crl2);
                        }
                    }
                    return hashSet;
                } catch (Exception e11) {
                    throw new AnnotatedException("Issuing distribution point extension value could not be read.", e11);
                }
            } catch (Exception e12) {
                throw new AnnotatedException("CRL number extension could not be extracted from CRL.", e12);
            }
        } catch (IOException e13) {
            throw new AnnotatedException("Cannot extract issuer from CRL.", e13);
        }
    }

    public static RkdvoZ getExtensionValue(X509Extension x509Extension, String str) throws AnnotatedException {
        byte[] extensionValue = x509Extension.getExtensionValue(str);
        if (extensionValue == null) {
            return null;
        }
        return getObject(str, extensionValue);
    }

    public static PublicKey getNextWorkingKey(List list, int i10, RFQ3AA8 rfq3aa8) throws CertPathValidatorException {
        DSAPublicKey dSAPublicKey;
        PublicKey publicKey = ((Certificate) list.get(i10)).getPublicKey();
        if (!(publicKey instanceof DSAPublicKey)) {
            return publicKey;
        }
        DSAPublicKey dSAPublicKey2 = (DSAPublicKey) publicKey;
        if (dSAPublicKey2.getParams() != null) {
            return dSAPublicKey2;
        }
        do {
            i10++;
            if (i10 >= list.size()) {
                throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
            }
            PublicKey publicKey2 = ((X509Certificate) list.get(i10)).getPublicKey();
            if (!(publicKey2 instanceof DSAPublicKey)) {
                throw new CertPathValidatorException("DSA parameters cannot be inherited from previous certificate.");
            }
            dSAPublicKey = (DSAPublicKey) publicKey2;
        } while (dSAPublicKey.getParams() == null);
        DSAParams params = dSAPublicKey.getParams();
        try {
            return rfq3aa8.osx7Pl0E("DSA").generatePublic(new DSAPublicKeySpec(dSAPublicKey2.getY(), params.getP(), params.getQ(), params.getG()));
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage());
        }
    }

    private static RkdvoZ getObject(String str, byte[] bArr) throws AnnotatedException {
        try {
            return RkdvoZ.sMxPLer(p211gr.Jg4Z0Io9.fk0tr(bArr).egsKh());
        } catch (Exception e10) {
            throw new AnnotatedException("exception processing extension " + str, e10);
        }
    }

    public static final Set getQualifierSet(AliKj1I aliKj1I) throws CertPathValidatorException {
        HashSet hashSet = new HashSet();
        if (aliKj1I != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            p211gr.H8UuVVi h8UuVViEszJ2B0a = p211gr.H8UuVVi.eszJ2B0a(byteArrayOutputStream);
            Enumeration enumerationD3penA = aliKj1I.d3penA();
            while (enumerationD3penA.hasMoreElements()) {
                try {
                    h8UuVViEszJ2B0a.n84TFkA9((p211gr.XbU7b) enumerationD3penA.nextElement());
                    hashSet.add(new PolicyQualifierInfo(byteArrayOutputStream.toByteArray()));
                    byteArrayOutputStream.reset();
                } catch (IOException e10) {
                    throw new p517qs.AAnYcst("Policy qualifier info cannot be decoded.", e10);
                }
            }
        }
        return hashSet;
    }

    private static BigInteger getSerialNumber(Object obj) {
        return ((X509Certificate) obj).getSerialNumber();
    }

    public static Date getValidCertDateFromValidityModel(Date date, int i10, CertPath certPath, int i11) throws AnnotatedException {
        if (1 != i10 || i11 <= 0) {
            return date;
        }
        int i12 = i11 - 1;
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i12);
        if (i12 == 0) {
            try {
                byte[] extensionValue = ((X509Certificate) certPath.getCertificates().get(i12)).getExtensionValue(p091cs.MY3jR.ivfTYNl.d3penA());
                p211gr.Bv3FS bv3FSMyMyVU = extensionValue != null ? p211gr.Bv3FS.myMyVU(RkdvoZ.sMxPLer(extensionValue)) : null;
                if (bv3FSMyMyVU != null) {
                    try {
                        return bv3FSMyMyVU.ceTXybVl();
                    } catch (ParseException e10) {
                        throw new AnnotatedException("Date from date of cert gen extension could not be parsed.", e10);
                    }
                }
            } catch (IOException unused) {
                throw new AnnotatedException("Date of cert gen extension could not be read.");
            } catch (IllegalArgumentException unused2) {
                throw new AnnotatedException("Date of cert gen extension could not be read.");
            }
        }
        return x509Certificate.getNotBefore();
    }

    public static Date getValidityDate(p335ks.NUIvmoc nUIvmoc, Date date) {
        Date dateEImdmIyv = nUIvmoc.eImdmIyv();
        return dateEImdmIyv == null ? date : dateEImdmIyv;
    }

    public static boolean isAnyPolicy(Set set) {
        return set == null || set.contains("2.5.29.32.0") || set.isEmpty();
    }

    private static boolean isDeltaCRL(X509CRL x509crl) {
        Set<String> criticalExtensionOIDs = x509crl.getCriticalExtensionOIDs();
        if (criticalExtensionOIDs == null) {
            return false;
        }
        return criticalExtensionOIDs.contains(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
    }

    public static boolean isIssuerTrustAnchor(X509Certificate x509Certificate, Set set, String str) throws AnnotatedException {
        try {
            return findTrustAnchor(x509Certificate, set, str) != null;
        } catch (Exception unused) {
        }
    }

    public static boolean isSelfIssued(X509Certificate x509Certificate) {
        return x509Certificate.getSubjectDN().equals(x509Certificate.getIssuerDN());
    }

    public static void prepareNextCertB1(int i10, List[] listArr, String str, Map map, X509Certificate x509Certificate) throws AnnotatedException, CertPathValidatorException {
        Set qualifierSet;
        for (PKIXPolicyNode pKIXPolicyNode : listArr[i10]) {
            if (pKIXPolicyNode.getValidPolicy().equals(str)) {
                pKIXPolicyNode.expectedPolicies = (Set) map.get(str);
                return;
            }
        }
        for (PKIXPolicyNode pKIXPolicyNode2 : listArr[i10]) {
            if ("2.5.29.32.0".equals(pKIXPolicyNode2.getValidPolicy())) {
                try {
                    Enumeration enumerationD3penA = AliKj1I.egsKh(getExtensionValue(x509Certificate, CERTIFICATE_POLICIES)).d3penA();
                    while (true) {
                        if (!enumerationD3penA.hasMoreElements()) {
                            qualifierSet = null;
                            break;
                        }
                        try {
                            I1KGSb0S i1KGSb0SZDWsfFRp = I1KGSb0S.zDWsfFRp(enumerationD3penA.nextElement());
                            if ("2.5.29.32.0".equals(i1KGSb0SZDWsfFRp.ivfTYNl().d3penA())) {
                                try {
                                    qualifierSet = getQualifierSet(i1KGSb0SZDWsfFRp.dUI84());
                                    break;
                                } catch (CertPathValidatorException e10) {
                                    throw new p517qs.AAnYcst("Policy qualifier info set could not be built.", e10);
                                }
                            }
                        } catch (Exception e11) {
                            throw new AnnotatedException("Policy information cannot be decoded.", e11);
                        }
                    }
                    Set set = qualifierSet;
                    boolean zContains = x509Certificate.getCriticalExtensionOIDs() != null ? x509Certificate.getCriticalExtensionOIDs().contains(CERTIFICATE_POLICIES) : false;
                    PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) pKIXPolicyNode2.getParent();
                    if ("2.5.29.32.0".equals(pKIXPolicyNode3.getValidPolicy())) {
                        PKIXPolicyNode pKIXPolicyNode4 = new PKIXPolicyNode(new ArrayList(), i10, (Set) map.get(str), pKIXPolicyNode3, set, str, zContains);
                        pKIXPolicyNode3.addChild(pKIXPolicyNode4);
                        listArr[i10].add(pKIXPolicyNode4);
                        return;
                    }
                    return;
                } catch (Exception e12) {
                    throw new AnnotatedException("Certificate policies cannot be decoded.", e12);
                }
            }
        }
    }

    public static PKIXPolicyNode prepareNextCertB2(int i10, List[] listArr, String str, PKIXPolicyNode pKIXPolicyNode) {
        Iterator it2 = listArr[i10].iterator();
        while (it2.hasNext()) {
            PKIXPolicyNode pKIXPolicyNode2 = (PKIXPolicyNode) it2.next();
            if (pKIXPolicyNode2.getValidPolicy().equals(str)) {
                ((PKIXPolicyNode) pKIXPolicyNode2.getParent()).removeChild(pKIXPolicyNode2);
                it2.remove();
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    List list = listArr[i11];
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) list.get(i12);
                        if (!pKIXPolicyNode3.hasChildren() && (pKIXPolicyNode = removePolicyNode(pKIXPolicyNode, listArr, pKIXPolicyNode3)) == null) {
                            break;
                        }
                    }
                }
            }
        }
        return pKIXPolicyNode;
    }

    public static boolean processCertD1i(int i10, List[] listArr, JmXmcSi jmXmcSi, Set set) {
        List list = listArr[i10 - 1];
        for (int i11 = 0; i11 < list.size(); i11++) {
            PKIXPolicyNode pKIXPolicyNode = (PKIXPolicyNode) list.get(i11);
            if (pKIXPolicyNode.getExpectedPolicies().contains(jmXmcSi.d3penA())) {
                HashSet hashSet = new HashSet();
                hashSet.add(jmXmcSi.d3penA());
                PKIXPolicyNode pKIXPolicyNode2 = new PKIXPolicyNode(new ArrayList(), i10, hashSet, pKIXPolicyNode, set, jmXmcSi.d3penA(), false);
                pKIXPolicyNode.addChild(pKIXPolicyNode2);
                listArr[i10].add(pKIXPolicyNode2);
                return true;
            }
        }
        return false;
    }

    public static void processCertD1ii(int i10, List[] listArr, JmXmcSi jmXmcSi, Set set) {
        List list = listArr[i10 - 1];
        for (int i11 = 0; i11 < list.size(); i11++) {
            PKIXPolicyNode pKIXPolicyNode = (PKIXPolicyNode) list.get(i11);
            if ("2.5.29.32.0".equals(pKIXPolicyNode.getValidPolicy())) {
                HashSet hashSet = new HashSet();
                hashSet.add(jmXmcSi.d3penA());
                PKIXPolicyNode pKIXPolicyNode2 = new PKIXPolicyNode(new ArrayList(), i10, hashSet, pKIXPolicyNode, set, jmXmcSi.d3penA(), false);
                pKIXPolicyNode.addChild(pKIXPolicyNode2);
                listArr[i10].add(pKIXPolicyNode2);
                return;
            }
        }
    }

    public static PKIXPolicyNode removePolicyNode(PKIXPolicyNode pKIXPolicyNode, List[] listArr, PKIXPolicyNode pKIXPolicyNode2) {
        PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) pKIXPolicyNode2.getParent();
        if (pKIXPolicyNode == null) {
            return null;
        }
        if (pKIXPolicyNode3 != null) {
            pKIXPolicyNode3.removeChild(pKIXPolicyNode2);
            removePolicyNodeRecurse(listArr, pKIXPolicyNode2);
            return pKIXPolicyNode;
        }
        for (int i10 = 0; i10 < listArr.length; i10++) {
            listArr[i10] = new ArrayList();
        }
        return null;
    }

    private static void removePolicyNodeRecurse(List[] listArr, PKIXPolicyNode pKIXPolicyNode) {
        listArr[pKIXPolicyNode.getDepth()].remove(pKIXPolicyNode);
        if (pKIXPolicyNode.hasChildren()) {
            Iterator children = pKIXPolicyNode.getChildren();
            while (children.hasNext()) {
                removePolicyNodeRecurse(listArr, (PKIXPolicyNode) children.next());
            }
        }
    }

    public static void verifyX509Certificate(X509Certificate x509Certificate, PublicKey publicKey, String str) throws GeneralSecurityException {
        if (str == null) {
            x509Certificate.verify(publicKey);
        } else {
            x509Certificate.verify(publicKey, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003c A[PHI: r5
  0x003c: PHI (r5v5 ur.RFQ3AA8) = (r5v1 ur.RFQ3AA8), (r5v1 ur.RFQ3AA8), (r5v1 ur.RFQ3AA8), (r5v2 ur.RFQ3AA8), (r5v2 ur.RFQ3AA8), (r5v1 ur.RFQ3AA8) binds: [B:13:0x0042, B:15:0x0048, B:17:0x004e, B:34:0x003c, B:21:0x006a, B:9:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    public static TrustAnchor findTrustAnchor(X509Certificate x509Certificate, Set set, String str) throws AnnotatedException {
        X509CertSelector x509CertSelector = new X509CertSelector();
        X500Principal issuerX500Principal = x509Certificate.getIssuerX500Principal();
        x509CertSelector.setSubject(issuerX500Principal);
        Iterator it2 = set.iterator();
        TrustAnchor trustAnchor = null;
        Exception e10 = null;
        p637ur.RFQ3AA8 rfq3aa8IvfTYNl = null;
        PublicKey cAPublicKey = null;
        while (it2.hasNext() && trustAnchor == null) {
            trustAnchor = (TrustAnchor) it2.next();
            if (trustAnchor.getTrustedCert() != null) {
                if (x509CertSelector.match(trustAnchor.getTrustedCert())) {
                    cAPublicKey = trustAnchor.getTrustedCert().getPublicKey();
                } else {
                    trustAnchor = null;
                }
            } else if (trustAnchor.getCA() == null || trustAnchor.getCAName() == null || trustAnchor.getCAPublicKey() == null) {
                trustAnchor = null;
            } else {
                if (rfq3aa8IvfTYNl == null) {
                    rfq3aa8IvfTYNl = p637ur.RFQ3AA8.ivfTYNl(issuerX500Principal.getEncoded());
                }
                try {
                    if (rfq3aa8IvfTYNl.equals(p637ur.RFQ3AA8.ivfTYNl(trustAnchor.getCA().getEncoded()))) {
                        cAPublicKey = trustAnchor.getCAPublicKey();
                    } else {
                        trustAnchor = null;
                    }
                } catch (IllegalArgumentException unused) {
                }
            }
            if (cAPublicKey != null) {
                try {
                    verifyX509Certificate(x509Certificate, cAPublicKey, str);
                } catch (Exception e11) {
                    e10 = e11;
                    trustAnchor = null;
                    cAPublicKey = null;
                }
            }
        }
        if (trustAnchor != null || e10 == null) {
            return trustAnchor;
        }
        throw new AnnotatedException("TrustAnchor found but certificate validation failed.", e10);
    }
}
