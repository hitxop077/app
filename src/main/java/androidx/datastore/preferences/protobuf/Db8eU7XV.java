package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Db8eU7XV {
    public static final Db8eU7XV eLbhX59K = new Db8eU7XV();
    public static boolean zDWsfFRp = false;
    public final ConcurrentMap aXYSYCVY = new ConcurrentHashMap();
    public final KpPYc30 eszJ2B0a = new I1KGSb0S();

    public static Db8eU7XV eszJ2B0a() {
        return eLbhX59K;
    }

    public D4KLUvX aXYSYCVY(Class cls, D4KLUvX d4KLUvX) {
        RkdvoZ.aXYSYCVY(cls, "messageType");
        RkdvoZ.aXYSYCVY(d4KLUvX, "schema");
        return (D4KLUvX) this.aXYSYCVY.putIfAbsent(cls, d4KLUvX);
    }

    public D4KLUvX eLbhX59K(Class cls) {
        D4KLUvX d4KLUvXAXYSYCVY;
        RkdvoZ.aXYSYCVY(cls, "messageType");
        D4KLUvX d4KLUvXEszJ2B0a = (D4KLUvX) this.aXYSYCVY.get(cls);
        return (d4KLUvXEszJ2B0a != null || (d4KLUvXAXYSYCVY = aXYSYCVY(cls, (d4KLUvXEszJ2B0a = this.eszJ2B0a.eszJ2B0a(cls)))) == null) ? d4KLUvXEszJ2B0a : d4KLUvXAXYSYCVY;
    }

    public D4KLUvX zDWsfFRp(Object obj) {
        return eLbhX59K(obj.getClass());
    }
}
