package N5;

import android.content.ContextWrapper;
import android.telephony.TelephonyManager;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class GU39Hcg {
    public static LNd998w eszJ2B0a;

    public static void aXYSYCVY(TelephonyManager telephonyManager) {
        LNd998w lNd998w = eszJ2B0a;
        if (lNd998w != null && telephonyManager != null) {
            try {
                telephonyManager.unregisterTelephonyCallback(lNd998w);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        eszJ2B0a = null;
    }

    public static void eszJ2B0a(ContextWrapper context, TelephonyManager telephonyManager, Lx1jI handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        LNd998w lNd998w = eszJ2B0a;
        if (lNd998w != null && telephonyManager != null) {
            try {
                telephonyManager.unregisterTelephonyCallback(lNd998w);
                Unit unit = Unit.INSTANCE;
            } catch (Exception e10) {
                e10.getMessage();
                Unit unit2 = Unit.INSTANCE;
            }
        }
        LNd998w lNd998w2 = new LNd998w(handler);
        eszJ2B0a = lNd998w2;
        if (telephonyManager != null) {
            try {
                telephonyManager.registerTelephonyCallback(context.getMainExecutor(), lNd998w2);
            } catch (SecurityException e11) {
                String str = "SecurityException while registering TelephonyCallback: " + e11.getMessage();
                eszJ2B0a = null;
                handler.eLbhX59K(str);
                return;
            } catch (Exception e12) {
                String str2 = "Error while registering TelephonyCallback: " + e12.getMessage();
                eszJ2B0a = null;
                handler.eLbhX59K(str2);
                return;
            }
        }
        handler.eszJ2B0a();
    }
}
