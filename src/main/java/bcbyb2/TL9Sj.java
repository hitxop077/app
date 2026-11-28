package bcbyb2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class TL9Sj implements ServiceConnection {
    public final String njNibPNp;
    public final /* synthetic */ Qx6rZux1 vo5p9AUA;

    public TL9Sj(Qx6rZux1 qx6rZux1, String str) {
        this.vo5p9AUA = qx6rZux1;
        this.njNibPNp = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.vo5p9AUA.eszJ2B0a.dUI84().d3penA().eszJ2B0a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.B7egvu b7egvuOuycaSm = com.google.android.gms.internal.measurement.DrXCNOo9.ouycaSm(iBinder);
            if (b7egvuOuycaSm == null) {
                this.vo5p9AUA.eszJ2B0a.dUI84().d3penA().eszJ2B0a("Install Referrer Service implementation was not found");
            } else {
                this.vo5p9AUA.eszJ2B0a.dUI84().ceTXybVl().eszJ2B0a("Install Referrer Service connected");
                this.vo5p9AUA.eszJ2B0a.qLLw0g().nyeBEo(new RVm1H(this, b7egvuOuycaSm, this));
            }
        } catch (RuntimeException e10) {
            this.vo5p9AUA.eszJ2B0a.dUI84().d3penA().aXYSYCVY("Exception occurred while calling Install Referrer API", e10);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.vo5p9AUA.eszJ2B0a.dUI84().ceTXybVl().eszJ2B0a("Install Referrer Service disconnected");
    }
}
