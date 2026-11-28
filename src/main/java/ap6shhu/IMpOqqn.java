package ap6shhu;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn {
    public static IMpOqqn ivfTYNl;
    public final ScheduledExecutorService aXYSYCVY;
    public final Context eszJ2B0a;
    public JmXmcSi eLbhX59K = new JmXmcSi(this, null);
    public int zDWsfFRp = 1;

    public IMpOqqn(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.aXYSYCVY = scheduledExecutorService;
        this.eszJ2B0a = context.getApplicationContext();
    }

    public static synchronized IMpOqqn aXYSYCVY(Context context) {
        try {
            if (ivfTYNl == null) {
                scaupg1.N1vNRFSd.eszJ2B0a();
                ivfTYNl = new IMpOqqn(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new bmb3rm89.AAnYcst("MessengerIpcClient"))));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return ivfTYNl;
    }

    public final synchronized Task dUI84(H8UuVVi h8UuVVi) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Queueing ".concat(h8UuVVi.toString());
            }
            if (!this.eLbhX59K.dUI84(h8UuVVi)) {
                JmXmcSi jmXmcSi = new JmXmcSi(this, null);
                this.eLbhX59K = jmXmcSi;
                jmXmcSi.dUI84(h8UuVVi);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return h8UuVVi.aXYSYCVY.eszJ2B0a();
    }

    public final Task eLbhX59K(int i10, Bundle bundle) {
        return dUI84(new XR9Xco(osx7Pl0E(), i10, bundle));
    }

    public final synchronized int osx7Pl0E() {
        int i10;
        i10 = this.zDWsfFRp;
        this.zDWsfFRp = i10 + 1;
        return i10;
    }

    public final Task zDWsfFRp(int i10, Bundle bundle) {
        return dUI84(new RkdvoZ(osx7Pl0E(), i10, bundle));
    }
}
