package com.paytm.android.chat.contact;

import X9.JQAVH;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements X9.N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH zDWsfFRp;

    public RFQ3AA8(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static AAnYcst eLbhX59K(Context context, com.paytm.android.chat.AAnYcst aAnYcst, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR) {
        return new AAnYcst(context, aAnYcst, mY3jR);
    }

    public static RFQ3AA8 eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3) {
        return new RFQ3AA8(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (com.paytm.android.chat.AAnYcst) this.eLbhX59K.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zDWsfFRp.get());
    }
}
