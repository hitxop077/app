package v1rhqhyl;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.work.H8UuVVi;
import androidx.work.impl.utils.NUIvmoc;
import androidx.work.impl.utils.O5Z56VT6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {
    public static final String eszJ2B0a;

    static {
        String strRjljd6i = H8UuVVi.rjljd6i("NetworkStateTracker");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"NetworkStateTracker\")");
        eszJ2B0a = strRjljd6i;
    }

    public static final androidx.work.impl.constraints.N1vNRFSd eLbhX59K(ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z10 = false;
        boolean z11 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zIvfTYNl = ivfTYNl(connectivityManager);
        boolean zEszJ2B0a = mn8uqm.MY3jR.eszJ2B0a(connectivityManager);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z10 = true;
        }
        return new androidx.work.impl.constraints.N1vNRFSd(z11, zIvfTYNl, zEszJ2B0a, z10);
    }

    public static final W7Cnq5 eszJ2B0a(Context context, k5en3m.AAnYcst taskExecutor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        return new HicDZW(context, taskExecutor);
    }

    public static final boolean ivfTYNl(ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        try {
            NetworkCapabilities networkCapabilitiesEszJ2B0a = NUIvmoc.eszJ2B0a(connectivityManager, O5Z56VT6.eszJ2B0a(connectivityManager));
            if (networkCapabilitiesEszJ2B0a != null) {
                return NUIvmoc.aXYSYCVY(networkCapabilitiesEszJ2B0a, 16);
            }
            return false;
        } catch (SecurityException e10) {
            H8UuVVi.ivfTYNl().zDWsfFRp(eszJ2B0a, "Unable to validate active network", e10);
            return false;
        }
    }

    public static final androidx.work.impl.constraints.N1vNRFSd zDWsfFRp(NetworkCapabilities networkCapabilities) {
        Intrinsics.checkNotNullParameter(networkCapabilities, "<this>");
        return new androidx.work.impl.constraints.N1vNRFSd(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18));
    }
}
