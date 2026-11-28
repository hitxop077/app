package xcdch1g;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public AtomicInteger aXYSYCVY;
    public AAnYcst eLbhX59K;
    public final xcdch1g.MY3jR eszJ2B0a;
    public HandlerThread zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Handler {
        public AAnYcst(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                sendEmptyMessageDelayed(1, 1000L);
            } else {
                throw new IllegalArgumentException("Unknown what=" + message.what);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static final LNd998w eszJ2B0a = new LNd998w(xcdch1g.MY3jR.zDWsfFRp());
    }

    public static LNd998w aXYSYCVY() {
        return MY3jR.eszJ2B0a;
    }

    public void eszJ2B0a(long j10, long j11) {
        synchronized (this) {
            this.eszJ2B0a.eszJ2B0a(j10, j11);
        }
    }

    public LNd998w(xcdch1g.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = new AtomicInteger();
        HandlerThread handlerThread = new HandlerThread("ParseThread");
        this.zDWsfFRp = handlerThread;
        handlerThread.start();
        this.eLbhX59K = new AAnYcst(this.zDWsfFRp.getLooper());
    }
}
