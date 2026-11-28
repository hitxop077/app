package bcbyb2;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MsY3Fb1M implements Runnable {
    public final /* synthetic */ com.google.android.gms.internal.measurement.MkXy0K3 njNibPNp;
    public final /* synthetic */ AppMeasurementDynamiteService vo5p9AUA;

    public MsY3Fb1M(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3) {
        this.njNibPNp = mkXy0K3;
        this.vo5p9AUA = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.vo5p9AUA.njNibPNp.egsKh().z3luKc(this.njNibPNp);
    }
}
