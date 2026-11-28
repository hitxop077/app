package com.paytm.network;

import com.android.volley.Cache;
import com.android.volley.Network;
import com.android.volley.RequestQueue;
import com.android.volley.ResponseDelivery;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NetworkRequestQueue extends RequestQueue {
    private boolean shouldStart;

    public NetworkRequestQueue(Cache cache, Network network, int i10, ResponseDelivery responseDelivery) {
        super(cache, network, i10, responseDelivery);
    }

    private boolean isStarted() {
        return this.shouldStart;
    }

    public void setStarted(boolean z10) {
        this.shouldStart = z10;
    }

    @Override // com.android.volley.RequestQueue
    public void start() {
        if (isStarted()) {
            return;
        }
        super.start();
    }

    public NetworkRequestQueue(Cache cache, Network network, int i10) {
        super(cache, network, i10);
    }

    public NetworkRequestQueue(Cache cache, Network network) {
        super(cache, network);
    }

    @Override // com.android.volley.RequestQueue
    public void stop() {
    }
}
