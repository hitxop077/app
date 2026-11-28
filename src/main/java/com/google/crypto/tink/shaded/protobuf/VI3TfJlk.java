package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VI3TfJlk {
    public static final Class eszJ2B0a = eLbhX59K();

    public static final Gyx10a aXYSYCVY(String str) {
        Class cls = eszJ2B0a;
        if (cls == null) {
            return null;
        }
        try {
            return (Gyx10a) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Class eLbhX59K() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static Gyx10a eszJ2B0a() {
        Gyx10a gyx10aAXYSYCVY = aXYSYCVY("getEmptyRegistry");
        return gyx10aAXYSYCVY != null ? gyx10aAXYSYCVY : Gyx10a.zDWsfFRp;
    }
}
