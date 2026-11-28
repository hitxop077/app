package jcwfs78;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class B7jyquGm implements com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 {
    public final com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 gmzPK;
    public final int njNibPNp;
    public final com.google.android.gms.common.api.N1vNRFSd vo5p9AUA;
    public final /* synthetic */ IGWlX zYD7SXW6;

    public B7jyquGm(IGWlX iGWlX, int i10, com.google.android.gms.common.api.N1vNRFSd n1vNRFSd, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        this.zYD7SXW6 = iGWlX;
        this.njNibPNp = i10;
        this.vo5p9AUA = n1vNRFSd;
        this.gmzPK = rfq3aa8;
    }

    @Override // jcwfs78.SFMiYa
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        "beginFailureResolution for ".concat(String.valueOf(connectionResult));
        this.zYD7SXW6.rtsRj(connectionResult, this.njNibPNp);
    }
}
