package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class FjjWA4N {
    public static final Wg91SLQ aXYSYCVY;
    public static final Wg91SLQ eszJ2B0a;

    static {
        Wg91SLQ wg91SLQ = null;
        try {
            wg91SLQ = (Wg91SLQ) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        eszJ2B0a = wg91SLQ;
        aXYSYCVY = new Wg91SLQ();
    }

    public static Wg91SLQ aXYSYCVY() {
        return aXYSYCVY;
    }

    public static Wg91SLQ eszJ2B0a() {
        return eszJ2B0a;
    }
}
