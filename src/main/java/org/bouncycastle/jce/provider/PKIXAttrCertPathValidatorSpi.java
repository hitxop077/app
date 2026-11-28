package org.bouncycastle.jce.provider;

import At.N1vNRFSd;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.PKIXParameters;
import java.util.Date;
import java.util.HashSet;
import p335ks.NUIvmoc;
import p457os.MY3jR;
import p457os.RFQ3AA8;

/* JADX INFO: loaded from: classes5.dex */
public class PKIXAttrCertPathValidatorSpi extends CertPathValidatorSpi {
    private final RFQ3AA8 helper = new MY3jR();

    @Override // java.security.cert.CertPathValidatorSpi
    public CertPathValidatorResult engineValidate(CertPath certPath, CertPathParameters certPathParameters) throws CertPathValidatorException, InvalidAlgorithmParameterException {
        if (!(certPathParameters instanceof NUIvmoc)) {
            throw new InvalidAlgorithmParameterException("Parameters must be a " + At.RFQ3AA8.class.getName() + " instance.");
        }
        new HashSet();
        new HashSet();
        new HashSet();
        new HashSet();
        NUIvmoc nUIvmocUYRSwDm = certPathParameters instanceof PKIXParameters ? new NUIvmoc.AAnYcst((PKIXParameters) certPathParameters).uYRSwDm() : (NUIvmoc) certPathParameters;
        CertPathValidatorUtilities.getValidityDate(nUIvmocUYRSwDm, new Date());
        nUIvmocUYRSwDm.sMxPLer();
        throw new InvalidAlgorithmParameterException("TargetConstraints must be an instance of " + N1vNRFSd.class.getName() + " for " + getClass().getName() + " class.");
    }
}
