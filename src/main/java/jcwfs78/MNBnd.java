package jcwfs78;

import android.os.DeadObjectException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MNBnd extends MkXy0K3 {
    public final com.google.android.gms.common.api.internal.MY3jR aXYSYCVY;

    public MNBnd(int i10, com.google.android.gms.common.api.internal.MY3jR mY3jR) {
        super(i10);
        this.aXYSYCVY = (com.google.android.gms.common.api.internal.MY3jR) f5zilcb.VVpVRy.uYRSwDm(mY3jR, "Null methods are not runnable.");
    }

    @Override // jcwfs78.MkXy0K3
    public final void aXYSYCVY(Exception exc) {
        try {
            this.aXYSYCVY.aXYSYCVY(new Status(10, exc.getClass().getSimpleName() + ": " + exc.getLocalizedMessage()));
        } catch (IllegalStateException unused) {
        }
    }

    @Override // jcwfs78.MkXy0K3
    public final void eLbhX59K(KpPYc30 kpPYc30) throws DeadObjectException {
        try {
            this.aXYSYCVY.sMxPLer(kpPYc30.rtsRj());
        } catch (RuntimeException e10) {
            aXYSYCVY(e10);
        }
    }

    @Override // jcwfs78.MkXy0K3
    public final void eszJ2B0a(Status status) {
        try {
            this.aXYSYCVY.aXYSYCVY(status);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // jcwfs78.MkXy0K3
    public final void zDWsfFRp(IMpOqqn iMpOqqn, boolean z10) {
        iMpOqqn.eLbhX59K(this.aXYSYCVY, z10);
    }
}
