package jcwfs78;

import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Qq2TyU2J implements f5zilcb.RFQ3AA8.InterfaceC1364RFQ3AA8 {
    public final com.google.android.gms.common.api.MY3jR aXYSYCVY;
    public final boolean eLbhX59K;
    public final WeakReference eszJ2B0a;

    public Qq2TyU2J(BgOcqi bgOcqi, com.google.android.gms.common.api.MY3jR mY3jR, boolean z10) {
        this.eszJ2B0a = new WeakReference(bgOcqi);
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = z10;
    }

    @Override // f5zilcb.RFQ3AA8.InterfaceC1364RFQ3AA8
    public final void eszJ2B0a(ConnectionResult connectionResult) {
        BgOcqi bgOcqi = (BgOcqi) this.eszJ2B0a.get();
        if (bgOcqi == null) {
            return;
        }
        f5zilcb.VVpVRy.jAM6dcNA(Looper.myLooper() == bgOcqi.eszJ2B0a.xnFvJEz.qLLw0g(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        bgOcqi.aXYSYCVY.lock();
        try {
            if (bgOcqi.yxejkub(0)) {
                if (!connectionResult.zlPyDfl()) {
                    bgOcqi.uTIfLNK0(connectionResult, this.aXYSYCVY, this.eLbhX59K);
                }
                if (bgOcqi.mTWLV()) {
                    bgOcqi.uYRSwDm();
                }
            }
        } finally {
            bgOcqi.aXYSYCVY.unlock();
        }
    }
}
