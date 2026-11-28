package org.bouncycastle.jce.provider;

import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.X509CRL;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;
import p211gr.XbU7b;
import p211gr.ZKBAd;
import p335ks.Bv3FS;
import p335ks.Gyx10a;
import p335ks.NUIvmoc;
import p335ks.U080F;
import p457os.RFQ3AA8;
import p497q7.SFMiYa;
import p517qs.AAnYcst;
import p696wr.AXWzg4r;
import p696wr.EY5bX;
import p696wr.H8UuVVi;
import p696wr.I1KGSb0S;
import p696wr.JQAVH;
import p696wr.Jg4Z0Io9;
import p696wr.LksRT6;
import p696wr.Lx1jI;
import p696wr.O5Z56VT6;
import p696wr.RkdvoZ;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
class RFC3280CertPathUtilities {
    public static final String ANY_POLICY = "2.5.29.32.0";
    protected static final int CRL_SIGN = 6;
    protected static final int KEY_CERT_SIGN = 5;
    private static final Class revChkClass = ClassUtil.loadClass(RFC3280CertPathUtilities.class, "java.security.cert.PKIXRevocationChecker");
    public static final String CERTIFICATE_POLICIES = Jg4Z0Io9.kEFka3.d3penA();
    public static final String POLICY_MAPPINGS = Jg4Z0Io9.nhkrxQ.d3penA();
    public static final String INHIBIT_ANY_POLICY = Jg4Z0Io9.unpHX.d3penA();
    public static final String ISSUING_DISTRIBUTION_POINT = Jg4Z0Io9.sRtu3PUY.d3penA();
    public static final String FRESHEST_CRL = Jg4Z0Io9.c7YX1WU9.d3penA();
    public static final String DELTA_CRL_INDICATOR = Jg4Z0Io9.cOkM2.d3penA();
    public static final String POLICY_CONSTRAINTS = Jg4Z0Io9.aunfN.d3penA();
    public static final String BASIC_CONSTRAINTS = Jg4Z0Io9.i2VlO.d3penA();
    public static final String CRL_DISTRIBUTION_POINTS = Jg4Z0Io9.qLTwSRg.d3penA();
    public static final String SUBJECT_ALTERNATIVE_NAME = Jg4Z0Io9.pz7TsV.d3penA();
    public static final String NAME_CONSTRAINTS = Jg4Z0Io9.lw3QOa.d3penA();
    public static final String AUTHORITY_KEY_IDENTIFIER = Jg4Z0Io9.gzG2nSGx.d3penA();
    public static final String KEY_USAGE = Jg4Z0Io9.fdmP9GD.d3penA();
    public static final String CRL_NUMBER = Jg4Z0Io9.zigsCJW.d3penA();
    protected static final String[] crlReasons = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", SDKConstants.UNKNOWN, "removeFromCRL", "privilegeWithdrawn", fhlIYZ.CZYYPMMpufPRZtK};

