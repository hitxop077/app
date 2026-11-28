package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class TPlO3 {
    public static final TPlO3 eLbhX59K = new TPlO3();
    public final ConcurrentMap aXYSYCVY = new ConcurrentHashMap();
    public final FtRxP0tp eszJ2B0a = new I1KGSb0S();

    public static TPlO3 eszJ2B0a() {
        return eLbhX59K;
    }

    public KpPYc30 aXYSYCVY(Class cls, KpPYc30 kpPYc30) {
        RkdvoZ.aXYSYCVY(cls, "messageType");
        RkdvoZ.aXYSYCVY(kpPYc30, "schema");
        return (KpPYc30) this.aXYSYCVY.putIfAbsent(cls, kpPYc30);
    }

    public KpPYc30 eLbhX59K(Class cls) {
        KpPYc30 kpPYc30AXYSYCVY;
        RkdvoZ.aXYSYCVY(cls, "messageType");
        KpPYc30 kpPYc30EszJ2B0a = (KpPYc30) this.aXYSYCVY.get(cls);
        return (kpPYc30EszJ2B0a != null || (kpPYc30AXYSYCVY = aXYSYCVY(cls, (kpPYc30EszJ2B0a = this.eszJ2B0a.eszJ2B0a(cls)))) == null) ? kpPYc30EszJ2B0a : kpPYc30AXYSYCVY;
    }

    public KpPYc30 zDWsfFRp(Object obj) {
        return eLbhX59K(obj.getClass());
    }
}
