package com.paytm.android.chat.managers.file;

import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;

    public LNd998w(JQAVH jqavh, JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static AAnYcst eLbhX59K(Context context, UjGBKKw ujGBKKw) {
        return new AAnYcst(context, ujGBKKw);
    }

    public static LNd998w eszJ2B0a(JQAVH jqavh, JQAVH jqavh2) {
        return new LNd998w(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (UjGBKKw) this.eLbhX59K.get());
    }
}
