package com.paytmbank.networkmodule.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.paytmbank.networkmodule.LzHtV;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class a extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (LzHtV.class) {
            try {
                if (LzHtV.eLbhX59K) {
                    LzHtV.eLbhX59K = false;
                } else {
                    LzHtV.aXYSYCVY++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
