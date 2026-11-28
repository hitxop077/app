package com.paytm.android.pd.tomobilenew.usecase;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH zDWsfFRp;

    public ItX6BnZf(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
    }

    public static AliKj1I eLbhX59K(O3.RFQ3AA8 rfq3aa8, com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR mY3jR, AfGFIA afGFIA, Context context) {
        return new AliKj1I(rfq3aa8, mY3jR, afGFIA, context);
    }

    public static ItX6BnZf eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4) {
        return new ItX6BnZf(jqavh, jqavh2, jqavh3, jqavh4);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AliKj1I get() {
        return eLbhX59K((O3.RFQ3AA8) this.aXYSYCVY.get(), (com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR) this.eLbhX59K.get(), (AfGFIA) this.zDWsfFRp.get(), (Context) this.ivfTYNl.get());
    }
}
