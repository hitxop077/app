package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CWlPQz9u extends QLaNltKD {
    public final com.google.android.play.integrity.internal.FsJiNjAN gmzPK;
    public final /* synthetic */ Kuh1mAB7 xINpNt2d;
    public final long zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CWlPQz9u(Kuh1mAB7 kuh1mAB7, a4dh7ol.HicDZW hicDZW, long j10) {
        super(kuh1mAB7, hicDZW);
        Objects.requireNonNull(kuh1mAB7);
        this.xINpNt2d = kuh1mAB7;
        this.gmzPK = new com.google.android.play.integrity.internal.FsJiNjAN("OnRequestIntegrityTokenCallback");
        this.zYD7SXW6 = j10;
    }

    @Override // com.google.android.play.core.integrity.QLaNltKD, com.google.android.play.integrity.internal.UjGBKKw
    public final void q1ORKN(Bundle bundle) {
        super.q1ORKN(bundle);
        this.gmzPK.zDWsfFRp("onRequestExpressIntegrityToken", new Object[0]);
        Kuh1mAB7 kuh1mAB7 = this.xINpNt2d;
        ApiException apiExceptionEszJ2B0a = kuh1mAB7.ivfTYNl.eszJ2B0a(bundle);
        if (apiExceptionEszJ2B0a != null) {
            this.njNibPNp.zDWsfFRp(apiExceptionEszJ2B0a);
            return;
        }
        long j10 = bundle.getLong("request.token.sid");
        YcaGN ycaGN = new YcaGN(this, kuh1mAB7.aXYSYCVY, j10);
        a4dh7ol.HicDZW hicDZW = this.njNibPNp;
        PGzD6265 pGzD6265 = new PGzD6265();
        pGzD6265.eLbhX59K(bundle.getString("token"));
        pGzD6265.eszJ2B0a(ycaGN);
        pGzD6265.aXYSYCVY(j10);
        hicDZW.ivfTYNl(pGzD6265.zDWsfFRp());
    }
}
