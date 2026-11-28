package com.google.android.gms.internal.common;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk extends Handler {
    public final Looper eszJ2B0a;

    public VI3TfJlk(Looper looper) {
        super(looper);
        this.eszJ2B0a = Looper.getMainLooper();
    }

    public VI3TfJlk(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.eszJ2B0a = Looper.getMainLooper();
    }
}
