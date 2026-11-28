package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathBuilderException;
import java.security.cert.CertPathBuilderResult;
import java.security.cert.CertPathBuilderSpi;
import java.security.cert.CertPathParameters;
import java.security.cert.CertificateParsingException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXCertPathBuilderResult;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.jcajce.provider.asymmetric.x509.CertificateFactory;
import p335ks.Gyx10a;
import p335ks.NUIvmoc;
import p457os.MY3jR;
import p457os.RFQ3AA8;
import p696wr.Jg4Z0Io9;

/* JADX INFO: loaded from: classes5.dex */
public class PKIXCertPathBuilderSpi_8 extends CertPathBuilderSpi {
    private Exception certPathException;
    private final RFQ3AA8 helper;
    private final boolean isForCRLCheck;

    public PKIXCertPathBuilderSpi_8() {
        this(false);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00fd  */
    public CertPathBuilderResult build(X509Certificate x509Certificate, Gyx10a gyx10a, List list) {
        CertPathBuilderResult certPathBuilderResultBuild = null;
        if (list.contains(x509Certificate) || gyx10a.aXYSYCVY().contains(x509Certificate)) {
            return null;
        }
        if (gyx10a.eLbhX59K() != -1 && list.size() - 1 > gyx10a.eLbhX59K()) {
            return null;
        }
        list.add(x509Certificate);
        try {
            try {
                CertificateFactory certificateFactory = new CertificateFactory();
                PKIXCertPathValidatorSpi_8 pKIXCertPathValidatorSpi_8 = new PKIXCertPathValidatorSpi_8(this.isForCRLCheck);
                if (CertPathValidatorUtilities.isIssuerTrustAnchor(x509Certificate, gyx10a.eszJ2B0a().c1pvtY(), gyx10a.eszJ2B0a().bsO5Vo())) {
                    try {
                        CertPath certPathEngineGenerateCertPath = certificateFactory.engineGenerateCertPath(list);
                        try {
                            PKIXCertPathValidatorResult pKIXCertPathValidatorResult = (PKIXCertPathValidatorResult) pKIXCertPathValidatorSpi_8.engineValidate(certPathEngineGenerateCertPath, gyx10a);
                            return new PKIXCertPathBuilderResult(certPathEngineGenerateCertPath, pKIXCertPathValidatorResult.getTrustAnchor(), pKIXCertPathValidatorResult.getPolicyTree(), pKIXCertPathValidatorResult.getPublicKey());
                        } catch (Exception e10) {
                            throw new AnnotatedException("Certification path could not be validated.", e10);
                        }
                    } catch (Exception e11) {
                        throw new AnnotatedException("Certification path could not be constructed from certificate list.", e11);
                    }
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(gyx10a.eszJ2B0a().jAM6dcNA());
                try {
                    arrayList.addAll(CertPathValidatorUtilities.getAdditionalStoresFromAltNames(x509Certificate.getExtensionValue(Jg4Z0Io9.dNE3s.d3penA()), gyx10a.eszJ2B0a().n84TFkA9()));
                    HashSet hashSet = new HashSet();
                    try {
                        hashSet.addAll(CertPathValidatorUtilities.findIssuerCerts(x509Certificate, gyx10a.eszJ2B0a().rJCQt16(), arrayList));
                        if (hashSet.isEmpty()) {
                            throw new AnnotatedException("No issuer certificate for certificate in certification path found.");
                        }
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext() && certPathBuilderResultBuild == null) {
                            certPathBuilderResultBuild = build((X509Certificate) it2.next(), gyx10a, list);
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
            } catch (Exception unused) {
                throw new RuntimeException("Exception creating support classes.");
            }
        } catch (AnnotatedException e14) {
            this.certPathException = e14;
        }
        this.certPathException = e14;
        if (certPathBuilderResultBuild == null) {
            list.remove(x509Certificate);
        }
        return certPathBuilderResultBuild;
    }

    @Override // java.security.cert.CertPathBuilderSpi
    public CertPathBuilderResult engineBuild(CertPathParameters certPathParameters) throws CertPathBuilderException, InvalidAlgorithmParameterException {
        Gyx10a gyx10aZDWsfFRp;
        Exception exc;
        if (certPathParameters instanceof PKIXBuilderParameters) {
            PKIXBuilderParameters pKIXBuilderParameters = (PKIXBuilderParameters) certPathParameters;
            new NUIvmoc.AAnYcst(pKIXBuilderParameters);
            gyx10aZDWsfFRp = new Gyx10a.AAnYcst(pKIXBuilderParameters).zDWsfFRp();
        } else {
            if (!(certPathParameters instanceof Gyx10a)) {
                throw new InvalidAlgorithmParameterException("Parameters must be an instance of " + PKIXBuilderParameters.class.getName() + " or " + Gyx10a.class.getName() + ".");
            }
            gyx10aZDWsfFRp = (Gyx10a) certPathParameters;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = CertPathValidatorUtilities.findTargets(gyx10aZDWsfFRp).iterator();
        CertPathBuilderResult certPathBuilderResultBuild = null;
        while (it2.hasNext() && certPathBuilderResultBuild == null) {
            certPathBuilderResultBuild = build((X509Certificate) it2.next(), gyx10aZDWsfFRp, arrayList);
        }
        if (certPathBuilderResultBuild == null && (exc = this.certPathException) != null) {
            if (exc instanceof AnnotatedException) {
                throw new CertPathBuilderException(this.certPathException.getMessage(), this.certPathException.getCause());
            }
            throw new CertPathBuilderException("Possible certificate chain could not be validated.", this.certPathException);
        }
        if (certPathBuilderResultBuild == null && this.certPathException == null) {
            throw new CertPathBuilderException("Unable to find certificate chain.");
        }
        return certPathBuilderResultBuild;
    }

    public PKIXCertPathBuilderSpi_8(boolean z10) {
        this.helper = new MY3jR();
        this.isForCRLCheck = z10;
    }

    @Override // java.security.cert.CertPathBuilderSpi
    public PKIXCertPathChecker engineGetRevocationChecker() {
        return new ProvRevocationChecker(this.helper);
    }
}
