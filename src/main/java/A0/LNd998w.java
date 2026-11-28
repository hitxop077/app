package A0;

import B0.HicDZW;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public final Map eszJ2B0a = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final Q.AAnYcst aXYSYCVY;
        public final Class eszJ2B0a;

        public MY3jR(Class cls, Q.AAnYcst aAnYcst) {
            this.eszJ2B0a = cls;
            this.aXYSYCVY = aAnYcst;
        }

        public final Class aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final Q.AAnYcst eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public LNd998w(Set set) {
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            MY3jR mY3jR = (MY3jR) it2.next();
            this.eszJ2B0a.put(mY3jR.aXYSYCVY(), mY3jR.eszJ2B0a());
        }
    }

    public static synchronized LNd998w eszJ2B0a() {
        return (LNd998w) HicDZW.eLbhX59K().eszJ2B0a(LNd998w.class);
    }
}
