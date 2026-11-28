package com.paytm.android.chat.di.modules;

import com.paytm.android.chat.data.db.room.ChatDB;
import com.paytm.android.chat.data.db.room.dao.DuA2vx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk implements X9.N1vNRFSd {
    public final Lx1jI aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public VI3TfJlk(Lx1jI lx1jI, X9.JQAVH jqavh) {
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = jqavh;
    }

    public static DuA2vx eLbhX59K(Lx1jI lx1jI, ChatDB chatDB) {
        return (DuA2vx) X9.HicDZW.ivfTYNl(lx1jI.ivfTYNl(chatDB));
    }

    public static VI3TfJlk eszJ2B0a(Lx1jI lx1jI, X9.JQAVH jqavh) {
        return new VI3TfJlk(lx1jI, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public DuA2vx get() {
        return eLbhX59K(this.aXYSYCVY, (ChatDB) this.eLbhX59K.get());
    }
}
