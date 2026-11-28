package com.paytm.android.chat.di.modules;

import com.paytm.android.chat.data.db.room.ChatDB;
import com.paytm.android.chat.data.db.room.dao.HTDmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc implements X9.N1vNRFSd {
    public final Lx1jI aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public NUIvmoc(Lx1jI lx1jI, X9.JQAVH jqavh) {
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = jqavh;
    }

    public static HTDmd eLbhX59K(Lx1jI lx1jI, ChatDB chatDB) {
        return (HTDmd) X9.HicDZW.ivfTYNl(lx1jI.dUI84(chatDB));
    }

    public static NUIvmoc eszJ2B0a(Lx1jI lx1jI, X9.JQAVH jqavh) {
        return new NUIvmoc(lx1jI, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public HTDmd get() {
        return eLbhX59K(this.aXYSYCVY, (ChatDB) this.eLbhX59K.get());
    }
}
