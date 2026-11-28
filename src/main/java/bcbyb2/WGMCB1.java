package bcbyb2;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class WGMCB1 implements Runnable {
    public final /* synthetic */ Bundle gmzPK;
    public final /* synthetic */ AtomicReference njNibPNp;
    public final /* synthetic */ zzp vo5p9AUA;
    public final /* synthetic */ Eu8HaRy zYD7SXW6;

    public WGMCB1(Eu8HaRy eu8HaRy, AtomicReference atomicReference, zzp zzpVar, Bundle bundle) {
        this.njNibPNp = atomicReference;
        this.vo5p9AUA = zzpVar;
        this.gmzPK = bundle;
        this.zYD7SXW6 = eu8HaRy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.njNibPNp) {
            try {
                try {
                    Rdh1Vb rdh1Vb = this.zYD7SXW6.zDWsfFRp;
                    if (rdh1Vb == null) {
                        this.zYD7SXW6.dUI84().gA0EO().eszJ2B0a("Failed to get trigger URIs; not connected to service");
                        this.njNibPNp.notify();
                    } else {
                        f5zilcb.VVpVRy.uTIfLNK0(this.vo5p9AUA);
                        this.njNibPNp.set(rdh1Vb.m7KrVcu(this.vo5p9AUA, this.gmzPK));
                        this.zYD7SXW6.cn2fu();
                        this.njNibPNp.notify();
                    }
                } catch (RemoteException e10) {
                    this.zYD7SXW6.dUI84().gA0EO().aXYSYCVY("Failed to get trigger URIs; remote exception", e10);
                    this.njNibPNp.notify();
                }
            } catch (Throwable th2) {
                this.njNibPNp.notify();
                throw th2;
            }
        }
    }
}
