package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Bv3FS;
import com.google.android.gms.common.api.N1vNRFSd;
import com.google.android.gms.common.api.Status;
import f5zilcb.VVpVRy;
import jcwfs78.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR extends BasePendingResult implements LNd998w {
    public final com.google.android.gms.common.api.MY3jR mTWLV;
    public final com.google.android.gms.common.api.MY3jR.RFQ3AA8 yxejkub;

    public MY3jR(com.google.android.gms.common.api.MY3jR mY3jR, N1vNRFSd n1vNRFSd) {
        super((N1vNRFSd) VVpVRy.uYRSwDm(n1vNRFSd, "GoogleApiClient must not be null"));
        VVpVRy.uYRSwDm(mY3jR, "Api must not be null");
        this.yxejkub = mY3jR.aXYSYCVY();
        this.mTWLV = mY3jR;
    }

    @Override // jcwfs78.LNd998w
    public final void aXYSYCVY(Status status) {
        VVpVRy.aXYSYCVY(!status.zlPyDfl(), "Failed result must not be success");
        Bv3FS bv3FSDUI84 = dUI84(status);
        qLLw0g(bv3FSDUI84);
        bsO5Vo(bv3FSDUI84);
    }

    public final void c1pvtY(RemoteException remoteException) {
        aXYSYCVY(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }

    public final com.google.android.gms.common.api.MY3jR.RFQ3AA8 n84TFkA9() {
        return this.yxejkub;
    }

    public final com.google.android.gms.common.api.MY3jR oyaOvpOs() {
        return this.mTWLV;
    }

    public abstract void rtsRj(com.google.android.gms.common.api.MY3jR.AAnYcst aAnYcst);

    public final void sMxPLer(com.google.android.gms.common.api.MY3jR.AAnYcst aAnYcst) throws DeadObjectException {
        try {
            rtsRj(aAnYcst);
        } catch (DeadObjectException e10) {
            c1pvtY(e10);
            throw e10;
        } catch (RemoteException e11) {
            c1pvtY(e11);
        }
    }

    public void bsO5Vo(Bv3FS bv3FS) {
    }
}
