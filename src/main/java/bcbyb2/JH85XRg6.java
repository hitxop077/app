package bcbyb2;

import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JH85XRg6 implements Runnable {
    public final /* synthetic */ BlcPEwBI gmzPK;
    public final /* synthetic */ zzaf njNibPNp;
    public final /* synthetic */ zzp vo5p9AUA;

    public JH85XRg6(BlcPEwBI blcPEwBI, zzaf zzafVar, zzp zzpVar) {
        this.njNibPNp = zzafVar;
        this.vo5p9AUA = zzpVar;
        this.gmzPK = blcPEwBI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.gmzPK.njNibPNp.cNOKsX();
        if (this.njNibPNp.gmzPK.zza() == null) {
            this.gmzPK.njNibPNp.oyaOvpOs(this.njNibPNp, this.vo5p9AUA);
        } else {
            this.gmzPK.njNibPNp.jNLC3lHE(this.njNibPNp, this.vo5p9AUA);
        }
    }
}
