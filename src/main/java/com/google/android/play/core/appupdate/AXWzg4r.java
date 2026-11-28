package com.google.android.play.core.appupdate;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AXWzg4r extends a9xhjro.VVpVRy {
    public final /* synthetic */ XR9Xco gmzPK;
    public final a9xhjro.O5Z56VT6 njNibPNp;
    public final a4dh7ol.HicDZW vo5p9AUA;

    public AXWzg4r(XR9Xco xR9Xco, a9xhjro.O5Z56VT6 o5z56vt6, a4dh7ol.HicDZW hicDZW) {
        this.gmzPK = xR9Xco;
        this.njNibPNp = o5z56vt6;
        this.vo5p9AUA = hicDZW;
    }

    @Override // a9xhjro.SFMiYa
    public void rJCQt16(Bundle bundle) {
        this.gmzPK.eszJ2B0a.n84TFkA9(this.vo5p9AUA);
        this.njNibPNp.zDWsfFRp("onCompleteUpdate", new Object[0]);
    }

    @Override // a9xhjro.SFMiYa
    public void yxejkub(Bundle bundle) {
        this.gmzPK.eszJ2B0a.n84TFkA9(this.vo5p9AUA);
        this.njNibPNp.zDWsfFRp("onRequestInfo", new Object[0]);
    }
}
