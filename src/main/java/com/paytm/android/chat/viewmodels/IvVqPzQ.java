package com.paytm.android.chat.viewmodels;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IvVqPzQ implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public IvVqPzQ(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static VPCContactsSearchVM eLbhX59K(com.paytm.android.chat.contact.GU39Hcg gU39Hcg, com.paytm.android.chat.AAnYcst aAnYcst, kotlinx.coroutines.UjGBKKw ujGBKKw) {
        return new VPCContactsSearchVM(gU39Hcg, aAnYcst, ujGBKKw);
    }

    public static IvVqPzQ eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        return new IvVqPzQ(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public VPCContactsSearchVM get() {
        return eLbhX59K((com.paytm.android.chat.contact.GU39Hcg) this.aXYSYCVY.get(), (com.paytm.android.chat.AAnYcst) this.eLbhX59K.get(), (kotlinx.coroutines.UjGBKKw) this.zDWsfFRp.get());
    }
}
