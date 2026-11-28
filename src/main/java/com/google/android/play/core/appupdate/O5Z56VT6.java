package com.google.android.play.core.appupdate;

import android.os.RemoteException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O5Z56VT6 extends a9xhjro.AXWzg4r {
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ a4dh7ol.HicDZW vo5p9AUA;
    public final /* synthetic */ XR9Xco zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O5Z56VT6(XR9Xco xR9Xco, a4dh7ol.HicDZW hicDZW, a4dh7ol.HicDZW hicDZW2, String str) {
        super(hicDZW);
        this.zYD7SXW6 = xR9Xco;
        this.vo5p9AUA = hicDZW2;
        this.gmzPK = str;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [a9xhjro.Bv3FS, android.os.IInterface] */
    @Override // a9xhjro.AXWzg4r
    public final void eszJ2B0a() {
        try {
            this.zYD7SXW6.eszJ2B0a.ivfTYNl().wtGiK9b(this.zYD7SXW6.aXYSYCVY, XR9Xco.rjljd6i(), new JmXmcSi(this.zYD7SXW6, this.vo5p9AUA));
        } catch (RemoteException e10) {
            XR9Xco.ivfTYNl.eLbhX59K(e10, "completeUpdate(%s)", this.gmzPK);
            this.vo5p9AUA.zDWsfFRp(new RuntimeException(e10));
        }
    }
}
