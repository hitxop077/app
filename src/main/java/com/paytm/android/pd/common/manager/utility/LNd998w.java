package com.paytm.android.pd.common.manager.utility;

import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;

    public LNd998w(JQAVH jqavh, JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static RFQ3AA8 eLbhX59K(Context context, O3.RFQ3AA8 rfq3aa8) {
        return new RFQ3AA8(context, rfq3aa8);
    }

    public static LNd998w eszJ2B0a(JQAVH jqavh, JQAVH jqavh2) {
        return new LNd998w(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RFQ3AA8 get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (O3.RFQ3AA8) this.eLbhX59K.get());
    }
}
