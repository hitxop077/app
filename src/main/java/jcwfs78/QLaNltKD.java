package jcwfs78;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QLaNltKD implements com.google.android.gms.common.api.N1vNRFSd.AAnYcst, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 {
    public final /* synthetic */ BgOcqi njNibPNp;

    public /* synthetic */ QLaNltKD(BgOcqi bgOcqi, O0DWnU o0DWnU) {
        this.njNibPNp = bgOcqi;
    }

    @Override // jcwfs78.N1vNRFSd
    public final void onConnected(Bundle bundle) {
        ((g0f7s.N1vNRFSd) f5zilcb.VVpVRy.uTIfLNK0(this.njNibPNp.qLLw0g)).yxejkub(new UvR31Td(this.njNibPNp));
    }

    @Override // jcwfs78.SFMiYa
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        this.njNibPNp.aXYSYCVY.lock();
        try {
            if (this.njNibPNp.rJCQt16(connectionResult)) {
                this.njNibPNp.rjljd6i();
                this.njNibPNp.uYRSwDm();
            } else {
                this.njNibPNp.q1ORKN(connectionResult);
            }
        } finally {
            this.njNibPNp.aXYSYCVY.unlock();
        }
    }

    @Override // jcwfs78.N1vNRFSd
    public final void onConnectionSuspended(int i10) {
    }
}
