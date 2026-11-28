package com.paytm.android.pd.tomobilenew.usecase;

import android.content.Context;
import com.google.gson.Gson;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public NUIvmoc(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static Gyx10a eLbhX59K(com.paytm.android.pd.common.repo.MY3jR mY3jR, Context context, Gson gson) {
        return new Gyx10a(mY3jR, context, gson);
    }

    public static NUIvmoc eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        return new NUIvmoc(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Gyx10a get() {
        return eLbhX59K((com.paytm.android.pd.common.repo.MY3jR) this.aXYSYCVY.get(), (Context) this.eLbhX59K.get(), (Gson) this.zDWsfFRp.get());
    }
}
