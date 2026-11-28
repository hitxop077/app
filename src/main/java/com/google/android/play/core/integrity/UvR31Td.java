package com.google.android.play.core.integrity;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UvR31Td extends FsJiNjAN {
    public final /* synthetic */ long fdmP9GD;
    public final /* synthetic */ int gmzPK;
    public final /* synthetic */ Kuh1mAB7 pz7TsV;
    public final /* synthetic */ a4dh7ol.HicDZW vskcqLTQ;
    public final /* synthetic */ long xINpNt2d;
    public final /* synthetic */ RFQ3AA8.N1vNRFSd zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UvR31Td(Kuh1mAB7 kuh1mAB7, a4dh7ol.HicDZW hicDZW, int i10, RFQ3AA8.N1vNRFSd n1vNRFSd, long j10, long j11, a4dh7ol.HicDZW hicDZW2) {
        super(kuh1mAB7, hicDZW);
        this.gmzPK = i10;
        this.zYD7SXW6 = n1vNRFSd;
        this.xINpNt2d = j10;
        this.fdmP9GD = j11;
        this.vskcqLTQ = hicDZW2;
        Objects.requireNonNull(kuh1mAB7);
        this.pz7TsV = kuh1mAB7;
    }

    @Override // com.google.android.play.integrity.internal.Kuh1mAB7
    public final void aXYSYCVY() {
        Kuh1mAB7 kuh1mAB7 = this.pz7TsV;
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
            com.google.android.play.integrity.internal.RNKsLmd rNKsLmd = (com.google.android.play.integrity.internal.RNKsLmd) kuh1mAB7.osx7Pl0E.ivfTYNl();
            RFQ3AA8.N1vNRFSd n1vNRFSd = this.zYD7SXW6;
            long j10 = this.xINpNt2d;
            rNKsLmd.sgCXktTD(Kuh1mAB7.eszJ2B0a(kuh1mAB7, n1vNRFSd, j10, this.fdmP9GD, i10), new CWlPQz9u(kuh1mAB7, this.vskcqLTQ, j10));
        } catch (RemoteException e10) {
            Kuh1mAB7 kuh1mAB8 = this.pz7TsV;
            RFQ3AA8.N1vNRFSd n1vNRFSd2 = this.zYD7SXW6;
            kuh1mAB8.eszJ2B0a.eLbhX59K(e10, "requestExpressIntegrityToken(%s, %s, %s)", n1vNRFSd2.aXYSYCVY(), n1vNRFSd2.eLbhX59K(), Long.valueOf(this.xINpNt2d));
            this.vskcqLTQ.zDWsfFRp(new AAnYcst(-100, false, e10));
        }
    }
}
