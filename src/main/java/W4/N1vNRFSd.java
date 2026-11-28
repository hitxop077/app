package W4;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements LNd998w {
    public static Executor aXYSYCVY = Executors.newSingleThreadExecutor();
    public static N1vNRFSd eLbhX59K;
    public Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ p220h5.MY3jR njNibPNp;

        public MY3jR(p220h5.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                p128e5.XbU7b.osx7Pl0E().eszJ2B0a().eLbhX59K(this.njNibPNp);
            } catch (p159f5.MY3jR e10) {
                e10.toString();
            }
        }
    }

    public N1vNRFSd(Context context) {
        this.eszJ2B0a = context;
    }

    public static void aXYSYCVY(Context context) {
        synchronized (N1vNRFSd.class) {
            try {
                if (eLbhX59K == null) {
                    eLbhX59K = new N1vNRFSd(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static N1vNRFSd eszJ2B0a() {
        N1vNRFSd n1vNRFSd = eLbhX59K;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        throw new p159f5.MY3jR("You need to call init() at least once to create the singleton");
    }

    @Override // W4.LNd998w
    public void zDWsfFRp(p220h5.MY3jR mY3jR) {
        aXYSYCVY.execute(new MY3jR(mY3jR));
    }
}
