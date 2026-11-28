package z4yzqcs;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst extends LNd998w implements Runnable {
    public kh5243.N1vNRFSd fdmP9GD;
    public z4yzqcs.MY3jR gmzPK;
    public volatile kh5243.N1vNRFSd vskcqLTQ;
    public final BlockingQueue zYD7SXW6 = new LinkedBlockingQueue(1);
    public final CountDownLatch xINpNt2d = new CountDownLatch(1);

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ kh5243.N1vNRFSd njNibPNp;

        public MY3jR(kh5243.N1vNRFSd n1vNRFSd) {
            this.njNibPNp = n1vNRFSd;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        AAnYcst.this.eLbhX59K(SFMiYa.uTIfLNK0(this.njNibPNp));
                    } catch (ExecutionException e10) {
                        AAnYcst.this.zDWsfFRp(e10.getCause());
                    }
                } catch (CancellationException unused) {
                    AAnYcst.this.cancel(false);
                }
            } finally {
                AAnYcst.this.vskcqLTQ = null;
            }
        }
    }

    public AAnYcst(z4yzqcs.MY3jR mY3jR, kh5243.N1vNRFSd n1vNRFSd) {
        this.gmzPK = (z4yzqcs.MY3jR) wodoxfe.HicDZW.dUI84(mY3jR);
        this.fdmP9GD = (kh5243.N1vNRFSd) wodoxfe.HicDZW.dUI84(n1vNRFSd);
    }

    @Override // z4yzqcs.LNd998w, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        if (!super.cancel(z10)) {
            return false;
        }
        n84TFkA9(this.zYD7SXW6, Boolean.valueOf(z10));
        rJCQt16(this.fdmP9GD, z10);
        rJCQt16(this.vskcqLTQ, z10);
        return true;
    }

    @Override // z4yzqcs.LNd998w, java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            kh5243.N1vNRFSd n1vNRFSd = this.fdmP9GD;
            if (n1vNRFSd != null) {
                n1vNRFSd.get();
            }
            this.xINpNt2d.await();
            kh5243.N1vNRFSd n1vNRFSd2 = this.vskcqLTQ;
            if (n1vNRFSd2 != null) {
                n1vNRFSd2.get();
            }
        }
        return super.get();
    }

    public final void n84TFkA9(BlockingQueue blockingQueue, Object obj) {
        boolean z10 = false;
        while (true) {
            try {
                blockingQueue.put(obj);
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public final void rJCQt16(Future future, boolean z10) {
        if (future != null) {
            future.cancel(z10);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kh5243.N1vNRFSd, z4yzqcs.MY3jR] */
    /* JADX WARN: Type inference failed for: r0v1, types: [kh5243.N1vNRFSd, z4yzqcs.MY3jR] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [kh5243.N1vNRFSd, z4yzqcs.MY3jR] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.CountDownLatch] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // java.lang.Runnable
    public void run() {
        ?? r10;
        ?? r11 = 0;
        r11 = 0;
        r11 = 0;
        r11 = 0;
        r11 = 0;
        try {
            try {
                kh5243.N1vNRFSd n1vNRFSdApply = this.gmzPK.apply(SFMiYa.uTIfLNK0(this.fdmP9GD));
                this.vskcqLTQ = n1vNRFSdApply;
                if (isCancelled()) {
                    n1vNRFSdApply.cancel(((Boolean) sMxPLer(this.zYD7SXW6)).booleanValue());
                    this.vskcqLTQ = null;
                } else {
                    n1vNRFSdApply.yxejkub(new MY3jR(n1vNRFSdApply), dqrdahh.MY3jR.eszJ2B0a());
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e10) {
                zDWsfFRp(e10.getCause());
            }
        } catch (UndeclaredThrowableException e11) {
            zDWsfFRp(e11.getCause());
            r10 = r11;
        } catch (Exception e12) {
            zDWsfFRp(e12);
            r10 = r11;
        } catch (Error e13) {
            zDWsfFRp(e13);
            r10 = r11;
        } finally {
            this.gmzPK = r11;
            this.fdmP9GD = r11;
            this.xINpNt2d.countDown();
        }
    }

    public final Object sMxPLer(BlockingQueue blockingQueue) {
        Object objTake;
        boolean z10 = false;
        while (true) {
            try {
                objTake = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return objTake;
    }

    @Override // z4yzqcs.LNd998w, java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            kh5243.N1vNRFSd n1vNRFSd = this.fdmP9GD;
            if (n1vNRFSd != null) {
                long jNanoTime = System.nanoTime();
                n1vNRFSd.get(j10, timeUnit);
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.xINpNt2d.await(j10, timeUnit)) {
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime2);
                kh5243.N1vNRFSd n1vNRFSd2 = this.vskcqLTQ;
                if (n1vNRFSd2 != null) {
                    n1vNRFSd2.get(j10, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return super.get(j10, timeUnit);
    }
}
