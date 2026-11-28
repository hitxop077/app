package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.SystemClock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Gyx10a {
    public static final PGzD6265 eszJ2B0a;

    static {
        PGzD6265 vI3TfJlk;
        try {
            SystemClock.elapsedRealtimeNanos();
            vI3TfJlk = new U080F();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            vI3TfJlk = new VI3TfJlk();
        }
        eszJ2B0a = vI3TfJlk;
    }

    public static PGzD6265 eszJ2B0a() {
        return eszJ2B0a;
    }
}
