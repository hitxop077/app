package p338l0;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public static volatile LNd998w aXYSYCVY;
    public final Set eszJ2B0a = new HashSet();

    public static LNd998w eszJ2B0a() {
        LNd998w lNd998w;
        LNd998w lNd998w2 = aXYSYCVY;
        if (lNd998w2 != null) {
            return lNd998w2;
        }
        synchronized (LNd998w.class) {
            try {
                lNd998w = aXYSYCVY;
                if (lNd998w == null) {
                    lNd998w = new LNd998w();
                    aXYSYCVY = lNd998w;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lNd998w;
    }

    public Set aXYSYCVY() {
        Set setUnmodifiableSet;
        synchronized (this.eszJ2B0a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.eszJ2B0a);
        }
        return setUnmodifiableSet;
    }
}
