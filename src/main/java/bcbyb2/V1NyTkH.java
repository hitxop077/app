package bcbyb2;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class V1NyTkH implements Runnable {
    public final /* synthetic */ zzp njNibPNp;
    public final /* synthetic */ Eu8HaRy vo5p9AUA;

    public V1NyTkH(Eu8HaRy eu8HaRy, zzp zzpVar) {
        this.njNibPNp = zzpVar;
        this.vo5p9AUA = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rdh1Vb rdh1Vb = this.vo5p9AUA.zDWsfFRp;
        if (rdh1Vb == null) {
            this.vo5p9AUA.dUI84().gA0EO().eszJ2B0a("Failed to send consent settings to service");
            return;
        }
        try {
            f5zilcb.VVpVRy.uTIfLNK0(this.njNibPNp);
            rdh1Vb.nTsRtF9(this.njNibPNp);
            this.vo5p9AUA.cn2fu();
        } catch (RemoteException e10) {
            this.vo5p9AUA.dUI84().gA0EO().aXYSYCVY("Failed to send consent settings to the service", e10);
        }
    }
}
