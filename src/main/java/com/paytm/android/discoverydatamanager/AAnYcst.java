package com.paytm.android.discoverydatamanager;

import X9.JQAVH;
import X9.N1vNRFSd;
import com.paytm.android.pd.db.DiscoveryDB;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH zDWsfFRp;

    public AAnYcst(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static MY3jR eLbhX59K(DiscoveryDB discoveryDB, K3.MY3jR mY3jR, UjGBKKw ujGBKKw) {
        return new MY3jR(discoveryDB, mY3jR, ujGBKKw);
    }

    public static AAnYcst eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        return new AAnYcst(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR get() {
        return eLbhX59K((DiscoveryDB) this.aXYSYCVY.get(), (K3.MY3jR) this.eLbhX59K.get(), (UjGBKKw) this.zDWsfFRp.get());
    }
}
