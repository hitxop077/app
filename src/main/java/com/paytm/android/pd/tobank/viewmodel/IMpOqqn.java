package com.paytm.android.pd.tobank.viewmodel;

import kotlinx.coroutines.UjGBKKw;
import net.one97.storefront.utils.SFInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH dUI84;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH oZ7qYn;
    public final X9.JQAVH osx7Pl0E;
    public final X9.JQAVH rjljd6i;
    public final X9.JQAVH zDWsfFRp;
    public final X9.JQAVH zPJpxWz;

    public IMpOqqn(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7, X9.JQAVH jqavh8, X9.JQAVH jqavh9) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
        this.dUI84 = jqavh6;
        this.oZ7qYn = jqavh7;
        this.rjljd6i = jqavh8;
        this.zPJpxWz = jqavh9;
    }

    public static VPDToBankLanding eLbhX59K(com.paytm.android.pd.common.repo.MY3jR mY3jR, H3.MY3jR mY3jR2, com.paytm.android.pd.common.manager.utility.MY3jR mY3jR3, com.paytm.android.pd.common.usecases.GU39Hcg gU39Hcg, UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, O3.RFQ3AA8 rfq3aa8, SFInterface sFInterface, com.paytm.android.pd.tomobilenew.usecase.LNd998w lNd998w) {
        return new VPDToBankLanding(mY3jR, mY3jR2, mY3jR3, gU39Hcg, ujGBKKw, ujGBKKw2, rfq3aa8, sFInterface, lNd998w);
    }

    public static IMpOqqn eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7, X9.JQAVH jqavh8, X9.JQAVH jqavh9) {
        return new IMpOqqn(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6, jqavh7, jqavh8, jqavh9);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public VPDToBankLanding get() {
        return eLbhX59K((com.paytm.android.pd.common.repo.MY3jR) this.aXYSYCVY.get(), (H3.MY3jR) this.eLbhX59K.get(), (com.paytm.android.pd.common.manager.utility.MY3jR) this.zDWsfFRp.get(), (com.paytm.android.pd.common.usecases.GU39Hcg) this.ivfTYNl.get(), (UjGBKKw) this.osx7Pl0E.get(), (UjGBKKw) this.dUI84.get(), (O3.RFQ3AA8) this.oZ7qYn.get(), (SFInterface) this.rjljd6i.get(), (com.paytm.android.pd.tomobilenew.usecase.LNd998w) this.zPJpxWz.get());
    }
}
