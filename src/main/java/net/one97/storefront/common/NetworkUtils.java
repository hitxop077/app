package net.one97.storefront.common;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NetworkUtils {
    private NetworkUtils() {
    }

    public static ConnectivityManager getNetworkCallback(final Context context) {
        if (context == null) {
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        connectivityManager.registerDefaultNetworkCallback(new ConnectivityManager.NetworkCallback() { // from class: net.one97.storefront.common.NetworkUtils.1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                super.onAvailable(network);
                toString();
                Intent intent = new Intent();
                intent.setAction("android.net.conn.CONNECTIVITY_CHANGE");
                intent.putExtra(SFConstants.IS_NETWORK_AVAILABLE, true);
                aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                super.onLost(network);
                toString();
                Intent intent = new Intent();
                intent.setAction("android.net.conn.CONNECTIVITY_CHANGE");
                intent.putExtra(SFConstants.IS_NETWORK_AVAILABLE, false);
                aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
            }
        });
        return connectivityManager;
    }

    public static boolean isNetworkAvailable(Context context) {
        if (context == null) {
            return false;
        }
        return p497q7.LNd998w.dhljW(context);
    }
}
