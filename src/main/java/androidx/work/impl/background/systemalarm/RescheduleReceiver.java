package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.H8UuVVi;
import androidx.work.impl.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String eszJ2B0a = H8UuVVi.rjljd6i("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        H8UuVVi.ivfTYNl().eszJ2B0a(eszJ2B0a, "Received intent " + intent);
        try {
            ZQB7k.eImdmIyv(context).egsKh(goAsync());
        } catch (IllegalStateException e10) {
            H8UuVVi.ivfTYNl().zDWsfFRp(eszJ2B0a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
        }
    }
}
