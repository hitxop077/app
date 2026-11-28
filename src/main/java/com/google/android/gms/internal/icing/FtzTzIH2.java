package com.google.android.gms.internal.icing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FtzTzIH2 {
    public static final FtzTzIH2 eLbhX59K = new FtzTzIH2();
    public final ConcurrentMap aXYSYCVY = new ConcurrentHashMap();
    public final EfnyevO eszJ2B0a = new BcXKTU();

    public static FtzTzIH2 eszJ2B0a() {
        return eLbhX59K;
    }

    public final GJpNs6 aXYSYCVY(Class cls) {
        TPlO3.aXYSYCVY(cls, "messageType");
        GJpNs6 gJpNs6 = (GJpNs6) this.aXYSYCVY.get(cls);
        if (gJpNs6 != null) {
            return gJpNs6;
        }
        GJpNs6 gJpNs6EszJ2B0a = this.eszJ2B0a.eszJ2B0a(cls);
        TPlO3.aXYSYCVY(cls, "messageType");
        TPlO3.aXYSYCVY(gJpNs6EszJ2B0a, "schema");
        GJpNs6 gJpNs7 = (GJpNs6) this.aXYSYCVY.putIfAbsent(cls, gJpNs6EszJ2B0a);
        return gJpNs7 == null ? gJpNs6EszJ2B0a : gJpNs7;
    }
}
