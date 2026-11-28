package d17lfwm;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import jcwfs78.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends f5zilcb.N1vNRFSd {
    public final Bundle mmRtg;

    public W7Cnq5(Context context, Looper looper, f5zilcb.LNd998w lNd998w, s0nd2hm0.RFQ3AA8 rfq3aa8, jcwfs78.N1vNRFSd n1vNRFSd, SFMiYa sFMiYa) {
        super(context, looper, 16, lNd998w, n1vNRFSd, sFMiYa);
        this.mmRtg = new Bundle();
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        return iInterfaceQueryLocalInterface instanceof GU39Hcg ? (GU39Hcg) iInterfaceQueryLocalInterface : new GU39Hcg(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // f5zilcb.RFQ3AA8, com.google.android.gms.common.api.MY3jR.XbU7b
    public final boolean dUI84() {
        f5zilcb.LNd998w lNd998wYRhi0ouT = yRhi0ouT();
        return (TextUtils.isEmpty(lNd998wYRhi0ouT.aXYSYCVY()) || lNd998wYRhi0ouT.ivfTYNl(s0nd2hm0.AAnYcst.eszJ2B0a).isEmpty()) ? false : true;
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // f5zilcb.RFQ3AA8
    public final Bundle fk0tr() {
        return this.mmRtg;
    }

    @Override // f5zilcb.RFQ3AA8
    public final boolean jNLC3lHE() {
        return true;
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 12451000;
    }
}
