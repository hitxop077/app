package org.bouncycastle.jce.provider;

import At.Bv3FS;
import At.N1vNRFSd;
import At.VVpVRy;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import org.bouncycastle.x509.util.MY3jR;
import p487ps.LNd998w;
import wt.NUIvmoc;
import wt.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class X509StoreLDAPAttrCerts extends VVpVRy {
    private MY3jR helper;

    public Collection engineGetMatches(VI3TfJlk vI3TfJlk) throws NUIvmoc {
        if (!(vI3TfJlk instanceof N1vNRFSd)) {
            return Collections.EMPTY_SET;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) vI3TfJlk;
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.helper.eszJ2B0a(n1vNRFSd));
        hashSet.addAll(this.helper.eLbhX59K(n1vNRFSd));
        hashSet.addAll(this.helper.ivfTYNl(n1vNRFSd));
        return hashSet;
    }

    public void engineInit(Bv3FS bv3FS) {
        throw new IllegalArgumentException("Initialization parameters must be an instance of " + LNd998w.class.getName() + ".");
    }
}
