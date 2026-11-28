package com.paytm.android.chat.usecase.groups;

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

    public static Lx1jI eLbhX59K(com.paytm.android.chat.usecase.LNd998w lNd998w, com.paytm.android.chat.AAnYcst aAnYcst, com.paytm.android.chat.data.MY3jR mY3jR, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR2) {
        return new Lx1jI(lNd998w, aAnYcst, mY3jR, mY3jR2);
    }

    public static Bv3FS eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4) {
        return new Bv3FS(jqavh, jqavh2, jqavh3, jqavh4);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Lx1jI get() {
        return eLbhX59K((com.paytm.android.chat.usecase.LNd998w) this.aXYSYCVY.get(), (com.paytm.android.chat.AAnYcst) this.eLbhX59K.get(), (com.paytm.android.chat.data.MY3jR) this.zDWsfFRp.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.ivfTYNl.get());
    }
}
