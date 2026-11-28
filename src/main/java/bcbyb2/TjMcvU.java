package bcbyb2;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzdt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TjMcvU {
    public String aXYSYCVY;
    public zzdt dUI84;
    public String eLbhX59K;
    public final Context eszJ2B0a;
    public Boolean ivfTYNl;
    public boolean oZ7qYn;
    public long osx7Pl0E;
    public Long rjljd6i;
    public String zDWsfFRp;
    public String zPJpxWz;

    public TjMcvU(Context context, zzdt zzdtVar, Long l10) {
        this.oZ7qYn = true;
        f5zilcb.VVpVRy.uTIfLNK0(context);
        Context applicationContext = context.getApplicationContext();
        f5zilcb.VVpVRy.uTIfLNK0(applicationContext);
        this.eszJ2B0a = applicationContext;
        this.rjljd6i = l10;
        if (zzdtVar != null) {
            this.dUI84 = zzdtVar;
            this.aXYSYCVY = zzdtVar.fdmP9GD;
            this.eLbhX59K = zzdtVar.xINpNt2d;
            this.zDWsfFRp = zzdtVar.zYD7SXW6;
            this.oZ7qYn = zzdtVar.gmzPK;
            this.osx7Pl0E = zzdtVar.vo5p9AUA;
            this.zPJpxWz = zzdtVar.pz7TsV;
            Bundle bundle = zzdtVar.vskcqLTQ;
            if (bundle != null) {
                this.ivfTYNl = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
