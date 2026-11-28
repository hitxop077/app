package bcbyb2;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNzHhbfh implements Runnable {
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ com.google.android.gms.internal.measurement.MkXy0K3 njNibPNp;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ AppMeasurementDynamiteService zYD7SXW6;

    public LNzHhbfh(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3, String str, String str2) {
        this.njNibPNp = mkXy0K3;
        this.vo5p9AUA = str;
        this.gmzPK = str2;
        this.zYD7SXW6 = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zYD7SXW6.njNibPNp.egsKh().ceTXybVl(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
    }
}
