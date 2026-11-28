package jcwfs78;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class EfnyevO extends Wg91SLQ {
    public final a4dh7ol.HicDZW aXYSYCVY;

    public EfnyevO(int i10, a4dh7ol.HicDZW hicDZW) {
        super(i10);
        this.aXYSYCVY = hicDZW;
    }

    @Override // jcwfs78.MkXy0K3
    public final void aXYSYCVY(Exception exc) {
        this.aXYSYCVY.zDWsfFRp(exc);
    }

    @Override // jcwfs78.MkXy0K3
    public final void eLbhX59K(KpPYc30 kpPYc30) throws DeadObjectException {
        try {
            oZ7qYn(kpPYc30);
        } catch (DeadObjectException e10) {
            eszJ2B0a(MkXy0K3.ivfTYNl(e10));
            throw e10;
        } catch (RemoteException e11) {
            eszJ2B0a(MkXy0K3.ivfTYNl(e11));
        } catch (RuntimeException e12) {
            this.aXYSYCVY.zDWsfFRp(e12);
        }
    }

    @Override // jcwfs78.MkXy0K3
    public final void eszJ2B0a(Status status) {
        this.aXYSYCVY.zDWsfFRp(new ApiException(status));
    }

    public abstract void oZ7qYn(KpPYc30 kpPYc30);
}
