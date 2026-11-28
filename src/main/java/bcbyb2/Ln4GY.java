package bcbyb2;

import android.content.SharedPreferences;
import android.util.Pair;
import kotlin.jvm.internal.LongCompanionObject;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ln4GY {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final /* synthetic */ JWMyM ivfTYNl;
    public final long zDWsfFRp;

    public final long eLbhX59K() {
        return this.ivfTYNl.egsKh().getLong(this.eszJ2B0a, 0L);
    }

    public final Pair eszJ2B0a() {
        long jAbs;
        this.ivfTYNl.q1ORKN();
        this.ivfTYNl.q1ORKN();
        long jELbhX59K = eLbhX59K();
        if (jELbhX59K == 0) {
            zDWsfFRp();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jELbhX59K - this.ivfTYNl.zzb().currentTimeMillis());
        }
        long j10 = this.zDWsfFRp;
        if (jAbs < j10) {
            return null;
        }
        if (jAbs > (j10 << 1)) {
            zDWsfFRp();
            return null;
        }
        String string = this.ivfTYNl.egsKh().getString(this.eLbhX59K, null);
        long j11 = this.ivfTYNl.egsKh().getLong(this.aXYSYCVY, 0L);
        zDWsfFRp();
        return (string == null || j11 <= 0) ? JWMyM.nyeBEo : new Pair(string, Long.valueOf(j11));
    }

    public final void zDWsfFRp() {
        this.ivfTYNl.q1ORKN();
        long jCurrentTimeMillis = this.ivfTYNl.zzb().currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.ivfTYNl.egsKh().edit();
        editorEdit.remove(this.aXYSYCVY);
        editorEdit.remove(this.eLbhX59K);
        editorEdit.putLong(this.eszJ2B0a, jCurrentTimeMillis);
        editorEdit.apply();
    }

    public Ln4GY(JWMyM jWMyM, String str, long j10) {
        this.ivfTYNl = jWMyM;
        f5zilcb.VVpVRy.dUI84(str);
        f5zilcb.VVpVRy.eszJ2B0a(j10 > 0);
        this.eszJ2B0a = str + ":start";
        this.aXYSYCVY = str + ":count";
        this.eLbhX59K = str + ":value";
        this.zDWsfFRp = j10;
    }

    public final void aXYSYCVY(String str, long j10) {
        this.ivfTYNl.q1ORKN();
        if (eLbhX59K() == 0) {
            zDWsfFRp();
        }
        if (str == null) {
            str = lkIInf.CoAb;
        }
        long j11 = this.ivfTYNl.egsKh().getLong(this.aXYSYCVY, 0L);
        if (j11 <= 0) {
            SharedPreferences.Editor editorEdit = this.ivfTYNl.egsKh().edit();
            editorEdit.putString(this.eLbhX59K, str);
            editorEdit.putLong(this.aXYSYCVY, 1L);
            editorEdit.apply();
            return;
        }
        long j12 = j11 + 1;
        boolean z10 = (this.ivfTYNl.oZ7qYn().elpzZmY().nextLong() & LongCompanionObject.MAX_VALUE) < LongCompanionObject.MAX_VALUE / j12;
        SharedPreferences.Editor editorEdit2 = this.ivfTYNl.egsKh().edit();
        if (z10) {
            editorEdit2.putString(this.eLbhX59K, str);
        }
        editorEdit2.putLong(this.aXYSYCVY, j12);
        editorEdit2.apply();
    }
}
