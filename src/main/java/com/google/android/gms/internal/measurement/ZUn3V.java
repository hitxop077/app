package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZUn3V implements OF8EsBO {
    public static final ZUn3V eszJ2B0a = new ZUn3V();

    public static ZUn3V eLbhX59K() {
        return eszJ2B0a;
    }

    @Override // com.google.android.gms.internal.measurement.OF8EsBO
    public final boolean aXYSYCVY(Class cls) {
        return XxnYoM8.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.OF8EsBO
    public final TBnnG9V eszJ2B0a(Class cls) {
        if (!XxnYoM8.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (TBnnG9V) XxnYoM8.q1ORKN(cls.asSubclass(XxnYoM8.class)).yxejkub(XxnYoM8.RFQ3AA8.eLbhX59K, null, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e10);
        }
    }
}
