package com.paytm.android.chat.di.modules;

import android.app.Application;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements X9.N1vNRFSd {
    public final MY3jR aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public XbU7b(MY3jR mY3jR, X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = jqavh;
        this.zDWsfFRp = jqavh2;
    }

    public static Context eLbhX59K(MY3jR mY3jR, Application application, com.paytm.android.chat.AAnYcst aAnYcst) {
        return (Context) X9.HicDZW.ivfTYNl(mY3jR.ivfTYNl(application, aAnYcst));
    }

    public static XbU7b eszJ2B0a(MY3jR mY3jR, X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        return new XbU7b(mY3jR, jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return eLbhX59K(this.aXYSYCVY, (Application) this.eLbhX59K.get(), (com.paytm.android.chat.AAnYcst) this.zDWsfFRp.get());
    }
}
