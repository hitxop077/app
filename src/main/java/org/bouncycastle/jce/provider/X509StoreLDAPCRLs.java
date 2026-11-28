package org.bouncycastle.jce.provider;

import At.Bv3FS;
import At.VVpVRy;
import At.W7Cnq5;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import org.bouncycastle.x509.util.MY3jR;
import p487ps.LNd998w;
import wt.NUIvmoc;
import wt.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class X509StoreLDAPCRLs extends VVpVRy {
    private MY3jR helper;

    public Collection engineGetMatches(VI3TfJlk vI3TfJlk) throws NUIvmoc {
        Collection collectionOZ7qYn;
        if (!(vI3TfJlk instanceof W7Cnq5)) {
            return Collections.EMPTY_SET;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) vI3TfJlk;
        HashSet hashSet = new HashSet();
        if (w7Cnq5.eszJ2B0a()) {
            collectionOZ7qYn = this.helper.zPJpxWz(w7Cnq5);
        } else {
            hashSet.addAll(this.helper.zPJpxWz(w7Cnq5));
            hashSet.addAll(this.helper.aXYSYCVY(w7Cnq5));
            hashSet.addAll(this.helper.zDWsfFRp(w7Cnq5));
            hashSet.addAll(this.helper.osx7Pl0E(w7Cnq5));
            collectionOZ7qYn = this.helper.oZ7qYn(w7Cnq5);
        }
        hashSet.addAll(collectionOZ7qYn);
        return hashSet;
    }

    public void engineInit(Bv3FS bv3FS) {
        throw new IllegalArgumentException("Initialization parameters must be an instance of " + LNd998w.class.getName() + ".");
    }
}
