package sctyryv;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Executor {
        public final Handler njNibPNp;

        public AAnYcst(Handler handler) {
            this.njNibPNp = (Handler) HicDZW.dUI84(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.njNibPNp.post((Runnable) HicDZW.dUI84(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.njNibPNp + " is shutting down");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements ThreadFactory {
        public String njNibPNp;
        public int vo5p9AUA;

        /* JADX INFO: renamed from: sctyryv.GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C2240MY3jR extends Thread {
            public final int njNibPNp;

            public C2240MY3jR(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.njNibPNp = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.njNibPNp);
                super.run();
            }
        }

        public MY3jR(String str, int i10) {
            this.njNibPNp = str;
            this.vo5p9AUA = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C2240MY3jR(runnable, this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements Runnable {
        public Handler gmzPK;
        public Callable njNibPNp;
        public wodoxfe.MY3jR vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public final /* synthetic */ wodoxfe.MY3jR njNibPNp;
            public final /* synthetic */ Object vo5p9AUA;

            public MY3jR(wodoxfe.MY3jR mY3jR, Object obj) {
                this.njNibPNp = mY3jR;
                this.vo5p9AUA = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.njNibPNp.accept(this.vo5p9AUA);
            }
        }

        public RFQ3AA8(Handler handler, Callable callable, wodoxfe.MY3jR mY3jR) {
            this.njNibPNp = callable;
            this.vo5p9AUA = mY3jR;
            this.gmzPK = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.njNibPNp.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.gmzPK.post(new MY3jR(this.vo5p9AUA, objCall));
        }
    }

    public static Executor aXYSYCVY(Handler handler) {
        return new AAnYcst(handler);
    }

    public static void eLbhX59K(Executor executor, Callable callable, wodoxfe.MY3jR mY3jR) {
        executor.execute(new RFQ3AA8(sctyryv.AAnYcst.eszJ2B0a(), callable, mY3jR));
    }

    public static ThreadPoolExecutor eszJ2B0a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new MY3jR(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public static Object zDWsfFRp(ExecutorService executorService, Callable callable, int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
