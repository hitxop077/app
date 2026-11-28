package hzs2qn;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR {
    public final List eszJ2B0a = new ArrayList();

    /* JADX INFO: renamed from: hzs2qn.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1404MY3jR {
        public final wtq3v5k.LNd998w aXYSYCVY;
        public final Class eszJ2B0a;

        public C1404MY3jR(Class cls, wtq3v5k.LNd998w lNd998w) {
            this.eszJ2B0a = cls;
            this.aXYSYCVY = lNd998w;
        }

        public boolean eszJ2B0a(Class cls) {
            return this.eszJ2B0a.isAssignableFrom(cls);
        }
    }

    public synchronized wtq3v5k.LNd998w aXYSYCVY(Class cls) {
        for (C1404MY3jR c1404MY3jR : this.eszJ2B0a) {
            if (c1404MY3jR.eszJ2B0a(cls)) {
                return c1404MY3jR.aXYSYCVY;
            }
        }
        return null;
    }

    public synchronized void eszJ2B0a(Class cls, wtq3v5k.LNd998w lNd998w) {
        this.eszJ2B0a.add(new C1404MY3jR(cls, lNd998w));
    }
}
