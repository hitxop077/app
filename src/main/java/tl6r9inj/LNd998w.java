package tl6r9inj;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public static final LNd998w eLbhX59K = new MY3jR().eszJ2B0a();
    public final List aXYSYCVY;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR {
        public String eszJ2B0a = "";
        public List aXYSYCVY = new ArrayList();

        public MY3jR aXYSYCVY(List list) {
            this.aXYSYCVY = list;
            return this;
        }

        public MY3jR eLbhX59K(String str) {
            this.eszJ2B0a = str;
            return this;
        }

        public LNd998w eszJ2B0a() {
            return new LNd998w(this.eszJ2B0a, Collections.unmodifiableList(this.aXYSYCVY));
        }
    }

    public LNd998w(String str, List list) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = list;
    }

    public static MY3jR eLbhX59K() {
        return new MY3jR();
    }

    public String aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public List eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
