package org.bouncycastle.jce.provider;

import At.HicDZW;
import At.XbU7b;
import android.support.v4.media.MY3jR;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilder;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathValidator;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import p335ks.Bv3FS;
import p335ks.Gyx10a;
import p335ks.NUIvmoc;
import p335ks.U080F;
import p335ks.VI3TfJlk;
import p457os.RFQ3AA8;
import p517qs.AAnYcst;
import p696wr.AXWzg4r;
import p696wr.BgOcqi;
import p696wr.H8UuVVi;
import p696wr.Jg4Z0Io9;
import p696wr.LksRT6;
import p696wr.Lx1jI;
import p696wr.O5Z56VT6;
import p696wr.ZTkvew3;

/* JADX INFO: loaded from: classes5.dex */
class RFC3281CertPathUtilities {
    private static final String TARGET_INFORMATION = Jg4Z0Io9.gWHlGdCk.d3penA();
    private static final String NO_REV_AVAIL = Jg4Z0Io9.rNBr2J6.d3penA();
    private static final String CRL_DISTRIBUTION_POINTS = Jg4Z0Io9.qLTwSRg.d3penA();
    private static final String AUTHORITY_INFO_ACCESS = Jg4Z0Io9.jac3rpKK.d3penA();

    public static void additionalChecks(XbU7b xbU7b, Set set, Set set2) throws CertPathValidatorException {
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (xbU7b.aXYSYCVY(str) != null) {
                throw new CertPathValidatorException("Attribute certificate contains prohibited attribute: " + str + ".");
            }
        }
        Iterator it3 = set2.iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            if (xbU7b.aXYSYCVY(str2) == null) {
                throw new CertPathValidatorException("Attribute certificate does not contain necessary attribute: " + str2 + ".");
            }
        }
    }

    private static void checkCRL(O5Z56VT6 o5z56vt6, XbU7b xbU7b, NUIvmoc nUIvmoc, Date date, Date date2, X509Certificate x509Certificate, CertStatus certStatus, ReasonsMask reasonsMask, List list, RFQ3AA8 rfq3aa8) throws AnnotatedException, RecoverableCertPathValidatorException {
        X509CRL x509crlProcessCRLH;
        if (xbU7b.getExtensionValue(ZTkvew3.tsE7SX.d3penA()) != null) {
            return;
        }
        if (date2.getTime() > date.getTime()) {
            throw new AnnotatedException("Validation time is in future.");
        }
        Iterator it2 = CertPathValidatorUtilities.getCompleteCRLs(new U080F(nUIvmoc, date2, null, -1, x509Certificate, null), o5z56vt6, xbU7b, nUIvmoc, date2).iterator();
        boolean z10 = false;
        AnnotatedException e10 = null;
        while (it2.hasNext() && certStatus.getCertStatus() == 11 && !reasonsMask.isAllReasons()) {
            try {
                X509CRL x509crl = (X509CRL) it2.next();
                ReasonsMask reasonsMaskProcessCRLD = RFC3280CertPathUtilities.processCRLD(x509crl, o5z56vt6);
                if (reasonsMaskProcessCRLD.hasNewReasons(reasonsMask)) {
                    try {
                        PublicKey publicKeyProcessCRLG = RFC3280CertPathUtilities.processCRLG(x509crl, RFC3280CertPathUtilities.processCRLF(x509crl, xbU7b, null, null, nUIvmoc, list, rfq3aa8));
                        if (nUIvmoc.gA0EO()) {
                            try {
                                x509crlProcessCRLH = RFC3280CertPathUtilities.processCRLH(CertPathValidatorUtilities.getDeltaCRLs(date, x509crl, nUIvmoc.rJCQt16(), nUIvmoc.uYRSwDm(), rfq3aa8), publicKeyProcessCRLG);
                            } catch (AnnotatedException e11) {
                                e10 = e11;
                            }
                        } else {
                            x509crlProcessCRLH = null;
                        }
                        if (nUIvmoc.mK94T() != 1 && xbU7b.getNotAfter().getTime() < x509crl.getThisUpdate().getTime()) {
                            throw new AnnotatedException("No valid CRL for current time found.");
                        }
                        RFC3280CertPathUtilities.processCRLB1(o5z56vt6, xbU7b, x509crl);
                        RFC3280CertPathUtilities.processCRLB2(o5z56vt6, xbU7b, x509crl);
                        RFC3280CertPathUtilities.processCRLC(x509crlProcessCRLH, x509crl, nUIvmoc);
                        RFC3280CertPathUtilities.processCRLI(date2, x509crlProcessCRLH, xbU7b, certStatus, nUIvmoc);
                        RFC3280CertPathUtilities.processCRLJ(date2, x509crl, xbU7b, certStatus);
                        if (certStatus.getCertStatus() == 8) {
                            certStatus.setCertStatus(11);
                        }
                        reasonsMask.addReasons(reasonsMaskProcessCRLD);
                        z10 = true;
                    } catch (AnnotatedException e12) {
                        e10 = e12;
                    }
                } else {
                    continue;
                }
            } catch (AnnotatedException e13) {
                e10 = e13;
            }
        }
        if (!z10) {
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0106  */
    public static void checkCRLs(XbU7b xbU7b, NUIvmoc nUIvmoc, Date date, Date date2, X509Certificate x509Certificate, List list, RFQ3AA8 rfq3aa8) throws CertPathValidatorException {
        boolean z10;
        AnnotatedException annotatedException;
        AnnotatedException annotatedException2;
        XbU7b xbU7b2 = xbU7b;
        if (nUIvmoc.jdF33N()) {
            if (xbU7b2.getExtensionValue(NO_REV_AVAIL) != null) {
                if (xbU7b2.getExtensionValue(CRL_DISTRIBUTION_POINTS) != null || xbU7b2.getExtensionValue(AUTHORITY_INFO_ACCESS) != null) {
                    throw new CertPathValidatorException("No rev avail extension is set, but also an AC revocation pointer.");
                }
                return;
            }
            try {
                Lx1jI lx1jIIvfTYNl = Lx1jI.ivfTYNl(CertPathValidatorUtilities.getExtensionValue(xbU7b2, CRL_DISTRIBUTION_POINTS));
                List arrayList = new ArrayList();
                try {
                    Date date3 = date2;
                    RFQ3AA8 rfq3aa9 = rfq3aa8;
                    arrayList.addAll(CertPathValidatorUtilities.getAdditionalStoresFromCRLDistributionPoint(lx1jIIvfTYNl, nUIvmoc.oyaOvpOs(), date3, rfq3aa9));
                    NUIvmoc.AAnYcst aAnYcst = new NUIvmoc.AAnYcst(nUIvmoc);
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        aAnYcst.uTIfLNK0((Bv3FS) arrayList);
                    }
                    NUIvmoc nUIvmocUYRSwDm = aAnYcst.uYRSwDm();
                    CertStatus certStatus = new CertStatus();
                    ReasonsMask reasonsMask = new ReasonsMask();
                    boolean z11 = true;
                    if (lx1jIIvfTYNl != null) {
                        try {
                            O5Z56VT6[] o5z56vt6ArrZDWsfFRp = lx1jIIvfTYNl.zDWsfFRp();
                            int i10 = 0;
                            boolean z12 = false;
                            while (i10 < o5z56vt6ArrZDWsfFRp.length && certStatus.getCertStatus() == 11 && !reasonsMask.isAllReasons()) {
                                try {
                                    O5Z56VT6[] o5z56vt6Arr = o5z56vt6ArrZDWsfFRp;
                                    int i11 = i10;
                                    checkCRL(o5z56vt6Arr[i10], xbU7b2, (NUIvmoc) nUIvmocUYRSwDm.clone(), date, date3, x509Certificate, certStatus, reasonsMask, list, rfq3aa9);
                                    i10 = i11 + 1;
                                    xbU7b2 = xbU7b;
                                    date3 = date2;
                                    rfq3aa9 = rfq3aa8;
                                    z12 = true;
                                    o5z56vt6ArrZDWsfFRp = o5z56vt6Arr;
                                } catch (AnnotatedException e10) {
                                    z10 = z12;
                                    annotatedException = new AnnotatedException("No valid CRL for distribution point found.", e10);
                                }
                            }
                            z10 = z12;
                        } catch (Exception e11) {
                            throw new AAnYcst("Distribution points could not be read.", e11);
                        }
                    } else {
                        z10 = false;
                    }
                    annotatedException = null;
                    if (certStatus.getCertStatus() == 11) {
                        try {
                            if (reasonsMask.isAllReasons()) {
                                annotatedException2 = annotatedException;
                                z11 = z10;
                            } else {
                                try {
                                    checkCRL(new O5Z56VT6(new AXWzg4r(0, new LksRT6(new H8UuVVi(4, PrincipalUtils.getEncodedIssuerPrincipal(xbU7b)))), null, null), xbU7b, (NUIvmoc) nUIvmocUYRSwDm.clone(), date, date2, x509Certificate, certStatus, reasonsMask, list, rfq3aa8);
                                    annotatedException2 = annotatedException;
                                } catch (Exception e12) {
                                    throw new AnnotatedException("Issuer from certificate for CRL could not be reencoded.", e12);
                                }
                            }
                        } catch (AnnotatedException e13) {
                            annotatedException2 = new AnnotatedException("No valid CRL for distribution point found.", e13);
                        }
                    } else {
                        annotatedException2 = annotatedException;
                        z11 = z10;
                    }
                    if (!z11) {
                        throw new AAnYcst("No valid CRL found.", annotatedException2);
                    }
                    if (certStatus.getCertStatus() == 11) {
                        if (!reasonsMask.isAllReasons() && certStatus.getCertStatus() == 11) {
                            certStatus.setCertStatus(12);
                        }
                        if (certStatus.getCertStatus() == 12) {
                            throw new CertPathValidatorException("Attribute certificate status could not be determined.");
                        }
                        return;
                    }
                    throw new CertPathValidatorException(("Attribute certificate revocation after " + certStatus.getRevocationDate()) + ", reason: " + RFC3280CertPathUtilities.crlReasons[certStatus.getCertStatus()]);
                } catch (AnnotatedException e14) {
                    throw new CertPathValidatorException("No additional CRL locations could be decoded from CRL distribution point extension.", e14);
                }
            } catch (AnnotatedException e15) {
                throw new CertPathValidatorException("CRL distribution point extension could not be read.", e15);
            }
        }
    }

    public static CertPath processAttrCert1(XbU7b xbU7b, NUIvmoc nUIvmoc) throws CertPathValidatorException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (xbU7b.eszJ2B0a().zDWsfFRp() != null) {
            X509CertSelector x509CertSelector = new X509CertSelector();
            x509CertSelector.setSerialNumber(xbU7b.eszJ2B0a().rjljd6i());
            for (Principal principal : xbU7b.eszJ2B0a().zDWsfFRp()) {
                try {
                    if (principal instanceof X500Principal) {
                        x509CertSelector.setIssuer(((X500Principal) principal).getEncoded());
                    }
                    CertPathValidatorUtilities.findCertificates(linkedHashSet, new VI3TfJlk.AAnYcst(x509CertSelector).eszJ2B0a(), nUIvmoc.rJCQt16());
                } catch (IOException e10) {
                    throw new AAnYcst("Unable to encode X500 principal.", e10);
                } catch (AnnotatedException e11) {
                    throw new AAnYcst("Public key certificate for attribute certificate cannot be searched.", e11);
                }
            }
            if (linkedHashSet.isEmpty()) {
                throw new CertPathValidatorException("Public key certificate specified in base certificate ID for attribute certificate cannot be found.");
            }
        }
        if (xbU7b.eszJ2B0a().eLbhX59K() != null) {
            HicDZW hicDZW = new HicDZW();
            for (Principal principal2 : xbU7b.eszJ2B0a().eLbhX59K()) {
                try {
                    if (principal2 instanceof X500Principal) {
                        hicDZW.setIssuer(((X500Principal) principal2).getEncoded());
                    }
                    CertPathValidatorUtilities.findCertificates(linkedHashSet, new VI3TfJlk.AAnYcst(hicDZW).eszJ2B0a(), nUIvmoc.rJCQt16());
                } catch (IOException e12) {
                    throw new AAnYcst("Unable to encode X500 principal.", e12);
                } catch (AnnotatedException e13) {
                    throw new AAnYcst("Public key certificate for attribute certificate cannot be searched.", e13);
                }
            }
            if (linkedHashSet.isEmpty()) {
                throw new CertPathValidatorException("Public key certificate specified in entity name for attribute certificate cannot be found.");
            }
        }
        NUIvmoc.AAnYcst aAnYcst = new NUIvmoc.AAnYcst(nUIvmoc);
        Iterator it2 = linkedHashSet.iterator();
        AAnYcst aAnYcst2 = null;
        CertPathBuilderResult certPathBuilderResultBuild = null;
        while (it2.hasNext()) {
            HicDZW hicDZW2 = new HicDZW();
            hicDZW2.setCertificate((X509Certificate) it2.next());
            aAnYcst.mTWLV(new VI3TfJlk.AAnYcst(hicDZW2).eszJ2B0a());
            try {
                try {
                    certPathBuilderResultBuild = CertPathBuilder.getInstance("PKIX", BouncyCastleProvider.PROVIDER_NAME).build(new Gyx10a.AAnYcst(aAnYcst.uYRSwDm()).zDWsfFRp());
                } catch (InvalidAlgorithmParameterException e14) {
                    throw new RuntimeException(e14.getMessage());
                } catch (CertPathBuilderException e15) {
                    aAnYcst2 = new AAnYcst("Certification path for public key certificate of attribute certificate could not be build.", e15);
                }
            } catch (NoSuchAlgorithmException e16) {
                throw new AAnYcst("Support class could not be created.", e16);
            } catch (NoSuchProviderException e17) {
                throw new AAnYcst("Support class could not be created.", e17);
            }
        }
        if (aAnYcst2 == null) {
            return certPathBuilderResultBuild.getCertPath();
        }
        throw aAnYcst2;
    }

    public static CertPathValidatorResult processAttrCert2(CertPath certPath, NUIvmoc nUIvmoc) throws CertPathValidatorException {
        try {
            try {
                return CertPathValidator.getInstance("PKIX", BouncyCastleProvider.PROVIDER_NAME).validate(certPath, nUIvmoc);
            } catch (InvalidAlgorithmParameterException e10) {
                throw new RuntimeException(e10.getMessage());
            } catch (CertPathValidatorException e11) {
                throw new AAnYcst("Certification path for issuer certificate of attribute certificate could not be validated.", e11);
            }
        } catch (NoSuchAlgorithmException e12) {
            throw new AAnYcst("Support class could not be created.", e12);
        } catch (NoSuchProviderException e13) {
            throw new AAnYcst("Support class could not be created.", e13);
        }
    }

    public static void processAttrCert3(X509Certificate x509Certificate, NUIvmoc nUIvmoc) throws CertPathValidatorException {
        boolean[] keyUsage = x509Certificate.getKeyUsage();
        if (keyUsage != null && ((keyUsage.length <= 0 || !keyUsage[0]) && (keyUsage.length <= 1 || !keyUsage[1]))) {
            throw new CertPathValidatorException("Attribute certificate issuer public key cannot be used to validate digital signatures.");
        }
        if (x509Certificate.getBasicConstraints() != -1) {
            throw new CertPathValidatorException("Attribute certificate issuer is also a public key certificate issuer.");
        }
    }

    public static void processAttrCert4(X509Certificate x509Certificate, Set set) throws CertPathValidatorException {
        Iterator it2 = set.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            TrustAnchor trustAnchor = (TrustAnchor) it2.next();
            if (x509Certificate.getSubjectX500Principal().getName("RFC2253").equals(trustAnchor.getCAName()) || x509Certificate.equals(trustAnchor.getTrustedCert())) {
                z10 = true;
            }
        }
        if (!z10) {
            throw new CertPathValidatorException("Attribute certificate issuer is not directly trusted.");
        }
    }

    public static void processAttrCert5(XbU7b xbU7b, Date date) throws CertPathValidatorException {
        try {
            xbU7b.checkValidity(date);
        } catch (CertificateExpiredException e10) {
            throw new AAnYcst("Attribute certificate is not valid.", e10);
        } catch (CertificateNotYetValidException e11) {
            throw new AAnYcst("Attribute certificate is not valid.", e11);
        }
    }

    public static void processAttrCert7(XbU7b xbU7b, CertPath certPath, CertPath certPath2, NUIvmoc nUIvmoc, Set set) throws CertPathValidatorException {
        Set<String> criticalExtensionOIDs = xbU7b.getCriticalExtensionOIDs();
        String str = TARGET_INFORMATION;
        if (criticalExtensionOIDs.contains(str)) {
            try {
                BgOcqi.zDWsfFRp(CertPathValidatorUtilities.getExtensionValue(xbU7b, str));
            } catch (IllegalArgumentException e10) {
                throw new AAnYcst("Target information extension could not be read.", e10);
            } catch (AnnotatedException e11) {
                throw new AAnYcst("Target information extension could not be read.", e11);
            }
        }
        criticalExtensionOIDs.remove(str);
        Iterator it2 = set.iterator();
        if (it2.hasNext()) {
            MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
        if (criticalExtensionOIDs.isEmpty()) {
            return;
        }
        throw new CertPathValidatorException("Attribute certificate contains unsupported critical extensions: " + criticalExtensionOIDs);
    }
}
