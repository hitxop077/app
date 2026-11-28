package pefphh2;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static XbU7b dNE3s;
    public static final ThreadFactory fdmP9GD;
    public static volatile Executor i2VlO;
    public static final Executor pz7TsV;
    public static final BlockingQueue vskcqLTQ;
    public final GU39Hcg njNibPNp;
    public final FutureTask vo5p9AUA;
    public volatile W7Cnq5 gmzPK = W7Cnq5.PENDING;
    public final AtomicBoolean zYD7SXW6 = new AtomicBoolean();
    public final AtomicBoolean xINpNt2d = new AtomicBoolean();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends GU39Hcg {
        public AAnYcst() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            LNd998w.this.xINpNt2d.set(true);
            Object objAXYSYCVY = null;
            try {
                Process.setThreadPriority(10);
                objAXYSYCVY = LNd998w.this.aXYSYCVY(this.njNibPNp);
                Binder.flushPendingCommands();
                LNd998w.this.qLLw0g(objAXYSYCVY);
                return objAXYSYCVY;
            } catch (Throwable th2) {
                try {
                    LNd998w.this.zYD7SXW6.set(true);
                    throw th2;
                } catch (Throwable th3) {
                    LNd998w.this.qLLw0g(objAXYSYCVY);
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class GU39Hcg implements Callable {
        public Object[] njNibPNp;
    }

    /* JADX INFO: renamed from: pefphh2.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class C2183LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[W7Cnq5.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[W7Cnq5.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[W7Cnq5.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements ThreadFactory {
        public final AtomicInteger njNibPNp = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.njNibPNp.getAndIncrement());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd {
        public final Object[] aXYSYCVY;
        public final LNd998w eszJ2B0a;

        public N1vNRFSd(LNd998w lNd998w, Object... objArr) {
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = objArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends FutureTask {
        public RFQ3AA8(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                LNd998w.this.q1ORKN(get());
            } catch (InterruptedException unused) {
            } catch (CancellationException unused2) {
                LNd998w.this.q1ORKN(null);
            } catch (ExecutionException e10) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e10.getCause());
            } catch (Throwable th2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum W7Cnq5 {
        PENDING,
        RUNNING,
        FINISHED
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends Handler {
        public XbU7b() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) message.obj;
            int i10 = message.what;
            if (i10 == 1) {
                n1vNRFSd.eszJ2B0a.zDWsfFRp(n1vNRFSd.aXYSYCVY[0]);
            } else {
                if (i10 != 2) {
                    return;
                }
                n1vNRFSd.eszJ2B0a.zPJpxWz(n1vNRFSd.aXYSYCVY);
            }
        }
    }

    static {
        MY3jR mY3jR = new MY3jR();
        fdmP9GD = mY3jR;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        vskcqLTQ = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, linkedBlockingQueue, mY3jR);
        pz7TsV = threadPoolExecutor;
        i2VlO = threadPoolExecutor;
    }

    public LNd998w() {
        AAnYcst aAnYcst = new AAnYcst();
        this.njNibPNp = aAnYcst;
        this.vo5p9AUA = new RFQ3AA8(aAnYcst);
    }

    public static Handler ivfTYNl() {
        XbU7b xbU7b;
        synchronized (LNd998w.class) {
            try {
                if (dNE3s == null) {
                    dNE3s = new XbU7b();
                }
                xbU7b = dNE3s;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xbU7b;
    }

    public abstract Object aXYSYCVY(Object... objArr);

    public abstract void dUI84(Object obj);

    public final LNd998w eLbhX59K(Executor executor, Object... objArr) {
        if (this.gmzPK == W7Cnq5.PENDING) {
            this.gmzPK = W7Cnq5.RUNNING;
            rjljd6i();
            this.njNibPNp.njNibPNp = objArr;
            executor.execute(this.vo5p9AUA);
            return this;
        }
        int i10 = C2183LNd998w.eszJ2B0a[this.gmzPK.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 != 2) {
            throw new IllegalStateException("We should never reach this state");
        }
        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
    }

    public final boolean eszJ2B0a(boolean z10) {
        this.zYD7SXW6.set(true);
        return this.vo5p9AUA.cancel(z10);
    }

    public abstract void oZ7qYn(Object obj);

    public final boolean osx7Pl0E() {
        return this.zYD7SXW6.get();
    }

    public void q1ORKN(Object obj) {
        if (this.xINpNt2d.get()) {
            return;
        }
        qLLw0g(obj);
    }

    public Object qLLw0g(Object obj) {
        ivfTYNl().obtainMessage(1, new N1vNRFSd(this, obj)).sendToTarget();
        return obj;
    }

    public void zDWsfFRp(Object obj) {
        if (osx7Pl0E()) {
            dUI84(obj);
        } else {
            oZ7qYn(obj);
        }
        this.gmzPK = W7Cnq5.FINISHED;
    }

    public void rjljd6i() {
    }

    public void zPJpxWz(Object... objArr) {
    }
}
