package androidx.collection;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class H8UuVVi {
    public final z4fg5.RFQ3AA8 aXYSYCVY;
    public int dUI84;
    public final z4fg5.AAnYcst eLbhX59K;
    public int eszJ2B0a;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int rjljd6i;
    public int zDWsfFRp;

    public H8UuVVi(int i10) {
        this.eszJ2B0a = i10;
        if (!(i10 > 0)) {
            z4fg5.LNd998w.eszJ2B0a("maxSize <= 0");
        }
        this.aXYSYCVY = new z4fg5.RFQ3AA8(0, 0.75f);
        this.eLbhX59K = new z4fg5.AAnYcst();
    }

    public void aXYSYCVY(boolean z10, Object key, Object oldValue, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
    }

    public final Object dUI84(Object key) {
        Object objIvfTYNl;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.eLbhX59K) {
            try {
                objIvfTYNl = this.aXYSYCVY.ivfTYNl(key);
                if (objIvfTYNl != null) {
                    this.zDWsfFRp -= oZ7qYn(key, objIvfTYNl);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (objIvfTYNl != null) {
            aXYSYCVY(false, key, objIvfTYNl, null);
        }
        return objIvfTYNl;
    }

    public final void eLbhX59K() {
        q1ORKN(-1);
    }

    public Object eszJ2B0a(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public final int ivfTYNl() {
        int i10;
        synchronized (this.eLbhX59K) {
            i10 = this.eszJ2B0a;
        }
        return i10;
    }

    public final int oZ7qYn(Object obj, Object obj2) {
        int iZPJpxWz = zPJpxWz(obj, obj2);
        if (!(iZPJpxWz >= 0)) {
            z4fg5.LNd998w.aXYSYCVY("Negative size: " + obj + '=' + obj2);
        }
        return iZPJpxWz;
    }

    public final Object osx7Pl0E(Object key, Object value) {
        Object objZDWsfFRp;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.eLbhX59K) {
            try {
                this.ivfTYNl++;
                this.zDWsfFRp += oZ7qYn(key, value);
                objZDWsfFRp = this.aXYSYCVY.zDWsfFRp(key, value);
                if (objZDWsfFRp != null) {
                    this.zDWsfFRp -= oZ7qYn(key, objZDWsfFRp);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (objZDWsfFRp != null) {
            aXYSYCVY(false, key, objZDWsfFRp, value);
        }
        q1ORKN(this.eszJ2B0a);
        return objZDWsfFRp;
    }

    public void q1ORKN(int i10) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.eLbhX59K) {
                try {
                    if (!(this.zDWsfFRp >= 0 && (!this.aXYSYCVY.eLbhX59K() || this.zDWsfFRp == 0))) {
                        z4fg5.LNd998w.aXYSYCVY("LruCache.sizeOf() is reporting inconsistent results!");
                    }
                    if (this.zDWsfFRp <= i10 || this.aXYSYCVY.eLbhX59K()) {
                        break;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(this.aXYSYCVY.aXYSYCVY());
                    if (entry == null) {
                        return;
                    }
                    key = entry.getKey();
                    value = entry.getValue();
                    this.aXYSYCVY.ivfTYNl(key);
                    this.zDWsfFRp -= oZ7qYn(key, value);
                    this.dUI84++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            aXYSYCVY(true, key, value, null);
        }
    }

    public final Map qLLw0g() {
        LinkedHashMap linkedHashMap;
        synchronized (this.eLbhX59K) {
            linkedHashMap = new LinkedHashMap(this.aXYSYCVY.aXYSYCVY().size());
            for (Map.Entry entry : this.aXYSYCVY.aXYSYCVY()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public final int rjljd6i() {
        int i10;
        synchronized (this.eLbhX59K) {
            i10 = this.zDWsfFRp;
        }
        return i10;
    }

    public String toString() {
        String str;
        synchronized (this.eLbhX59K) {
            try {
                int i10 = this.oZ7qYn;
                int i11 = this.rjljd6i + i10;
                str = "LruCache[maxSize=" + this.eszJ2B0a + ",hits=" + this.oZ7qYn + ",misses=" + this.rjljd6i + ",hitRate=" + (i11 != 0 ? (i10 * 100) / i11 : 0) + "%]";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    public final Object zDWsfFRp(Object key) {
        Object objZDWsfFRp;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.eLbhX59K) {
            Object objEszJ2B0a = this.aXYSYCVY.eszJ2B0a(key);
            if (objEszJ2B0a != null) {
                this.oZ7qYn++;
                return objEszJ2B0a;
            }
            this.rjljd6i++;
            Object objEszJ2B0a2 = eszJ2B0a(key);
            if (objEszJ2B0a2 == null) {
                return null;
            }
            synchronized (this.eLbhX59K) {
                try {
                    this.osx7Pl0E++;
                    objZDWsfFRp = this.aXYSYCVY.zDWsfFRp(key, objEszJ2B0a2);
                    if (objZDWsfFRp != null) {
                        this.aXYSYCVY.zDWsfFRp(key, objZDWsfFRp);
                    } else {
                        this.zDWsfFRp += oZ7qYn(key, objEszJ2B0a2);
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (objZDWsfFRp != null) {
                aXYSYCVY(false, key, objEszJ2B0a2, objZDWsfFRp);
                return objZDWsfFRp;
            }
            q1ORKN(this.eszJ2B0a);
            return objEszJ2B0a2;
        }
    }

    public int zPJpxWz(Object key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return 1;
    }
}
