package com.paytm.android.ebd.viewmodel;

import X9.JQAVH;
import X9.N1vNRFSd;
import android.app.Application;
import android.content.Context;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH dUI84;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH oZ7qYn;
    public final JQAVH osx7Pl0E;
    public final JQAVH rjljd6i;
    public final JQAVH zDWsfFRp;
    public final JQAVH zPJpxWz;

    public RFQ3AA8(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5, JQAVH jqavh6, JQAVH jqavh7, JQAVH jqavh8, JQAVH jqavh9) {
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

    public static EBDViewModel eLbhX59K(Context context, Application application, H3.MY3jR mY3jR, K3.MY3jR mY3jR2, p583t3.MY3jR mY3jR3, J3.MY3jR mY3jR4, O3.RFQ3AA8 rfq3aa8, com.paytm.android.pd.common.manager.utility.MY3jR mY3jR5, UjGBKKw ujGBKKw) {
        return new EBDViewModel(context, application, mY3jR, mY3jR2, mY3jR3, mY3jR4, rfq3aa8, mY3jR5, ujGBKKw);
    }

    public static RFQ3AA8 eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5, JQAVH jqavh6, JQAVH jqavh7, JQAVH jqavh8, JQAVH jqavh9) {
        return new RFQ3AA8(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6, jqavh7, jqavh8, jqavh9);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public EBDViewModel get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (Application) this.eLbhX59K.get(), (H3.MY3jR) this.zDWsfFRp.get(), (K3.MY3jR) this.ivfTYNl.get(), (p583t3.MY3jR) this.osx7Pl0E.get(), (J3.MY3jR) this.dUI84.get(), (O3.RFQ3AA8) this.oZ7qYn.get(), (com.paytm.android.pd.common.manager.utility.MY3jR) this.rjljd6i.get(), (UjGBKKw) this.zPJpxWz.get());
    }
}
