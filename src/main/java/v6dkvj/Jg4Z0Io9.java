package v6dkvj;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 extends f5zilcb.N1vNRFSd {
    public Jg4Z0Io9(Context context, Looper looper, f5zilcb.LNd998w lNd998w, jcwfs78.N1vNRFSd n1vNRFSd, jcwfs78.SFMiYa sFMiYa) {
        super(context, looper, 308, lNd998w, n1vNRFSd, sFMiYa);
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return iInterfaceQueryLocalInterface instanceof GU39Hcg ? (GU39Hcg) iInterfaceQueryLocalInterface : new GU39Hcg(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // f5zilcb.RFQ3AA8
    public final Feature[] eTQUrp() {
        return ir9vwy.SFMiYa.aXYSYCVY;
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // f5zilcb.RFQ3AA8
    public final boolean jNLC3lHE() {
        return true;
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 17895000;
    }

    @Override // f5zilcb.RFQ3AA8
    public final boolean ydGaB1bU() {
        return true;
    }
}
