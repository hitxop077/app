package bcbyb2;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzbh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UUkLID implements Runnable {
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ com.google.android.gms.internal.measurement.MkXy0K3 njNibPNp;
    public final /* synthetic */ zzbh vo5p9AUA;
    public final /* synthetic */ AppMeasurementDynamiteService zYD7SXW6;

    public UUkLID(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, zzbh zzbhVar, String str) {
        this.njNibPNp = mkXy0K3;
        this.vo5p9AUA = zzbhVar;
        this.gmzPK = str;
        this.zYD7SXW6 = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zYD7SXW6.njNibPNp.egsKh().egsKh(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
    }
}
