package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FOuNY implements AWBQ0Hz {
    public static final FOuNY eszJ2B0a = new FOuNY();

    public static FOuNY eszJ2B0a() {
        return eszJ2B0a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AWBQ0Hz
    public final A1EmNsWL aXYSYCVY(Class cls) {
        if (!MkXy0K3.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (A1EmNsWL) MkXy0K3.qLLw0g(cls.asSubclass(MkXy0K3.class)).z3luKc(3, null, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AWBQ0Hz
    public final boolean eLbhX59K(Class cls) {
        return MkXy0K3.class.isAssignableFrom(cls);
    }
}
