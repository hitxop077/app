package com.paytm.android.chat.viewmodels;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class DuA2vx {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH dUI84;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH eszJ2B0a;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH osx7Pl0E;
    public final X9.JQAVH zDWsfFRp;

    public DuA2vx(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7) {
        this.eszJ2B0a = jqavh;
        this.aXYSYCVY = jqavh2;
        this.eLbhX59K = jqavh3;
        this.zDWsfFRp = jqavh4;
        this.ivfTYNl = jqavh5;
        this.osx7Pl0E = jqavh6;
        this.dUI84 = jqavh7;
    }

    public static VPCShareSplit eLbhX59K(ANdw3bYe aNdw3bYe, com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, kotlinx.coroutines.UjGBKKw ujGBKKw, kotlinx.coroutines.UjGBKKw ujGBKKw2, com.paytm.android.chat.usecase.splits.RFQ3AA8 rfq3aa9, p126e3.LNd998w lNd998w, R2.N1vNRFSd n1vNRFSd, com.paytm.android.chat.AAnYcst aAnYcst) {
        return new VPCShareSplit(aNdw3bYe, rfq3aa8, ujGBKKw, ujGBKKw2, rfq3aa9, lNd998w, n1vNRFSd, aAnYcst);
    }

    public static DuA2vx eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7) {
        return new DuA2vx(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6, jqavh7);
    }

    public VPCShareSplit aXYSYCVY(ANdw3bYe aNdw3bYe) {
        return eLbhX59K(aNdw3bYe, (com.paytm.android.chat.data.repository.RFQ3AA8) this.eszJ2B0a.get(), (kotlinx.coroutines.UjGBKKw) this.aXYSYCVY.get(), (kotlinx.coroutines.UjGBKKw) this.eLbhX59K.get(), (com.paytm.android.chat.usecase.splits.RFQ3AA8) this.zDWsfFRp.get(), (p126e3.LNd998w) this.ivfTYNl.get(), (R2.N1vNRFSd) this.osx7Pl0E.get(), (com.paytm.android.chat.AAnYcst) this.dUI84.get());
    }
}
