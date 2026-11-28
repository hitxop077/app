package z4yzqcs;

import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class SFMiYa {
    public static final cep38wc.MY3jR eszJ2B0a = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class LNd998w implements Runnable {
        public final /* synthetic */ kh5243.N1vNRFSd njNibPNp;

        public LNd998w(kh5243.N1vNRFSd n1vNRFSd) {
            this.njNibPNp = n1vNRFSd;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.cancel(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements z4yzqcs.MY3jR {
        public final /* synthetic */ cep38wc.MY3jR eszJ2B0a;

        public MY3jR(cep38wc.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // z4yzqcs.MY3jR
        public kh5243.N1vNRFSd apply(Object obj) {
            return SFMiYa.mTWLV(this.eszJ2B0a.apply(obj));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Runnable {
        public final Future njNibPNp;
        public final z4yzqcs.RFQ3AA8 vo5p9AUA;

        public N1vNRFSd(Future future, z4yzqcs.RFQ3AA8 rfq3aa8) {
            this.njNibPNp = future;
            this.vo5p9AUA = rfq3aa8;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.vo5p9AUA.onSuccess(SFMiYa.q1ORKN(this.njNibPNp));
            } catch (Error e10) {
                e = e10;
                this.vo5p9AUA.onFailure(e);
            } catch (RuntimeException e11) {
                e = e11;
                this.vo5p9AUA.onFailure(e);
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                if (cause == null) {
                    this.vo5p9AUA.onFailure(e12);
                } else {
                    this.vo5p9AUA.onFailure(cause);
                }
            }
        }

        public String toString() {
            return N1vNRFSd.class.getSimpleName() + "," + this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ cep38wc.MY3jR aXYSYCVY;
        public final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR eszJ2B0a;

        public RFQ3AA8(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, cep38wc.MY3jR mY3jR2) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = mY3jR2;
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            this.eszJ2B0a.osx7Pl0E(th2);
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onSuccess(Object obj) {
            try {
                this.eszJ2B0a.eLbhX59K(this.aXYSYCVY.apply(obj));
            } catch (Throwable th2) {
                this.eszJ2B0a.osx7Pl0E(th2);
            }
        }
    }

    public static void bsO5Vo(boolean z10, kh5243.N1vNRFSd n1vNRFSd, cep38wc.MY3jR mY3jR, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2, Executor executor) {
        wodoxfe.HicDZW.dUI84(n1vNRFSd);
        wodoxfe.HicDZW.dUI84(mY3jR);
        wodoxfe.HicDZW.dUI84(mY3jR2);
        wodoxfe.HicDZW.dUI84(executor);
        zPJpxWz(n1vNRFSd, new RFQ3AA8(mY3jR2, mY3jR), executor);
        if (z10) {
            mY3jR2.eszJ2B0a(new LNd998w(n1vNRFSd), dqrdahh.MY3jR.eszJ2B0a());
        }
    }

    public static kh5243.N1vNRFSd c1pvtY(kh5243.N1vNRFSd n1vNRFSd, cep38wc.MY3jR mY3jR, Executor executor) {
        wodoxfe.HicDZW.dUI84(mY3jR);
        return eImdmIyv(n1vNRFSd, new MY3jR(mY3jR), executor);
    }

    public static kh5243.N1vNRFSd eImdmIyv(kh5243.N1vNRFSd n1vNRFSd, z4yzqcs.MY3jR mY3jR, Executor executor) {
        z4yzqcs.AAnYcst aAnYcst = new z4yzqcs.AAnYcst(mY3jR, n1vNRFSd);
        n1vNRFSd.yxejkub(aAnYcst, executor);
        return aAnYcst;
    }

    public static /* synthetic */ Object eLbhX59K(kh5243.N1vNRFSd n1vNRFSd, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        bsO5Vo(false, n1vNRFSd, eszJ2B0a, mY3jR, dqrdahh.MY3jR.eszJ2B0a());
        return "nonCancellationPropagating[" + n1vNRFSd + "]";
    }

    public static /* synthetic */ Object eszJ2B0a(final kh5243.N1vNRFSd n1vNRFSd, ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z10, long j10, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        oyaOvpOs(n1vNRFSd, mY3jR);
        if (!n1vNRFSd.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: z4yzqcs.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    SFMiYa.oZ7qYn(mY3jR, obj, z10, n1vNRFSd);
                }
            }, j10, TimeUnit.MILLISECONDS);
            n1vNRFSd.yxejkub(new Runnable() { // from class: z4yzqcs.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, dqrdahh.MY3jR.eszJ2B0a());
        }
        return "TimeoutFuture[" + n1vNRFSd + "]";
    }

    public static kh5243.N1vNRFSd jAM6dcNA(final long j10, final ScheduledExecutorService scheduledExecutorService, final kh5243.N1vNRFSd n1vNRFSd) {
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: z4yzqcs.XbU7b
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return SFMiYa.zDWsfFRp(n1vNRFSd, scheduledExecutorService, j10, mY3jR);
            }
        });
    }

    public static kh5243.N1vNRFSd mK94T(final kh5243.N1vNRFSd n1vNRFSd) {
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: z4yzqcs.VVpVRy
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return SFMiYa.osx7Pl0E(n1vNRFSd, mY3jR);
            }
        });
    }

    public static kh5243.N1vNRFSd mTWLV(Object obj) {
        return obj == null ? U080F.rJCQt16() : new U080F.RFQ3AA8(obj);
    }

    public static void n84TFkA9(kh5243.N1vNRFSd n1vNRFSd, cep38wc.MY3jR mY3jR, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2, Executor executor) {
        bsO5Vo(true, n1vNRFSd, mY3jR, mY3jR2, executor);
    }

    public static /* synthetic */ void oZ7qYn(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, Object obj, boolean z10, kh5243.N1vNRFSd n1vNRFSd) {
        mY3jR.eLbhX59K(obj);
        if (z10) {
            n1vNRFSd.cancel(true);
        }
    }

    public static /* synthetic */ Object osx7Pl0E(kh5243.N1vNRFSd n1vNRFSd, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        n1vNRFSd.yxejkub(new Runnable() { // from class: z4yzqcs.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                mY3jR.eLbhX59K(null);
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
        return "transformVoidFuture [" + n1vNRFSd + "]";
    }

    public static void oyaOvpOs(kh5243.N1vNRFSd n1vNRFSd, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        n84TFkA9(n1vNRFSd, eszJ2B0a, mY3jR, dqrdahh.MY3jR.eszJ2B0a());
    }

    public static Object q1ORKN(Future future) {
        wodoxfe.HicDZW.zPJpxWz(future.isDone(), "Future was expected to be done, " + future);
        return uTIfLNK0(future);
    }

    public static kh5243.N1vNRFSd qLLw0g(Collection collection) {
        return new VI3TfJlk(new ArrayList(collection), true, dqrdahh.MY3jR.eszJ2B0a());
    }

    public static kh5243.N1vNRFSd rJCQt16(final long j10, final ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z10, final kh5243.N1vNRFSd n1vNRFSd) {
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: z4yzqcs.HicDZW
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return SFMiYa.eszJ2B0a(n1vNRFSd, scheduledExecutorService, obj, z10, j10, mY3jR);
            }
        });
    }

    public static kh5243.N1vNRFSd rtsRj(final kh5243.N1vNRFSd n1vNRFSd) {
        wodoxfe.HicDZW.dUI84(n1vNRFSd);
        return n1vNRFSd.isDone() ? n1vNRFSd : androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: z4yzqcs.Bv3FS
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return SFMiYa.eLbhX59K(n1vNRFSd, mY3jR);
            }
        });
    }

    public static kh5243.N1vNRFSd sMxPLer(Collection collection) {
        return new VI3TfJlk(new ArrayList(collection), false, dqrdahh.MY3jR.eszJ2B0a());
    }

    public static Object uTIfLNK0(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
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
        return obj;
    }

    public static kh5243.N1vNRFSd uYRSwDm(Throwable th2) {
        return new U080F.MY3jR(th2);
    }

    public static ScheduledFuture yxejkub(Throwable th2) {
        return new U080F.AAnYcst(th2);
    }

    public static /* synthetic */ Object zDWsfFRp(final kh5243.N1vNRFSd n1vNRFSd, ScheduledExecutorService scheduledExecutorService, final long j10, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        oyaOvpOs(n1vNRFSd, mY3jR);
        if (!n1vNRFSd.isDone()) {
            final ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new Callable() { // from class: z4yzqcs.W7Cnq5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(mY3jR.osx7Pl0E(new TimeoutException("Future[" + n1vNRFSd + "] is not done within " + j10 + " ms.")));
                }
            }, j10, TimeUnit.MILLISECONDS);
            n1vNRFSd.yxejkub(new Runnable() { // from class: z4yzqcs.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, dqrdahh.MY3jR.eszJ2B0a());
        }
        return "TimeoutFuture[" + n1vNRFSd + "]";
    }

    public static void zPJpxWz(kh5243.N1vNRFSd n1vNRFSd, z4yzqcs.RFQ3AA8 rfq3aa8, Executor executor) {
        wodoxfe.HicDZW.dUI84(rfq3aa8);
        n1vNRFSd.yxejkub(new N1vNRFSd(n1vNRFSd, rfq3aa8), executor);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements cep38wc.MY3jR {
        @Override // cep38wc.MY3jR
        public Object apply(Object obj) {
            return obj;
        }
    }
}
