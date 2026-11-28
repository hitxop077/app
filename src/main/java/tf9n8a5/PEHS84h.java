package tf9n8a5;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PEHS84h extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        kotlinx.coroutines.QLaNltKD qLaNltKD = O5Z56VT6.eszJ2B0a;
        O5Z56VT6.osx7Pl0E(new Lx1jI(network));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities caps) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(caps, "caps");
        kotlinx.coroutines.QLaNltKD qLaNltKD = O5Z56VT6.eszJ2B0a;
        O5Z56VT6.osx7Pl0E(new JmDWKvbs(network, caps));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        kotlinx.coroutines.QLaNltKD qLaNltKD = O5Z56VT6.eszJ2B0a;
        O5Z56VT6.osx7Pl0E(new C0PPI(network));
    }
}
