package bcbyb2;

import com.google.android.gms.measurement.internal.zzaf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HjFhl implements Runnable {
    public final /* synthetic */ zzaf njNibPNp;
    public final /* synthetic */ BlcPEwBI vo5p9AUA;

    public HjFhl(BlcPEwBI blcPEwBI, zzaf zzafVar) {
        this.njNibPNp = zzafVar;
        this.vo5p9AUA = blcPEwBI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.vo5p9AUA.njNibPNp.cNOKsX();
        if (this.njNibPNp.gmzPK.zza() == null) {
            this.vo5p9AUA.njNibPNp.rtsRj(this.njNibPNp);
        } else {
            this.vo5p9AUA.njNibPNp.bzHsCEa(this.njNibPNp);
        }
    }
}
