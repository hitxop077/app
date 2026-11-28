package com.paytm.android.chat.data.repository.datastores.sharedPreference;

import X9.JQAVH;
import android.content.Context;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements X9.N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;

    public N1vNRFSd(JQAVH jqavh, JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static AAnYcst eLbhX59K(Context context, UjGBKKw ujGBKKw) {
        return new AAnYcst(context, ujGBKKw);
    }

    public static N1vNRFSd eszJ2B0a(JQAVH jqavh, JQAVH jqavh2) {
        return new N1vNRFSd(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (UjGBKKw) this.eLbhX59K.get());
    }
}
