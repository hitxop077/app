package bcbyb2;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzbc;
import com.google.android.gms.measurement.internal.zzbh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class H2DWl {
    public String aXYSYCVY;
    public long eLbhX59K;
    public String eszJ2B0a;
    public Bundle zDWsfFRp;

    public H2DWl(String str, String str2, Bundle bundle, long j10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = str2;
        this.zDWsfFRp = bundle == null ? new Bundle() : bundle;
        this.eLbhX59K = j10;
    }

    public static H2DWl eszJ2B0a(zzbh zzbhVar) {
        return new H2DWl(zzbhVar.njNibPNp, zzbhVar.gmzPK, zzbhVar.vo5p9AUA.egsKh(), zzbhVar.zYD7SXW6);
    }

    public final zzbh aXYSYCVY() {
        return new zzbh(this.eszJ2B0a, new zzbc(new Bundle(this.zDWsfFRp)), this.aXYSYCVY, this.eLbhX59K);
    }

    public final String toString() {
        return "origin=" + this.aXYSYCVY + ",name=" + this.eszJ2B0a + ",params=" + String.valueOf(this.zDWsfFRp);
    }
}
