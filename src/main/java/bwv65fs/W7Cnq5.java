package bwv65fs;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import n0wir8t.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public volatile boolean zDWsfFRp;
    public final XbU7b eszJ2B0a = new XbU7b();
    public final Map aXYSYCVY = new LinkedHashMap();
    public final Set eLbhX59K = new LinkedHashSet();

    public final void dUI84(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                U080F.eszJ2B0a(autoCloseable);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final void ivfTYNl(String key, AutoCloseable closeable) {
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        if (this.zDWsfFRp) {
            dUI84(closeable);
            return;
        }
        synchronized (this.eszJ2B0a) {
            autoCloseable = (AutoCloseable) this.aXYSYCVY.put(key, closeable);
        }
        dUI84(autoCloseable);
    }

    public final AutoCloseable oZ7qYn(String key) {
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.eszJ2B0a) {
            autoCloseable = (AutoCloseable) this.aXYSYCVY.get(key);
        }
        return autoCloseable;
    }

    public final void osx7Pl0E() {
        if (this.zDWsfFRp) {
            return;
        }
        this.zDWsfFRp = true;
        synchronized (this.eszJ2B0a) {
            try {
                Iterator it2 = this.aXYSYCVY.values().iterator();
                while (it2.hasNext()) {
                    dUI84((AutoCloseable) it2.next());
                }
                Iterator it3 = this.eLbhX59K.iterator();
                while (it3.hasNext()) {
                    dUI84((AutoCloseable) it3.next());
                }
                this.eLbhX59K.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void zDWsfFRp(AutoCloseable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        if (this.zDWsfFRp) {
            dUI84(closeable);
            return;
        }
        synchronized (this.eszJ2B0a) {
            this.eLbhX59K.add(closeable);
            Unit unit = Unit.INSTANCE;
        }
    }
}
