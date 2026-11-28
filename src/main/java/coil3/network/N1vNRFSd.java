package coil3.network;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements LNd998w {
    public final ConnectivityManager eLbhX59K;

    public N1vNRFSd(ConnectivityManager connectivityManager) {
        this.eLbhX59K = connectivityManager;
    }

    @Override // coil3.network.LNd998w
    public boolean isOnline() {
        NetworkCapabilities networkCapabilities = this.eLbhX59K.getNetworkCapabilities(this.eLbhX59K.getActiveNetwork());
        return networkCapabilities != null && networkCapabilities.hasCapability(12);
    }
}
