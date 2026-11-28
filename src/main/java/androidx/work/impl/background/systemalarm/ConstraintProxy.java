package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.H8UuVVi;
import androidx.work.LksRT6;
import androidx.work.N1vNRFSd;
import java.util.Iterator;
import java.util.List;
import weea2.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ConstraintProxy extends BroadcastReceiver {
    public static final String eszJ2B0a = H8UuVVi.rjljd6i("ConstraintProxy");

    /* JADX INFO: compiled from: Obfuscated */
    public static class BatteryChargingProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class BatteryNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class NetworkStateProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class StorageNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    public static void eszJ2B0a(Context context, List list) {
        Iterator it2 = list.iterator();
        boolean zOZ7qYn = false;
        boolean zRjljd6i = false;
        boolean zQLLw0g = false;
        boolean z10 = false;
        while (it2.hasNext()) {
            N1vNRFSd n1vNRFSd = ((JmXmcSi) it2.next()).zPJpxWz;
            zOZ7qYn |= n1vNRFSd.oZ7qYn();
            zRjljd6i |= n1vNRFSd.rjljd6i();
            zQLLw0g |= n1vNRFSd.qLLw0g();
            z10 |= n1vNRFSd.osx7Pl0E() != LksRT6.NOT_REQUIRED;
            if (zOZ7qYn && zRjljd6i && zQLLw0g && z10) {
                break;
            }
        }
        context.sendBroadcast(ConstraintProxyUpdateReceiver.eszJ2B0a(context, zOZ7qYn, zRjljd6i, zQLLw0g, z10));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        H8UuVVi.ivfTYNl().eszJ2B0a(eszJ2B0a, "onReceive : " + intent);
        context.startService(MY3jR.aXYSYCVY(context));
    }
}
