package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FtRxP0tp extends PNhZ1c {
    public /* synthetic */ FtRxP0tp(D4KLUvX d4KLUvX) {
        super(null);
    }

    @Override // com.google.android.gms.internal.icing.PNhZ1c
    public final void aXYSYCVY(Object obj, Object obj2, long j10) {
        Db8eU7XV db8eU7XVRrOpSI = (Db8eU7XV) OTtpwH.rtsRj(obj, j10);
        Db8eU7XV db8eU7XV = (Db8eU7XV) OTtpwH.rtsRj(obj2, j10);
        int size = db8eU7XVRrOpSI.size();
        int size2 = db8eU7XV.size();
        if (size > 0 && size2 > 0) {
            if (!db8eU7XVRrOpSI.zza()) {
                db8eU7XVRrOpSI = db8eU7XVRrOpSI.rrOpSI(size2 + size);
            }
            db8eU7XVRrOpSI.addAll(db8eU7XV);
        }
        if (size > 0) {
            db8eU7XV = db8eU7XVRrOpSI;
        }
        OTtpwH.oyaOvpOs(obj, j10, db8eU7XV);
    }

    @Override // com.google.android.gms.internal.icing.PNhZ1c
    public final void eszJ2B0a(Object obj, long j10) {
        ((Db8eU7XV) OTtpwH.rtsRj(obj, j10)).zzb();
    }
}
