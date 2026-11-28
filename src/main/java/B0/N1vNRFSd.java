package B0;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {
    public final Map eszJ2B0a = new HashMap();

    public Object aXYSYCVY(Object obj) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.eszJ2B0a.containsKey(obj)) {
                    return this.eszJ2B0a.get(obj);
                }
                Object objEszJ2B0a = eszJ2B0a(obj);
                this.eszJ2B0a.put(obj, objEszJ2B0a);
                return objEszJ2B0a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract Object eszJ2B0a(Object obj);
}
