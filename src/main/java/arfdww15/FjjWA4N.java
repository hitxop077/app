package arfdww15;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FjjWA4N {
    public final Set eszJ2B0a = new HashSet();

    public final synchronized void aXYSYCVY(Object obj) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((nmla0hp.MY3jR) it2.next()).eszJ2B0a(obj);
        }
    }

    public final synchronized void eszJ2B0a(nmla0hp.MY3jR mY3jR) {
        this.eszJ2B0a.add(mY3jR);
    }
}
