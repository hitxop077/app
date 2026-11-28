package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O0DWnU extends FsJiNjAN {
    public final /* synthetic */ int fdmP9GD;
    public final /* synthetic */ Bundle gmzPK;
    public final /* synthetic */ Kuh1mAB7 vskcqLTQ;
    public final /* synthetic */ a4dh7ol.HicDZW xINpNt2d;
    public final /* synthetic */ Activity zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0DWnU(Kuh1mAB7 kuh1mAB7, a4dh7ol.HicDZW hicDZW, Bundle bundle, Activity activity, a4dh7ol.HicDZW hicDZW2, int i10) {
        super(kuh1mAB7, hicDZW);
        this.gmzPK = bundle;
        this.zYD7SXW6 = activity;
        this.xINpNt2d = hicDZW2;
        this.fdmP9GD = i10;
        Objects.requireNonNull(kuh1mAB7);
        this.vskcqLTQ = kuh1mAB7;
    }

    @Override // com.google.android.play.integrity.internal.Kuh1mAB7
    public final void aXYSYCVY() {
        Kuh1mAB7 kuh1mAB7 = this.vskcqLTQ;
        if (Kuh1mAB7.uTIfLNK0(kuh1mAB7)) {
            super.eszJ2B0a(new AAnYcst(-2, false, null));
            return;
        }
        try {
            com.google.android.play.integrity.internal.XbU7b xbU7b = kuh1mAB7.osx7Pl0E;
            ((com.google.android.play.integrity.internal.RNKsLmd) xbU7b.ivfTYNl()).dSqtT(this.gmzPK, kuh1mAB7.zDWsfFRp.eszJ2B0a(this.zYD7SXW6, this.xINpNt2d, xbU7b));
        } catch (RemoteException e10) {
            this.vskcqLTQ.eszJ2B0a.eLbhX59K(e10, "requestAndShowDialog(%s)", Integer.valueOf(this.fdmP9GD));
            this.xINpNt2d.zDWsfFRp(new AAnYcst(-100, false, e10));
        }
    }
}
