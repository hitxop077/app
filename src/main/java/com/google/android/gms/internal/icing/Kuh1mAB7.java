package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Kuh1mAB7 {
    public static final BgOcqi aXYSYCVY;
    public static final BgOcqi eszJ2B0a = new FsJiNjAN();

    static {
        BgOcqi bgOcqi = null;
        try {
            bgOcqi = (BgOcqi) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        aXYSYCVY = bgOcqi;
    }

    public static BgOcqi aXYSYCVY() {
        BgOcqi bgOcqi = aXYSYCVY;
        if (bgOcqi != null) {
            return bgOcqi;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    public static BgOcqi eszJ2B0a() {
        return eszJ2B0a;
    }
}
