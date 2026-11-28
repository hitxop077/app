package org.bouncycastle.jce.provider;

import At.Bv3FS;
import At.Lx1jI;
import At.VVpVRy;
import java.util.Collection;
import wt.LNd998w;
import wt.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class X509StoreCertPairCollection extends VVpVRy {
    private LNd998w _store;

    public Collection engineGetMatches(VI3TfJlk vI3TfJlk) {
        return this._store.getMatches(vI3TfJlk);
    }

    public void engineInit(Bv3FS bv3FS) {
        throw new IllegalArgumentException("Initialization parameters must be an instance of " + Lx1jI.class.getName() + ".");
    }
}
