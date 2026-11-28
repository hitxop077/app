package xfksue;

import f5zilcb.VVpVRy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final xfksue.MY3jR aXYSYCVY;
    public final Executor eLbhX59K;
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public xfksue.MY3jR aXYSYCVY;
        public Executor eLbhX59K;
        public final List eszJ2B0a = new ArrayList();

        public LNd998w aXYSYCVY() {
            return new LNd998w(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, true, null);
        }

        public MY3jR eLbhX59K(xfksue.MY3jR mY3jR) {
            return zDWsfFRp(mY3jR, null);
        }

        public MY3jR eszJ2B0a(com.google.android.gms.common.api.XbU7b xbU7b) {
            this.eszJ2B0a.add(xbU7b);
            return this;
        }

        public MY3jR zDWsfFRp(xfksue.MY3jR mY3jR, Executor executor) {
            this.aXYSYCVY = mY3jR;
            this.eLbhX59K = executor;
            return this;
        }
    }

    public /* synthetic */ LNd998w(List list, xfksue.MY3jR mY3jR, Executor executor, boolean z10, W7Cnq5 w7Cnq5) {
        VVpVRy.uYRSwDm(list, "APIs must not be null.");
        VVpVRy.aXYSYCVY(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            VVpVRy.uYRSwDm(mY3jR, "Listener must not be null when listener executor is set.");
        }
        this.eszJ2B0a = list;
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = executor;
    }

    public static MY3jR zDWsfFRp() {
        return new MY3jR();
    }

    public xfksue.MY3jR aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public Executor eLbhX59K() {
        return this.eLbhX59K;
    }

    public List eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
