package com.paytmbank.networkmodule.api.dispatcher;

import android.os.Handler;
import android.os.Looper;
import com.paytmbank.networkmodule.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBNetworkDispatcher {
    private static Handler mHandler;

    public static void dispatchErrorResponse(Lx1jI lx1jI) {
        if (mHandler == null) {
            mHandler = new Handler(Looper.getMainLooper());
        }
    }

    public static void dispatchSuccessResponse(Runnable runnable) {
        if (mHandler == null) {
            mHandler = new Handler(Looper.getMainLooper());
        }
        if (runnable != null) {
            mHandler.post(runnable);
        }
    }

    public static void initResponseDispatcher() {
        mHandler = new Handler(Looper.getMainLooper());
    }

    public static void performCleanup() {
        mHandler = null;
    }
}
