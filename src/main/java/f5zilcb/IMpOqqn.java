package f5zilcb;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn implements RFQ3AA8.MY3jR {
    public final /* synthetic */ jcwfs78.N1vNRFSd njNibPNp;

    public IMpOqqn(jcwfs78.N1vNRFSd n1vNRFSd) {
        this.njNibPNp = n1vNRFSd;
    }

    @Override // f5zilcb.RFQ3AA8.MY3jR
    public final void onConnected(Bundle bundle) {
        this.njNibPNp.onConnected(bundle);
    }

    @Override // f5zilcb.RFQ3AA8.MY3jR
    public final void onConnectionSuspended(int i10) {
        this.njNibPNp.onConnectionSuspended(i10);
    }
}
