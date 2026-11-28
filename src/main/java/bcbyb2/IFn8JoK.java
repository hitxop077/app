package bcbyb2;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IFn8JoK implements Runnable {
    public final /* synthetic */ Eu8HaRy gmzPK;
    public final /* synthetic */ zzp njNibPNp;
    public final /* synthetic */ Bundle vo5p9AUA;

    public IFn8JoK(Eu8HaRy eu8HaRy, zzp zzpVar, Bundle bundle) {
        this.njNibPNp = zzpVar;
        this.vo5p9AUA = bundle;
        this.gmzPK = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rdh1Vb rdh1Vb = this.gmzPK.zDWsfFRp;
        if (rdh1Vb == null) {
            this.gmzPK.dUI84().gA0EO().eszJ2B0a("Failed to send default event parameters to service");
            return;
        }
        try {
            f5zilcb.VVpVRy.uTIfLNK0(this.njNibPNp);
            rdh1Vb.zY0gbzI(this.vo5p9AUA, this.njNibPNp);
        } catch (RemoteException e10) {
            this.gmzPK.dUI84().gA0EO().aXYSYCVY("Failed to send default event parameters to service", e10);
        }
    }
}
