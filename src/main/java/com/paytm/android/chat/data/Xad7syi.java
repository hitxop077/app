package com.paytm.android.chat.data;

import android.content.res.Resources;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Xad7syi implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public Xad7syi(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static ChatConfigStoreImpl eLbhX59K(p134eb.MY3jR mY3jR, Resources resources, kotlinx.coroutines.UjGBKKw ujGBKKw) {
        return new ChatConfigStoreImpl(mY3jR, resources, ujGBKKw);
    }

    public static Xad7syi eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        return new Xad7syi(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ChatConfigStoreImpl get() {
        return eLbhX59K(this.aXYSYCVY, (Resources) this.eLbhX59K.get(), (kotlinx.coroutines.UjGBKKw) this.zDWsfFRp.get());
    }
}
