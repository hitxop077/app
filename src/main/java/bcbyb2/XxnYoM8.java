package bcbyb2;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XxnYoM8 implements Runnable {
    public final /* synthetic */ Eu8HaRy gmzPK;
    public final /* synthetic */ AtomicReference njNibPNp;
    public final /* synthetic */ zzp vo5p9AUA;

    public XxnYoM8(Eu8HaRy eu8HaRy, AtomicReference atomicReference, zzp zzpVar) {
        this.njNibPNp = atomicReference;
        this.vo5p9AUA = zzpVar;
        this.gmzPK = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.njNibPNp) {
            try {
                try {
                    if (!this.gmzPK.osx7Pl0E().f4bPf().nyeBEo()) {
                        this.gmzPK.dUI84().f4bPf().eszJ2B0a("Analytics storage consent denied; will not get app instance id");
                        this.gmzPK.mTWLV().pjLCAo(null);
                        this.gmzPK.osx7Pl0E().rjljd6i.aXYSYCVY(null);
                        this.njNibPNp.set(null);
                        this.njNibPNp.notify();
                        return;
                    }
                    Rdh1Vb rdh1Vb = this.gmzPK.zDWsfFRp;
                    if (rdh1Vb == null) {
                        this.gmzPK.dUI84().gA0EO().eszJ2B0a("Failed to get app instance id");
                        this.njNibPNp.notify();
                        return;
                    }
                    f5zilcb.VVpVRy.uTIfLNK0(this.vo5p9AUA);
                    this.njNibPNp.set(rdh1Vb.kHUok5hr(this.vo5p9AUA));
                    String str = (String) this.njNibPNp.get();
                    if (str != null) {
                        this.gmzPK.mTWLV().pjLCAo(str);
                        this.gmzPK.osx7Pl0E().rjljd6i.aXYSYCVY(str);
                    }
                    this.gmzPK.cn2fu();
                    this.njNibPNp.notify();
                } catch (RemoteException e10) {
                    this.gmzPK.dUI84().gA0EO().aXYSYCVY("Failed to get app instance id", e10);
                    this.njNibPNp.notify();
                }
            } catch (Throwable th2) {
                this.njNibPNp.notify();
                throw th2;
            }
        }
    }
}
