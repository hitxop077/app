package bcbyb2;

import com.google.android.gms.measurement.internal.zzok;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IN53Wicu implements Runnable {
    public final /* synthetic */ BlcPEwBI gmzPK;
    public final /* synthetic */ zzok njNibPNp;
    public final /* synthetic */ zzp vo5p9AUA;

    public IN53Wicu(BlcPEwBI blcPEwBI, zzok zzokVar, zzp zzpVar) {
        this.njNibPNp = zzokVar;
        this.vo5p9AUA = zzpVar;
        this.gmzPK = blcPEwBI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.gmzPK.njNibPNp.cNOKsX();
        if (this.njNibPNp.zza() == null) {
            this.gmzPK.njNibPNp.gA0EO(this.njNibPNp.vo5p9AUA, this.vo5p9AUA);
        } else {
            this.gmzPK.njNibPNp.sMxPLer(this.njNibPNp, this.vo5p9AUA);
        }
    }
}
