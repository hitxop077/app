package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.PKIXParameters;
import java.security.cert.PKIXRevocationChecker;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p335ks.Gyx10a;
import p335ks.NUIvmoc;
import p335ks.SFMiYa;
import p366ls.MY3jR;
import p457os.RFQ3AA8;
import p696wr.AAnYcst;
import p696wr.Jg4Z0Io9;
import p696wr.YcaGN;

/* JADX INFO: loaded from: classes5.dex */
public class PKIXCertPathValidatorSpi_8 extends CertPathValidatorSpi {
    private final RFQ3AA8 helper;
    private final boolean isForCRLCheck;

    public PKIXCertPathValidatorSpi_8() {
        this(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void checkCertificate(X509Certificate x509Certificate) throws AnnotatedException {
        if (!(x509Certificate instanceof MY3jR)) {
            try {
                YcaGN.dUI84(x509Certificate.getTBSCertificate());
                return;
            } catch (IllegalArgumentException e10) {
                throw new AnnotatedException(e10.getMessage());
            } catch (CertificateEncodingException e11) {
                throw new AnnotatedException("unable to process TBSCertificate", e11);
            }
        }
        try {
            if (((MY3jR) x509Certificate).getTBSCertificateNative() != null) {
                return;
            }
            e = null;
            throw new AnnotatedException("unable to process TBSCertificate", e);
        } catch (RuntimeException e12) {
            e = e12;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.security.cert.CertPathValidatorSpi
    public CertPathValidatorResult engineValidate(CertPath certPath, CertPathParameters certPathParameters) throws CertPathValidatorException, InvalidAlgorithmParameterException {
        NUIvmoc nUIvmocEszJ2B0a;
        p637ur.RFQ3AA8 ca2;
        PublicKey cAPublicKey;
        HashSet hashSet;
        int iPrepareNextCertM;
        ArrayList arrayList;
        int iPrepareNextCertI1;
        int iPrepareNextCertI2;
        int iPrepareNextCertJ;
        HashSet hashSet2;
        ArrayList arrayList2;
        p637ur.RFQ3AA8 subjectPrincipal;
        CertPath certPath2 = certPath;
        if (certPathParameters instanceof PKIXParameters) {
            nUIvmocEszJ2B0a = new NUIvmoc.AAnYcst((PKIXParameters) certPathParameters).uYRSwDm();
        } else if (certPathParameters instanceof Gyx10a) {
            nUIvmocEszJ2B0a = ((Gyx10a) certPathParameters).eszJ2B0a();
        } else {
            if (!(certPathParameters instanceof NUIvmoc)) {
                throw new InvalidAlgorithmParameterException("Parameters must be a " + PKIXParameters.class.getName() + " instance.");
            }
            nUIvmocEszJ2B0a = (NUIvmoc) certPathParameters;
        }
        if (nUIvmocEszJ2B0a.c1pvtY() == null) {
            throw new InvalidAlgorithmParameterException("trustAnchors is null, this is not allowed for certification path validation.");
        }
        List<? extends Certificate> certificates = certPath2.getCertificates();
        int size = certificates.size();
        if (certificates.isEmpty()) {
            throw new CertPathValidatorException("Certification path is empty.", null, certPath2, -1);
        }
        Date validityDate = CertPathValidatorUtilities.getValidityDate(nUIvmocEszJ2B0a, new Date());
        Set setRtsRj = nUIvmocEszJ2B0a.rtsRj();
        try {
            TrustAnchor trustAnchorFindTrustAnchor = CertPathValidatorUtilities.findTrustAnchor((X509Certificate) certificates.get(certificates.size() - 1), nUIvmocEszJ2B0a.c1pvtY(), nUIvmocEszJ2B0a.bsO5Vo());
            if (trustAnchorFindTrustAnchor != null) {
                checkCertificate(trustAnchorFindTrustAnchor.getTrustedCert());
                NUIvmoc nUIvmocUYRSwDm = new NUIvmoc.AAnYcst(nUIvmocEszJ2B0a).rJCQt16(trustAnchorFindTrustAnchor).uYRSwDm();
                ArrayList arrayList3 = new ArrayList();
                SFMiYa provRevocationChecker = null;
                for (PKIXCertPathChecker pKIXCertPathChecker : nUIvmocUYRSwDm.mTWLV()) {
                    pKIXCertPathChecker.init(false);
                    if (!(pKIXCertPathChecker instanceof PKIXRevocationChecker)) {
                        arrayList3.add(pKIXCertPathChecker);
                    } else {
                        if (provRevocationChecker != null) {
                            throw new CertPathValidatorException("only one PKIXRevocationChecker allowed");
                        }
                        provRevocationChecker = pKIXCertPathChecker instanceof SFMiYa ? (SFMiYa) pKIXCertPathChecker : new WrappedRevocationChecker(pKIXCertPathChecker);
                    }
                }
                if (nUIvmocUYRSwDm.jdF33N() && provRevocationChecker == null) {
                    provRevocationChecker = new ProvRevocationChecker(this.helper);
                }
                int i10 = size + 1;
                ArrayList[] arrayListArr = new ArrayList[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    arrayListArr[i11] = new ArrayList();
                }
                HashSet hashSet3 = new HashSet();
                int i12 = 1;
                hashSet3.add(RFC3280CertPathUtilities.ANY_POLICY);
                PKIXPolicyNode pKIXPolicyNode = new PKIXPolicyNode(new ArrayList(), 0, hashSet3, null, new HashSet(), RFC3280CertPathUtilities.ANY_POLICY, false);
                arrayListArr[0].add(pKIXPolicyNode);
                PKIXNameConstraintValidator pKIXNameConstraintValidator = new PKIXNameConstraintValidator();
                HashSet hashSet4 = new HashSet();
                int i13 = nUIvmocUYRSwDm.nyeBEo() ? 0 : i10;
                int i14 = nUIvmocUYRSwDm.eTQUrp() ? 0 : i10;
                if (nUIvmocUYRSwDm.wtGiK9b()) {
                    i10 = 0;
                }
                X509Certificate trustedCert = trustAnchorFindTrustAnchor.getTrustedCert();
                try {
                    if (trustedCert != null) {
                        ca2 = PrincipalUtils.getSubjectPrincipal(trustedCert);
                        cAPublicKey = trustedCert.getPublicKey();
                    } else {
                        ca2 = PrincipalUtils.getCA(trustAnchorFindTrustAnchor);
                        cAPublicKey = trustAnchorFindTrustAnchor.getCAPublicKey();
                    }
                    try {
                        AAnYcst algorithmIdentifier = CertPathValidatorUtilities.getAlgorithmIdentifier(cAPublicKey);
                        algorithmIdentifier.zDWsfFRp();
                        algorithmIdentifier.qLLw0g();
                        if (nUIvmocUYRSwDm.sMxPLer() != null && !nUIvmocUYRSwDm.sMxPLer().match((Certificate) certificates.get(0))) {
                            throw new p517qs.AAnYcst("Target certificate in certification path does not match targetConstraints.", null, certPath2, 0);
                        }
                        int i15 = i13;
                        PKIXPolicyNode pKIXPolicyNode2 = pKIXPolicyNode;
                        int i16 = i15;
                        PublicKey publicKey = cAPublicKey;
                        ArrayList arrayList4 = arrayList3;
                        int size2 = certificates.size() - 1;
                        int i17 = i10;
                        PublicKey publicKey2 = publicKey;
                        NUIvmoc nUIvmoc = nUIvmocUYRSwDm;
                        int i18 = size;
                        X509Certificate x509Certificate = null;
                        while (size2 >= 0) {
                            int i19 = size - size2;
                            List<? extends Certificate> list = certificates;
                            X509Certificate x509Certificate2 = (X509Certificate) certificates.get(size2);
                            boolean z10 = size2 == list.size() + (-1) ? i12 : 0;
                            try {
                                checkCertificate(x509Certificate2);
                                NUIvmoc nUIvmoc2 = nUIvmoc;
                                int i20 = i18;
                                X509Certificate x509Certificate3 = trustedCert;
                                Set set = setRtsRj;
                                int i21 = i16;
                                Date date = validityDate;
                                p637ur.RFQ3AA8 rfq3aa8 = ca2;
                                ArrayList[] arrayListArr2 = arrayListArr;
                                TrustAnchor trustAnchor = trustAnchorFindTrustAnchor;
                                certPath2 = certPath;
                                RFC3280CertPathUtilities.processCertA(certPath2, nUIvmoc2, date, provRevocationChecker, size2, publicKey2, z10, rfq3aa8, x509Certificate3);
                                int i22 = size2;
                                PublicKey publicKey3 = publicKey2;
                                X509Certificate x509Certificate4 = x509Certificate3;
                                SFMiYa sFMiYa = provRevocationChecker;
                                RFC3280CertPathUtilities.processCertBC(certPath2, i22, pKIXNameConstraintValidator, this.isForCRLCheck);
                                HashSet hashSet5 = hashSet4;
                                int i23 = i14;
                                PKIXPolicyNode pKIXPolicyNodeProcessCertE = RFC3280CertPathUtilities.processCertE(certPath2, i22, RFC3280CertPathUtilities.processCertD(certPath2, i22, hashSet5, pKIXPolicyNode2, arrayListArr2, i23, this.isForCRLCheck));
                                RFC3280CertPathUtilities.processCertF(certPath2, i22, pKIXPolicyNodeProcessCertE, i21);
                                if (i19 != size) {
                                    try {
                                        if (x509Certificate2 != null) {
                                            hashSet4 = hashSet5;
                                            int i24 = i12;
                                            if (x509Certificate2.getVersion() == i24) {
                                                if (i19 != i24 || !x509Certificate2.equals(trustAnchor.getTrustedCert())) {
                                                    throw new CertPathValidatorException("Version 1 certificates can't be used as CA ones.", null, certPath2, i22);
                                                }
                                            }
                                            size2 = i22 - 1;
                                            validityDate = date;
                                            arrayListArr = arrayListArr2;
                                            trustAnchorFindTrustAnchor = trustAnchor;
                                            arrayList4 = arrayList;
                                            i18 = iPrepareNextCertM;
                                            provRevocationChecker = sFMiYa;
                                            x509Certificate = x509Certificate2;
                                            setRtsRj = set;
                                            nUIvmoc = nUIvmoc2;
                                            certificates = list;
                                            trustedCert = x509Certificate4;
                                            i12 = 1;
                                        } else {
                                            hashSet4 = hashSet5;
                                        }
                                        PublicKey nextWorkingKey = CertPathValidatorUtilities.getNextWorkingKey(certPath2.getCertificates(), i22, this.helper);
                                        AAnYcst algorithmIdentifier2 = CertPathValidatorUtilities.getAlgorithmIdentifier(nextWorkingKey);
                                        algorithmIdentifier2.zDWsfFRp();
                                        algorithmIdentifier2.qLLw0g();
                                        x509Certificate4 = x509Certificate2;
                                        ca2 = subjectPrincipal;
                                        i16 = iPrepareNextCertI1;
                                        i14 = iPrepareNextCertJ;
                                        publicKey2 = nextWorkingKey;
                                        arrayList = arrayList2;
                                        i17 = iPrepareNextCertI2;
                                        size2 = i22 - 1;
                                        validityDate = date;
                                        arrayListArr = arrayListArr2;
                                        trustAnchorFindTrustAnchor = trustAnchor;
                                        arrayList4 = arrayList;
                                        i18 = iPrepareNextCertM;
                                        provRevocationChecker = sFMiYa;
                                        x509Certificate = x509Certificate2;
                                        setRtsRj = set;
                                        nUIvmoc = nUIvmoc2;
                                        certificates = list;
                                        trustedCert = x509Certificate4;
                                        i12 = 1;
                                    } catch (CertPathValidatorException e10) {
                                        throw new CertPathValidatorException("Next working key could not be retrieved.", e10, certPath2, i22);
                                    }
                                    RFC3280CertPathUtilities.prepareNextCertA(certPath2, i22);
                                    PKIXPolicyNode pKIXPolicyNodePrepareCertB = RFC3280CertPathUtilities.prepareCertB(certPath2, i22, arrayListArr2, pKIXPolicyNodeProcessCertE, i17);
                                    RFC3280CertPathUtilities.prepareNextCertG(certPath2, i22, pKIXNameConstraintValidator);
                                    int iPrepareNextCertH1 = RFC3280CertPathUtilities.prepareNextCertH1(certPath2, i22, i21);
                                    int iPrepareNextCertH2 = RFC3280CertPathUtilities.prepareNextCertH2(certPath2, i22, i17);
                                    int iPrepareNextCertH3 = RFC3280CertPathUtilities.prepareNextCertH3(certPath2, i22, i23);
                                    iPrepareNextCertI1 = RFC3280CertPathUtilities.prepareNextCertI1(certPath2, i22, iPrepareNextCertH1);
                                    iPrepareNextCertI2 = RFC3280CertPathUtilities.prepareNextCertI2(certPath2, i22, iPrepareNextCertH2);
                                    iPrepareNextCertJ = RFC3280CertPathUtilities.prepareNextCertJ(certPath2, i22, iPrepareNextCertH3);
                                    RFC3280CertPathUtilities.prepareNextCertK(certPath2, i22);
                                    iPrepareNextCertM = RFC3280CertPathUtilities.prepareNextCertM(certPath2, i22, RFC3280CertPathUtilities.prepareNextCertL(certPath2, i22, i20));
                                    RFC3280CertPathUtilities.prepareNextCertN(certPath2, i22);
                                    Set<String> criticalExtensionOIDs = x509Certificate2.getCriticalExtensionOIDs();
                                    if (criticalExtensionOIDs != null) {
                                        hashSet2 = new HashSet(criticalExtensionOIDs);
                                        hashSet2.remove(RFC3280CertPathUtilities.KEY_USAGE);
                                        hashSet2.remove(RFC3280CertPathUtilities.CERTIFICATE_POLICIES);
                                        hashSet2.remove(RFC3280CertPathUtilities.POLICY_MAPPINGS);
                                        hashSet2.remove(RFC3280CertPathUtilities.INHIBIT_ANY_POLICY);
                                        hashSet2.remove(RFC3280CertPathUtilities.ISSUING_DISTRIBUTION_POINT);
                                        hashSet2.remove(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
                                        hashSet2.remove(RFC3280CertPathUtilities.POLICY_CONSTRAINTS);
                                        hashSet2.remove(RFC3280CertPathUtilities.BASIC_CONSTRAINTS);
                                        hashSet2.remove(RFC3280CertPathUtilities.SUBJECT_ALTERNATIVE_NAME);
                                        hashSet2.remove(RFC3280CertPathUtilities.NAME_CONSTRAINTS);
                                    } else {
                                        hashSet2 = new HashSet();
                                    }
                                    arrayList2 = arrayList4;
                                    RFC3280CertPathUtilities.prepareNextCertO(certPath2, i22, hashSet2, arrayList2);
                                    subjectPrincipal = PrincipalUtils.getSubjectPrincipal(x509Certificate2);
                                    pKIXPolicyNode2 = pKIXPolicyNodePrepareCertB;
                                } else {
                                    hashSet4 = hashSet5;
                                }
                                arrayList = arrayList4;
                                iPrepareNextCertM = i20;
                                pKIXPolicyNode2 = pKIXPolicyNodeProcessCertE;
                                i14 = i23;
                                i16 = i21;
                                publicKey2 = publicKey3;
                                ca2 = rfq3aa8;
                                size2 = i22 - 1;
                                validityDate = date;
                                arrayListArr = arrayListArr2;
                                trustAnchorFindTrustAnchor = trustAnchor;
                                arrayList4 = arrayList;
                                i18 = iPrepareNextCertM;
                                provRevocationChecker = sFMiYa;
                                x509Certificate = x509Certificate2;
                                setRtsRj = set;
                                nUIvmoc = nUIvmoc2;
                                certificates = list;
                                trustedCert = x509Certificate4;
                                i12 = 1;
                            } catch (AnnotatedException e11) {
                                throw new CertPathValidatorException(e11.getMessage(), e11.getUnderlyingException(), certPath, size2);
                            }
                        }
                        TrustAnchor trustAnchor2 = trustAnchorFindTrustAnchor;
                        int i25 = size2;
                        ArrayList[] arrayListArr3 = arrayListArr;
                        Set set2 = setRtsRj;
                        PKIXPolicyNode pKIXPolicyNode3 = pKIXPolicyNode2;
                        ArrayList arrayList5 = arrayList4;
                        NUIvmoc nUIvmoc3 = nUIvmoc;
                        int i26 = i25 + 1;
                        int iWrapupCertB = RFC3280CertPathUtilities.wrapupCertB(certPath2, i26, RFC3280CertPathUtilities.wrapupCertA(i16, x509Certificate));
                        Set<String> criticalExtensionOIDs2 = x509Certificate.getCriticalExtensionOIDs();
                        if (criticalExtensionOIDs2 != null) {
                            hashSet = new HashSet(criticalExtensionOIDs2);
                            hashSet.remove(RFC3280CertPathUtilities.KEY_USAGE);
                            hashSet.remove(RFC3280CertPathUtilities.CERTIFICATE_POLICIES);
                            hashSet.remove(RFC3280CertPathUtilities.POLICY_MAPPINGS);
                            hashSet.remove(RFC3280CertPathUtilities.INHIBIT_ANY_POLICY);
                            hashSet.remove(RFC3280CertPathUtilities.ISSUING_DISTRIBUTION_POINT);
                            hashSet.remove(RFC3280CertPathUtilities.DELTA_CRL_INDICATOR);
                            hashSet.remove(RFC3280CertPathUtilities.POLICY_CONSTRAINTS);
                            hashSet.remove(RFC3280CertPathUtilities.BASIC_CONSTRAINTS);
                            hashSet.remove(RFC3280CertPathUtilities.SUBJECT_ALTERNATIVE_NAME);
                            hashSet.remove(RFC3280CertPathUtilities.NAME_CONSTRAINTS);
                            hashSet.remove(RFC3280CertPathUtilities.CRL_DISTRIBUTION_POINTS);
                            hashSet.remove(Jg4Z0Io9.lxTJQA.d3penA());
                        } else {
                            hashSet = new HashSet();
                        }
                        RFC3280CertPathUtilities.wrapupCertF(certPath2, i26, arrayList5, hashSet);
                        PKIXPolicyNode pKIXPolicyNodeWrapupCertG = RFC3280CertPathUtilities.wrapupCertG(certPath2, nUIvmoc3, set2, i26, arrayListArr3, pKIXPolicyNode3, hashSet4);
                        if (iWrapupCertB > 0 || pKIXPolicyNodeWrapupCertG != null) {
                            return new PKIXCertPathValidatorResult(trustAnchor2, pKIXPolicyNodeWrapupCertG, x509Certificate.getPublicKey());
                        }
                        throw new CertPathValidatorException("Path processing failed on policy.", null, certPath2, i25);
                    } catch (CertPathValidatorException e12) {
                        throw new p517qs.AAnYcst("Algorithm identifier of public key of trust anchor could not be read.", e12, certPath2, -1);
                    }
                } catch (RuntimeException e13) {
                    throw new p517qs.AAnYcst("Subject of trust anchor could not be (re)encoded.", e13, certPath2, -1);
                }
            }
            try {
                throw new CertPathValidatorException("Trust anchor for certification path not found.", null, certPath2, -1);
            } catch (AnnotatedException e14) {
                e = e14;
            }
        } catch (AnnotatedException e15) {
            e = e15;
        }
        throw new CertPathValidatorException(e.getMessage(), e.getUnderlyingException(), certPath2, certificates.size() - 1);
    }

    public PKIXCertPathValidatorSpi_8(boolean z10) {
        this.helper = new p457os.MY3jR();
        this.isForCRLCheck = z10;
    }

    @Override // java.security.cert.CertPathValidatorSpi
    public PKIXCertPathChecker engineGetRevocationChecker() {
        return new ProvRevocationChecker(this.helper);
    }
}
