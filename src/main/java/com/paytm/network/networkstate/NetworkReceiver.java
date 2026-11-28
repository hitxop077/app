package com.paytm.network.networkstate;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.lifecycle.AfGFIA;
import com.paytm.network.NetworkState;
import com.paytm.network.speed.InternetSpeed11;
import com.paytm.network.utils.NetworkStateUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/paytm/network/networkstate/NetworkReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", RkpDetection.RKP_TAG, "", "onReceive", "", "context", "Landroid/content/Context;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkReceiver extends BroadcastReceiver {
    private final String TAG = "NetworkState : NetworkReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        NetworkInfo activeNetworkInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        try {
            activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        } catch (SecurityException unused) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo != null) {
            AfGFIA network_state = InternetSpeed11.INSTANCE.getNETWORK_STATE();
            NetworkState networkState = NetworkState.UNDEFINED;
            network_state.postValue(networkState);
            NetworkStateUtils.INSTANCE.setAppNetworkStateAndNotify$networkmodule_release(networkState);
            return;
        }
        AfGFIA network_state2 = InternetSpeed11.INSTANCE.getNETWORK_STATE();
        NetworkState networkState2 = NetworkState.NO_INTERNET;
        network_state2.postValue(networkState2);
        NetworkStateUtils.INSTANCE.setAppNetworkStateAndNotify$networkmodule_release(networkState2);
    }
}
