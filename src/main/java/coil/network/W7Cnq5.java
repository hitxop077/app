package coil.network;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements N1vNRFSd {
    public final N1vNRFSd.MY3jR aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final ConnectivityManager eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ConnectivityManager.NetworkCallback {
        public MY3jR() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            W7Cnq5.this.eLbhX59K(network, true);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            W7Cnq5.this.eLbhX59K(network, false);
        }
    }

    public W7Cnq5(ConnectivityManager connectivityManager, N1vNRFSd.MY3jR mY3jR) {
        this.eszJ2B0a = connectivityManager;
        this.aXYSYCVY = mY3jR;
        MY3jR mY3jR2 = new MY3jR();
        this.eLbhX59K = mY3jR2;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), mY3jR2);
    }

    public final boolean aXYSYCVY(Network network) {
        NetworkCapabilities networkCapabilities = this.eszJ2B0a.getNetworkCapabilities(network);
        return networkCapabilities != null && networkCapabilities.hasCapability(12);
    }

    public final void eLbhX59K(Network network, boolean z10) {
        boolean z11 = false;
        for (Network network2 : this.eszJ2B0a.getAllNetworks()) {
            if (Intrinsics.areEqual(network2, network) ? z10 : aXYSYCVY(network2)) {
                z11 = true;
                break;
            }
        }
        this.aXYSYCVY.eszJ2B0a(z11);
    }

    @Override // coil.network.N1vNRFSd
    public boolean isOnline() {
        for (Network network : this.eszJ2B0a.getAllNetworks()) {
            if (aXYSYCVY(network)) {
                return true;
            }
        }
        return false;
    }

    @Override // coil.network.N1vNRFSd
    public void shutdown() {
        this.eszJ2B0a.unregisterNetworkCallback(this.eLbhX59K);
    }
}
