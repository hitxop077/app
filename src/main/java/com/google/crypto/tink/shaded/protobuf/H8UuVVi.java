package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class H8UuVVi implements O0DWnU {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi();

    public static H8UuVVi eLbhX59K() {
        return eszJ2B0a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O0DWnU
    public boolean aXYSYCVY(Class cls) {
        return LksRT6.class.isAssignableFrom(cls);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O0DWnU
    public UvR31Td eszJ2B0a(Class cls) {
        if (!LksRT6.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (UvR31Td) LksRT6.n84TFkA9(cls.asSubclass(LksRT6.class)).uTIfLNK0();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }
}
