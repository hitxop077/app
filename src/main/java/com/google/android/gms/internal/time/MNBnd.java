package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MNBnd extends Exception {
    public MNBnd(Throwable th2, ArqY6z arqY6z, StackTraceElement[] stackTraceElementArr) {
        super(arqY6z.toString(), th2);
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
