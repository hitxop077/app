package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 extends com.google.android.play.integrity.internal.QLaNltKD {
    public final /* synthetic */ AXWzg4r gmzPK;
    public final com.google.android.play.integrity.internal.FsJiNjAN njNibPNp;
    public final a4dh7ol.HicDZW vo5p9AUA;

    public O5Z56VT6(AXWzg4r aXWzg4r, a4dh7ol.HicDZW hicDZW) {
        Objects.requireNonNull(aXWzg4r);
        this.gmzPK = aXWzg4r;
        this.njNibPNp = new com.google.android.play.integrity.internal.FsJiNjAN("OnRequestIntegrityTokenCallback");
        this.vo5p9AUA = hicDZW;
    }

    @Override // com.google.android.play.integrity.internal.YcaGN
    public final void dUI84(Bundle bundle) {
        AXWzg4r aXWzg4r = this.gmzPK;
        com.google.android.play.integrity.internal.XbU7b xbU7b = aXWzg4r.osx7Pl0E;
        a4dh7ol.HicDZW hicDZW = this.vo5p9AUA;
        xbU7b.bsO5Vo(hicDZW);
        this.njNibPNp.zDWsfFRp("onRequestIntegrityToken", new Object[0]);
        ApiException apiExceptionEszJ2B0a = aXWzg4r.ivfTYNl.eszJ2B0a(bundle);
        if (apiExceptionEszJ2B0a != null) {
            hicDZW.zDWsfFRp(apiExceptionEszJ2B0a);
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            hicDZW.zDWsfFRp(new MY3jR(-100, false, null));
            return;
        }
        long j10 = bundle.getLong("request.token.sid");
        NUIvmoc nUIvmoc = new NUIvmoc(this, aXWzg4r.aXYSYCVY, j10);
        LNd998w lNd998w = new LNd998w();
        lNd998w.eLbhX59K(string);
        lNd998w.eszJ2B0a(nUIvmoc);
        lNd998w.aXYSYCVY(j10);
        hicDZW.ivfTYNl(lNd998w.zDWsfFRp());
    }
}
