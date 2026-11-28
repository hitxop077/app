package bcbyb2;

import com.google.android.gms.measurement.internal.zzbh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BlLMP4ep implements Runnable {
    public final /* synthetic */ BlcPEwBI gmzPK;
    public final /* synthetic */ zzbh njNibPNp;
    public final /* synthetic */ String vo5p9AUA;

    public BlLMP4ep(BlcPEwBI blcPEwBI, zzbh zzbhVar, String str) {
        this.njNibPNp = zzbhVar;
        this.vo5p9AUA = str;
        this.gmzPK = blcPEwBI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.gmzPK.njNibPNp.cNOKsX();
        this.gmzPK.njNibPNp.bsO5Vo(this.njNibPNp, this.vo5p9AUA);
    }
}
