package com.paytm.android.chat.data.repository.datastores.remote;

import X9.JQAVH;
import X9.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements N1vNRFSd {
    public final JQAVH aXYSYCVY;

    public AAnYcst(JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static MY3jR eLbhX59K(com.paytm.android.chat.network.MY3jR mY3jR) {
        return new MY3jR(mY3jR);
    }

    public static AAnYcst eszJ2B0a(JQAVH jqavh) {
        return new AAnYcst(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR get() {
        return eLbhX59K((com.paytm.android.chat.network.MY3jR) this.aXYSYCVY.get());
    }
}
