package N5;

import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class O5Z56VT6 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ ContextWrapper eszJ2B0a;

    public O5Z56VT6(ContextWrapper contextWrapper) {
        this.eszJ2B0a = contextWrapper;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        LinkedHashMap linkedHashMap = AXWzg4r.eszJ2B0a;
        AXWzg4r.zDWsfFRp(networkCapabilities, this.eszJ2B0a, true);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        ConnectivityManager connectivityManager;
        NetworkCapabilities networkCapabilities;
        Intrinsics.checkNotNullParameter(network, "network");
        super.onLost(network);
        ConnectivityManager connectivityManager2 = AXWzg4r.aXYSYCVY;
        Network activeNetwork = connectivityManager2 != null ? connectivityManager2.getActiveNetwork() : null;
        AXWzg4r.ivfTYNl((activeNetwork == null || (connectivityManager = AXWzg4r.aXYSYCVY) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) ? null : Boolean.valueOf(networkCapabilities.hasTransport(4)), null, null);
    }
}
