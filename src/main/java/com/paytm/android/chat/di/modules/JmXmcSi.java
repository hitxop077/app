package com.paytm.android.chat.di.modules;

import com.paytm.android.chat.data.db.room.ChatDB;
import com.paytm.android.chat.data.db.room.dao.KeEzd6Yp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi implements X9.N1vNRFSd {
    public final Lx1jI aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public JmXmcSi(Lx1jI lx1jI, X9.JQAVH jqavh) {
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = jqavh;
    }

    public static KeEzd6Yp eLbhX59K(Lx1jI lx1jI, ChatDB chatDB) {
        return (KeEzd6Yp) X9.HicDZW.ivfTYNl(lx1jI.zPJpxWz(chatDB));
    }

    public static JmXmcSi eszJ2B0a(Lx1jI lx1jI, X9.JQAVH jqavh) {
        return new JmXmcSi(lx1jI, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public KeEzd6Yp get() {
        return eLbhX59K(this.aXYSYCVY, (ChatDB) this.eLbhX59K.get());
    }
}
