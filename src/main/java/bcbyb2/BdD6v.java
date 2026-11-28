package bcbyb2;

import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.LIN30P;
import com.google.android.gms.measurement.internal.zzp;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BdD6v implements Callable {
    public final /* synthetic */ BlcPEwBI gmzPK;
    public final /* synthetic */ zzp njNibPNp;
    public final /* synthetic */ Bundle vo5p9AUA;

    public BdD6v(BlcPEwBI blcPEwBI, zzp zzpVar, Bundle bundle) {
        this.njNibPNp = zzpVar;
        this.vo5p9AUA = bundle;
        this.gmzPK = blcPEwBI;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        this.gmzPK.njNibPNp.cNOKsX();
        YTT5ppK yTT5ppK = this.gmzPK.njNibPNp;
        zzp zzpVar = this.njNibPNp;
        Bundle bundle = this.vo5p9AUA;
        yTT5ppK.qLLw0g().q1ORKN();
        if (!LIN30P.eszJ2B0a() || !yTT5ppK.zlPyDfl().fk0tr(zzpVar.njNibPNp, Qq2TyU2J.r5PETn) || zzpVar.njNibPNp == null) {
            return new ArrayList();
        }
        if (bundle != null) {
            int[] intArray = bundle.getIntArray("uriSources");
            long[] longArray = bundle.getLongArray("uriTimestamps");
            if (intArray != null) {
                if (longArray == null || longArray.length != intArray.length) {
                    yTT5ppK.dUI84().gA0EO().eszJ2B0a("Uri sources and timestamps do not match");
                } else {
                    for (int i10 = 0; i10 < intArray.length; i10++) {
                        Bv3FS bv3FSSupclA = yTT5ppK.supclA();
                        String str = zzpVar.njNibPNp;
                        int i11 = intArray[i10];
                        long j10 = longArray[i10];
                        f5zilcb.VVpVRy.dUI84(str);
                        bv3FSSupclA.q1ORKN();
                        bv3FSSupclA.rtsRj();
                        try {
                            int iDelete = bv3FSSupclA.mK94T().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i11), String.valueOf(j10)});
                            bv3FSSupclA.dUI84().ceTXybVl().zDWsfFRp("Pruned " + iDelete + " trigger URIs. appId, source, timestamp", str, Integer.valueOf(i11), Long.valueOf(j10));
                        } catch (SQLiteException e10) {
                            bv3FSSupclA.dUI84().gA0EO().eLbhX59K("Error pruning trigger URIs. appId", O4dWSEah.oyaOvpOs(str), e10);
                        }
                    }
                }
            }
        }
        return yTT5ppK.supclA().elpzZmY(zzpVar.njNibPNp);
    }
}
