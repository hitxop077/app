package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ncz6mJ implements Uax1Qkb {
    public static final PUGL0nwi vo5p9AUA = new PUGL0nwi(Ncz6mJ.class);
    public final Object njNibPNp;

    public Ncz6mJ(Object obj) {
        this.njNibPNp = obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.njNibPNp;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Uax1Qkb
    public final void qLLw0g(Runnable runnable, Executor executor) {
        LksRT6.eLbhX59K(executor, "Executor was null.");
        try {
            runnable.run();
        } catch (Exception e10) {
            vo5p9AUA.eszJ2B0a().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", "RuntimeException while executing runnable " + runnable.toString() + " with executor " + String.valueOf(executor), (Throwable) e10);
        }
    }

    public final String toString() {
        Object obj = this.njNibPNp;
        return super.toString() + "[status=SUCCESS, result=[" + obj.toString() + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.njNibPNp;
    }
}
