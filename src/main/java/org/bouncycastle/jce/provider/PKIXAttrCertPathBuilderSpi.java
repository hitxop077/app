package org.bouncycastle.jce.provider;

import At.N1vNRFSd;
import At.XbU7b;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidator;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateParsingException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathBuilderResult;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p335ks.Gyx10a;
import p335ks.NUIvmoc;
import p696wr.Jg4Z0Io9;

/* JADX INFO: loaded from: classes5.dex */
public class PKIXAttrCertPathBuilderSpi extends CertPathBuilderSpi {
    private Exception certPathException;

    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    private CertPathBuilderResult build(XbU7b xbU7b, X509Certificate x509Certificate, Gyx10a gyx10a, List list) {
        CertPathBuilderResult certPathBuilderResultBuild = null;
        if (list.contains(x509Certificate) || gyx10a.aXYSYCVY().contains(x509Certificate)) {
            return null;
        }
        if (gyx10a.eLbhX59K() != -1 && list.size() - 1 > gyx10a.eLbhX59K()) {
            return null;
        }
        list.add(x509Certificate);
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509", BouncyCastleProvider.PROVIDER_NAME);
            CertPathValidator certPathValidator = CertPathValidator.getInstance("RFC3281", BouncyCastleProvider.PROVIDER_NAME);
            try {
                NUIvmoc nUIvmocEszJ2B0a = gyx10a.eszJ2B0a();
                if (CertPathValidatorUtilities.isIssuerTrustAnchor(x509Certificate, nUIvmocEszJ2B0a.c1pvtY(), nUIvmocEszJ2B0a.bsO5Vo())) {
                    try {
                        CertPath certPathGenerateCertPath = certificateFactory.generateCertPath((List<? extends Certificate>) list);
                        try {
                            PKIXCertPathValidatorResult pKIXCertPathValidatorResult = (PKIXCertPathValidatorResult) certPathValidator.validate(certPathGenerateCertPath, gyx10a);
                            return new PKIXCertPathBuilderResult(certPathGenerateCertPath, pKIXCertPathValidatorResult.getTrustAnchor(), pKIXCertPathValidatorResult.getPolicyTree(), pKIXCertPathValidatorResult.getPublicKey());
                        } catch (Exception e10) {
                            throw new AnnotatedException("Certification path could not be validated.", e10);
                        }
                    } catch (Exception e11) {
                        throw new AnnotatedException("Certification path could not be constructed from certificate list.", e11);
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(nUIvmocEszJ2B0a.jAM6dcNA());
                try {
                    arrayList.addAll(CertPathValidatorUtilities.getAdditionalStoresFromAltNames(x509Certificate.getExtensionValue(Jg4Z0Io9.dNE3s.d3penA()), nUIvmocEszJ2B0a.n84TFkA9()));
                    HashSet hashSet = new HashSet();
                    try {
                        hashSet.addAll(CertPathValidatorUtilities.findIssuerCerts(x509Certificate, nUIvmocEszJ2B0a.rJCQt16(), arrayList));
                        if (hashSet.isEmpty()) {
                            throw new AnnotatedException("No issuer certificate for certificate in certification path found.");
                        }
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext() && certPathBuilderResultBuild == null) {
                            X509Certificate x509Certificate2 = (X509Certificate) it2.next();
                            if (!x509Certificate2.getIssuerX500Principal().equals(x509Certificate2.getSubjectX500Principal())) {
                                certPathBuilderResultBuild = build(xbU7b, x509Certificate2, gyx10a, list);
                            }
                        }
                        if (certPathBuilderResultBuild == null) {
                            list.remove(x509Certificate);
                        }
                        return certPathBuilderResultBuild;
                    } catch (AnnotatedException e12) {
                        throw new AnnotatedException("Cannot find issuer certificate for certificate in certification path.", e12);
                    }
                } catch (CertificateParsingException e13) {
                    throw new AnnotatedException("No additional X.509 stores can be added from certificate locations.", e13);
                }
            } catch (AnnotatedException e14) {
                this.certPathException = new AnnotatedException("No valid certification path could be build.", e14);
            }
            this.certPathException = new AnnotatedException("No valid certification path could be build.", e14);
            if (certPathBuilderResultBuild == null) {
                list.remove(x509Certificate);
            }
            return certPathBuilderResultBuild;
        } catch (Exception unused) {
            throw new RuntimeException("Exception creating support classes.");
        }
    }

    public static Collection findCertificates(N1vNRFSd n1vNRFSd, List list) throws AnnotatedException {
        HashSet hashSet = new HashSet();
        for (Object obj : list) {
            if (obj instanceof wt.Gyx10a) {
                try {
                    hashSet.addAll(((wt.Gyx10a) obj).getMatches(n1vNRFSd));
                } catch (wt.NUIvmoc e10) {
                    throw new AnnotatedException("Problem while picking certificates from X.509 store.", e10);
                }
            }
        }
        return hashSet;
    }

    @Override // java.security.cert.CertPathBuilderSpi
    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
        boolean z10 = certPathParameters instanceof PKIXBuilderParameters;
        if (!z10 && !(certPathParameters instanceof Gyx10a)) {
            throw new InvalidAlgorithmParameterException("Parameters must be an instance of " + PKIXBuilderParameters.class.getName() + " or " + Gyx10a.class.getName() + ".");
        }
        new ArrayList();
        Gyx10a gyx10aZDWsfFRp = z10 ? new Gyx10a.AAnYcst((PKIXBuilderParameters) certPathParameters).zDWsfFRp() : (Gyx10a) certPathParameters;
        new ArrayList();
        gyx10aZDWsfFRp.eszJ2B0a().sMxPLer();
        throw new CertPathBuilderException("TargetConstraints must be an instance of " + N1vNRFSd.class.getName() + " for " + getClass().getName() + " class.");
    }
}
