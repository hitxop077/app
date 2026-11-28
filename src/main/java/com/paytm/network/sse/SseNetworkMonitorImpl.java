package com.paytm.network.sse;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/paytm/network/sse/SseNetworkMonitorImpl;", "Lcom/paytm/network/sse/SseNetworkMonitor;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "connectivityManager", "Landroid/net/ConnectivityManager;", "callback", "Landroid/net/ConnectivityManager$NetworkCallback;", "start", "", "onAvailable", "Lkotlin/Function0;", "onLost", "stop", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SseNetworkMonitorImpl implements SseNetworkMonitor {
    private volatile ConnectivityManager.NetworkCallback callback;
    private final ConnectivityManager connectivityManager;
    private final Context context;

    public SseNetworkMonitorImpl(Context context) {
        this.context = context;
        Object systemService = context != null ? context.getSystemService("connectivity") : null;
        this.connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
    }

    @Override // com.paytm.network.sse.SseNetworkMonitor
    public synchronized void start(final Function0<Unit> onAvailable, final Function0<Unit> onLost) {
        Intrinsics.checkNotNullParameter(onAvailable, "onAvailable");
        Intrinsics.checkNotNullParameter(onLost, "onLost");
        if (this.callback == null) {
            ConnectivityManager connectivityManager = this.connectivityManager;
            if (connectivityManager == null) {
                return;
            }
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.paytm.network.sse.SseNetworkMonitorImpl$start$cb$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    Intrinsics.checkNotNullParameter(network, "network");
                    onAvailable.invoke();
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    Intrinsics.checkNotNullParameter(network, "network");
                    onLost.invoke();
                }
            };
            this.callback = networkCallback;
            try {
                connectivityManager.registerDefaultNetworkCallback(networkCallback);
            } catch (Throwable th2) {
                this.callback = null;
                th2.getMessage();
            }
        }
    }

    @Override // com.paytm.network.sse.SseNetworkMonitor
    public synchronized void stop() {
        ConnectivityManager.NetworkCallback networkCallback = this.callback;
        if (networkCallback != null) {
            this.callback = null;
            try {
                ConnectivityManager connectivityManager = this.connectivityManager;
                if (connectivityManager != null) {
                    connectivityManager.unregisterNetworkCallback(networkCallback);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
