package org.bouncycastle.jce.provider;

import At.Bv3FS;
import At.GU39Hcg;
import At.HicDZW;
import At.JQAVH;
import At.VVpVRy;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import org.bouncycastle.x509.util.MY3jR;
import p487ps.LNd998w;
import wt.NUIvmoc;
import wt.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class X509StoreLDAPCerts extends VVpVRy {
    private MY3jR helper;

    private Collection getCertificatesFromCrossCertificatePairs(HicDZW hicDZW) throws NUIvmoc {
        HashSet hashSet = new HashSet();
        GU39Hcg gU39Hcg = new GU39Hcg();
        gU39Hcg.eszJ2B0a(hicDZW);
        gU39Hcg.aXYSYCVY(new HicDZW());
        HashSet<JQAVH> hashSet2 = new HashSet(this.helper.rjljd6i(gU39Hcg));
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        for (JQAVH jqavh : hashSet2) {
            if (jqavh.eszJ2B0a() != null) {
                hashSet3.add(jqavh.eszJ2B0a());
            }
            if (jqavh.aXYSYCVY() != null) {
                hashSet4.add(jqavh.aXYSYCVY());
            }
        }
        hashSet.addAll(hashSet3);
        hashSet.addAll(hashSet4);
        return hashSet;
    }

    public Collection engineGetMatches(VI3TfJlk vI3TfJlk) throws NUIvmoc {
        Collection collectionQLLw0g;
        if (!(vI3TfJlk instanceof HicDZW)) {
            return Collections.EMPTY_SET;
        }
        HicDZW hicDZW = (HicDZW) vI3TfJlk;
        HashSet hashSet = new HashSet();
        if (hicDZW.getBasicConstraints() > 0) {
            hashSet.addAll(this.helper.dUI84(hicDZW));
            collectionQLLw0g = getCertificatesFromCrossCertificatePairs(hicDZW);
        } else if (hicDZW.getBasicConstraints() == -2) {
            collectionQLLw0g = this.helper.qLLw0g(hicDZW);
        } else {
            hashSet.addAll(this.helper.qLLw0g(hicDZW));
            hashSet.addAll(this.helper.dUI84(hicDZW));
            collectionQLLw0g = getCertificatesFromCrossCertificatePairs(hicDZW);
        }
        hashSet.addAll(collectionQLLw0g);
        return hashSet;
    }

    public void engineInit(Bv3FS bv3FS) {
        throw new IllegalArgumentException("Initialization parameters must be an instance of " + LNd998w.class.getName() + ".");
    }
}
