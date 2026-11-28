package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends b8fb4bsn.JQAVH {
    public final /* synthetic */ JQAVH gmzPK;
    public final /* synthetic */ a4dh7ol.HicDZW vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(JQAVH jqavh, a4dh7ol.HicDZW hicDZW, a4dh7ol.HicDZW hicDZW2) {
        super(hicDZW);
        this.gmzPK = jqavh;
        this.vo5p9AUA = hicDZW2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, b8fb4bsn.XbU7b] */
    @Override // b8fb4bsn.JQAVH
    public final void eszJ2B0a() {
        try {
            ?? IvfTYNl = this.gmzPK.eszJ2B0a.ivfTYNl();
            String str = this.gmzPK.aXYSYCVY;
            Bundle bundleEszJ2B0a = Lx1jI.eszJ2B0a();
            JQAVH jqavh = this.gmzPK;
            IvfTYNl.oZuW0(str, bundleEszJ2B0a, new HicDZW(jqavh, this.vo5p9AUA, jqavh.aXYSYCVY));
        } catch (RemoteException e10) {
            JQAVH.eLbhX59K.eLbhX59K(e10, "error requesting in-app review for %s", this.gmzPK.aXYSYCVY);
            this.vo5p9AUA.zDWsfFRp(new RuntimeException(e10));
        }
    }
}
