package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AXWzg4r {
    public static final NUIvmoc eszJ2B0a = new O5Z56VT6();
    public static final NUIvmoc aXYSYCVY = eLbhX59K();

    public static NUIvmoc aXYSYCVY() {
        return eszJ2B0a;
    }

    public static NUIvmoc eLbhX59K() {
        try {
            return (NUIvmoc) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static NUIvmoc eszJ2B0a() {
        NUIvmoc nUIvmoc = aXYSYCVY;
        if (nUIvmoc != null) {
            return nUIvmoc;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
