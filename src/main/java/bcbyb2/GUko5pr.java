package bcbyb2;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GUko5pr implements Runnable {
    public final /* synthetic */ Eu8HaRy fdmP9GD;
    public final /* synthetic */ boolean gmzPK;
    public final /* synthetic */ boolean njNibPNp;
    public final /* synthetic */ zzp vo5p9AUA;
    public final /* synthetic */ String xINpNt2d;
    public final /* synthetic */ zzbh zYD7SXW6;

    public GUko5pr(Eu8HaRy eu8HaRy, boolean z10, zzp zzpVar, boolean z11, zzbh zzbhVar, String str) {
        this.njNibPNp = z10;
        this.vo5p9AUA = zzpVar;
        this.gmzPK = z11;
        this.zYD7SXW6 = zzbhVar;
        this.xINpNt2d = str;
        this.fdmP9GD = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Rdh1Vb rdh1Vb = this.fdmP9GD.zDWsfFRp;
        if (rdh1Vb == null) {
            this.fdmP9GD.dUI84().gA0EO().eszJ2B0a("Discarding data. Failed to send event to service");
            return;
        }
        if (this.njNibPNp) {
            f5zilcb.VVpVRy.uTIfLNK0(this.vo5p9AUA);
            this.fdmP9GD.wtGiK9b(rdh1Vb, this.gmzPK ? null : this.zYD7SXW6, this.vo5p9AUA);
        } else {
            try {
                if (TextUtils.isEmpty(this.xINpNt2d)) {
                    f5zilcb.VVpVRy.uTIfLNK0(this.vo5p9AUA);
                    rdh1Vb.htsFy(this.zYD7SXW6, this.vo5p9AUA);
                } else {
                    rdh1Vb.oqgjooY(this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD.dUI84().sgXstV());
                }
            } catch (RemoteException e10) {
                this.fdmP9GD.dUI84().gA0EO().aXYSYCVY("Failed to send event to the service", e10);
            }
        }
        this.fdmP9GD.cn2fu();
    }
}
