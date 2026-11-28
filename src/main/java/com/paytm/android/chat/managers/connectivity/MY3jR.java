package com.paytm.android.chat.managers.connectivity;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public MY3jR(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static CPCLoginListener eLbhX59K(Context context) {
        return new CPCLoginListener(context);
    }

    public static MY3jR eszJ2B0a(X9.JQAVH jqavh) {
        return new MY3jR(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public CPCLoginListener get() {
        return eLbhX59K((Context) this.aXYSYCVY.get());
    }
}
