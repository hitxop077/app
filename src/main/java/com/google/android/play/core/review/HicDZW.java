package com.google.android.play.core.review;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW extends GU39Hcg {
    public final String zYD7SXW6;

    public HicDZW(JQAVH jqavh, a4dh7ol.HicDZW hicDZW, String str) {
        super(jqavh, new b8fb4bsn.HicDZW("OnRequestInstallCallback"), hicDZW);
        this.zYD7SXW6 = str;
    }

    @Override // com.google.android.play.core.review.GU39Hcg, b8fb4bsn.GU39Hcg
    public final void rJCQt16(Bundle bundle) {
        super.rJCQt16(bundle);
        this.vo5p9AUA.ivfTYNl(new zza((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
    }
}
