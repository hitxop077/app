package coil3.util;

import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AXWzg4r {
    public final Map aXYSYCVY = RFQ3AA8.aXYSYCVY(0, 0.0f, 3, null);
    public long eLbhX59K;
    public final long eszJ2B0a;

    public AXWzg4r(long j10) {
        this.eszJ2B0a = j10;
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
    }

    public abstract void aXYSYCVY(Object obj, Object obj2, Object obj3);

    public final long dUI84() {
        long jRjljd6i = 0;
        for (Map.Entry entry : this.aXYSYCVY.entrySet()) {
            jRjljd6i += rjljd6i(entry.getKey(), entry.getValue());
        }
        return jRjljd6i;
    }

    public final Object eLbhX59K(Object obj) {
        return this.aXYSYCVY.get(obj);
    }

    public final void eszJ2B0a() {
        qLLw0g(-1L);
    }

    public final long ivfTYNl() {
        if (this.eLbhX59K == -1) {
            this.eLbhX59K = dUI84();
        }
        return this.eLbhX59K;
    }

    public final Object oZ7qYn(Object obj) {
        Object objRemove = this.aXYSYCVY.remove(obj);
        if (objRemove != null) {
            this.eLbhX59K = ivfTYNl() - rjljd6i(obj, objRemove);
            aXYSYCVY(obj, objRemove, null);
        }
        return objRemove;
    }

    public final Object osx7Pl0E(Object obj, Object obj2) {
        Object objPut = this.aXYSYCVY.put(obj, obj2);
        this.eLbhX59K = ivfTYNl() + rjljd6i(obj, obj2);
        if (objPut != null) {
            this.eLbhX59K = ivfTYNl() - rjljd6i(obj, objPut);
            aXYSYCVY(obj, objPut, obj2);
        }
        qLLw0g(this.eszJ2B0a);
        return objPut;
    }

    public final void qLLw0g(long j10) {
        while (ivfTYNl() > j10) {
            if (this.aXYSYCVY.isEmpty()) {
                if (ivfTYNl() != 0) {
                    throw new IllegalStateException("sizeOf() is returning inconsistent values");
                }
                return;
            }
            Map.Entry entry = (Map.Entry) CollectionsKt.first(this.aXYSYCVY.entrySet());
            Object key = entry.getKey();
            Object value = entry.getValue();
            this.aXYSYCVY.remove(key);
            this.eLbhX59K = ivfTYNl() - rjljd6i(key, value);
            aXYSYCVY(key, value, null);
        }
    }

    public final long rjljd6i(Object obj, Object obj2) throws Exception {
        try {
            long jZPJpxWz = zPJpxWz(obj, obj2);
            if (jZPJpxWz >= 0) {
                return jZPJpxWz;
            }
            throw new IllegalStateException(("sizeOf(" + obj + ", " + obj2 + ") returned a negative value: " + jZPJpxWz).toString());
        } catch (Exception e10) {
            this.eLbhX59K = -1L;
            throw e10;
        }
    }

    public final long zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public abstract long zPJpxWz(Object obj, Object obj2);
}
