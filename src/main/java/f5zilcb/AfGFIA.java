package f5zilcb;

import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AfGFIA implements com.google.android.gms.common.api.W7Cnq5.MY3jR {
    public final /* synthetic */ a4dh7ol.HicDZW aXYSYCVY;
    public final /* synthetic */ Bv3FS.MY3jR eLbhX59K;
    public final /* synthetic */ com.google.android.gms.common.api.W7Cnq5 eszJ2B0a;
    public final /* synthetic */ I1KGSb0S zDWsfFRp;

    public AfGFIA(com.google.android.gms.common.api.W7Cnq5 w7Cnq5, a4dh7ol.HicDZW hicDZW, Bv3FS.MY3jR mY3jR, I1KGSb0S i1KGSb0S) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = hicDZW;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = i1KGSb0S;
    }

    @Override // com.google.android.gms.common.api.W7Cnq5.MY3jR
    public final void eszJ2B0a(Status status) {
        if (!status.zlPyDfl()) {
            this.aXYSYCVY.aXYSYCVY(MY3jR.eszJ2B0a(status));
        } else {
            this.aXYSYCVY.eLbhX59K(this.eLbhX59K.eszJ2B0a(this.eszJ2B0a.zDWsfFRp(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
