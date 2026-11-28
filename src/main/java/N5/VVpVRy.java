package N5;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.provider.Settings;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VVpVRy {
    public static O5.LNd998w aXYSYCVY;
    public static Boolean eLbhX59K;
    public static final LinkedHashSet eszJ2B0a = new LinkedHashSet();
    public static Boolean zDWsfFRp;

    public static void aXYSYCVY(ContextWrapper context) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashSet<O5.LNd998w> linkedHashSet = eszJ2B0a;
        if (linkedHashSet.size() > 0 || aXYSYCVY != null) {
            boolean zELbhX59K = eLbhX59K(context);
            boolean zIvfTYNl = ivfTYNl(context);
            Boolean bool2 = eLbhX59K;
            if (bool2 == null || !Intrinsics.areEqual(bool2, Boolean.valueOf(zELbhX59K)) || (bool = zDWsfFRp) == null || !Intrinsics.areEqual(bool, Boolean.valueOf(zIvfTYNl))) {
                O5.LNd998w lNd998w = aXYSYCVY;
                if (lNd998w != null) {
                    lNd998w.eszJ2B0a(zELbhX59K);
                }
                O5.LNd998w lNd998w2 = aXYSYCVY;
                if (lNd998w2 != null) {
                    lNd998w2.aXYSYCVY(zIvfTYNl);
                }
            }
            eLbhX59K = Boolean.valueOf(zELbhX59K);
            zDWsfFRp = Boolean.valueOf(zIvfTYNl);
            for (O5.LNd998w lNd998w3 : linkedHashSet) {
                lNd998w3.eszJ2B0a(zELbhX59K);
                lNd998w3.aXYSYCVY(zIvfTYNl);
            }
        }
    }

    public static boolean eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z10 = Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0;
        if (z10) {
            p585t5.AAnYcst.nyeBEo(p585t5.AAnYcst.eszJ2B0a, "settingsManipulation", "developerOptions", null, 4, null);
        }
        return z10;
    }

    public static void eszJ2B0a(O5.LNd998w listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        aXYSYCVY = listener;
    }

    public static boolean ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z10 = Settings.Global.getInt(context.getContentResolver(), "adb_enabled", 0) != 0;
        boolean z11 = Build.VERSION.SDK_INT >= 30 && Settings.Global.getInt(context.getContentResolver(), "adb_wifi_enabled", 0) != 0;
        if (z10) {
            p585t5.AAnYcst.nyeBEo(p585t5.AAnYcst.eszJ2B0a, "settingsManipulation", "usbDebugging", null, 4, null);
        }
        if (z11) {
            p585t5.AAnYcst.nyeBEo(p585t5.AAnYcst.eszJ2B0a, "settingsManipulation", "wirelessDebugging", null, 4, null);
        }
        return z10 || z11;
    }

    public static void osx7Pl0E(O5.LNd998w listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LinkedHashSet linkedHashSet = eszJ2B0a;
        linkedHashSet.remove(listener);
        if (linkedHashSet.size() > 0 || aXYSYCVY != null) {
            return;
        }
        eLbhX59K = null;
        zDWsfFRp = null;
    }

    public static void zDWsfFRp(O5.LNd998w listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        eszJ2B0a.add(listener);
    }
}
