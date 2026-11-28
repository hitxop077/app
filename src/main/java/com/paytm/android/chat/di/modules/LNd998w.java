package com.paytm.android.chat.di.modules;

import android.app.Application;
import android.content.res.Resources;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements X9.N1vNRFSd {
    public final MY3jR aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public LNd998w(MY3jR mY3jR, X9.JQAVH jqavh) {
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = jqavh;
    }

    public static Resources eLbhX59K(MY3jR mY3jR, Application application) {
        return (Resources) X9.HicDZW.ivfTYNl(mY3jR.eLbhX59K(application));
    }

    public static LNd998w eszJ2B0a(MY3jR mY3jR, X9.JQAVH jqavh) {
        return new LNd998w(mY3jR, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Resources get() {
        return eLbhX59K(this.aXYSYCVY, (Application) this.eLbhX59K.get());
    }
}
