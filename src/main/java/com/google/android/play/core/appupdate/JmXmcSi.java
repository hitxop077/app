package com.google.android.play.core.appupdate;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi extends AXWzg4r {
    public JmXmcSi(XR9Xco xR9Xco, a4dh7ol.HicDZW hicDZW) {
        super(xR9Xco, new a9xhjro.O5Z56VT6("OnCompleteUpdateCallback"), hicDZW);
    }

    @Override // com.google.android.play.core.appupdate.AXWzg4r, a9xhjro.SFMiYa
    public final void rJCQt16(Bundle bundle) {
        super.rJCQt16(bundle);
        if (bundle.getInt("error.code", -2) != 0) {
            this.vo5p9AUA.zDWsfFRp(new ib355ar.MY3jR(bundle.getInt("error.code", -2)));
        } else {
            this.vo5p9AUA.ivfTYNl(null);
        }
    }
}
