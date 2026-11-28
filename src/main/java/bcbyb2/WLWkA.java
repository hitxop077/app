package bcbyb2;

import com.google.android.gms.measurement.internal.zzok;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class WLWkA implements Runnable {
    public final /* synthetic */ zzok gmzPK;
    public final /* synthetic */ zzp njNibPNp;
    public final /* synthetic */ boolean vo5p9AUA;
    public final /* synthetic */ Eu8HaRy zYD7SXW6;

    public WLWkA(Eu8HaRy eu8HaRy, zzp zzpVar, boolean z10, zzok zzokVar) {
        this.njNibPNp = zzpVar;
        this.vo5p9AUA = z10;
        this.gmzPK = zzokVar;
        this.zYD7SXW6 = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Rdh1Vb rdh1Vb = this.zYD7SXW6.zDWsfFRp;
        if (rdh1Vb == null) {
            this.zYD7SXW6.dUI84().gA0EO().eszJ2B0a("Discarding data. Failed to set user property");
            return;
        }
        f5zilcb.VVpVRy.uTIfLNK0(this.njNibPNp);
        this.zYD7SXW6.wtGiK9b(rdh1Vb, this.vo5p9AUA ? null : this.gmzPK, this.njNibPNp);
        this.zYD7SXW6.cn2fu();
    }
}
