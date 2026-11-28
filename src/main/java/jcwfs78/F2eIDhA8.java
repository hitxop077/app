package jcwfs78;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class F2eIDhA8 extends Wg91SLQ {
    public final JmXmcSi aXYSYCVY;
    public final a4dh7ol.HicDZW eLbhX59K;
    public final O5Z56VT6 zDWsfFRp;

    public F2eIDhA8(int i10, JmXmcSi jmXmcSi, a4dh7ol.HicDZW hicDZW, O5Z56VT6 o5z56vt6) {
        super(i10);
        this.eLbhX59K = hicDZW;
        this.aXYSYCVY = jmXmcSi;
        this.zDWsfFRp = o5z56vt6;
        if (i10 == 2 && jmXmcSi.ivfTYNl()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // jcwfs78.MkXy0K3
    public final void aXYSYCVY(Exception exc) {
        this.eLbhX59K.zDWsfFRp(exc);
    }

    @Override // jcwfs78.Wg91SLQ
    public final Feature[] dUI84(KpPYc30 kpPYc30) {
        return this.aXYSYCVY.dUI84();
    }

    @Override // jcwfs78.MkXy0K3
    public final void eLbhX59K(KpPYc30 kpPYc30) throws DeadObjectException {
        try {
            this.aXYSYCVY.zDWsfFRp(kpPYc30.rtsRj(), this.eLbhX59K);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            eszJ2B0a(MkXy0K3.ivfTYNl(e11));
        } catch (RuntimeException e12) {
            this.eLbhX59K.zDWsfFRp(e12);
        }
    }

    @Override // jcwfs78.MkXy0K3
    public final void eszJ2B0a(Status status) {
        this.eLbhX59K.zDWsfFRp(this.zDWsfFRp.eszJ2B0a(status));
    }

    @Override // jcwfs78.Wg91SLQ
    public final boolean osx7Pl0E(KpPYc30 kpPYc30) {
        return this.aXYSYCVY.ivfTYNl();
    }

    @Override // jcwfs78.MkXy0K3
    public final void zDWsfFRp(IMpOqqn iMpOqqn, boolean z10) {
        iMpOqqn.zDWsfFRp(this.eLbhX59K, z10);
    }
}
