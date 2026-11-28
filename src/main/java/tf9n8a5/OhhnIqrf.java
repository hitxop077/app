package tf9n8a5;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class OhhnIqrf extends Lambda implements Function1 {
    public static final OhhnIqrf ihueSqAL = new OhhnIqrf();

    public OhhnIqrf() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strAXYSYCVY;
        NetworkCapabilities networkCapabilities = ((ConnectivityManager) O5Z56VT6.eLbhX59K.getValue()).getNetworkCapabilities((Network) obj);
        return (networkCapabilities == null || (strAXYSYCVY = JmXmcSi.aXYSYCVY(networkCapabilities)) == null) ? "gone" : strAXYSYCVY;
    }
}
