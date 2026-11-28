package coil3.network;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final LNd998w eszJ2B0a(Context context) {
        Context applicationContext = context.getApplicationContext();
        ConnectivityManager connectivityManager = (ConnectivityManager) fc6oya3h.RFQ3AA8.q1ORKN(applicationContext, ConnectivityManager.class);
        if (connectivityManager == null || !coil3.network.internal.XbU7b.aXYSYCVY(applicationContext, "android.permission.ACCESS_NETWORK_STATE")) {
            return LNd998w.aXYSYCVY;
        }
        try {
            return new N1vNRFSd(connectivityManager);
        } catch (Exception unused) {
            return LNd998w.aXYSYCVY;
        }
    }
}
