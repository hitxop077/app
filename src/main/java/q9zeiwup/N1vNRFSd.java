package q9zeiwup;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import f5zilcb.NUIvmoc;
import jcwfs78.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd extends f5zilcb.N1vNRFSd {
    public final NUIvmoc mmRtg;

    public N1vNRFSd(Context context, Looper looper, f5zilcb.LNd998w lNd998w, NUIvmoc nUIvmoc, jcwfs78.N1vNRFSd n1vNRFSd, SFMiYa sFMiYa) {
        super(context, looper, 270, lNd998w, n1vNRFSd, sFMiYa);
        this.mmRtg = nUIvmoc;
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof MY3jR ? (MY3jR) iInterfaceQueryLocalInterface : new MY3jR(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // f5zilcb.RFQ3AA8
    public final Feature[] eTQUrp() {
        return ir9vwy.LNd998w.aXYSYCVY;
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // f5zilcb.RFQ3AA8
    public final Bundle fk0tr() {
        return this.mmRtg.aXYSYCVY();
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 203400000;
    }

    @Override // f5zilcb.RFQ3AA8
    public final boolean ydGaB1bU() {
        return true;
    }
}
