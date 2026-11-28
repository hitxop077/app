package bcbyb2;

import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZEUDfF implements Callable {
    public final /* synthetic */ zzp njNibPNp;
    public final /* synthetic */ YTT5ppK vo5p9AUA;

    public ZEUDfF(YTT5ppK yTT5ppK, zzp zzpVar) {
        this.njNibPNp = zzpVar;
        this.vo5p9AUA = yTT5ppK;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        if (!this.vo5p9AUA.rrOpSI((String) f5zilcb.VVpVRy.uTIfLNK0(this.njNibPNp.njNibPNp)).nyeBEo() || !MoZI6DVe.rJCQt16(this.njNibPNp.gzG2nSGx).nyeBEo()) {
            this.vo5p9AUA.dUI84().ceTXybVl().eszJ2B0a("Analytics storage consent denied. Returning null app instance id");
            return null;
        }
        WNxFDvX wNxFDvXOsx7Pl0E = this.vo5p9AUA.osx7Pl0E(this.njNibPNp);
        if (wNxFDvXOsx7Pl0E != null) {
            return wNxFDvXOsx7Pl0E.uTIfLNK0();
        }
        this.vo5p9AUA.dUI84().d3penA().eszJ2B0a("App info was null when attempting to get app instance id");
        return null;
    }
}
