package com.paytm.android.chat.di.modules;

import com.paytm.android.chat.data.db.room.ChatDB;
import com.paytm.android.chat.data.db.room.dao.FOuNY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa implements X9.N1vNRFSd {
    public final Lx1jI aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public SFMiYa(Lx1jI lx1jI, X9.JQAVH jqavh) {
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = jqavh;
    }

    public static SFMiYa aXYSYCVY(Lx1jI lx1jI, X9.JQAVH jqavh) {
        return new SFMiYa(lx1jI, jqavh);
    }

    public static FOuNY eszJ2B0a(Lx1jI lx1jI, ChatDB chatDB) {
        return (FOuNY) X9.HicDZW.ivfTYNl(lx1jI.eLbhX59K(chatDB));
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public FOuNY get() {
        return eszJ2B0a(this.aXYSYCVY, (ChatDB) this.eLbhX59K.get());
    }
}
