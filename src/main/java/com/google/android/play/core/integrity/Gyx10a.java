package com.google.android.play.core.integrity;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Gyx10a extends com.google.android.play.integrity.internal.Kuh1mAB7 {
    public final /* synthetic */ AXWzg4r fdmP9GD;
    public final /* synthetic */ Long gmzPK;
    public final /* synthetic */ byte[] vo5p9AUA;
    public final /* synthetic */ IntegrityTokenRequest xINpNt2d;
    public final /* synthetic */ a4dh7ol.HicDZW zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gyx10a(AXWzg4r aXWzg4r, a4dh7ol.HicDZW hicDZW, byte[] bArr, Long l10, a4dh7ol.HicDZW hicDZW2, IntegrityTokenRequest integrityTokenRequest) {
        super(hicDZW);
        this.vo5p9AUA = bArr;
        this.gmzPK = l10;
        this.zYD7SXW6 = hicDZW2;
        this.xINpNt2d = integrityTokenRequest;
        Objects.requireNonNull(aXWzg4r);
        this.fdmP9GD = aXWzg4r;
    }

    @Override // com.google.android.play.integrity.internal.Kuh1mAB7
    public final void aXYSYCVY() {
        try {
            AXWzg4r aXWzg4r = this.fdmP9GD;
            ((com.google.android.play.integrity.internal.O0DWnU) aXWzg4r.osx7Pl0E.ivfTYNl()).sxIF4R1(AXWzg4r.eszJ2B0a(aXWzg4r, this.vo5p9AUA, this.gmzPK), new O5Z56VT6(aXWzg4r, this.zYD7SXW6));
        } catch (RemoteException e10) {
            this.fdmP9GD.eszJ2B0a.eLbhX59K(e10, "requestIntegrityToken(%s)", this.xINpNt2d);
            this.zYD7SXW6.zDWsfFRp(new MY3jR(-100, false, e10));
        }
    }

    @Override // com.google.android.play.integrity.internal.Kuh1mAB7
    public final void eszJ2B0a(Exception exc) {
        if (exc instanceof com.google.android.play.integrity.internal.W7Cnq5) {
            super.eszJ2B0a(new MY3jR(-9, false, exc));
        } else {
            super.eszJ2B0a(exc);
        }
    }
}
