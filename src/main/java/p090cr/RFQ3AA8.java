package p090cr;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class RFQ3AA8 extends ECK8f {
    public static final long mTWLV;
    public static RFQ3AA8 q1ORKN;
    public static final ReentrantLock uTIfLNK0;
    public static final Condition uYRSwDm;
    public static final long yxejkub;
    public int dUI84;
    public int oZ7qYn = -1;
    public long rjljd6i;
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public static final UvR31Td qLLw0g = new UvR31Td();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Thread {
        public AAnYcst() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLockIvfTYNl = RFQ3AA8.zPJpxWz.ivfTYNl();
                    reentrantLockIvfTYNl.lock();
                    try {
                        RFQ3AA8 rfq3aa8AXYSYCVY = RFQ3AA8.zPJpxWz.aXYSYCVY();
                        if (rfq3aa8AXYSYCVY == RFQ3AA8.zPJpxWz.zDWsfFRp()) {
                            RFQ3AA8.zPJpxWz.oZ7qYn(null);
                            reentrantLockIvfTYNl.unlock();
                            return;
                        } else {
                            Unit unit = Unit.INSTANCE;
                            reentrantLockIvfTYNl.unlock();
                            if (rfq3aa8AXYSYCVY != null) {
                                rfq3aa8AXYSYCVY.eTQUrp();
                            }
                        }
                    } catch (Throwable th2) {
                        reentrantLockIvfTYNl.unlock();
                        throw th2;
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Kuh1mAB7 {
        public final /* synthetic */ Kuh1mAB7 vo5p9AUA;

        public LNd998w(Kuh1mAB7 kuh1mAB7) {
            this.vo5p9AUA = kuh1mAB7;
        }

        @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
        public void close() throws IOException {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            Kuh1mAB7 kuh1mAB7 = this.vo5p9AUA;
            rfq3aa8.n84TFkA9();
            try {
                try {
                    kuh1mAB7.close();
                    Unit unit = Unit.INSTANCE;
                    if (rfq3aa8.bsO5Vo()) {
                        throw rfq3aa8.rJCQt16(null);
                    }
                } catch (IOException e10) {
                    if (!rfq3aa8.bsO5Vo()) {
                        throw e10;
                    }
                    throw rfq3aa8.rJCQt16(e10);
                }
            } catch (Throwable th2) {
                rfq3aa8.bsO5Vo();
                throw th2;
            }
        }

        @Override // p090cr.Kuh1mAB7
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 timeout() {
            return RFQ3AA8.this;
        }

        @Override // p090cr.Kuh1mAB7
        public long read(N1vNRFSd sink, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            Kuh1mAB7 kuh1mAB7 = this.vo5p9AUA;
            rfq3aa8.n84TFkA9();
            try {
                try {
                    long j11 = kuh1mAB7.read(sink, j10);
                    if (rfq3aa8.bsO5Vo()) {
                        throw rfq3aa8.rJCQt16(null);
                    }
                    return j11;
                } catch (IOException e10) {
                    if (rfq3aa8.bsO5Vo()) {
                        throw rfq3aa8.rJCQt16(e10);
                    }
                    throw e10;
                }
            } catch (Throwable th2) {
                rfq3aa8.bsO5Vo();
                throw th2;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.vo5p9AUA + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 aXYSYCVY() throws InterruptedException {
            RFQ3AA8 rfq3aa8AXYSYCVY = osx7Pl0E().aXYSYCVY();
            if (rfq3aa8AXYSYCVY == null) {
                long jNanoTime = System.nanoTime();
                eLbhX59K().await(RFQ3AA8.yxejkub, TimeUnit.MILLISECONDS);
                if (osx7Pl0E().aXYSYCVY() != null || System.nanoTime() - jNanoTime < RFQ3AA8.mTWLV) {
                    return null;
                }
                return zDWsfFRp();
            }
            long jC1pvtY = rfq3aa8AXYSYCVY.c1pvtY(System.nanoTime());
            if (jC1pvtY > 0) {
                eLbhX59K().await(jC1pvtY, TimeUnit.NANOSECONDS);
                return null;
            }
            osx7Pl0E().ivfTYNl(rfq3aa8AXYSYCVY);
            rfq3aa8AXYSYCVY.dUI84 = 2;
            return rfq3aa8AXYSYCVY;
        }

        public final void dUI84(RFQ3AA8 rfq3aa8, long j10, boolean z10) {
            if (zDWsfFRp() == null) {
                oZ7qYn(new RFQ3AA8());
                new AAnYcst().start();
            }
            long jNanoTime = System.nanoTime();
            if (j10 != 0 && z10) {
                rfq3aa8.rjljd6i = jNanoTime + Math.min(j10, rfq3aa8.zDWsfFRp() - jNanoTime);
            } else if (j10 != 0) {
                rfq3aa8.rjljd6i = jNanoTime + j10;
            } else {
                if (!z10) {
                    throw new AssertionError();
                }
                rfq3aa8.rjljd6i = rfq3aa8.zDWsfFRp();
            }
            osx7Pl0E().eszJ2B0a(rfq3aa8);
            if (rfq3aa8.oZ7qYn == 1) {
                eLbhX59K().signal();
            }
        }

        public final Condition eLbhX59K() {
            return RFQ3AA8.uYRSwDm;
        }

        public final ReentrantLock ivfTYNl() {
            return RFQ3AA8.uTIfLNK0;
        }

        public final void oZ7qYn(RFQ3AA8 rfq3aa8) {
            RFQ3AA8.q1ORKN = rfq3aa8;
        }

        public final UvR31Td osx7Pl0E() {
            return RFQ3AA8.qLLw0g;
        }

        public final RFQ3AA8 zDWsfFRp() {
            return RFQ3AA8.q1ORKN;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: renamed from: cr.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1305RFQ3AA8 implements FsJiNjAN {
        public final /* synthetic */ FsJiNjAN vo5p9AUA;

        public C1305RFQ3AA8(FsJiNjAN fsJiNjAN) {
            this.vo5p9AUA = fsJiNjAN;
        }

        @Override // p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            FsJiNjAN fsJiNjAN = this.vo5p9AUA;
            rfq3aa8.n84TFkA9();
            try {
                try {
                    fsJiNjAN.close();
                    Unit unit = Unit.INSTANCE;
                    if (rfq3aa8.bsO5Vo()) {
                        throw rfq3aa8.rJCQt16(null);
                    }
                } catch (IOException e10) {
                    if (!rfq3aa8.bsO5Vo()) {
                        throw e10;
                    }
                    throw rfq3aa8.rJCQt16(e10);
                }
            } catch (Throwable th2) {
                rfq3aa8.bsO5Vo();
                throw th2;
            }
        }

        @Override // p090cr.FsJiNjAN
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 timeout() {
            return RFQ3AA8.this;
        }

        @Override // p090cr.FsJiNjAN, java.io.Flushable
        public void flush() throws IOException {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            FsJiNjAN fsJiNjAN = this.vo5p9AUA;
            rfq3aa8.n84TFkA9();
            try {
                try {
                    fsJiNjAN.flush();
                    Unit unit = Unit.INSTANCE;
                    if (rfq3aa8.bsO5Vo()) {
                        throw rfq3aa8.rJCQt16(null);
                    }
                } catch (IOException e10) {
                    if (!rfq3aa8.bsO5Vo()) {
                        throw e10;
                    }
                    throw rfq3aa8.rJCQt16(e10);
                }
            } catch (Throwable th2) {
                rfq3aa8.bsO5Vo();
                throw th2;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.vo5p9AUA + ')';
        }

        @Override // p090cr.FsJiNjAN
        public void write(N1vNRFSd source, long j10) throws IOException {
            Intrinsics.checkNotNullParameter(source, "source");
            p090cr.AAnYcst.aXYSYCVY(source.size(), 0L, j10);
            while (true) {
                long j11 = 0;
                if (j10 <= 0) {
                    return;
                }
                YcaGN ycaGN = source.njNibPNp;
                Intrinsics.checkNotNull(ycaGN);
                while (j11 < 65536) {
                    j11 += (long) (ycaGN.eLbhX59K - ycaGN.aXYSYCVY);
                    if (j11 >= j10) {
                        j11 = j10;
                        break;
                    } else {
                        ycaGN = ycaGN.osx7Pl0E;
                        Intrinsics.checkNotNull(ycaGN);
                    }
                }
                RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                FsJiNjAN fsJiNjAN = this.vo5p9AUA;
                rfq3aa8.n84TFkA9();
                try {
                    try {
                        fsJiNjAN.write(source, j11);
                        Unit unit = Unit.INSTANCE;
                        if (rfq3aa8.bsO5Vo()) {
                            throw rfq3aa8.rJCQt16(null);
                        }
                        j10 -= j11;
                    } catch (IOException e10) {
                        if (!rfq3aa8.bsO5Vo()) {
                            throw e10;
                        }
                        throw rfq3aa8.rJCQt16(e10);
                    }
                } catch (Throwable th2) {
                    rfq3aa8.bsO5Vo();
                    throw th2;
                }
            }
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        uTIfLNK0 = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "newCondition(...)");
        uYRSwDm = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        yxejkub = millis;
        mTWLV = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final boolean bsO5Vo() {
        ReentrantLock reentrantLock = uTIfLNK0;
        reentrantLock.lock();
        try {
            int i10 = this.dUI84;
            this.dUI84 = 0;
            if (i10 != 1) {
                return i10 == 2;
            }
            qLLw0g.ivfTYNl(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long c1pvtY(long j10) {
        return this.rjljd6i - j10;
    }

    public final FsJiNjAN eImdmIyv(FsJiNjAN sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return new C1305RFQ3AA8(sink);
    }

    @Override // p090cr.ECK8f
    public void eszJ2B0a() {
        super.eszJ2B0a();
        ReentrantLock reentrantLock = uTIfLNK0;
        reentrantLock.lock();
        try {
            if (this.dUI84 == 1) {
                qLLw0g.ivfTYNl(this);
                this.dUI84 = 3;
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Kuh1mAB7 mK94T(Kuh1mAB7 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new LNd998w(source);
    }

    public final void n84TFkA9() {
        long jRjljd6i = rjljd6i();
        boolean zOsx7Pl0E = osx7Pl0E();
        if (jRjljd6i != 0 || zOsx7Pl0E) {
            ReentrantLock reentrantLock = uTIfLNK0;
            reentrantLock.lock();
            try {
                if (this.dUI84 != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.dUI84 = 1;
                zPJpxWz.dUI84(this, jRjljd6i, zOsx7Pl0E);
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    public final IOException rJCQt16(IOException iOException) {
        return sMxPLer(iOException);
    }

    public IOException sMxPLer(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void eTQUrp() {
    }
}
