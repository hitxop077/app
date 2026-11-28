package com.paytm.android.pd.tomobilenew.reminders.usecase;

import com.google.gson.Gson;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH dUI84;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH osx7Pl0E;
    public final X9.JQAVH zDWsfFRp;

    public HicDZW(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
        this.dUI84 = jqavh6;
    }

    public static GU39Hcg eLbhX59K(H3.MY3jR mY3jR, O3.RFQ3AA8 rfq3aa8, com.paytm.android.pd.common.repo.MY3jR mY3jR2, Gson gson, UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2) {
        return new GU39Hcg(mY3jR, rfq3aa8, mY3jR2, gson, ujGBKKw, ujGBKKw2);
    }

    public static HicDZW eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6) {
        return new HicDZW(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public GU39Hcg get() {
        return eLbhX59K((H3.MY3jR) this.aXYSYCVY.get(), (O3.RFQ3AA8) this.eLbhX59K.get(), (com.paytm.android.pd.common.repo.MY3jR) this.zDWsfFRp.get(), (Gson) this.ivfTYNl.get(), (UjGBKKw) this.osx7Pl0E.get(), (UjGBKKw) this.dUI84.get());
    }
}
