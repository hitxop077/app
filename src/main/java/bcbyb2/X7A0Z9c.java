package bcbyb2;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class X7A0Z9c implements Runnable {
    public final /* synthetic */ zzp njNibPNp;
    public final /* synthetic */ Eu8HaRy vo5p9AUA;

    public X7A0Z9c(Eu8HaRy eu8HaRy, zzp zzpVar) {
        this.njNibPNp = zzpVar;
        this.vo5p9AUA = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Rdh1Vb rdh1Vb = this.vo5p9AUA.zDWsfFRp;
        if (rdh1Vb == null) {
            this.vo5p9AUA.dUI84().gA0EO().eszJ2B0a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            f5zilcb.VVpVRy.uTIfLNK0(this.njNibPNp);
            rdh1Vb.vY04b(this.njNibPNp);
            this.vo5p9AUA.yxejkub().egsKh();
            this.vo5p9AUA.wtGiK9b(rdh1Vb, null, this.njNibPNp);
            this.vo5p9AUA.cn2fu();
        } catch (RemoteException e10) {
            this.vo5p9AUA.dUI84().gA0EO().aXYSYCVY("Failed to send app launch to the service", e10);
        }
    }
}
