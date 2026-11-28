package com.paytm.android.chat.data.mapper;

import com.google.gson.Gson;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH dUI84;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH eszJ2B0a;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH osx7Pl0E;
    public final X9.JQAVH zDWsfFRp;

    public Bv3FS(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7) {
        this.eszJ2B0a = jqavh;
        this.aXYSYCVY = jqavh2;
        this.eLbhX59K = jqavh3;
        this.zDWsfFRp = jqavh4;
        this.ivfTYNl = jqavh5;
        this.osx7Pl0E = jqavh6;
        this.dUI84 = jqavh7;
    }

    public static MessageMapper eLbhX59K(Gson gson, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR, p126e3.LNd998w lNd998w, com.paytm.android.chat.data.MY3jR mY3jR2, com.paytm.android.chat.AAnYcst aAnYcst, com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, S2.MY3jR mY3jR3, U080F u080f) {
        return new MessageMapper(gson, mY3jR, lNd998w, mY3jR2, aAnYcst, rfq3aa8, mY3jR3, u080f);
    }

    public static Bv3FS eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7) {
        return new Bv3FS(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6, jqavh7);
    }

    public MessageMapper aXYSYCVY(U080F u080f) {
        return eLbhX59K((Gson) this.eszJ2B0a.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.aXYSYCVY.get(), (p126e3.LNd998w) this.eLbhX59K.get(), (com.paytm.android.chat.data.MY3jR) this.zDWsfFRp.get(), (com.paytm.android.chat.AAnYcst) this.ivfTYNl.get(), (com.paytm.android.chat.data.repository.RFQ3AA8) this.osx7Pl0E.get(), (S2.MY3jR) this.dUI84.get(), u080f);
    }
}
