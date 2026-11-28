package com.google.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XR9Xco implements CWlPQz9u {
    public static final XR9Xco eszJ2B0a = new XR9Xco();

    public static XR9Xco eLbhX59K() {
        return eszJ2B0a;
    }

    @Override // com.google.protobuf.CWlPQz9u
    public boolean aXYSYCVY(Class cls) {
        return H8UuVVi.class.isAssignableFrom(cls);
    }

    @Override // com.google.protobuf.CWlPQz9u
    public YcaGN eszJ2B0a(Class cls) {
        if (!H8UuVVi.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (YcaGN) H8UuVVi.wtGiK9b(cls.asSubclass(H8UuVVi.class)).rJCQt16();
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }
}
