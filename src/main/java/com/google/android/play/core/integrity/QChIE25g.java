package com.google.android.play.core.integrity;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class QChIE25g extends FsJiNjAN {
    public final /* synthetic */ Kuh1mAB7 fdmP9GD;
    public final /* synthetic */ int gmzPK;
    public final /* synthetic */ a4dh7ol.HicDZW xINpNt2d;
    public final /* synthetic */ long zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QChIE25g(Kuh1mAB7 kuh1mAB7, a4dh7ol.HicDZW hicDZW, int i10, long j10, a4dh7ol.HicDZW hicDZW2) {
        super(kuh1mAB7, hicDZW);
        this.gmzPK = i10;
        this.zYD7SXW6 = j10;
        this.xINpNt2d = hicDZW2;
        Objects.requireNonNull(kuh1mAB7);
        this.fdmP9GD = kuh1mAB7;
    }

    @Override // com.google.android.play.integrity.internal.Kuh1mAB7
    public final void aXYSYCVY() {
        Kuh1mAB7 kuh1mAB7 = this.fdmP9GD;
        if (Kuh1mAB7.uTIfLNK0(kuh1mAB7)) {
            super.eszJ2B0a(new AAnYcst(-2, false, null));
            return;
        }
        int i10 = this.gmzPK;
        if (Kuh1mAB7.q1ORKN(kuh1mAB7, i10)) {
            super.eszJ2B0a(new AAnYcst(-14, false, null));
            return;
        }
        try {
            ((com.google.android.play.integrity.internal.RNKsLmd) kuh1mAB7.osx7Pl0E.ivfTYNl()).rCZ0V(Kuh1mAB7.aXYSYCVY(kuh1mAB7, this.zYD7SXW6, i10), new BgOcqi(kuh1mAB7, this.xINpNt2d));
        } catch (RemoteException e10) {
            this.fdmP9GD.eszJ2B0a.eLbhX59K(e10, "warmUpIntegrityToken(%s)", Long.valueOf(this.zYD7SXW6));
            this.xINpNt2d.zDWsfFRp(new AAnYcst(-100, false, e10));
        }
    }
}
