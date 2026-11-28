package com.paytm.android.chat.di.modules;

import com.paytm.android.chat.data.db.room.ChatDB;
import com.paytm.android.chat.data.db.room.dao.PNhZ1c;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy implements X9.N1vNRFSd {
    public final Lx1jI aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public VVpVRy(Lx1jI lx1jI, X9.JQAVH jqavh) {
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = jqavh;
    }

    public static VVpVRy aXYSYCVY(Lx1jI lx1jI, X9.JQAVH jqavh) {
        return new VVpVRy(lx1jI, jqavh);
    }

    public static PNhZ1c eszJ2B0a(Lx1jI lx1jI, ChatDB chatDB) {
        return (PNhZ1c) X9.HicDZW.ivfTYNl(lx1jI.aXYSYCVY(chatDB));
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public PNhZ1c get() {
        return eszJ2B0a(this.aXYSYCVY, (ChatDB) this.eLbhX59K.get());
    }
}
