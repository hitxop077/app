package bcbyb2;

import android.content.ComponentName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VvCWING implements Runnable {
    public final /* synthetic */ BKEAPb njNibPNp;

    public VvCWING(BKEAPb bKEAPb) {
        this.njNibPNp = bKEAPb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Eu8HaRy.gA0EO(this.njNibPNp.gmzPK, new ComponentName(this.njNibPNp.gmzPK.zza(), "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
