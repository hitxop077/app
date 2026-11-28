package B0;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JQAVH extends com.google.android.gms.internal.mlkit_common.JmXmcSi {
    public static final ThreadLocal vo5p9AUA = new ThreadLocal();
    public final ThreadPoolExecutor njNibPNp;

    public JQAVH() {
        final ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: B0.Jg4Z0Io9
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return threadFactoryDefaultThreadFactory.newThread(new Runnable() { // from class: B0.XR9Xco
                    @Override // java.lang.Runnable
                    public final void run() {
                        JQAVH.dUI84(runnable);
                    }
                });
            }
        });
        this.njNibPNp = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static /* synthetic */ void dUI84(Runnable runnable) {
        vo5p9AUA.set(new ArrayDeque());
        runnable.run();
    }

    public static void oZ7qYn(Deque deque, Runnable runnable) {
        f5zilcb.VVpVRy.uTIfLNK0(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.ZQB7k
    public final /* synthetic */ Object eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        Deque deque = (Deque) vo5p9AUA.get();
        if (deque == null || deque.size() > 1) {
            this.njNibPNp.execute(new Runnable() { // from class: B0.JmXmcSi
                @Override // java.lang.Runnable
                public final void run() {
                    JQAVH.oZ7qYn((Deque) JQAVH.vo5p9AUA.get(), runnable);
                }
            });
        } else {
            oZ7qYn(deque, runnable);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.JmXmcSi
    public final ExecutorService ivfTYNl() {
        return this.njNibPNp;
    }
}
