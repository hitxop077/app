package com.paytm.android.chat.di.modules;

import android.content.Context;
import com.paytm.android.chat.data.db.room.ChatDB;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 implements X9.N1vNRFSd {
    public final Lx1jI aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public O5Z56VT6(Lx1jI lx1jI, X9.JQAVH jqavh) {
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = jqavh;
    }

    public static ChatDB eLbhX59K(Lx1jI lx1jI, Context context) {
        return (ChatDB) X9.HicDZW.ivfTYNl(lx1jI.oZ7qYn(context));
    }

    public static O5Z56VT6 eszJ2B0a(Lx1jI lx1jI, X9.JQAVH jqavh) {
        return new O5Z56VT6(lx1jI, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ChatDB get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get());
    }
}
