package bcbyb2;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RImouE implements Runnable {
    public final /* synthetic */ Eu8HaRy gmzPK;
    public final /* synthetic */ zzp njNibPNp;
    public final /* synthetic */ com.google.android.gms.internal.measurement.MkXy0K3 vo5p9AUA;

    public RImouE(Eu8HaRy eu8HaRy, zzp zzpVar, com.google.android.gms.internal.measurement.MkXy0K3 mkXy0K3) {
        this.njNibPNp = zzpVar;
        this.vo5p9AUA = mkXy0K3;
        this.gmzPK = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                if (!this.gmzPK.osx7Pl0E().f4bPf().nyeBEo()) {
                    this.gmzPK.dUI84().f4bPf().eszJ2B0a("Analytics storage consent denied; will not get app instance id");
                    this.gmzPK.mTWLV().pjLCAo(null);
                    this.gmzPK.osx7Pl0E().rjljd6i.aXYSYCVY(null);
                    this.gmzPK.oZ7qYn().yiLiUsMh(this.vo5p9AUA, null);
                    return;
                }
                Rdh1Vb rdh1Vb = this.gmzPK.zDWsfFRp;
                if (rdh1Vb == null) {
                    this.gmzPK.dUI84().gA0EO().eszJ2B0a("Failed to get app instance id");
                    this.gmzPK.oZ7qYn().yiLiUsMh(this.vo5p9AUA, null);
                    return;
                }
                f5zilcb.VVpVRy.uTIfLNK0(this.njNibPNp);
                String strKHUok5hr = rdh1Vb.kHUok5hr(this.njNibPNp);
                if (strKHUok5hr != null) {
                    this.gmzPK.mTWLV().pjLCAo(strKHUok5hr);
                    this.gmzPK.osx7Pl0E().rjljd6i.aXYSYCVY(strKHUok5hr);
                }
                this.gmzPK.cn2fu();
                this.gmzPK.oZ7qYn().yiLiUsMh(this.vo5p9AUA, strKHUok5hr);
            } catch (RemoteException e10) {
                this.gmzPK.dUI84().gA0EO().aXYSYCVY("Failed to get app instance id", e10);
                this.gmzPK.oZ7qYn().yiLiUsMh(this.vo5p9AUA, null);
            }
        } catch (Throwable th2) {
            this.gmzPK.oZ7qYn().yiLiUsMh(this.vo5p9AUA, null);
            throw th2;
        }
    }
}
