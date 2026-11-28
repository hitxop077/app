package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 {
    public final Object aXYSYCVY;
    public final Object eLbhX59K;
    public final Object eszJ2B0a;

    public W7Cnq5(Object obj, Object obj2, Object obj3) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = obj2;
        this.eLbhX59K = obj3;
    }

    public final IllegalArgumentException eszJ2B0a() {
        Object obj = this.eLbhX59K;
        Object obj2 = this.aXYSYCVY;
        Object obj3 = this.eszJ2B0a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + p497q7.SFMiYa.EQUAL_TO + String.valueOf(obj2) + " and " + String.valueOf(obj3) + p497q7.SFMiYa.EQUAL_TO + String.valueOf(obj));
    }
}
