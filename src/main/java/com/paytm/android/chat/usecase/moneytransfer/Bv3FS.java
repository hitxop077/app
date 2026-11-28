package com.paytm.android.chat.usecase.moneytransfer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH zDWsfFRp;

    public Bv3FS(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
    }

    public static GU39Hcg eLbhX59K(MY3jR mY3jR, LNd998w lNd998w, VI3TfJlk vI3TfJlk, com.paytm.android.chat.AAnYcst aAnYcst) {
        return new GU39Hcg(mY3jR, lNd998w, vI3TfJlk, aAnYcst);
    }

    public static Bv3FS eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4) {
        return new Bv3FS(jqavh, jqavh2, jqavh3, jqavh4);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public GU39Hcg get() {
        return eLbhX59K((MY3jR) this.aXYSYCVY.get(), (LNd998w) this.eLbhX59K.get(), (VI3TfJlk) this.zDWsfFRp.get(), (com.paytm.android.chat.AAnYcst) this.ivfTYNl.get());
    }
}
