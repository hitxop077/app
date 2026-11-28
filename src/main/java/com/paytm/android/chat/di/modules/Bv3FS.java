package com.paytm.android.chat.di.modules;

import com.paytm.android.chat.data.db.room.ChatDB;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements X9.N1vNRFSd {
    public final Lx1jI aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public Bv3FS(Lx1jI lx1jI, X9.JQAVH jqavh) {
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = jqavh;
    }

    public static Bv3FS aXYSYCVY(Lx1jI lx1jI, X9.JQAVH jqavh) {
        return new Bv3FS(lx1jI, jqavh);
    }

    public static com.paytm.android.chat.data.db.room.dao.Gyx10a eszJ2B0a(Lx1jI lx1jI, ChatDB chatDB) {
        return (com.paytm.android.chat.data.db.room.dao.Gyx10a) X9.HicDZW.ivfTYNl(lx1jI.eszJ2B0a(chatDB));
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public com.paytm.android.chat.data.db.room.dao.Gyx10a get() {
        return eszJ2B0a(this.aXYSYCVY, (ChatDB) this.eLbhX59K.get());
    }
}
