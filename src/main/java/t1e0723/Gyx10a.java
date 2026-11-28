package t1e0723;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a extends f5zilcb.N1vNRFSd {
    public final s0nd2hm0.MY3jR.C2228MY3jR mmRtg;

    public Gyx10a(Context context, Looper looper, f5zilcb.LNd998w lNd998w, s0nd2hm0.MY3jR.C2228MY3jR c2228MY3jR, com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        super(context, looper, 68, lNd998w, aAnYcst, rfq3aa8);
        s0nd2hm0.MY3jR.C2228MY3jR.C2229MY3jR c2229MY3jR = new s0nd2hm0.MY3jR.C2228MY3jR.C2229MY3jR(c2228MY3jR == null ? s0nd2hm0.MY3jR.C2228MY3jR.zYD7SXW6 : c2228MY3jR);
        c2229MY3jR.eszJ2B0a(Bv3FS.eszJ2B0a());
        this.mmRtg = new s0nd2hm0.MY3jR.C2228MY3jR(c2229MY3jR);
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof O5Z56VT6 ? (O5Z56VT6) iInterfaceQueryLocalInterface : new O5Z56VT6(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // f5zilcb.RFQ3AA8
    public final Bundle fk0tr() {
        return this.mmRtg.eszJ2B0a();
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 12800000;
    }
}
