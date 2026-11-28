package bcbyb2;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzbc;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final long ivfTYNl;
    public final zzbc osx7Pl0E;
    public final long zDWsfFRp;

    public IMpOqqn(RwTuuqnz rwTuuqnz, String str, String str2, String str3, long j10, long j11, Bundle bundle) {
        zzbc zzbcVar;
        f5zilcb.VVpVRy.dUI84(str2);
        f5zilcb.VVpVRy.dUI84(str3);
        this.eszJ2B0a = str2;
        this.aXYSYCVY = str3;
        this.eLbhX59K = TextUtils.isEmpty(str) ? null : str;
        this.zDWsfFRp = j10;
        this.ivfTYNl = j11;
        if (j11 != 0 && j11 > j10) {
            rwTuuqnz.dUI84().d3penA().aXYSYCVY("Event created with reverse previous/current timestamps. appId", O4dWSEah.oyaOvpOs(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzbcVar = new zzbc(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it2 = bundle2.keySet().iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                if (next == null) {
                    rwTuuqnz.dUI84().gA0EO().eszJ2B0a("Param name can't be null");
                    it2.remove();
                } else {
                    Object objRCZ0V = rwTuuqnz.d3penA().rCZ0V(next, bundle2.get(next));
                    if (objRCZ0V == null) {
                        rwTuuqnz.dUI84().d3penA().aXYSYCVY("Param value can't be null", rwTuuqnz.nyeBEo().osx7Pl0E(next));
                        it2.remove();
                    } else {
                        rwTuuqnz.d3penA().sgXstV(bundle2, next, objRCZ0V);
                    }
                }
            }
            zzbcVar = new zzbc(bundle2);
        }
        this.osx7Pl0E = zzbcVar;
    }

    public final IMpOqqn eszJ2B0a(RwTuuqnz rwTuuqnz, long j10) {
        return new IMpOqqn(rwTuuqnz, this.eLbhX59K, this.eszJ2B0a, this.aXYSYCVY, this.zDWsfFRp, j10, this.osx7Pl0E);
    }

    public final String toString() {
        return "Event{appId='" + this.eszJ2B0a + "', name='" + this.aXYSYCVY + "', params=" + String.valueOf(this.osx7Pl0E) + "}";
    }

    public IMpOqqn(RwTuuqnz rwTuuqnz, String str, String str2, String str3, long j10, long j11, zzbc zzbcVar) {
        f5zilcb.VVpVRy.dUI84(str2);
        f5zilcb.VVpVRy.dUI84(str3);
        f5zilcb.VVpVRy.uTIfLNK0(zzbcVar);
        this.eszJ2B0a = str2;
        this.aXYSYCVY = str3;
        this.eLbhX59K = TextUtils.isEmpty(str) ? null : str;
        this.zDWsfFRp = j10;
        this.ivfTYNl = j11;
        if (j11 != 0 && j11 > j10) {
            rwTuuqnz.dUI84().d3penA().eLbhX59K("Event created with reverse previous/current timestamps. appId, name", O4dWSEah.oyaOvpOs(str2), O4dWSEah.oyaOvpOs(str3));
        }
        this.osx7Pl0E = zzbcVar;
    }
}
