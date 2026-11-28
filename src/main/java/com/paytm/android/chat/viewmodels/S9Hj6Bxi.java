package com.paytm.android.chat.viewmodels;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class S9Hj6Bxi {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH eszJ2B0a;
    public final X9.JQAVH zDWsfFRp;

    public S9Hj6Bxi(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4) {
        this.eszJ2B0a = jqavh;
        this.aXYSYCVY = jqavh2;
        this.eLbhX59K = jqavh3;
        this.zDWsfFRp = jqavh4;
    }

    public static VPCSplitPaymentVM eLbhX59K(ANdw3bYe aNdw3bYe, com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR, p126e3.LNd998w lNd998w, com.paytm.android.chat.AAnYcst aAnYcst) {
        return new VPCSplitPaymentVM(aNdw3bYe, rfq3aa8, mY3jR, lNd998w, aAnYcst);
    }

    public static S9Hj6Bxi eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4) {
        return new S9Hj6Bxi(jqavh, jqavh2, jqavh3, jqavh4);
    }

    public VPCSplitPaymentVM aXYSYCVY(ANdw3bYe aNdw3bYe) {
        return eLbhX59K(aNdw3bYe, (com.paytm.android.chat.data.repository.RFQ3AA8) this.eszJ2B0a.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.aXYSYCVY.get(), (p126e3.LNd998w) this.eLbhX59K.get(), (com.paytm.android.chat.AAnYcst) this.zDWsfFRp.get());
    }
}
