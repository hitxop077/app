package bcbyb2;

import android.os.RemoteException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UWnL2i implements Runnable {
    public final /* synthetic */ ZNtCTIY njNibPNp;
    public final /* synthetic */ Eu8HaRy vo5p9AUA;

    public UWnL2i(Eu8HaRy eu8HaRy, ZNtCTIY zNtCTIY) {
        this.njNibPNp = zNtCTIY;
        this.vo5p9AUA = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rdh1Vb rdh1Vb = this.vo5p9AUA.zDWsfFRp;
        if (rdh1Vb == null) {
            this.vo5p9AUA.dUI84().gA0EO().eszJ2B0a("Failed to send current screen to service");
            return;
        }
        try {
            ZNtCTIY zNtCTIY = this.njNibPNp;
            if (zNtCTIY == null) {
                rdh1Vb.sVizei(0L, null, null, this.vo5p9AUA.zza().getPackageName());
            } else {
                rdh1Vb.sVizei(zNtCTIY.eLbhX59K, zNtCTIY.eszJ2B0a, zNtCTIY.aXYSYCVY, this.vo5p9AUA.zza().getPackageName());
            }
            this.vo5p9AUA.cn2fu();
        } catch (RemoteException e10) {
            this.vo5p9AUA.dUI84().gA0EO().aXYSYCVY("Failed to send current screen to the service", e10);
        }
    }
}
