package bcbyb2;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KvB4f implements Runnable {
    public final /* synthetic */ com.google.android.gms.internal.measurement.MkXy0K3 njNibPNp;
    public final /* synthetic */ AppMeasurementDynamiteService vo5p9AUA;

    public KvB4f(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3) {
        this.njNibPNp = mkXy0K3;
        this.vo5p9AUA = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.vo5p9AUA.njNibPNp.d3penA().bzHsCEa(this.njNibPNp, this.vo5p9AUA.njNibPNp.uTIfLNK0());
    }
}
