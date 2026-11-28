package org.bouncycastle.jce.provider;

import At.Bv3FS;
import At.GU39Hcg;
import At.VVpVRy;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import org.bouncycastle.x509.util.MY3jR;
import p487ps.LNd998w;
import wt.NUIvmoc;
import wt.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class X509StoreLDAPCertPairs extends VVpVRy {
    private MY3jR helper;

    public Collection engineGetMatches(VI3TfJlk vI3TfJlk) throws NUIvmoc {
        if (!(vI3TfJlk instanceof GU39Hcg)) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.helper.rjljd6i((GU39Hcg) vI3TfJlk));
        return hashSet;
    }

    public void engineInit(Bv3FS bv3FS) {
        throw new IllegalArgumentException("Initialization parameters must be an instance of " + LNd998w.class.getName() + ".");
    }
}
