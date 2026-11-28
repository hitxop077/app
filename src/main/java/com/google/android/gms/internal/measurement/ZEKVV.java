package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZEKVV {
    public static final ZEKVV eLbhX59K = new ZEKVV();
    public final ConcurrentMap aXYSYCVY = new ConcurrentHashMap();
    public final EAJDrZif eszJ2B0a = new I4xWns();

    public static ZEKVV eszJ2B0a() {
        return eLbhX59K;
    }

    public final GJMKnq aXYSYCVY(Class cls) {
        X7A0Z9c.osx7Pl0E(cls, "messageType");
        GJMKnq gJMKnqEszJ2B0a = (GJMKnq) this.aXYSYCVY.get(cls);
        if (gJMKnqEszJ2B0a == null) {
            gJMKnqEszJ2B0a = this.eszJ2B0a.eszJ2B0a(cls);
            X7A0Z9c.osx7Pl0E(cls, "messageType");
            X7A0Z9c.osx7Pl0E(gJMKnqEszJ2B0a, "schema");
            GJMKnq gJMKnq = (GJMKnq) this.aXYSYCVY.putIfAbsent(cls, gJMKnqEszJ2B0a);
            if (gJMKnq != null) {
                return gJMKnq;
            }
        }
        return gJMKnqEszJ2B0a;
    }

    public final GJMKnq eLbhX59K(Object obj) {
        return aXYSYCVY(obj.getClass());
    }
}
