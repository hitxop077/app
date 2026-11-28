package Y9;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Lx1jI {
    public static final Map aXYSYCVY = new HashMap();
    public final Map eszJ2B0a = new ConcurrentHashMap();

    public Lx1jI(List list) {
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Class cls = (Class) it2.next();
                this.eszJ2B0a.put(cls, cls);
            }
        }
    }
}
