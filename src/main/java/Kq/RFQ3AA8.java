package Kq;

import Hq.Lx1jI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 {
    public final String aXYSYCVY;
    public boolean eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final List ivfTYNl;
    public boolean osx7Pl0E;
    public Kq.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class AAnYcst extends Kq.MY3jR {
        public final /* synthetic */ Function0 ivfTYNl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Function0 function0) {
            super(str, false, 2, null);
            this.ivfTYNl = function0;
        }

        @Override // Kq.MY3jR
        public long osx7Pl0E() {
            return ((Number) this.ivfTYNl.invoke()).longValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Kq.MY3jR {
        public final /* synthetic */ Function0 ivfTYNl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, boolean z10, Function0 function0) {
            super(str, z10);
            this.ivfTYNl = function0;
        }

        @Override // Kq.MY3jR
        public long osx7Pl0E() {
            this.ivfTYNl.invoke();
            return -1L;
        }
    }

    public RFQ3AA8(LNd998w taskRunner, String name) {
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        Intrinsics.checkNotNullParameter(name, "name");
        this.eszJ2B0a = taskRunner;
        this.aXYSYCVY = name;
        this.ivfTYNl = new ArrayList();
    }

    public static /* synthetic */ void uTIfLNK0(RFQ3AA8 rfq3aa8, Kq.MY3jR mY3jR, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        rfq3aa8.qLLw0g(mY3jR, j10);
    }

    public static /* synthetic */ void zDWsfFRp(RFQ3AA8 rfq3aa8, String str, long j10, boolean z10, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        long j11 = j10;
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        rfq3aa8.eLbhX59K(str, j11, z10, function0);
    }

    public final boolean aXYSYCVY() {
        Kq.MY3jR mY3jR = this.zDWsfFRp;
        if (mY3jR != null) {
            Intrinsics.checkNotNull(mY3jR);
            if (mY3jR.eszJ2B0a()) {
                this.osx7Pl0E = true;
            }
        }
        boolean z10 = false;
        for (int size = this.ivfTYNl.size() - 1; -1 < size; size--) {
            if (((Kq.MY3jR) this.ivfTYNl.get(size)).eszJ2B0a()) {
                Logger loggerRjljd6i = this.eszJ2B0a.rjljd6i();
                Kq.MY3jR mY3jR2 = (Kq.MY3jR) this.ivfTYNl.get(size);
                if (loggerRjljd6i.isLoggable(Level.FINE)) {
                    Kq.AAnYcst.eLbhX59K(loggerRjljd6i, mY3jR2, this, "canceled");
                }
                this.ivfTYNl.remove(size);
                z10 = true;
            }
        }
        return z10;
    }

    public final List dUI84() {
        return this.ivfTYNl;
    }

    public final void eLbhX59K(String name, long j10, boolean z10, Function0 block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        qLLw0g(new MY3jR(name, z10, block), j10);
    }

    public final void eszJ2B0a() {
        LNd998w lNd998w = this.eszJ2B0a;
        if (Lx1jI.aXYSYCVY && Thread.holdsLock(lNd998w)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + lNd998w);
        }
        synchronized (this.eszJ2B0a) {
            try {
                if (aXYSYCVY()) {
                    this.eszJ2B0a.zPJpxWz(this);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Kq.MY3jR ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final void mTWLV(boolean z10) {
        this.osx7Pl0E = z10;
    }

    public final String oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final boolean osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public final void q1ORKN(String name, long j10, Function0 block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        qLLw0g(new AAnYcst(name, block), j10);
    }

    public final void qLLw0g(Kq.MY3jR task, long j10) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (this.eszJ2B0a) {
            if (!this.eLbhX59K) {
                if (uYRSwDm(task, j10, false)) {
                    this.eszJ2B0a.zPJpxWz(this);
                }
                Unit unit = Unit.INSTANCE;
            } else if (task.eszJ2B0a()) {
                Logger loggerRjljd6i = this.eszJ2B0a.rjljd6i();
                if (loggerRjljd6i.isLoggable(Level.FINE)) {
                    Kq.AAnYcst.eLbhX59K(loggerRjljd6i, task, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                Logger loggerRjljd6i2 = this.eszJ2B0a.rjljd6i();
                if (loggerRjljd6i2.isLoggable(Level.FINE)) {
                    Kq.AAnYcst.eLbhX59K(loggerRjljd6i2, task, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final void rJCQt16() {
        LNd998w lNd998w = this.eszJ2B0a;
        if (Lx1jI.aXYSYCVY && Thread.holdsLock(lNd998w)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + lNd998w);
        }
        synchronized (this.eszJ2B0a) {
            try {
                this.eLbhX59K = true;
                if (aXYSYCVY()) {
                    this.eszJ2B0a.zPJpxWz(this);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean rjljd6i() {
        return this.eLbhX59K;
    }

    public String toString() {
        return this.aXYSYCVY;
    }

    public final boolean uYRSwDm(Kq.MY3jR task, long j10, boolean z10) {
        String str;
        Intrinsics.checkNotNullParameter(task, "task");
        task.ivfTYNl(this);
        long jAXYSYCVY = this.eszJ2B0a.oZ7qYn().aXYSYCVY();
        long j11 = jAXYSYCVY + j10;
        int iIndexOf = this.ivfTYNl.indexOf(task);
        if (iIndexOf != -1) {
            if (task.eLbhX59K() <= j11) {
                Logger loggerRjljd6i = this.eszJ2B0a.rjljd6i();
                if (loggerRjljd6i.isLoggable(Level.FINE)) {
                    Kq.AAnYcst.eLbhX59K(loggerRjljd6i, task, this, "already scheduled");
                }
                return false;
            }
            this.ivfTYNl.remove(iIndexOf);
        }
        task.dUI84(j11);
        Logger loggerRjljd6i2 = this.eszJ2B0a.rjljd6i();
        if (loggerRjljd6i2.isLoggable(Level.FINE)) {
            if (z10) {
                str = "run again after " + Kq.AAnYcst.aXYSYCVY(j11 - jAXYSYCVY);
            } else {
                str = "scheduled after " + Kq.AAnYcst.aXYSYCVY(j11 - jAXYSYCVY);
            }
            Kq.AAnYcst.eLbhX59K(loggerRjljd6i2, task, this, str);
        }
        Iterator it2 = this.ivfTYNl.iterator();
        int size = 0;
        while (true) {
            if (!it2.hasNext()) {
                size = -1;
                break;
            }
            if (((Kq.MY3jR) it2.next()).eLbhX59K() - jAXYSYCVY > j10) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = this.ivfTYNl.size();
        }
        this.ivfTYNl.add(size, task);
        return size == 0;
    }

    public final void yxejkub(Kq.MY3jR mY3jR) {
        this.zDWsfFRp = mY3jR;
    }

    public final LNd998w zPJpxWz() {
        return this.eszJ2B0a;
    }
}
