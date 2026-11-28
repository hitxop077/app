package com.google.android.play.core.review;

import android.os.Bundle;
import b8fb4bsn.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg extends b8fb4bsn.W7Cnq5 {
    public final /* synthetic */ JQAVH gmzPK;
    public final b8fb4bsn.HicDZW njNibPNp;
    public final a4dh7ol.HicDZW vo5p9AUA;

    public GU39Hcg(JQAVH jqavh, b8fb4bsn.HicDZW hicDZW, a4dh7ol.HicDZW hicDZW2) {
        this.gmzPK = jqavh;
        this.njNibPNp = hicDZW;
        this.vo5p9AUA = hicDZW2;
    }

    @Override // b8fb4bsn.GU39Hcg
    public void rJCQt16(Bundle bundle) {
        AXWzg4r aXWzg4r = this.gmzPK.eszJ2B0a;
        if (aXWzg4r != null) {
            aXWzg4r.jAM6dcNA(this.vo5p9AUA);
        }
        this.njNibPNp.zDWsfFRp("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
