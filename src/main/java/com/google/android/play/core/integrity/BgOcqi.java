package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class BgOcqi extends QLaNltKD {
    public final com.google.android.play.integrity.internal.FsJiNjAN gmzPK;
    public final /* synthetic */ Kuh1mAB7 zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BgOcqi(Kuh1mAB7 kuh1mAB7, a4dh7ol.HicDZW hicDZW) {
        super(kuh1mAB7, hicDZW);
        Objects.requireNonNull(kuh1mAB7);
        this.zYD7SXW6 = kuh1mAB7;
        this.gmzPK = new com.google.android.play.integrity.internal.FsJiNjAN("OnWarmUpIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.QLaNltKD, com.google.android.play.integrity.internal.UjGBKKw
    public final void k1RnCK1W(Bundle bundle) {
        super.k1RnCK1W(bundle);
        this.gmzPK.zDWsfFRp("onWarmUpExpressIntegrityToken", new Object[0]);
        ApiException apiExceptionEszJ2B0a = this.zYD7SXW6.ivfTYNl.eszJ2B0a(bundle);
        if (apiExceptionEszJ2B0a != null) {
            this.njNibPNp.zDWsfFRp(apiExceptionEszJ2B0a);
        } else {
            this.njNibPNp.ivfTYNl(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
