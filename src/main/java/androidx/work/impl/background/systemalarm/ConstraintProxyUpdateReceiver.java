package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.H8UuVVi;
import androidx.work.impl.ZQB7k;
import androidx.work.impl.utils.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    public static final String eszJ2B0a = H8UuVVi.rjljd6i("ConstrntProxyUpdtRecvr");

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ BroadcastReceiver.PendingResult gmzPK;
        public final /* synthetic */ Intent njNibPNp;
        public final /* synthetic */ Context vo5p9AUA;

        public MY3jR(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.njNibPNp = intent;
            this.vo5p9AUA = context;
            this.gmzPK = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.njNibPNp.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.njNibPNp.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.njNibPNp.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.njNibPNp.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                H8UuVVi.ivfTYNl().eszJ2B0a(ConstraintProxyUpdateReceiver.eszJ2B0a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                AliKj1I.eLbhX59K(this.vo5p9AUA, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                AliKj1I.eLbhX59K(this.vo5p9AUA, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                AliKj1I.eLbhX59K(this.vo5p9AUA, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                AliKj1I.eLbhX59K(this.vo5p9AUA, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.gmzPK.finish();
            }
        }
    }

    public static Intent eszJ2B0a(Context context, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z11).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z12).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z13);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            ZQB7k.eImdmIyv(context).gA0EO().aXYSYCVY(new MY3jR(intent, context, goAsync()));
            return;
        }
        H8UuVVi.ivfTYNl().eszJ2B0a(eszJ2B0a, "Ignoring unknown action " + action);
    }
}
