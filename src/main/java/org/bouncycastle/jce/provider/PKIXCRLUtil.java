package org.bouncycastle.jce.provider;

import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p335ks.VVpVRy;
import wt.Gyx10a;
import wt.NUIvmoc;

/* JADX INFO: loaded from: classes5.dex */
abstract class PKIXCRLUtil {
    public static Set findCRLs(VVpVRy vVpVRy, Date date, List list, List list2) throws AnnotatedException {
        HashSet<X509CRL> hashSet = new HashSet();
        try {
            findCRLs(hashSet, vVpVRy, list2);
            findCRLs(hashSet, vVpVRy, list);
            HashSet hashSet2 = new HashSet();
            for (X509CRL x509crl : hashSet) {
                Date nextUpdate = x509crl.getNextUpdate();
                if (nextUpdate == null || nextUpdate.after(date)) {
                    X509Certificate x509CertificateELbhX59K = vVpVRy.eLbhX59K();
                    if (x509CertificateELbhX59K == null || x509crl.getThisUpdate().before(x509CertificateELbhX59K.getNotAfter())) {
                        hashSet2.add(x509crl);
                    }
                }
            }
            return hashSet2;
        } catch (AnnotatedException e10) {
            throw new AnnotatedException("Exception obtaining complete CRLs.", e10);
        }
    }

    private static void findCRLs(Set set, VVpVRy vVpVRy, List list) throws AnnotatedException {
        AnnotatedException annotatedException;
        AnnotatedException annotatedException2 = null;
        boolean z10 = false;
        for (Object obj : list) {
            if (obj instanceof Gyx10a) {
                try {
                    set.addAll(((Gyx10a) obj).getMatches(vVpVRy));
                    z10 = true;
                } catch (NUIvmoc e10) {
                    annotatedException = new AnnotatedException("Exception searching in X.509 CRL store.", e10);
                    annotatedException2 = annotatedException;
                }
            } else {
                try {
                    set.addAll(VVpVRy.aXYSYCVY(vVpVRy, (CertStore) obj));
                    z10 = true;
                } catch (CertStoreException e11) {
                    annotatedException = new AnnotatedException("Exception searching in X.509 CRL store.", e11);
                    annotatedException2 = annotatedException;
                }
            }
        }
        if (!z10 && annotatedException2 != null) {
            throw annotatedException2;
        }
    }
}
