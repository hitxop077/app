package bcbyb2;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzbh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ND6vh implements Runnable {
    public final /* synthetic */ com.google.android.gms.internal.measurement.MkXy0K3 gmzPK;
    public final /* synthetic */ zzbh njNibPNp;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ Eu8HaRy zYD7SXW6;

    public ND6vh(Eu8HaRy eu8HaRy, zzbh zzbhVar, String str, com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3) {
        this.njNibPNp = zzbhVar;
        this.vo5p9AUA = str;
        this.gmzPK = mkXy0K3;
        this.zYD7SXW6 = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                Rdh1Vb rdh1Vb = this.zYD7SXW6.zDWsfFRp;
                if (rdh1Vb == null) {
                    this.zYD7SXW6.dUI84().gA0EO().eszJ2B0a("Discarding data. Failed to send event to service to bundle");
                    this.zYD7SXW6.oZ7qYn().jNLC3lHE(this.gmzPK, null);
                } else {
                    byte[] bArrQ621agW = rdh1Vb.q621agW(this.njNibPNp, this.vo5p9AUA);
                    this.zYD7SXW6.cn2fu();
                    this.zYD7SXW6.oZ7qYn().jNLC3lHE(this.gmzPK, bArrQ621agW);
                }
            } catch (RemoteException e10) {
                this.zYD7SXW6.dUI84().gA0EO().aXYSYCVY("Failed to send event to the service to bundle", e10);
                this.zYD7SXW6.oZ7qYn().jNLC3lHE(this.gmzPK, null);
            }
        } catch (Throwable th2) {
            this.zYD7SXW6.oZ7qYn().jNLC3lHE(this.gmzPK, null);
            throw th2;
        }
    }
}
