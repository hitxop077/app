package p669w;

import a4dh7ol.RFQ3AA8;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Db8eU7XV {
    public static final ExecutorService eszJ2B0a = Qq2TyU2J.eLbhX59K("awaitEvenIfOnMainThread task continuation executor");

    public static Object aXYSYCVY(Task task) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        task.qLLw0g(eszJ2B0a, new RFQ3AA8() { // from class: w.B7egvu
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task2) {
                return Db8eU7XV.eszJ2B0a(countDownLatch, task2);
            }
        });
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(SFMiYa.ANIM_VIEWPAGER_DELAY, TimeUnit.MILLISECONDS);
        } else {
            countDownLatch.await(4000L, TimeUnit.MILLISECONDS);
        }
        if (task.jAM6dcNA()) {
            return task.uYRSwDm();
        }
        if (task.mTWLV()) {
            throw new CancellationException("Task is already canceled");
        }
        if (task.rJCQt16()) {
            throw new IllegalStateException(task.uTIfLNK0());
        }
        throw new TimeoutException();
    }

    public static boolean eLbhX59K(CountDownLatch countDownLatch, long j10, TimeUnit timeUnit) {
        boolean zAwait;
        boolean z10 = false;
        try {
            long nanos = timeUnit.toNanos(j10);
            long jNanoTime = System.nanoTime() + nanos;
            while (true) {
                try {
                    zAwait = countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                    nanos = jNanoTime - System.nanoTime();
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            return zAwait;
        } catch (Throwable th2) {
            if (z10) {
                Thread.currentThread().interrupt();
            }
            throw th2;
        }
    }

    public static /* synthetic */ Object eszJ2B0a(CountDownLatch countDownLatch, Task task) {
        countDownLatch.countDown();
        return null;
    }
}
