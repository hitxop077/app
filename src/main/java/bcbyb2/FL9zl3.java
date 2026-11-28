package bcbyb2;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzp;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FL9zl3 implements Runnable {
    public final /* synthetic */ zzp gmzPK;
    public final /* synthetic */ String njNibPNp;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ Eu8HaRy xINpNt2d;
    public final /* synthetic */ com.google.android.gms.internal.measurement.MkXy0K3 zYD7SXW6;

    public FL9zl3(Eu8HaRy eu8HaRy, String str, String str2, zzp zzpVar, com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = zzpVar;
        this.zYD7SXW6 = mkXy0K3;
        this.xINpNt2d = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = new ArrayList();
        try {
            try {
                Rdh1Vb rdh1Vb = this.xINpNt2d.zDWsfFRp;
                if (rdh1Vb == null) {
                    this.xINpNt2d.dUI84().gA0EO().eLbhX59K("Failed to get conditional properties; not connected to service", this.njNibPNp, this.vo5p9AUA);
                    this.xINpNt2d.oZ7qYn().gOqrBax(this.zYD7SXW6, arrayList);
                } else {
                    f5zilcb.VVpVRy.uTIfLNK0(this.gmzPK);
                    ArrayList arrayListPGHyP = UmEcNy.pGHyP(rdh1Vb.sMxPLer(this.njNibPNp, this.vo5p9AUA, this.gmzPK));
                    this.xINpNt2d.cn2fu();
                    this.xINpNt2d.oZ7qYn().gOqrBax(this.zYD7SXW6, arrayListPGHyP);
                }
            } catch (RemoteException e10) {
                this.xINpNt2d.dUI84().gA0EO().zDWsfFRp("Failed to get conditional properties; remote exception", this.njNibPNp, this.vo5p9AUA, e10);
                this.xINpNt2d.oZ7qYn().gOqrBax(this.zYD7SXW6, arrayList);
            }
        } catch (Throwable th2) {
            this.xINpNt2d.oZ7qYn().gOqrBax(this.zYD7SXW6, arrayList);
            throw th2;
        }
    }
}
