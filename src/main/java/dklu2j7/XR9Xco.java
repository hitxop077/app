package dklu2j7;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco extends f5zilcb.N1vNRFSd {
    public XR9Xco(Context context, Looper looper, f5zilcb.LNd998w lNd998w, com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        super(context, looper, 83, lNd998w, aAnYcst, rfq3aa8);
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.remote_display.ICastRemoteDisplayService");
        return iInterfaceQueryLocalInterface instanceof RkdvoZ ? (RkdvoZ) iInterfaceQueryLocalInterface : new RkdvoZ(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.cast.remote_display.ICastRemoteDisplayService";
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.cast.remote_display.service.START";
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 12451000;
    }
}
