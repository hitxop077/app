package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class PI2oT3rO {
    public static final IDClkQ0 aXYSYCVY;
    public static final IDClkQ0 eszJ2B0a;

    static {
        IDClkQ0 iDClkQ0 = null;
        try {
            iDClkQ0 = (IDClkQ0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        eszJ2B0a = iDClkQ0;
        aXYSYCVY = new IDClkQ0();
    }

    public static IDClkQ0 aXYSYCVY() {
        return aXYSYCVY;
    }

    public static IDClkQ0 eszJ2B0a() {
        return eszJ2B0a;
    }
}
