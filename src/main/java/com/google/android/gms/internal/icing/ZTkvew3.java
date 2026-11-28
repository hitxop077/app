package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZTkvew3 implements OhhnIqrf {
    public static final ZTkvew3 eszJ2B0a = new ZTkvew3();

    public static ZTkvew3 eszJ2B0a() {
        return eszJ2B0a;
    }

    @Override // com.google.android.gms.internal.icing.OhhnIqrf
    public final boolean aXYSYCVY(Class cls) {
        return VX4rr.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.icing.OhhnIqrf
    public final Ctz0A eLbhX59K(Class cls) {
        if (!VX4rr.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (Ctz0A) VX4rr.aXYSYCVY(cls.asSubclass(VX4rr.class)).eszJ2B0a(3, null, null);
        } catch (Exception e10) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e10);
        }
    }
}
