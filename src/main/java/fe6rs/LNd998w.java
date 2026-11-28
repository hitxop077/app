package fe6rs;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w {
    public final List aXYSYCVY;
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final List eszJ2B0a = new ArrayList();
        public final List aXYSYCVY = new ArrayList();

        public /* synthetic */ MY3jR(VI3TfJlk vI3TfJlk) {
        }

        public LNd998w aXYSYCVY() {
            return new LNd998w(this, null);
        }

        public MY3jR eszJ2B0a(String str) {
            this.eszJ2B0a.add(str);
            return this;
        }
    }

    public /* synthetic */ LNd998w(MY3jR mY3jR, Gyx10a gyx10a) {
        this.eszJ2B0a = new ArrayList(mY3jR.eszJ2B0a);
        this.aXYSYCVY = new ArrayList(mY3jR.aXYSYCVY);
    }

    public static MY3jR eLbhX59K() {
        return new MY3jR(null);
    }

    public List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public List eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return String.format("SplitInstallRequest{modulesNames=%s,languages=%s}", this.eszJ2B0a, this.aXYSYCVY);
    }
}
