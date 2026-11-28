package com.paytm.android.pd.tomobilenew.repo;

import android.content.Context;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public HicDZW(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static W7Cnq5 eLbhX59K(Context context, UjGBKKw ujGBKKw, AAnYcst aAnYcst) {
        return new W7Cnq5(context, ujGBKKw, aAnYcst);
    }

    public static HicDZW eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        return new HicDZW(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public W7Cnq5 get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (UjGBKKw) this.eLbhX59K.get(), (AAnYcst) this.zDWsfFRp.get());
    }
}
