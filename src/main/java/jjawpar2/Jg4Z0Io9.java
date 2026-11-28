package jjawpar2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Jg4Z0Io9 {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BroadcastReceiver {
        public final /* synthetic */ IntentSender eszJ2B0a;

        public MY3jR(IntentSender intentSender) {
            this.eszJ2B0a = intentSender;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                this.eszJ2B0a.sendIntent(context, 0, null, null, null);
            } catch (IntentSender.SendIntentException unused) {
            }
        }
    }

    public static boolean aXYSYCVY(Context context, Gyx10a gyx10a, IntentSender intentSender) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 32 && gyx10a.eLbhX59K(1)) {
            return false;
        }
        if (i10 >= 26) {
            return O5Z56VT6.eszJ2B0a(context.getSystemService(NUIvmoc.eszJ2B0a())).requestPinShortcut(gyx10a.zDWsfFRp(), intentSender);
        }
        if (!eszJ2B0a(context)) {
            return false;
        }
        Intent intentEszJ2B0a = gyx10a.eszJ2B0a(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"));
        if (intentSender == null) {
            context.sendBroadcast(intentEszJ2B0a);
            return true;
        }
        context.sendOrderedBroadcast(intentEszJ2B0a, null, new MY3jR(intentSender), null, -1, null, null);
        return true;
    }

    public static boolean eszJ2B0a(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return O5Z56VT6.eszJ2B0a(context.getSystemService(NUIvmoc.eszJ2B0a())).isRequestPinShortcutSupported();
        }
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "com.android.launcher.permission.INSTALL_SHORTCUT") != 0) {
            return false;
        }
        Iterator<ResolveInfo> it2 = context.getPackageManager().queryBroadcastReceivers(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"), 0).iterator();
        while (it2.hasNext()) {
            String str = it2.next().activityInfo.permission;
            if (TextUtils.isEmpty(str) || "com.android.launcher.permission.INSTALL_SHORTCUT".equals(str)) {
                return true;
            }
        }
        return false;
    }
}
