package bcbyb2;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class S2Bdu implements Runnable {
    public final /* synthetic */ Eu8HaRy fdmP9GD;
    public final /* synthetic */ zzp gmzPK;
    public final /* synthetic */ String njNibPNp;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ com.google.android.gms.internal.measurement.MkXy0K3 xINpNt2d;
    public final /* synthetic */ boolean zYD7SXW6;

    public S2Bdu(Eu8HaRy eu8HaRy, String str, String str2, zzp zzpVar, boolean z10, com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = zzpVar;
        this.zYD7SXW6 = z10;
        this.xINpNt2d = mkXy0K3;
        this.fdmP9GD = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = new Bundle();
        try {
            try {
                Rdh1Vb rdh1Vb = this.fdmP9GD.zDWsfFRp;
                if (rdh1Vb == null) {
                    this.fdmP9GD.dUI84().gA0EO().eLbhX59K("Failed to get user properties; not connected to service", this.njNibPNp, this.vo5p9AUA);
                    this.fdmP9GD.oZ7qYn().hOK23P5(this.xINpNt2d, bundle);
                } else {
                    f5zilcb.VVpVRy.uTIfLNK0(this.gmzPK);
                    Bundle bundleGA0EO = UmEcNy.gA0EO(rdh1Vb.rJZoEBN(this.njNibPNp, this.vo5p9AUA, this.zYD7SXW6, this.gmzPK));
                    this.fdmP9GD.cn2fu();
                    this.fdmP9GD.oZ7qYn().hOK23P5(this.xINpNt2d, bundleGA0EO);
                }
            } catch (RemoteException e10) {
                this.fdmP9GD.dUI84().gA0EO().eLbhX59K("Failed to get user properties; remote exception", this.njNibPNp, e10);
                this.fdmP9GD.oZ7qYn().hOK23P5(this.xINpNt2d, bundle);
            }
        } catch (Throwable th2) {
            this.fdmP9GD.oZ7qYn().hOK23P5(this.xINpNt2d, bundle);
            throw th2;
        }
    }
}
