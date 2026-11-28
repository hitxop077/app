package com.paytm.android.chat.di.modules;

import com.paytm.android.chat.data.db.room.ChatDB;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F implements X9.N1vNRFSd {
    public final Lx1jI aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public U080F(Lx1jI lx1jI, X9.JQAVH jqavh) {
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = jqavh;
    }

    public static com.paytm.android.chat.data.db.room.dao.MY3jR aXYSYCVY(Lx1jI lx1jI, ChatDB chatDB) {
        return (com.paytm.android.chat.data.db.room.dao.MY3jR) X9.HicDZW.ivfTYNl(lx1jI.zDWsfFRp(chatDB));
    }

    public static U080F eszJ2B0a(Lx1jI lx1jI, X9.JQAVH jqavh) {
        return new U080F(lx1jI, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public com.paytm.android.chat.data.db.room.dao.MY3jR get() {
        return aXYSYCVY(this.aXYSYCVY, (ChatDB) this.eLbhX59K.get());
    }
}
