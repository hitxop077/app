package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class HjFhl {
    public static OSWQdga eszJ2B0a;

    public static synchronized void aXYSYCVY(OSWQdga oSWQdga) {
        if (eszJ2B0a != null) {
            throw new IllegalStateException("init() already called");
        }
        eszJ2B0a = oSWQdga;
    }

    public static synchronized OSWQdga eszJ2B0a() {
        try {
            if (eszJ2B0a == null) {
                aXYSYCVY(new W4ATocO());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }
}
