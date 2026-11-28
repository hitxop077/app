package com.google.android.play.core.appupdate;

import android.os.RemoteException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc extends a9xhjro.AXWzg4r {
    public final /* synthetic */ a4dh7ol.HicDZW gmzPK;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ XR9Xco zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NUIvmoc(XR9Xco xR9Xco, a4dh7ol.HicDZW hicDZW, String str, a4dh7ol.HicDZW hicDZW2) {
        super(hicDZW);
        this.zYD7SXW6 = xR9Xco;
        this.vo5p9AUA = str;
        this.gmzPK = hicDZW2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [a9xhjro.Bv3FS, android.os.IInterface] */
    @Override // a9xhjro.AXWzg4r
    public final void eszJ2B0a() {
        try {
            ?? IvfTYNl = this.zYD7SXW6.eszJ2B0a.ivfTYNl();
            XR9Xco xR9Xco = this.zYD7SXW6;
            IvfTYNl.wZvYQ(xR9Xco.aXYSYCVY, XR9Xco.aXYSYCVY(xR9Xco, this.vo5p9AUA), new Jg4Z0Io9(this.zYD7SXW6, this.gmzPK, this.vo5p9AUA));
        } catch (RemoteException e10) {
            XR9Xco.ivfTYNl.eLbhX59K(e10, "requestUpdateInfo(%s)", this.vo5p9AUA);
            this.gmzPK.zDWsfFRp(new RuntimeException(e10));
        }
    }
}
