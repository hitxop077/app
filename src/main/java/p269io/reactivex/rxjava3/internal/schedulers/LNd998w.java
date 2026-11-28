package p269io.reactivex.rxjava3.internal.schedulers;

import Qa.Gyx10a;
import Ua.N1vNRFSd;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w extends Gyx10a {
    public final boolean eLbhX59K;
    public final Executor ivfTYNl;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AtomicReference implements Runnable, Ra.RFQ3AA8 {
        private static final long serialVersionUID = -4101336210206799084L;
        final N1vNRFSd direct;
        final N1vNRFSd timed;

        public AAnYcst(Runnable runnable) {
            super(runnable);
            this.timed = new N1vNRFSd();
            this.direct = new N1vNRFSd();
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            if (getAndSet(null) != null) {
                this.timed.dispose();
                this.direct.dispose();
            }
        }

        public Runnable getWrappedRunnable() {
            Runnable runnable = (Runnable) get();
            return runnable != null ? runnable : Va.MY3jR.aXYSYCVY;
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = (Runnable) get();
            if (runnable != null) {
                try {
                    try {
                        runnable.run();
                        lazySet(null);
                        this.timed.lazySet(Ua.AAnYcst.DISPOSED);
                        N1vNRFSd n1vNRFSd = this.direct;
                    } finally {
                        lazySet(null);
                        this.timed.lazySet(Ua.AAnYcst.DISPOSED);
                        this.direct.lazySet(Ua.AAnYcst.DISPOSED);
                    }
                } catch (Throwable th2) {
                    Za.MY3jR.mTWLV(th2);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.rxjava3.internal.schedulers.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1452LNd998w {
        public static final Gyx10a eszJ2B0a = p014ab.MY3jR.ivfTYNl();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements Runnable {
        public final AAnYcst njNibPNp;

        public MY3jR(AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // java.lang.Runnable
        public void run() {
            AAnYcst aAnYcst = this.njNibPNp;
            aAnYcst.direct.replace(LNd998w.this.zDWsfFRp(aAnYcst));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Gyx10a.AAnYcst implements Runnable {
        public final Executor gmzPK;
        public final boolean njNibPNp;
        public final boolean vo5p9AUA;
        public volatile boolean xINpNt2d;
        public final AtomicInteger fdmP9GD = new AtomicInteger();
        public final Ra.AAnYcst vskcqLTQ = new Ra.AAnYcst();
        public final Xa.MY3jR zYD7SXW6 = new Xa.MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends AtomicInteger implements Runnable, Ra.RFQ3AA8 {
            static final int FINISHED = 2;
            static final int INTERRUPTED = 4;
            static final int INTERRUPTING = 3;
            static final int READY = 0;
            static final int RUNNING = 1;
            private static final long serialVersionUID = -3603436687413320876L;
            final Runnable run;
            final Ra.LNd998w tasks;
            volatile Thread thread;

            public AAnYcst(Runnable runnable, Ra.LNd998w lNd998w) {
                this.run = runnable;
                this.tasks = lNd998w;
            }

            public void cleanup() {
                Ra.LNd998w lNd998w = this.tasks;
                if (lNd998w != null) {
                    lNd998w.eLbhX59K(this);
                }
            }

            @Override // Ra.RFQ3AA8
            public void dispose() {
                while (true) {
                    int i10 = get();
                    if (i10 >= 2) {
                        return;
                    }
                    if (i10 == 0) {
                        if (compareAndSet(0, 4)) {
                            cleanup();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.thread;
                        if (thread != null) {
                            thread.interrupt();
                            this.thread = null;
                        }
                        set(4);
                        cleanup();
                        return;
                    }
                }
            }

            @Override // Ra.RFQ3AA8
            public boolean isDisposed() {
                return get() >= 2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.thread = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.thread = null;
                        return;
                    }
                    try {
                        this.run.run();
                        this.thread = null;
                        if (compareAndSet(1, 2)) {
                            cleanup();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th2) {
                        try {
                            Za.MY3jR.mTWLV(th2);
                            throw th2;
                        } catch (Throwable th3) {
                            this.thread = null;
                            if (compareAndSet(1, 2)) {
                                cleanup();
                            } else {
                                while (get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            }
                            throw th3;
                        }
                    }
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AtomicBoolean implements Runnable, Ra.RFQ3AA8 {
            private static final long serialVersionUID = -2421395018820541164L;
            final Runnable actual;

            public MY3jR(Runnable runnable) {
                this.actual = runnable;
            }

            @Override // Ra.RFQ3AA8
            public void dispose() {
                lazySet(true);
            }

            @Override // Ra.RFQ3AA8
            public boolean isDisposed() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.actual.run();
                    lazySet(true);
                } catch (Throwable th2) {
                    try {
                        Za.MY3jR.mTWLV(th2);
                        throw th2;
                    } catch (Throwable th3) {
                        lazySet(true);
                        throw th3;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: io.reactivex.rxjava3.internal.schedulers.LNd998w$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public final class RunnableC1453RFQ3AA8 implements Runnable {
            public final N1vNRFSd njNibPNp;
            public final Runnable vo5p9AUA;

            public RunnableC1453RFQ3AA8(N1vNRFSd n1vNRFSd, Runnable runnable) {
                this.njNibPNp = n1vNRFSd;
                this.vo5p9AUA = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.njNibPNp.replace(RFQ3AA8.this.eLbhX59K(this.vo5p9AUA));
            }
        }

        public RFQ3AA8(Executor executor, boolean z10, boolean z11) {
            this.gmzPK = executor;
            this.njNibPNp = z10;
            this.vo5p9AUA = z11;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            if (this.xINpNt2d) {
                return;
            }
            this.xINpNt2d = true;
            this.vskcqLTQ.dispose();
            if (this.fdmP9GD.getAndIncrement() == 0) {
                this.zYD7SXW6.clear();
            }
        }

        @Override // Qa.Gyx10a.AAnYcst
        public Ra.RFQ3AA8 eLbhX59K(Runnable runnable) {
            Ra.RFQ3AA8 mY3jR;
            if (this.xINpNt2d) {
                return Ua.RFQ3AA8.INSTANCE;
            }
            Runnable runnableJAM6dcNA = Za.MY3jR.jAM6dcNA(runnable);
            if (this.njNibPNp) {
                mY3jR = new AAnYcst(runnableJAM6dcNA, this.vskcqLTQ);
                this.vskcqLTQ.zDWsfFRp(mY3jR);
            } else {
                mY3jR = new MY3jR(runnableJAM6dcNA);
            }
            this.zYD7SXW6.offer(mY3jR);
            if (this.fdmP9GD.getAndIncrement() != 0) {
                return mY3jR;
            }
            try {
                this.gmzPK.execute(this);
                return mY3jR;
            } catch (RejectedExecutionException e10) {
                this.xINpNt2d = true;
                this.zYD7SXW6.clear();
                Za.MY3jR.mTWLV(e10);
                return Ua.RFQ3AA8.INSTANCE;
            }
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.xINpNt2d;
        }

        public void ivfTYNl() {
            Xa.MY3jR mY3jR = this.zYD7SXW6;
            int iAddAndGet = 1;
            while (!this.xINpNt2d) {
                while (true) {
                    Runnable runnable = (Runnable) mY3jR.poll();
                    if (runnable == null) {
                        break;
                    }
                    runnable.run();
                    if (this.xINpNt2d) {
                        mY3jR.clear();
                        return;
                    }
                }
                if (this.xINpNt2d) {
                    mY3jR.clear();
                    return;
                } else {
                    iAddAndGet = this.fdmP9GD.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            mY3jR.clear();
        }

        public void rjljd6i() {
            Xa.MY3jR mY3jR = this.zYD7SXW6;
            if (this.xINpNt2d) {
                mY3jR.clear();
                return;
            }
            ((Runnable) mY3jR.poll()).run();
            if (this.xINpNt2d) {
                mY3jR.clear();
            } else if (this.fdmP9GD.decrementAndGet() != 0) {
                this.gmzPK.execute(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.vo5p9AUA) {
                rjljd6i();
            } else {
                ivfTYNl();
            }
        }

        @Override // Qa.Gyx10a.AAnYcst
        public Ra.RFQ3AA8 zDWsfFRp(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (j10 <= 0) {
                return eLbhX59K(runnable);
            }
            if (this.xINpNt2d) {
                return Ua.RFQ3AA8.INSTANCE;
            }
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd(n1vNRFSd);
            JQAVH jqavh = new JQAVH(new RunnableC1453RFQ3AA8(n1vNRFSd2, Za.MY3jR.jAM6dcNA(runnable)), this.vskcqLTQ, this.njNibPNp);
            this.vskcqLTQ.zDWsfFRp(jqavh);
            Executor executor = this.gmzPK;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    jqavh.setFuture(((ScheduledExecutorService) executor).schedule((Callable) jqavh, j10, timeUnit));
                } catch (RejectedExecutionException e10) {
                    this.xINpNt2d = true;
                    Za.MY3jR.mTWLV(e10);
                    return Ua.RFQ3AA8.INSTANCE;
                }
            } else {
                jqavh.setFuture(new p269io.reactivex.rxjava3.internal.schedulers.RFQ3AA8(C1452LNd998w.eszJ2B0a.ivfTYNl(jqavh, j10, timeUnit)));
            }
            n1vNRFSd.replace(jqavh);
            return n1vNRFSd2;
        }
    }

    public LNd998w(Executor executor, boolean z10, boolean z11) {
        this.ivfTYNl = executor;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
    }

    @Override // Qa.Gyx10a
    public Gyx10a.AAnYcst eLbhX59K() {
        return new RFQ3AA8(this.ivfTYNl, this.eLbhX59K, this.zDWsfFRp);
    }

    @Override // Qa.Gyx10a
    public Ra.RFQ3AA8 ivfTYNl(Runnable runnable, long j10, TimeUnit timeUnit) {
        Runnable runnableJAM6dcNA = Za.MY3jR.jAM6dcNA(runnable);
        if (!(this.ivfTYNl instanceof ScheduledExecutorService)) {
            AAnYcst aAnYcst = new AAnYcst(runnableJAM6dcNA);
            aAnYcst.timed.replace(C1452LNd998w.eszJ2B0a.ivfTYNl(new MY3jR(aAnYcst), j10, timeUnit));
            return aAnYcst;
        }
        try {
            HicDZW hicDZW = new HicDZW(runnableJAM6dcNA, this.eLbhX59K);
            hicDZW.setFuture(((ScheduledExecutorService) this.ivfTYNl).schedule(hicDZW, j10, timeUnit));
            return hicDZW;
        } catch (RejectedExecutionException e10) {
            Za.MY3jR.mTWLV(e10);
            return Ua.RFQ3AA8.INSTANCE;
        }
    }

    @Override // Qa.Gyx10a
    public Ra.RFQ3AA8 zDWsfFRp(Runnable runnable) {
        Runnable runnableJAM6dcNA = Za.MY3jR.jAM6dcNA(runnable);
        try {
            if (this.ivfTYNl instanceof ExecutorService) {
                HicDZW hicDZW = new HicDZW(runnableJAM6dcNA, this.eLbhX59K);
                hicDZW.setFuture(((ExecutorService) this.ivfTYNl).submit(hicDZW));
                return hicDZW;
            }
            if (this.eLbhX59K) {
                RFQ3AA8.AAnYcst aAnYcst = new RFQ3AA8.AAnYcst(runnableJAM6dcNA, null);
                this.ivfTYNl.execute(aAnYcst);
                return aAnYcst;
            }
            RFQ3AA8.MY3jR mY3jR = new RFQ3AA8.MY3jR(runnableJAM6dcNA);
            this.ivfTYNl.execute(mY3jR);
            return mY3jR;
        } catch (RejectedExecutionException e10) {
            Za.MY3jR.mTWLV(e10);
            return Ua.RFQ3AA8.INSTANCE;
        }
    }
}
