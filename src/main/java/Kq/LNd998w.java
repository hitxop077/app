package Kq;

import Hq.GU39Hcg;
import Hq.Lx1jI;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public static final Logger q1ORKN;
    public static final AAnYcst qLLw0g = new AAnYcst(null);
    public static final LNd998w uTIfLNK0;
    public final Logger aXYSYCVY;
    public int dUI84;
    public int eLbhX59K;
    public final MY3jR eszJ2B0a;
    public long ivfTYNl;
    public final List oZ7qYn;
    public int osx7Pl0E;
    public final List rjljd6i;
    public boolean zDWsfFRp;
    public final Runnable zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: Kq.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class RunnableC0108LNd998w implements Runnable {
        public RunnableC0108LNd998w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Kq.MY3jR mY3jRIvfTYNl;
            long jAXYSYCVY;
            Kq.MY3jR mY3jRIvfTYNl2;
            LNd998w lNd998w = LNd998w.this;
            synchronized (lNd998w) {
                lNd998w.dUI84++;
                mY3jRIvfTYNl = lNd998w.ivfTYNl();
            }
            if (mY3jRIvfTYNl == null) {
                return;
            }
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            while (true) {
                try {
                    threadCurrentThread.setName(mY3jRIvfTYNl.aXYSYCVY());
                    Logger loggerRjljd6i = LNd998w.this.rjljd6i();
                    Kq.RFQ3AA8 rfq3aa8ZDWsfFRp = mY3jRIvfTYNl.zDWsfFRp();
                    Intrinsics.checkNotNull(rfq3aa8ZDWsfFRp);
                    boolean zIsLoggable = loggerRjljd6i.isLoggable(Level.FINE);
                    if (zIsLoggable) {
                        jAXYSYCVY = rfq3aa8ZDWsfFRp.zPJpxWz().oZ7qYn().aXYSYCVY();
                        Kq.AAnYcst.eLbhX59K(loggerRjljd6i, mY3jRIvfTYNl, rfq3aa8ZDWsfFRp, "starting");
                    } else {
                        jAXYSYCVY = -1;
                    }
                    try {
                        long jOsx7Pl0E = mY3jRIvfTYNl.osx7Pl0E();
                        if (zIsLoggable) {
                            Kq.AAnYcst.eLbhX59K(loggerRjljd6i, mY3jRIvfTYNl, rfq3aa8ZDWsfFRp, "finished run in " + Kq.AAnYcst.aXYSYCVY(rfq3aa8ZDWsfFRp.zPJpxWz().oZ7qYn().aXYSYCVY() - jAXYSYCVY));
                        }
                        LNd998w lNd998w2 = LNd998w.this;
                        synchronized (lNd998w2) {
                            lNd998w2.zDWsfFRp(mY3jRIvfTYNl, jOsx7Pl0E, true);
                            mY3jRIvfTYNl2 = lNd998w2.ivfTYNl();
                        }
                        if (mY3jRIvfTYNl2 == null) {
                            threadCurrentThread.setName(name);
                            return;
                        }
                        mY3jRIvfTYNl = mY3jRIvfTYNl2;
                    } catch (Throwable th2) {
                        if (zIsLoggable) {
                            Kq.AAnYcst.eLbhX59K(loggerRjljd6i, mY3jRIvfTYNl, rfq3aa8ZDWsfFRp, "failed a run in " + Kq.AAnYcst.aXYSYCVY(rfq3aa8ZDWsfFRp.zPJpxWz().oZ7qYn().aXYSYCVY() - jAXYSYCVY));
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    try {
                        LNd998w lNd998w3 = LNd998w.this;
                        synchronized (lNd998w3) {
                            lNd998w3.zDWsfFRp(mY3jRIvfTYNl, -1L, false);
                            Unit unit = Unit.INSTANCE;
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        threadCurrentThread.setName(name);
                        throw th4;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        long aXYSYCVY();

        void eLbhX59K(LNd998w lNd998w, long j10);

        void ivfTYNl(LNd998w lNd998w);

        BlockingQueue osx7Pl0E(BlockingQueue blockingQueue);

        void zDWsfFRp(LNd998w lNd998w, Runnable runnable);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements MY3jR {
        public final ThreadPoolExecutor eszJ2B0a;

        public RFQ3AA8(ThreadFactory threadFactory) {
            Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
            this.eszJ2B0a = new ThreadPoolExecutor(0, IntCompanionObject.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        }

        @Override // Kq.LNd998w.MY3jR
        public long aXYSYCVY() {
            return System.nanoTime();
        }

        @Override // Kq.LNd998w.MY3jR
        public void eLbhX59K(LNd998w taskRunner, long j10) throws InterruptedException {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            if (Lx1jI.aXYSYCVY && !Thread.holdsLock(taskRunner)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + taskRunner);
            }
            if (j10 > 0) {
                long j11 = j10 / 1000000;
                long j12 = j10 - (1000000 * j11);
                if (j11 > 0 || j10 > 0) {
                    taskRunner.wait(j11, (int) j12);
                }
            }
        }

        @Override // Kq.LNd998w.MY3jR
        public void ivfTYNl(LNd998w taskRunner) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            taskRunner.notify();
        }

        @Override // Kq.LNd998w.MY3jR
        public BlockingQueue osx7Pl0E(BlockingQueue queue) {
            Intrinsics.checkNotNullParameter(queue, "queue");
            return queue;
        }

        @Override // Kq.LNd998w.MY3jR
        public void zDWsfFRp(LNd998w taskRunner, Runnable runnable) {
            Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.eszJ2B0a.execute(runnable);
        }
    }

    static {
        Logger logger = Logger.getLogger(LNd998w.class.getName());
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(...)");
        q1ORKN = logger;
        uTIfLNK0 = new LNd998w(new RFQ3AA8(Lx1jI.rtsRj(Lx1jI.eLbhX59K + " TaskRunner", true)), 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    }

    public LNd998w(MY3jR backend, Logger logger) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.eszJ2B0a = backend;
        this.aXYSYCVY = logger;
        this.eLbhX59K = ModuleDescriptor.MODULE_VERSION;
        this.oZ7qYn = new ArrayList();
        this.rjljd6i = new ArrayList();
        this.zPJpxWz = new RunnableC0108LNd998w();
    }

    public final void dUI84() {
        if (Lx1jI.aXYSYCVY && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        int size = this.oZ7qYn.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            } else {
                ((Kq.RFQ3AA8) this.oZ7qYn.get(size)).aXYSYCVY();
            }
        }
        for (int size2 = this.rjljd6i.size() - 1; -1 < size2; size2--) {
            Kq.RFQ3AA8 rfq3aa8 = (Kq.RFQ3AA8) this.rjljd6i.get(size2);
            rfq3aa8.aXYSYCVY();
            if (rfq3aa8.dUI84().isEmpty()) {
                this.rjljd6i.remove(size2);
            }
        }
    }

    public final Kq.MY3jR ivfTYNl() {
        boolean z10;
        if (Lx1jI.aXYSYCVY && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while (!this.rjljd6i.isEmpty()) {
            long jAXYSYCVY = this.eszJ2B0a.aXYSYCVY();
            Iterator it2 = this.rjljd6i.iterator();
            long jMin = LongCompanionObject.MAX_VALUE;
            Kq.MY3jR mY3jR = null;
            while (true) {
                if (!it2.hasNext()) {
                    z10 = false;
                    break;
                }
                Kq.MY3jR mY3jR2 = (Kq.MY3jR) ((Kq.RFQ3AA8) it2.next()).dUI84().get(0);
                long jMax = Math.max(0L, mY3jR2.eLbhX59K() - jAXYSYCVY);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (mY3jR != null) {
                        z10 = true;
                        break;
                    }
                    mY3jR = mY3jR2;
                }
            }
            if (mY3jR != null) {
                osx7Pl0E(mY3jR);
                if (z10 || (!this.zDWsfFRp && !this.rjljd6i.isEmpty())) {
                    q1ORKN();
                }
                return mY3jR;
            }
            if (this.zDWsfFRp) {
                if (jMin < this.ivfTYNl - jAXYSYCVY) {
                    this.eszJ2B0a.ivfTYNl(this);
                }
                return null;
            }
            this.zDWsfFRp = true;
            this.ivfTYNl = jAXYSYCVY + jMin;
            try {
                try {
                    this.eszJ2B0a.eLbhX59K(this, jMin);
                } catch (InterruptedException unused) {
                    dUI84();
                }
                this.zDWsfFRp = false;
            } catch (Throwable th2) {
                this.zDWsfFRp = false;
                throw th2;
            }
        }
        return null;
    }

    public final MY3jR oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final void osx7Pl0E(Kq.MY3jR mY3jR) {
        if (Lx1jI.aXYSYCVY && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        mY3jR.dUI84(-1L);
        Kq.RFQ3AA8 rfq3aa8ZDWsfFRp = mY3jR.zDWsfFRp();
        Intrinsics.checkNotNull(rfq3aa8ZDWsfFRp);
        rfq3aa8ZDWsfFRp.dUI84().remove(mY3jR);
        this.rjljd6i.remove(rfq3aa8ZDWsfFRp);
        rfq3aa8ZDWsfFRp.yxejkub(mY3jR);
        this.oZ7qYn.add(rfq3aa8ZDWsfFRp);
    }

    public final void q1ORKN() {
        if (!Lx1jI.aXYSYCVY || Thread.holdsLock(this)) {
            int i10 = this.osx7Pl0E;
            if (i10 > this.dUI84) {
                return;
            }
            this.osx7Pl0E = i10 + 1;
            this.eszJ2B0a.zDWsfFRp(this, this.zPJpxWz);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    public final Kq.RFQ3AA8 qLLw0g() {
        int i10;
        synchronized (this) {
            i10 = this.eLbhX59K;
            this.eLbhX59K = i10 + 1;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('Q');
        sb2.append(i10);
        return new Kq.RFQ3AA8(this, sb2.toString());
    }

    public final Logger rjljd6i() {
        return this.aXYSYCVY;
    }

    public final void zDWsfFRp(Kq.MY3jR mY3jR, long j10, boolean z10) {
        if (Lx1jI.aXYSYCVY && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        Kq.RFQ3AA8 rfq3aa8ZDWsfFRp = mY3jR.zDWsfFRp();
        Intrinsics.checkNotNull(rfq3aa8ZDWsfFRp);
        if (rfq3aa8ZDWsfFRp.ivfTYNl() != mY3jR) {
            throw new IllegalStateException("Check failed.");
        }
        boolean zOsx7Pl0E = rfq3aa8ZDWsfFRp.osx7Pl0E();
        rfq3aa8ZDWsfFRp.mTWLV(false);
        rfq3aa8ZDWsfFRp.yxejkub(null);
        this.oZ7qYn.remove(rfq3aa8ZDWsfFRp);
        if (j10 != -1 && !zOsx7Pl0E && !rfq3aa8ZDWsfFRp.rjljd6i()) {
            rfq3aa8ZDWsfFRp.uYRSwDm(mY3jR, j10, true);
        }
        if (rfq3aa8ZDWsfFRp.dUI84().isEmpty()) {
            return;
        }
        this.rjljd6i.add(rfq3aa8ZDWsfFRp);
        if (z10) {
            return;
        }
        q1ORKN();
    }

    public final void zPJpxWz(Kq.RFQ3AA8 taskQueue) {
        Intrinsics.checkNotNullParameter(taskQueue, "taskQueue");
        if (Lx1jI.aXYSYCVY && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (taskQueue.ivfTYNl() == null) {
            if (taskQueue.dUI84().isEmpty()) {
                this.rjljd6i.remove(taskQueue);
            } else {
                GU39Hcg.eszJ2B0a(this.rjljd6i, taskQueue);
            }
        }
        if (this.zDWsfFRp) {
            this.eszJ2B0a.ivfTYNl(this);
        } else {
            q1ORKN();
        }
    }

    public /* synthetic */ LNd998w(MY3jR mY3jR, Logger logger, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, (i10 & 2) != 0 ? q1ORKN : logger);
    }
}
