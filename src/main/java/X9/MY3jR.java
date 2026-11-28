package X9;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR implements N1vNRFSd {
    public final Map aXYSYCVY;

    /* JADX INFO: renamed from: X9.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractC0231MY3jR {
        public final LinkedHashMap eszJ2B0a;

        public AbstractC0231MY3jR(int i10) {
            this.eszJ2B0a = AAnYcst.aXYSYCVY(i10);
        }

        public AbstractC0231MY3jR eszJ2B0a(Object obj, JQAVH jqavh) {
            this.eszJ2B0a.put(HicDZW.eLbhX59K(obj, "key"), (JQAVH) HicDZW.eLbhX59K(jqavh, "provider"));
            return this;
        }
    }

    public MY3jR(Map map) {
        this.aXYSYCVY = Collections.unmodifiableMap(map);
    }

    public final Map eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
