package com.paytm.android.chat.di.modules;

import com.paytm.android.chat.data.db.room.ChatDB;
import com.paytm.android.chat.data.db.room.dao.SiyNFU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AXWzg4r implements X9.N1vNRFSd {
    public final Lx1jI aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public AXWzg4r(Lx1jI lx1jI, X9.JQAVH jqavh) {
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = jqavh;
    }

    public static SiyNFU eLbhX59K(Lx1jI lx1jI, ChatDB chatDB) {
        return (SiyNFU) X9.HicDZW.ivfTYNl(lx1jI.rjljd6i(chatDB));
    }

    public static AXWzg4r eszJ2B0a(Lx1jI lx1jI, X9.JQAVH jqavh) {
        return new AXWzg4r(lx1jI, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public SiyNFU get() {
        return eLbhX59K(this.aXYSYCVY, (ChatDB) this.eLbhX59K.get());
    }
}
