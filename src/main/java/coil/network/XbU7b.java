package coil.network;

import android.content.Context;
import android.net.ConnectivityManager;
import coil.util.GU39Hcg;
import coil.util.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final N1vNRFSd eszJ2B0a(Context context, N1vNRFSd.MY3jR mY3jR, O5Z56VT6 o5z56vt6) {
        ConnectivityManager connectivityManager = (ConnectivityManager) fc6oya3h.RFQ3AA8.q1ORKN(context, ConnectivityManager.class);
        if (connectivityManager == null || !coil.util.LNd998w.ivfTYNl(context, "android.permission.ACCESS_NETWORK_STATE")) {
            if (o5z56vt6 != null && o5z56vt6.aXYSYCVY() <= 5) {
                o5z56vt6.eszJ2B0a("NetworkObserver", 5, "Unable to register network observer.", null);
            }
            return new RFQ3AA8();
        }
        try {
            return new W7Cnq5(connectivityManager, mY3jR);
        } catch (Exception e10) {
            if (o5z56vt6 != null) {
                GU39Hcg.eszJ2B0a(o5z56vt6, "NetworkObserver", new RuntimeException("Failed to register network observer.", e10));
            }
            return new RFQ3AA8();
        }
    }
}
