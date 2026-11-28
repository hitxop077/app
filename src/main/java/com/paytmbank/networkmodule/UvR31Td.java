package com.paytmbank.networkmodule;

import com.android.volley.Cache;
import com.android.volley.RequestQueue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class UvR31Td extends RequestQueue {
    public boolean eszJ2B0a;

    public UvR31Td(Cache cache, O0DWnU o0DWnU, int i10) {
        super(cache, o0DWnU, i10);
    }

    @Override // com.android.volley.RequestQueue
    public final void start() {
        if (this.eszJ2B0a) {
            return;
        }
        super.start();
    }

    @Override // com.android.volley.RequestQueue
    public final void stop() {
    }
}
