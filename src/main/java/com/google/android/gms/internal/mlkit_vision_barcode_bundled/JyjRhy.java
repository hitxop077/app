package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JyjRhy {
    public static final JyjRhy eLbhX59K = new JyjRhy();
    public final ConcurrentMap aXYSYCVY = new ConcurrentHashMap();
    public final EcP69 eszJ2B0a = new SvaBAkIt();

    public static JyjRhy eszJ2B0a() {
        return eLbhX59K;
    }

    public final SUkpKn2 aXYSYCVY(Class cls) {
        S104V.eLbhX59K(cls, "messageType");
        SUkpKn2 sUkpKn2 = (SUkpKn2) this.aXYSYCVY.get(cls);
        if (sUkpKn2 != null) {
            return sUkpKn2;
        }
        SUkpKn2 sUkpKn2EszJ2B0a = this.eszJ2B0a.eszJ2B0a(cls);
        S104V.eLbhX59K(cls, "messageType");
        SUkpKn2 sUkpKn3 = (SUkpKn2) this.aXYSYCVY.putIfAbsent(cls, sUkpKn2EszJ2B0a);
        return sUkpKn3 == null ? sUkpKn2EszJ2B0a : sUkpKn3;
    }
}