    private static void checkCRL(U080F u080f, O5Z56VT6 o5z56vt6, NUIvmoc nUIvmoc, Date date, Date date2, X509Certificate x509Certificate, X509Certificate x509Certificate2, PublicKey publicKey, CertStatus certStatus, ReasonsMask reasonsMask, List list, RFQ3AA8 rfq3aa8) throws AnnotatedException, RecoverableCertPathValidatorException {
        Set<String> criticalExtensionOIDs;
        if (date2.getTime() > date.getTime()) {
            throw new AnnotatedException("Validation time is in future.");
        }
        Iterator it2 = CertPathValidatorUtilities.getCompleteCRLs(u080f, o5z56vt6, x509Certificate, nUIvmoc, date2).iterator();
        boolean z10 = false;
        AnnotatedException e10 = null;
        while (it2.hasNext() && certStatus.getCertStatus() == 11 && !reasonsMask.isAllReasons()) {
            try {
                X509CRL x509crl = (X509CRL) it2.next();
                ReasonsMask reasonsMaskProcessCRLD = processCRLD(x509crl, o5z56vt6);
                if (reasonsMaskProcessCRLD.hasNewReasons(reasonsMask)) {
                    try {
                        X509CRL x509crlProcessCRLH = nUIvmoc.gA0EO() ? processCRLH(CertPathValidatorUtilities.getDeltaCRLs(date2, x509crl, nUIvmoc.rJCQt16(), nUIvmoc.uYRSwDm(), rfq3aa8), processCRLG(x509crl, processCRLF(x509crl, x509Certificate, x509Certificate2, publicKey, nUIvmoc, list, rfq3aa8))) : null;
                        if (nUIvmoc.mK94T() != 1 && x509Certificate.getNotAfter().getTime() < x509crl.getThisUpdate().getTime()) {
                            throw new AnnotatedException("No valid CRL for current time found.");
                        }
                        processCRLB1(o5z56vt6, x509Certificate, x509crl);
                        processCRLB2(o5z56vt6, x509Certificate, x509crl);
                        processCRLC(x509crlProcessCRLH, x509crl, nUIvmoc);
                        processCRLI(date2, x509crlProcessCRLH, x509Certificate, certStatus, nUIvmoc);
                        processCRLJ(date2, x509crl, x509Certificate, certStatus);
                        if (certStatus.getCertStatus() == 8) {
                            certStatus.setCertStatus(11);
                        }
                        reasonsMask.addReasons(reasonsMaskProcessCRLD);
                        Set<String> criticalExtensionOIDs2 = x509crl.getCriticalExtensionOIDs();
                        if (criticalExtensionOIDs2 != null) {
                            HashSet hashSet = new HashSet(criticalExtensionOIDs2);
                            hashSet.remove(Jg4Z0Io9.sRtu3PUY.d3penA());
                            hashSet.remove(Jg4Z0Io9.cOkM2.d3penA());
                            if (!hashSet.isEmpty()) {
                                throw new AnnotatedException("CRL contains unsupported critical extensions.");
                            }
                        }
                        if (x509crlProcessCRLH != null && (criticalExtensionOIDs = x509crlProcessCRLH.getCriticalExtensionOIDs()) != null) {
                            HashSet hashSet2 = new HashSet(criticalExtensionOIDs);
                            hashSet2.remove(Jg4Z0Io9.sRtu3PUY.d3penA());
                            hashSet2.remove(Jg4Z0Io9.cOkM2.d3penA());
                            if (!hashSet2.isEmpty()) {
                                throw new AnnotatedException("Delta CRL contains unsupported critical extension.");
                            }
                        }
                        z10 = true;
                    } catch (AnnotatedException e11) {
                        e10 = e11;
                    }
                } else {
                    continue;
                }
            } catch (AnnotatedException e12) {
                e10 = e12;
            }
        }
        if (!z10) {
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    public static void checkCRLs(U080F u080f, NUIvmoc nUIvmoc, Date date, Date date2, X509Certificate x509Certificate, X509Certificate x509Certificate2, PublicKey publicKey, List list, RFQ3AA8 rfq3aa8) throws AnnotatedException, RecoverableCertPathValidatorException {
        AnnotatedException e10;
        boolean z10;
        int i10;
        int i11;
        O5Z56VT6[] o5z56vt6Arr;
        int i12;
        try {
            X509Certificate x509Certificate3 = x509Certificate;
            Lx1jI lx1jIIvfTYNl = Lx1jI.ivfTYNl(CertPathValidatorUtilities.getExtensionValue(x509Certificate3, CRL_DISTRIBUTION_POINTS));
            NUIvmoc.AAnYcst aAnYcst = new NUIvmoc.AAnYcst(nUIvmoc);
            try {
                Date date3 = date2;
                RFQ3AA8 rfq3aa9 = rfq3aa8;
                Iterator<Bv3FS> it2 = CertPathValidatorUtilities.getAdditionalStoresFromCRLDistributionPoint(lx1jIIvfTYNl, nUIvmoc.oyaOvpOs(), date3, rfq3aa9).iterator();
                while (it2.hasNext()) {
                    aAnYcst.uTIfLNK0(it2.next());
                }
                CertStatus certStatus = new CertStatus();
                ReasonsMask reasonsMask = new ReasonsMask();
                NUIvmoc nUIvmocUYRSwDm = aAnYcst.uYRSwDm();
                int i13 = 11;
                Object obj = null;
                if (lx1jIIvfTYNl != null) {
                    try {
                        O5Z56VT6[] o5z56vt6ArrZDWsfFRp = lx1jIIvfTYNl.zDWsfFRp();
                        if (o5z56vt6ArrZDWsfFRp != null) {
                            e10 = null;
                            int i14 = 0;
                            z10 = false;
                            while (i14 < o5z56vt6ArrZDWsfFRp.length && certStatus.getCertStatus() == i13 && !reasonsMask.isAllReasons()) {
                                try {
                                    i11 = i13;
                                    o5z56vt6Arr = o5z56vt6ArrZDWsfFRp;
                                    i12 = i14;
                                    try {
                                        checkCRL(u080f, o5z56vt6ArrZDWsfFRp[i14], nUIvmocUYRSwDm, date, date3, x509Certificate3, x509Certificate2, publicKey, certStatus, reasonsMask, list, rfq3aa9);
                                        z10 = true;
                                    } catch (AnnotatedException e11) {
                                        e10 = e11;
                                    }
                                } catch (AnnotatedException e12) {
                                    e10 = e12;
                                    i11 = i13;
                                    o5z56vt6Arr = o5z56vt6ArrZDWsfFRp;
                                    i12 = i14;
                                }
                                i14 = i12 + 1;
                                date3 = date2;
                                x509Certificate3 = x509Certificate;
                                rfq3aa9 = rfq3aa8;
                                i13 = i11;
                                o5z56vt6ArrZDWsfFRp = o5z56vt6Arr;
                                obj = null;
                            }
                            i10 = i13;
                        } else {
                            i10 = 11;
                            z10 = false;
                            e10 = null;
                        }
                    } catch (Exception e13) {
                        throw new AnnotatedException("Distribution points could not be read.", e13);
                    }
                } else {
                    i10 = 11;
                    z10 = false;
                    e10 = null;
                }
                if (certStatus.getCertStatus() == i10 && !reasonsMask.isAllReasons()) {
                    try {
                        try {
                            checkCRL(u080f, new O5Z56VT6(new AXWzg4r(0, new LksRT6(new H8UuVVi(4, PrincipalUtils.getIssuerPrincipal(x509Certificate)))), null, null), (NUIvmoc) nUIvmoc.clone(), date, date2, x509Certificate, x509Certificate2, publicKey, certStatus, reasonsMask, list, rfq3aa8);
                            z10 = true;
                        } catch (RuntimeException e14) {
                            throw new AnnotatedException("Issuer from certificate for CRL could not be reencoded.", e14);
                        }
                    } catch (AnnotatedException e15) {
                        e10 = e15;
                    }
                }
                if (!z10) {
                    if (e10 == null) {
                        throw new AnnotatedException("No valid CRL found.", e10);
                    }
                    throw e10;
                }
                if (certStatus.getCertStatus() == i10) {
                    if (!reasonsMask.isAllReasons() && certStatus.getCertStatus() == i10) {
                        certStatus.setCertStatus(12);
                    }
                    if (certStatus.getCertStatus() == 12) {
                        throw new AnnotatedException("Certificate status could not be determined.");
                    }
                    return;
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
                throw new AnnotatedException(("Certificate revocation after " + simpleDateFormat.format(certStatus.getRevocationDate())) + ", reason: " + crlReasons[certStatus.getCertStatus()]);
            } catch (AnnotatedException e16) {
                throw new AnnotatedException("No additional CRL locations could be decoded from CRL distribution point extension.", e16);
            }
        } catch (Exception e17) {
            throw new AnnotatedException("CRL distribution point extension could not be read.", e17);
        }
    }

    public static PKIXPolicyNode prepareCertB(CertPath certPath, int i10, List[] listArr, PKIXPolicyNode pKIXPolicyNode, int i11) throws CertPathValidatorException {
        Set qualifierSet;
        List<? extends Certificate> certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i10);
        int size = certificates.size() - i10;
        try {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(CertPathValidatorUtilities.getExtensionValue(x509Certificate, POLICY_MAPPINGS));
            if (aliKj1IEgsKh == null) {
                return pKIXPolicyNode;
            }
            HashMap map = new HashMap();
            HashSet<String> hashSet = new HashSet();
            for (int i12 = 0; i12 < aliKj1IEgsKh.size(); i12++) {
                AliKj1I aliKj1I = (AliKj1I) aliKj1IEgsKh.ceTXybVl(i12);
                String strD3penA = ((JmXmcSi) aliKj1I.ceTXybVl(0)).d3penA();
                String strD3penA2 = ((JmXmcSi) aliKj1I.ceTXybVl(1)).d3penA();
                if (map.containsKey(strD3penA)) {
                    ((Set) map.get(strD3penA)).add(strD3penA2);
                } else {
                    HashSet hashSet2 = new HashSet();
                    hashSet2.add(strD3penA2);
                    map.put(strD3penA, hashSet2);
                    hashSet.add(strD3penA);
                }
            }
            PKIXPolicyNode pKIXPolicyNode2 = pKIXPolicyNode;
            for (String str : hashSet) {
                if (i11 > 0) {
                    Iterator it2 = listArr[size].iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            for (PKIXPolicyNode pKIXPolicyNode3 : listArr[size]) {
                                if (ANY_POLICY.equals(pKIXPolicyNode3.getValidPolicy())) {
                                    try {
                                        Enumeration enumerationD3penA = ((AliKj1I) CertPathValidatorUtilities.getExtensionValue(x509Certificate, CERTIFICATE_POLICIES)).d3penA();
                                        while (true) {
                                            if (!enumerationD3penA.hasMoreElements()) {
                                                qualifierSet = null;
                                                break;
                                            }
                                            try {
                                                I1KGSb0S i1KGSb0SZDWsfFRp = I1KGSb0S.zDWsfFRp(enumerationD3penA.nextElement());
                                                if (ANY_POLICY.equals(i1KGSb0SZDWsfFRp.ivfTYNl().d3penA())) {
                                                    try {
                                                        qualifierSet = CertPathValidatorUtilities.getQualifierSet(i1KGSb0SZDWsfFRp.dUI84());
                                                        break;
                                                    } catch (CertPathValidatorException e10) {
                                                        throw new AAnYcst("Policy qualifier info set could not be decoded.", e10, certPath, i10);
                                                    }
                                                }
                                            } catch (Exception e11) {
                                                throw new CertPathValidatorException("Policy information could not be decoded.", e11, certPath, i10);
                                            }
                                        }
                                        Set set = qualifierSet;
                                        boolean zContains = x509Certificate.getCriticalExtensionOIDs() != null ? x509Certificate.getCriticalExtensionOIDs().contains(CERTIFICATE_POLICIES) : false;
                                        PKIXPolicyNode pKIXPolicyNode4 = (PKIXPolicyNode) pKIXPolicyNode3.getParent();
                                        if (!ANY_POLICY.equals(pKIXPolicyNode4.getValidPolicy())) {
                                            break;
                                        }
                                        PKIXPolicyNode pKIXPolicyNode5 = new PKIXPolicyNode(new ArrayList(), size, (Set) map.get(str), pKIXPolicyNode4, set, str, zContains);
                                        pKIXPolicyNode4.addChild(pKIXPolicyNode5);
                                        listArr[size].add(pKIXPolicyNode5);
                                        break;
                                    } catch (AnnotatedException e12) {
                                        throw new AAnYcst("Certificate policies extension could not be decoded.", e12, certPath, i10);
                                    }
                                }
                            }
                            break;
                        }
                        PKIXPolicyNode pKIXPolicyNode6 = (PKIXPolicyNode) it2.next();
                        if (pKIXPolicyNode6.getValidPolicy().equals(str)) {
                            pKIXPolicyNode6.expectedPolicies = (Set) map.get(str);
                            break;
                        }
                    }
                } else if (i11 <= 0) {
                    Iterator it3 = listArr[size].iterator();
                    while (it3.hasNext()) {
                        PKIXPolicyNode pKIXPolicyNode7 = (PKIXPolicyNode) it3.next();
                        if (pKIXPolicyNode7.getValidPolicy().equals(str)) {
                            ((PKIXPolicyNode) pKIXPolicyNode7.getParent()).removeChild(pKIXPolicyNode7);
                            it3.remove();
                            for (int i13 = size - 1; i13 >= 0; i13--) {
                                List list = listArr[i13];
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    PKIXPolicyNode pKIXPolicyNode8 = (PKIXPolicyNode) list.get(i14);
                                    if (!pKIXPolicyNode8.hasChildren()) {
                                        PKIXPolicyNode pKIXPolicyNodeRemovePolicyNode = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode2, listArr, pKIXPolicyNode8);
                                        pKIXPolicyNode2 = pKIXPolicyNodeRemovePolicyNode;
                                        if (pKIXPolicyNodeRemovePolicyNode == null) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return pKIXPolicyNode2;
        } catch (AnnotatedException e13) {
            throw new AAnYcst("Policy mappings extension could not be decoded.", e13, certPath, i10);
        }
    }

    public static void prepareNextCertG(CertPath certPath, int i10, PKIXNameConstraintValidator pKIXNameConstraintValidator) throws CertPathValidatorException {
        try {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), NAME_CONSTRAINTS));
            EY5bX eY5bXQLLw0g = aliKj1IEgsKh != null ? EY5bX.qLLw0g(aliKj1IEgsKh) : null;
            if (eY5bXQLLw0g != null) {
                RkdvoZ[] rkdvoZArrQ1ORKN = eY5bXQLLw0g.q1ORKN();
                if (rkdvoZArrQ1ORKN != null) {
                    try {
                        pKIXNameConstraintValidator.intersectPermittedSubtree(rkdvoZArrQ1ORKN);
                    } catch (Exception e10) {
                        throw new AAnYcst("Permitted subtrees cannot be build from name constraints extension.", e10, certPath, i10);
                    }
                }
                RkdvoZ[] rkdvoZArrDUI84 = eY5bXQLLw0g.dUI84();
                if (rkdvoZArrDUI84 != null) {
                    for (int i11 = 0; i11 != rkdvoZArrDUI84.length; i11++) {
                        try {
                            pKIXNameConstraintValidator.addExcludedSubtree(rkdvoZArrDUI84[i11]);
                        } catch (Exception e11) {
                            throw new AAnYcst("Excluded subtrees cannot be build from name constraints extension.", e11, certPath, i10);
                        }
                    }
                }
            }
        } catch (Exception e12) {
            throw new AAnYcst("Name constraints extension could not be decoded.", e12, certPath, i10);
        }
    }

    public static int prepareNextCertH1(CertPath certPath, int i10, int i11) {
        return (CertPathValidatorUtilities.isSelfIssued((X509Certificate) certPath.getCertificates().get(i10)) || i11 == 0) ? i11 : i11 - 1;
    }

    public static int prepareNextCertH2(CertPath certPath, int i10, int i11) {
        return (CertPathValidatorUtilities.isSelfIssued((X509Certificate) certPath.getCertificates().get(i10)) || i11 == 0) ? i11 : i11 - 1;
    }

    public static int prepareNextCertH3(CertPath certPath, int i10, int i11) {
        return (CertPathValidatorUtilities.isSelfIssued((X509Certificate) certPath.getCertificates().get(i10)) || i11 == 0) ? i11 : i11 - 1;
    }

    public static int prepareNextCertI1(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        try {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), POLICY_CONSTRAINTS));
            if (aliKj1IEgsKh != null) {
                Enumeration enumerationD3penA = aliKj1IEgsKh.d3penA();
                while (enumerationD3penA.hasMoreElements()) {
                    try {
                        AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(enumerationD3penA.nextElement());
                        if (afGFIAHOK23P5.kOOHmYh() == 0) {
                            int iANB31q = VI3TfJlk.wtGiK9b(afGFIAHOK23P5, false).aNB31q();
                            if (iANB31q < i11) {
                                return iANB31q;
                            }
                        }
                    } catch (IllegalArgumentException e10) {
                        throw new AAnYcst("Policy constraints extension contents cannot be decoded.", e10, certPath, i10);
                    }
                }
            }
            return i11;
        } catch (Exception e11) {
            throw new AAnYcst("Policy constraints extension cannot be decoded.", e11, certPath, i10);
        }
    }

    public static int prepareNextCertI2(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        try {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), POLICY_CONSTRAINTS));
            if (aliKj1IEgsKh != null) {
                Enumeration enumerationD3penA = aliKj1IEgsKh.d3penA();
                while (enumerationD3penA.hasMoreElements()) {
                    try {
                        AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(enumerationD3penA.nextElement());
                        if (afGFIAHOK23P5.kOOHmYh() == 1) {
                            int iANB31q = VI3TfJlk.wtGiK9b(afGFIAHOK23P5, false).aNB31q();
                            if (iANB31q < i11) {
                                return iANB31q;
                            }
                        }
                    } catch (IllegalArgumentException e10) {
                        throw new AAnYcst("Policy constraints extension contents cannot be decoded.", e10, certPath, i10);
                    }
                }
            }
            return i11;
        } catch (Exception e11) {
            throw new AAnYcst("Policy constraints extension cannot be decoded.", e11, certPath, i10);
        }
    }

    public static int prepareNextCertJ(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        int iANB31q;
        try {
            VI3TfJlk vI3TfJlkFk0tr = VI3TfJlk.fk0tr(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), INHIBIT_ANY_POLICY));
            return (vI3TfJlkFk0tr == null || (iANB31q = vI3TfJlkFk0tr.aNB31q()) >= i11) ? i11 : iANB31q;
        } catch (Exception e10) {
            throw new AAnYcst("Inhibit any-policy extension cannot be decoded.", e10, certPath, i10);
        }
    }

    public static void prepareNextCertK(CertPath certPath, int i10) throws CertPathValidatorException {
        try {
            JQAVH jqavhZDWsfFRp = JQAVH.zDWsfFRp(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), BASIC_CONSTRAINTS));
            if (jqavhZDWsfFRp == null) {
                throw new CertPathValidatorException("Intermediate certificate lacks BasicConstraints", null, certPath, i10);
            }
            if (!jqavhZDWsfFRp.dUI84()) {
                throw new CertPathValidatorException("Not a CA certificate", null, certPath, i10);
            }
        } catch (Exception e10) {
            throw new AAnYcst("Basic constraints extension cannot be decoded.", e10, certPath, i10);
        }
    }

    public static int prepareNextCertL(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        if (CertPathValidatorUtilities.isSelfIssued((X509Certificate) certPath.getCertificates().get(i10))) {
            return i11;
        }
        if (i11 > 0) {
            return i11 - 1;
        }
        throw new AAnYcst("Max path length not greater than zero", null, certPath, i10);
    }

    public static int prepareNextCertM(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        VI3TfJlk vI3TfJlkIvfTYNl;
        try {
            JQAVH jqavhZDWsfFRp = JQAVH.zDWsfFRp(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), BASIC_CONSTRAINTS));
            return (jqavhZDWsfFRp == null || !jqavhZDWsfFRp.dUI84() || (vI3TfJlkIvfTYNl = jqavhZDWsfFRp.ivfTYNl()) == null) ? i11 : Math.min(i11, vI3TfJlkIvfTYNl.sgXstV());
        } catch (Exception e10) {
            throw new AAnYcst("Basic constraints extension cannot be decoded.", e10, certPath, i10);
        }
    }

    public static void prepareNextCertN(CertPath certPath, int i10) throws CertPathValidatorException {
        boolean[] keyUsage = ((X509Certificate) certPath.getCertificates().get(i10)).getKeyUsage();
        if (keyUsage != null) {
            if (keyUsage.length <= 5 || !keyUsage[5]) {
                throw new AAnYcst("Issuer certificate keyusage extension is critical and does not permit key signing.", null, certPath, i10);
            }
        }
    }

    public static void prepareNextCertO(CertPath certPath, int i10, Set set, List list) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i10);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            try {
                ((PKIXCertPathChecker) it2.next()).check(x509Certificate, set);
            } catch (CertPathValidatorException e10) {
                throw new CertPathValidatorException(e10.getMessage(), e10.getCause(), certPath, i10);
            }
        }
        if (set.isEmpty()) {
            return;
        }
        throw new AAnYcst("Certificate has unsupported critical extension: " + set, null, certPath, i10);
    }

    public static void processCRLB1(O5Z56VT6 o5z56vt6, Object obj, X509CRL x509crl) throws AnnotatedException {
        p211gr.RkdvoZ extensionValue = CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT);
        boolean z10 = true;
        boolean z11 = extensionValue != null && p696wr.AliKj1I.qLLw0g(extensionValue).yxejkub();
        try {
            byte[] encoded = PrincipalUtils.getIssuerPrincipal(x509crl).getEncoded();
            if (o5z56vt6.ivfTYNl() != null) {
                H8UuVVi[] h8UuVViArrQLLw0g = o5z56vt6.ivfTYNl().qLLw0g();
                boolean z12 = false;
                for (int i10 = 0; i10 < h8UuVViArrQLLw0g.length; i10++) {
                    if (h8UuVViArrQLLw0g[i10].qLLw0g() == 4) {
                        try {
                            if (MY3jR.eLbhX59K(h8UuVViArrQLLw0g[i10].dUI84().toASN1Primitive().getEncoded(), encoded)) {
                                z12 = true;
                            }
                        } catch (IOException e10) {
                            throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", e10);
                        }
                    }
                }
                if (z12 && !z11) {
                    throw new AnnotatedException("Distribution point contains cRLIssuer field but CRL is not indirect.");
                }
                if (!z12) {
                    throw new AnnotatedException("CRL issuer of CRL does not match CRL issuer of distribution point.");
                }
                z10 = z12;
            } else if (!PrincipalUtils.getIssuerPrincipal(x509crl).equals(PrincipalUtils.getEncodedIssuerPrincipal(obj))) {
                z10 = false;
            }
            if (!z10) {
                throw new AnnotatedException("Cannot find matching CRL issuer for certificate.");
            }
        } catch (IOException e11) {
            throw new AnnotatedException("Exception encoding CRL issuer: " + e11.getMessage(), e11);
        }
    }

    public static void processCRLC(X509CRL x509crl, X509CRL x509crl2, NUIvmoc nUIvmoc) throws AnnotatedException {
        if (x509crl == null) {
            return;
        }
        if (x509crl.hasUnsupportedCriticalExtension()) {
            throw new AnnotatedException("delta CRL has unsupported critical extensions");
        }
        try {
            String str = ISSUING_DISTRIBUTION_POINT;
            p696wr.AliKj1I aliKj1IQLLw0g = p696wr.AliKj1I.qLLw0g(CertPathValidatorUtilities.getExtensionValue(x509crl2, str));
            if (nUIvmoc.gA0EO()) {
                if (!PrincipalUtils.getIssuerPrincipal(x509crl).equals(PrincipalUtils.getIssuerPrincipal(x509crl2))) {
                    throw new AnnotatedException("Complete CRL issuer does not match delta CRL issuer.");
                }
                try {
                    p696wr.AliKj1I aliKj1IQLLw0g2 = p696wr.AliKj1I.qLLw0g(CertPathValidatorUtilities.getExtensionValue(x509crl, str));
                    if (aliKj1IQLLw0g != null ? !aliKj1IQLLw0g.equals(aliKj1IQLLw0g2) : aliKj1IQLLw0g2 != null) {
                        throw new AnnotatedException("Issuing distribution point extension from delta CRL and complete CRL does not match.");
                    }
                    try {
                        String str2 = AUTHORITY_KEY_IDENTIFIER;
                        p211gr.RkdvoZ extensionValue = CertPathValidatorUtilities.getExtensionValue(x509crl2, str2);
                        try {
                            p211gr.RkdvoZ extensionValue2 = CertPathValidatorUtilities.getExtensionValue(x509crl, str2);
                            if (extensionValue == null) {
                                throw new AnnotatedException("CRL authority key identifier is null.");
                            }
                            if (extensionValue2 == null) {
                                throw new AnnotatedException("Delta CRL authority key identifier is null.");
                            }
                            if (!extensionValue.mTWLV(extensionValue2)) {
                                throw new AnnotatedException("Delta CRL authority key identifier does not match complete CRL authority key identifier.");
                            }
                        } catch (AnnotatedException e10) {
                            throw new AnnotatedException("Authority key identifier extension could not be extracted from delta CRL.", e10);
                        }
                    } catch (AnnotatedException e11) {
                        throw new AnnotatedException("Authority key identifier extension could not be extracted from complete CRL.", e11);
                    }
                } catch (Exception e12) {
                    throw new AnnotatedException("Issuing distribution point extension from delta CRL could not be decoded.", e12);
                }
            }
        } catch (Exception e13) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e13);
        }
    }

    public static ReasonsMask processCRLD(X509CRL x509crl, O5Z56VT6 o5z56vt6) throws AnnotatedException {
        try {
            p696wr.AliKj1I aliKj1IQLLw0g = p696wr.AliKj1I.qLLw0g(CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
            if (aliKj1IQLLw0g != null && aliKj1IQLLw0g.q1ORKN() != null && o5z56vt6.q1ORKN() != null) {
                return new ReasonsMask(o5z56vt6.q1ORKN()).intersect(new ReasonsMask(aliKj1IQLLw0g.q1ORKN()));
            }
            if ((aliKj1IQLLw0g == null || aliKj1IQLLw0g.q1ORKN() == null) && o5z56vt6.q1ORKN() == null) {
                return ReasonsMask.allReasons;
            }
            return (o5z56vt6.q1ORKN() == null ? ReasonsMask.allReasons : new ReasonsMask(o5z56vt6.q1ORKN())).intersect(aliKj1IQLLw0g == null ? ReasonsMask.allReasons : new ReasonsMask(aliKj1IQLLw0g.q1ORKN()));
        } catch (Exception e10) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e10);
        }
    }

    public static Set processCRLF(X509CRL x509crl, Object obj, X509Certificate x509Certificate, PublicKey publicKey, NUIvmoc nUIvmoc, List list, RFQ3AA8 rfq3aa8) throws AnnotatedException {
        int i10;
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(PrincipalUtils.getIssuerPrincipal(x509crl).getEncoded());
            p335ks.VI3TfJlk vI3TfJlkEszJ2B0a = new ks.VI3TfJlk.AAnYcst(x509CertSelector).eszJ2B0a();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            try {
                CertPathValidatorUtilities.findCertificates(linkedHashSet, vI3TfJlkEszJ2B0a, nUIvmoc.jAM6dcNA());
                CertPathValidatorUtilities.findCertificates(linkedHashSet, vI3TfJlkEszJ2B0a, nUIvmoc.rJCQt16());
                linkedHashSet.add(x509Certificate);
                Iterator it2 = linkedHashSet.iterator();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    X509Certificate x509Certificate2 = (X509Certificate) it2.next();
                    if (x509Certificate2.equals(x509Certificate)) {
                        arrayList.add(x509Certificate2);
                        arrayList2.add(publicKey);
                    } else {
                        try {
                            CertPathBuilderSpi pKIXCertPathBuilderSpi_8 = revChkClass != null ? new PKIXCertPathBuilderSpi_8(true) : new PKIXCertPathBuilderSpi(true);
                            X509CertSelector x509CertSelector2 = new X509CertSelector();
                            x509CertSelector2.setCertificate(x509Certificate2);
                            NUIvmoc.AAnYcst aAnYcstMTWLV = new NUIvmoc.AAnYcst(nUIvmoc).mTWLV(new ks.VI3TfJlk.AAnYcst(x509CertSelector2).eszJ2B0a());
                            if (list.contains(x509Certificate2)) {
                                aAnYcstMTWLV.yxejkub(false);
                            } else {
                                aAnYcstMTWLV.yxejkub(true);
                            }
                            List<? extends Certificate> certificates = pKIXCertPathBuilderSpi_8.engineBuild(new Gyx10a.AAnYcst(aAnYcstMTWLV.uYRSwDm()).zDWsfFRp()).getCertPath().getCertificates();
                            arrayList.add(x509Certificate2);
                            arrayList2.add(CertPathValidatorUtilities.getNextWorkingKey(certificates, 0, rfq3aa8));
                        } catch (CertPathBuilderException e10) {
                            throw new AnnotatedException("CertPath for CRL signer failed to validate.", e10);
                        } catch (CertPathValidatorException e11) {
                            throw new AnnotatedException("Public key of issuer certificate of CRL could not be retrieved.", e11);
                        } catch (Exception e12) {
                            throw new AnnotatedException(e12.getMessage());
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                AnnotatedException annotatedException = null;
                for (i10 = 0; i10 < arrayList.size(); i10++) {
                    boolean[] keyUsage = ((X509Certificate) arrayList.get(i10)).getKeyUsage();
                    if (keyUsage == null || (keyUsage.length > 6 && keyUsage[6])) {
                        hashSet.add(arrayList2.get(i10));
                    } else {
                        annotatedException = new AnnotatedException("Issuer certificate key usage extension does not permit CRL signing.");
                    }
                }
                if (hashSet.isEmpty() && annotatedException == null) {
                    throw new AnnotatedException("Cannot find a valid issuer certificate.");
                }
                if (!hashSet.isEmpty() || annotatedException == null) {
                    return hashSet;
                }
                throw annotatedException;
            } catch (AnnotatedException e13) {
                throw new AnnotatedException("Issuer certificate for CRL cannot be searched.", e13);
            }
        } catch (IOException e14) {
            throw new AnnotatedException("Subject criteria for certificate selector to find issuer certificate for CRL could not be set.", e14);
        }
    }

    public static PublicKey processCRLG(X509CRL x509crl, Set set) throws AnnotatedException {
        Iterator it2 = set.iterator();
        Exception e10 = null;
        while (it2.hasNext()) {
            PublicKey publicKey = (PublicKey) it2.next();
            try {
                x509crl.verify(publicKey);
                return publicKey;
            } catch (Exception e11) {
                e10 = e11;
            }
        }
        throw new AnnotatedException("Cannot verify CRL.", e10);
    }

    public static X509CRL processCRLH(Set set, PublicKey publicKey) throws AnnotatedException {
        Iterator it2 = set.iterator();
        Exception e10 = null;
        while (it2.hasNext()) {
            X509CRL x509crl = (X509CRL) it2.next();
            try {
                x509crl.verify(publicKey);
                return x509crl;
            } catch (Exception e11) {
                e10 = e11;
            }
        }
        if (e10 == null) {
            return null;
        }
        throw new AnnotatedException("Cannot verify delta CRL.", e10);
    }

    public static void processCRLI(Date date, X509CRL x509crl, Object obj, CertStatus certStatus, NUIvmoc nUIvmoc) throws AnnotatedException {
        if (!nUIvmoc.gA0EO() || x509crl == null) {
            return;
        }
        CertPathValidatorUtilities.getCertStatus(date, x509crl, obj, certStatus);
    }

    public static void processCRLJ(Date date, X509CRL x509crl, Object obj, CertStatus certStatus) throws AnnotatedException {
        if (certStatus.getCertStatus() == 11) {
            CertPathValidatorUtilities.getCertStatus(date, x509crl, obj, certStatus);
        }
    }

    public static void processCertA(CertPath certPath, NUIvmoc nUIvmoc, Date date, p335ks.SFMiYa sFMiYa, int i10, PublicKey publicKey, boolean z10, p637ur.RFQ3AA8 rfq3aa8, X509Certificate x509Certificate) throws CertPathValidatorException {
        X509Certificate x509Certificate2 = (X509Certificate) certPath.getCertificates().get(i10);
        if (!z10) {
            try {
                CertPathValidatorUtilities.verifyX509Certificate(x509Certificate2, publicKey, nUIvmoc.bsO5Vo());
            } catch (GeneralSecurityException e10) {
                throw new AAnYcst("Could not validate certificate signature.", e10, certPath, i10);
            }
        }
        try {
            Date validCertDateFromValidityModel = CertPathValidatorUtilities.getValidCertDateFromValidityModel(date, nUIvmoc.mK94T(), certPath, i10);
            try {
                x509Certificate2.checkValidity(validCertDateFromValidityModel);
                if (sFMiYa != null) {
                    sFMiYa.initialize(new U080F(nUIvmoc, validCertDateFromValidityModel, certPath, i10, x509Certificate, publicKey));
                    sFMiYa.check(x509Certificate2);
                }
                p637ur.RFQ3AA8 issuerPrincipal = PrincipalUtils.getIssuerPrincipal(x509Certificate2);
                if (issuerPrincipal.equals(rfq3aa8)) {
                    return;
                }
                throw new AAnYcst("IssuerName(" + issuerPrincipal + ") does not match SubjectName(" + rfq3aa8 + ") of signing certificate.", null, certPath, i10);
            } catch (CertificateExpiredException e11) {
                throw new AAnYcst("Could not validate certificate: " + e11.getMessage(), e11, certPath, i10);
            } catch (CertificateNotYetValidException e12) {
                throw new AAnYcst("Could not validate certificate: " + e12.getMessage(), e12, certPath, i10);
            }
        } catch (AnnotatedException e13) {
            throw new AAnYcst("Could not validate time of certificate.", e13, certPath, i10);
        }
    }

    public static void processCertBC(CertPath certPath, int i10, PKIXNameConstraintValidator pKIXNameConstraintValidator, boolean z10) throws CertPathValidatorException {
        List<? extends Certificate> certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i10);
        int size = certificates.size();
        int i11 = size - i10;
        if (!CertPathValidatorUtilities.isSelfIssued(x509Certificate) || (i11 >= size && !z10)) {
            try {
                AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(PrincipalUtils.getSubjectPrincipal(x509Certificate));
                try {
                    pKIXNameConstraintValidator.checkPermittedDN(aliKj1IEgsKh);
                    pKIXNameConstraintValidator.checkExcludedDN(aliKj1IEgsKh);
                    try {
                        LksRT6 lksRT6DUI84 = LksRT6.dUI84(CertPathValidatorUtilities.getExtensionValue(x509Certificate, SUBJECT_ALTERNATIVE_NAME));
                        p637ur.AAnYcst[] aAnYcstArrQ1ORKN = p637ur.RFQ3AA8.ivfTYNl(aliKj1IEgsKh).q1ORKN(p667vr.RFQ3AA8.ceTXybVl);
                        for (int i12 = 0; i12 != aAnYcstArrQ1ORKN.length; i12++) {
                            H8UuVVi h8UuVVi = new H8UuVVi(1, ((ZKBAd) aAnYcstArrQ1ORKN[i12].ivfTYNl().dUI84()).getString());
                            try {
                                pKIXNameConstraintValidator.checkPermitted(h8UuVVi);
                                pKIXNameConstraintValidator.checkExcluded(h8UuVVi);
                            } catch (PKIXNameConstraintValidatorException e10) {
                                throw new CertPathValidatorException("Subtree check for certificate subject alternative email failed.", e10, certPath, i10);
                            }
                        }
                        if (lksRT6DUI84 != null) {
                            try {
                                H8UuVVi[] h8UuVViArrQLLw0g = lksRT6DUI84.qLLw0g();
                                for (int i13 = 0; i13 < h8UuVViArrQLLw0g.length; i13++) {
                                    try {
                                        pKIXNameConstraintValidator.checkPermitted(h8UuVViArrQLLw0g[i13]);
                                        pKIXNameConstraintValidator.checkExcluded(h8UuVViArrQLLw0g[i13]);
                                    } catch (PKIXNameConstraintValidatorException e11) {
                                        throw new CertPathValidatorException("Subtree check for certificate subject alternative name failed.", e11, certPath, i10);
                                    }
                                }
                            } catch (Exception e12) {
                                throw new CertPathValidatorException("Subject alternative name contents could not be decoded.", e12, certPath, i10);
                            }
                        }
                    } catch (Exception e13) {
                        throw new CertPathValidatorException("Subject alternative name extension could not be decoded.", e13, certPath, i10);
                    }
                } catch (PKIXNameConstraintValidatorException e14) {
                    throw new CertPathValidatorException("Subtree check for certificate subject failed.", e14, certPath, i10);
                }
            } catch (Exception e15) {
                throw new CertPathValidatorException("Exception extracting subject name when checking subtrees.", e15, certPath, i10);
            }
        }
    }

    public static PKIXPolicyNode processCertE(CertPath certPath, int i10, PKIXPolicyNode pKIXPolicyNode) throws CertPathValidatorException {
        try {
            if (AliKj1I.egsKh(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), CERTIFICATE_POLICIES)) == null) {
                return null;
            }
            return pKIXPolicyNode;
        } catch (AnnotatedException e10) {
            throw new AAnYcst("Could not read certificate policies extension from certificate.", e10, certPath, i10);
        }
    }

    public static void processCertF(CertPath certPath, int i10, PKIXPolicyNode pKIXPolicyNode, int i11) throws CertPathValidatorException {
        if (i11 <= 0 && pKIXPolicyNode == null) {
            throw new AAnYcst("No valid policy tree found when one expected.", null, certPath, i10);
        }
    }

    public static int wrapupCertA(int i10, X509Certificate x509Certificate) {
        return (CertPathValidatorUtilities.isSelfIssued(x509Certificate) || i10 == 0) ? i10 : i10 - 1;
    }

    public static int wrapupCertB(CertPath certPath, int i10, int i11) throws CertPathValidatorException {
        try {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), POLICY_CONSTRAINTS));
            if (aliKj1IEgsKh != null) {
                Enumeration enumerationD3penA = aliKj1IEgsKh.d3penA();
                while (enumerationD3penA.hasMoreElements()) {
                    AfGFIA afGFIA = (AfGFIA) enumerationD3penA.nextElement();
                    if (afGFIA.kOOHmYh() == 0) {
                        try {
                            if (VI3TfJlk.wtGiK9b(afGFIA, false).aNB31q() == 0) {
                                return 0;
                            }
                        } catch (Exception e10) {
                            throw new AAnYcst("Policy constraints requireExplicitPolicy field could not be decoded.", e10, certPath, i10);
                        }
                    }
                }
            }
            return i11;
        } catch (AnnotatedException e11) {
            throw new AAnYcst("Policy constraints could not be decoded.", e11, certPath, i10);
        }
    }

    public static void wrapupCertF(CertPath certPath, int i10, List list, Set set) throws CertPathValidatorException {
        X509Certificate x509Certificate = (X509Certificate) certPath.getCertificates().get(i10);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            try {
                ((PKIXCertPathChecker) it2.next()).check(x509Certificate, set);
            } catch (CertPathValidatorException e10) {
                throw new AAnYcst(e10.getMessage(), e10, certPath, i10);
            } catch (Exception e11) {
                throw new CertPathValidatorException("Additional certificate path checker failed.", e11, certPath, i10);
            }
        }
        if (set.isEmpty()) {
            return;
        }
        throw new AAnYcst("Certificate has unsupported critical extension: " + set, null, certPath, i10);
    }

    public static PKIXPolicyNode wrapupCertG(CertPath certPath, NUIvmoc nUIvmoc, Set set, int i10, List[] listArr, PKIXPolicyNode pKIXPolicyNode, Set set2) throws CertPathValidatorException {
        int size = certPath.getCertificates().size();
        if (pKIXPolicyNode == null) {
            if (nUIvmoc.nyeBEo()) {
                throw new AAnYcst("Explicit policy requested but none available.", null, certPath, i10);
            }
            return null;
        }
        if (CertPathValidatorUtilities.isAnyPolicy(set)) {
            if (!nUIvmoc.nyeBEo()) {
                return pKIXPolicyNode;
            }
            if (set2.isEmpty()) {
                throw new AAnYcst("Explicit policy requested but none available.", null, certPath, i10);
            }
            HashSet hashSet = new HashSet();
            for (List list : listArr) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    PKIXPolicyNode pKIXPolicyNode2 = (PKIXPolicyNode) list.get(i11);
                    if (ANY_POLICY.equals(pKIXPolicyNode2.getValidPolicy())) {
                        Iterator children = pKIXPolicyNode2.getChildren();
                        while (children.hasNext()) {
                            hashSet.add(children.next());
                        }
                    }
                }
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                set2.contains(((PKIXPolicyNode) it2.next()).getValidPolicy());
            }
            for (int i12 = size - 1; i12 >= 0; i12--) {
                List list2 = listArr[i12];
                for (int i13 = 0; i13 < list2.size(); i13++) {
                    PKIXPolicyNode pKIXPolicyNode3 = (PKIXPolicyNode) list2.get(i13);
                    if (!pKIXPolicyNode3.hasChildren()) {
                        pKIXPolicyNode = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode, listArr, pKIXPolicyNode3);
                    }
                }
            }
            return pKIXPolicyNode;
        }
        HashSet<PKIXPolicyNode> hashSet2 = new HashSet();
        for (List list3 : listArr) {
            for (int i14 = 0; i14 < list3.size(); i14++) {
                PKIXPolicyNode pKIXPolicyNode4 = (PKIXPolicyNode) list3.get(i14);
                if (ANY_POLICY.equals(pKIXPolicyNode4.getValidPolicy())) {
                    Iterator children2 = pKIXPolicyNode4.getChildren();
                    while (children2.hasNext()) {
                        PKIXPolicyNode pKIXPolicyNode5 = (PKIXPolicyNode) children2.next();
                        if (!ANY_POLICY.equals(pKIXPolicyNode5.getValidPolicy())) {
                            hashSet2.add(pKIXPolicyNode5);
                        }
                    }
                }
            }
        }
        for (PKIXPolicyNode pKIXPolicyNode6 : hashSet2) {
            if (!set.contains(pKIXPolicyNode6.getValidPolicy())) {
                pKIXPolicyNode = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode, listArr, pKIXPolicyNode6);
            }
        }
        if (pKIXPolicyNode != null) {
            for (int i15 = size - 1; i15 >= 0; i15--) {
                List list4 = listArr[i15];
                for (int i16 = 0; i16 < list4.size(); i16++) {
                    PKIXPolicyNode pKIXPolicyNode7 = (PKIXPolicyNode) list4.get(i16);
                    if (!pKIXPolicyNode7.hasChildren()) {
                        pKIXPolicyNode = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNode, listArr, pKIXPolicyNode7);
                    }
                }
            }
        }
        return pKIXPolicyNode;
    }

    public static void processCRLB2(O5Z56VT6 o5z56vt6, Object obj, X509CRL x509crl) throws AnnotatedException {
        H8UuVVi[] h8UuVViArrQLLw0g;
        try {
            p696wr.AliKj1I aliKj1IQLLw0g = p696wr.AliKj1I.qLLw0g(CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
            if (aliKj1IQLLw0g != null) {
                if (aliKj1IQLLw0g.dUI84() == null) {
                    break;
                }
                AXWzg4r aXWzg4rDUI84 = p696wr.AliKj1I.qLLw0g(aliKj1IQLLw0g).dUI84();
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                if (aXWzg4rDUI84.q1ORKN() == 0) {
                    for (H8UuVVi h8UuVVi : LksRT6.dUI84(aXWzg4rDUI84.qLLw0g()).qLLw0g()) {
                        arrayList.add(h8UuVVi);
                    }
                }
                if (aXWzg4rDUI84.q1ORKN() == 1) {
                    W7Cnq5 w7Cnq5 = new W7Cnq5();
                    try {
                        Enumeration enumerationD3penA = AliKj1I.egsKh(PrincipalUtils.getIssuerPrincipal(x509crl)).d3penA();
                        while (enumerationD3penA.hasMoreElements()) {
                            w7Cnq5.eszJ2B0a((XbU7b) enumerationD3penA.nextElement());
                        }
                        w7Cnq5.eszJ2B0a(aXWzg4rDUI84.qLLw0g());
                        arrayList.add(new H8UuVVi(p637ur.RFQ3AA8.ivfTYNl(new FjjWA4N(w7Cnq5))));
                    } catch (Exception e10) {
                        throw new AnnotatedException("Could not read CRL issuer.", e10);
                    }
                }
                if (o5z56vt6.dUI84() != null) {
                    AXWzg4r aXWzg4rDUI85 = o5z56vt6.dUI84();
                    H8UuVVi[] h8UuVViArrQLLw0g2 = aXWzg4rDUI85.q1ORKN() == 0 ? LksRT6.dUI84(aXWzg4rDUI85.qLLw0g()).qLLw0g() : null;
                    if (aXWzg4rDUI85.q1ORKN() == 1) {
                        if (o5z56vt6.ivfTYNl() != null) {
                            h8UuVViArrQLLw0g = o5z56vt6.ivfTYNl().qLLw0g();
                        } else {
                            h8UuVViArrQLLw0g = new H8UuVVi[1];
                            try {
                                h8UuVViArrQLLw0g[0] = new H8UuVVi(PrincipalUtils.getEncodedIssuerPrincipal(obj));
                            } catch (Exception e11) {
                                throw new AnnotatedException(tqdchUKWAvwgVj.VHaBEYXaWWoOa, e11);
                            }
                        }
                        h8UuVViArrQLLw0g2 = h8UuVViArrQLLw0g;
                        for (int i11 = 0; i11 < h8UuVViArrQLLw0g2.length; i11++) {
                            Enumeration enumerationD3penA2 = AliKj1I.egsKh(h8UuVViArrQLLw0g2[i11].dUI84().toASN1Primitive()).d3penA();
                            W7Cnq5 w7Cnq6 = new W7Cnq5();
                            while (enumerationD3penA2.hasMoreElements()) {
                                w7Cnq6.eszJ2B0a((XbU7b) enumerationD3penA2.nextElement());
                            }
                            w7Cnq6.eszJ2B0a(aXWzg4rDUI85.qLLw0g());
                            h8UuVViArrQLLw0g2[i11] = new H8UuVVi(p637ur.RFQ3AA8.ivfTYNl(new FjjWA4N(w7Cnq6)));
                        }
                    }
                    if (h8UuVViArrQLLw0g2 != null) {
                        while (true) {
                            if (i10 < h8UuVViArrQLLw0g2.length) {
                                if (arrayList.contains(h8UuVViArrQLLw0g2[i10])) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                    throw new AnnotatedException("No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.");
                }
                if (o5z56vt6.ivfTYNl() == null) {
                    throw new AnnotatedException("Either the cRLIssuer or the distributionPoint field must be contained in DistributionPoint.");
                }
                H8UuVVi[] h8UuVViArrQLLw0g3 = o5z56vt6.ivfTYNl().qLLw0g();
                while (true) {
                    if (i10 >= h8UuVViArrQLLw0g3.length) {
                        throw new AnnotatedException("No match for certificate CRL issuing distribution point name to cRLIssuer CRL distribution point.");
                    }
                    if (arrayList.contains(h8UuVViArrQLLw0g3[i10])) {
                        break;
                    } else {
                        i10++;
                    }
                }
                try {
                    JQAVH jqavhZDWsfFRp = JQAVH.zDWsfFRp(CertPathValidatorUtilities.getExtensionValue((X509Extension) obj, BASIC_CONSTRAINTS));
                    if (obj instanceof X509Certificate) {
                        if (aliKj1IQLLw0g.c1pvtY() && jqavhZDWsfFRp != null && jqavhZDWsfFRp.dUI84()) {
                            throw new AnnotatedException("CA Cert CRL only contains user certificates.");
                        }
                        if (aliKj1IQLLw0g.sMxPLer() && (jqavhZDWsfFRp == null || !jqavhZDWsfFRp.dUI84())) {
                            throw new AnnotatedException("End CRL only contains CA certificates.");
                        }
                    }
                    if (aliKj1IQLLw0g.mTWLV()) {
                        throw new AnnotatedException("onlyContainsAttributeCerts boolean is asserted.");
                    }
                } catch (Exception e12) {
                    throw new AnnotatedException("Basic constraints extension could not be decoded.", e12);
                }
            }
        } catch (Exception e13) {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", e13);
        }
    }

    public static PKIXPolicyNode processCertD(CertPath certPath, int i10, Set set, PKIXPolicyNode pKIXPolicyNode, List[] listArr, int i11, boolean z10) throws CertPathValidatorException {
        String str;
        String strD3penA;
        List<? extends Certificate> certificates = certPath.getCertificates();
        X509Certificate x509Certificate = (X509Certificate) certificates.get(i10);
        int size = certificates.size();
        int i12 = size - i10;
        try {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(CertPathValidatorUtilities.getExtensionValue(x509Certificate, CERTIFICATE_POLICIES));
            if (aliKj1IEgsKh == null || pKIXPolicyNode == null) {
                return null;
            }
            Enumeration enumerationD3penA = aliKj1IEgsKh.d3penA();
            HashSet hashSet = new HashSet();
            while (true) {
                boolean zHasMoreElements = enumerationD3penA.hasMoreElements();
                str = vCeOCsg.dIDunof;
                if (!zHasMoreElements) {
                    break;
                }
                I1KGSb0S i1KGSb0SZDWsfFRp = I1KGSb0S.zDWsfFRp(enumerationD3penA.nextElement());
                JmXmcSi jmXmcSiIvfTYNl = i1KGSb0SZDWsfFRp.ivfTYNl();
                hashSet.add(jmXmcSiIvfTYNl.d3penA());
                if (!str.equals(jmXmcSiIvfTYNl.d3penA())) {
                    try {
                        Set qualifierSet = CertPathValidatorUtilities.getQualifierSet(i1KGSb0SZDWsfFRp.dUI84());
                        if (!CertPathValidatorUtilities.processCertD1i(i12, listArr, jmXmcSiIvfTYNl, qualifierSet)) {
                            CertPathValidatorUtilities.processCertD1ii(i12, listArr, jmXmcSiIvfTYNl, qualifierSet);
                        }
                    } catch (CertPathValidatorException e10) {
                        throw new AAnYcst("Policy qualifier info set could not be build.", e10, certPath, i10);
                    }
                }
            }
            if (set.isEmpty() || set.contains(str)) {
                set.clear();
                set.addAll(hashSet);
            } else {
                HashSet hashSet2 = new HashSet();
                for (Object obj : set) {
                    if (hashSet.contains(obj)) {
                        hashSet2.add(obj);
                    }
                }
                set.clear();
                set.addAll(hashSet2);
            }
            if (i11 > 0 || ((i12 < size || z10) && CertPathValidatorUtilities.isSelfIssued(x509Certificate))) {
                Enumeration enumerationD3penA2 = aliKj1IEgsKh.d3penA();
                while (enumerationD3penA2.hasMoreElements()) {
                    I1KGSb0S i1KGSb0SZDWsfFRp2 = I1KGSb0S.zDWsfFRp(enumerationD3penA2.nextElement());
                    if (str.equals(i1KGSb0SZDWsfFRp2.ivfTYNl().d3penA())) {
                        Set qualifierSet2 = CertPathValidatorUtilities.getQualifierSet(i1KGSb0SZDWsfFRp2.dUI84());
                        List list = listArr[i12 - 1];
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            PKIXPolicyNode pKIXPolicyNode2 = (PKIXPolicyNode) list.get(i13);
                            for (Object obj2 : pKIXPolicyNode2.getExpectedPolicies()) {
                                if (obj2 instanceof String) {
                                    strD3penA = (String) obj2;
                                } else if (obj2 instanceof JmXmcSi) {
                                    strD3penA = ((JmXmcSi) obj2).d3penA();
                                }
                                String str2 = strD3penA;
                                Iterator children = pKIXPolicyNode2.getChildren();
                                boolean z11 = false;
                                while (children.hasNext()) {
                                    if (str2.equals(((PKIXPolicyNode) children.next()).getValidPolicy())) {
                                        z11 = true;
                                    }
                                }
                                if (!z11) {
                                    HashSet hashSet3 = new HashSet();
                                    hashSet3.add(str2);
                                    PKIXPolicyNode pKIXPolicyNode3 = new PKIXPolicyNode(new ArrayList(), i12, hashSet3, pKIXPolicyNode2, qualifierSet2, str2, false);
                                    pKIXPolicyNode2.addChild(pKIXPolicyNode3);
                                    listArr[i12].add(pKIXPolicyNode3);
                                }
                            }
                        }
                        break;
                    }
                }
            }
            PKIXPolicyNode pKIXPolicyNodeRemovePolicyNode = pKIXPolicyNode;
            for (int i14 = i12 - 1; i14 >= 0; i14--) {
                List list2 = listArr[i14];
                for (int i15 = 0; i15 < list2.size(); i15++) {
                    PKIXPolicyNode pKIXPolicyNode4 = (PKIXPolicyNode) list2.get(i15);
                    if (!pKIXPolicyNode4.hasChildren() && (pKIXPolicyNodeRemovePolicyNode = CertPathValidatorUtilities.removePolicyNode(pKIXPolicyNodeRemovePolicyNode, listArr, pKIXPolicyNode4)) == null) {
                        break;
                    }
                }
            }
            Set<String> criticalExtensionOIDs = x509Certificate.getCriticalExtensionOIDs();
            if (criticalExtensionOIDs != null) {
                boolean zContains = criticalExtensionOIDs.contains(CERTIFICATE_POLICIES);
                List list3 = listArr[i12];
                for (int i16 = 0; i16 < list3.size(); i16++) {
                    ((PKIXPolicyNode) list3.get(i16)).setCritical(zContains);
                }
            }
            return pKIXPolicyNodeRemovePolicyNode;
        } catch (AnnotatedException e11) {
            throw new AAnYcst("Could not read certificate policies extension from certificate.", e11, certPath, i10);
        }
    }

    public static void prepareNextCertA(CertPath certPath, int i10) throws CertPathValidatorException {
        try {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(CertPathValidatorUtilities.getExtensionValue((X509Certificate) certPath.getCertificates().get(i10), POLICY_MAPPINGS));
            if (aliKj1IEgsKh != null) {
                for (int i11 = 0; i11 < aliKj1IEgsKh.size(); i11++) {
                    try {
                        AliKj1I aliKj1IEgsKh2 = AliKj1I.egsKh(aliKj1IEgsKh.ceTXybVl(i11));
                        JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(aliKj1IEgsKh2.ceTXybVl(0));
                        JmXmcSi jmXmcSiSgXstV2 = JmXmcSi.sgXstV(aliKj1IEgsKh2.ceTXybVl(1));
                        if (!ANY_POLICY.equals(jmXmcSiSgXstV.d3penA())) {
                            if (ANY_POLICY.equals(jmXmcSiSgXstV2.d3penA())) {
                                throw new CertPathValidatorException("SubjectDomainPolicy is anyPolicy", null, certPath, i10);
                            }
                        } else {
                            throw new CertPathValidatorException("IssuerDomainPolicy is anyPolicy", null, certPath, i10);
                        }
                    } catch (Exception e10) {
                        throw new AAnYcst("Policy mappings extension contents could not be decoded.", e10, certPath, i10);
                    }
                }
            }
        } catch (AnnotatedException e11) {
            throw new AAnYcst(lLImZ.hsj, e11, certPath, i10);
        }
    }
}
