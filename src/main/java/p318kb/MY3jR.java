package p318kb;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.FsJiNjAN;
import p257ib.EY5bX;
import p257ib.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements Executor, Closeable, AutoCloseable {
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    public final p318kb.LNd998w fdmP9GD;
    public final long gmzPK;
    public final int njNibPNp;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;
    public final int vo5p9AUA;
    public final PGzD6265 vskcqLTQ;
    public final p318kb.LNd998w xINpNt2d;
    public final String zYD7SXW6;
    public static final C1489MY3jR pz7TsV = new C1489MY3jR(null);
    public static final /* synthetic */ AtomicLongFieldUpdater dNE3s = AtomicLongFieldUpdater.newUpdater(MY3jR.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater i2VlO = AtomicLongFieldUpdater.newUpdater(MY3jR.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater zigsCJW = AtomicIntegerFieldUpdater.newUpdater(MY3jR.class, "_isTerminated$volatile");
    public static final EY5bX ca3iT = new EY5bX("NOT_IN_STACK");

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.values().length];
            try {
                iArr[LNd998w.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LNd998w.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LNd998w.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LNd998w.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LNd998w.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LNd998w> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: kb.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1489MY3jR {
        public /* synthetic */ C1489MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1489MY3jR() {
        }
    }

    public MY3jR(int i10, int i11, long j10, String str) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = j10;
        this.zYD7SXW6 = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 > 0) {
            this.xINpNt2d = new p318kb.LNd998w();
            this.fdmP9GD = new p318kb.LNd998w();
            this.vskcqLTQ = new PGzD6265((i10 + 1) * 2);
            this.controlState$volatile = ((long) i10) << 42;
            return;
        }
        throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
    }

    public static /* synthetic */ boolean jdF33N(MY3jR mY3jR, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = i2VlO.get(mY3jR);
        }
        return mY3jR.eTQUrp(j10);
    }

    public static final /* synthetic */ AtomicLongFieldUpdater qLLw0g() {
        return i2VlO;
    }

    public static /* synthetic */ void zPJpxWz(MY3jR mY3jR, Runnable runnable, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        mY3jR.rjljd6i(runnable, z10, z11);
    }

    public final void bsO5Vo() {
        if (gA0EO() || jdF33N(this, 0L, 1, null)) {
            return;
        }
        gA0EO();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        oyaOvpOs(10000L);
    }

    public final GU39Hcg dUI84(Runnable runnable, boolean z10) {
        long jEszJ2B0a = JQAVH.osx7Pl0E.eszJ2B0a();
        if (!(runnable instanceof GU39Hcg)) {
            return JQAVH.aXYSYCVY(runnable, jEszJ2B0a, z10);
        }
        GU39Hcg gU39Hcg = (GU39Hcg) runnable;
        gU39Hcg.njNibPNp = jEszJ2B0a;
        gU39Hcg.vo5p9AUA = z10;
        return gU39Hcg;
    }

    public final boolean eTQUrp(long j10) {
        if (RangesKt.coerceAtLeast(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0) < this.njNibPNp) {
            int iOsx7Pl0E = osx7Pl0E();
            if (iOsx7Pl0E == 1 && this.njNibPNp > 1) {
                osx7Pl0E();
            }
            if (iOsx7Pl0E > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        zPJpxWz(this, runnable, false, false, 6, null);
    }

    public final boolean gA0EO() {
        RFQ3AA8 rfq3aa8Yxejkub;
        do {
            rfq3aa8Yxejkub = yxejkub();
            if (rfq3aa8Yxejkub == null) {
                return false;
            }
        } while (!RFQ3AA8.dNE3s.compareAndSet(rfq3aa8Yxejkub, -1, 0));
        LockSupport.unpark(rfq3aa8Yxejkub);
        return true;
    }

    public final boolean isTerminated() {
        return zigsCJW.get(this) == 1;
    }

    public final boolean ivfTYNl(GU39Hcg gU39Hcg) {
        return gU39Hcg.vo5p9AUA ? this.fdmP9GD.eszJ2B0a(gU39Hcg) : this.xINpNt2d.eszJ2B0a(gU39Hcg);
    }

    public final void jAM6dcNA(RFQ3AA8 rfq3aa8, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = dNE3s;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iUYRSwDm = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (iUYRSwDm == i10) {
                iUYRSwDm = i11 == 0 ? uYRSwDm(rfq3aa8) : i11;
            }
            if (iUYRSwDm >= 0) {
                if (dNE3s.compareAndSet(this, j10, j11 | ((long) iUYRSwDm))) {
                    return;
                }
            }
        }
    }

    public final GU39Hcg mK94T(RFQ3AA8 rfq3aa8, GU39Hcg gU39Hcg, boolean z10) {
        LNd998w lNd998w;
        if (rfq3aa8 == null || (lNd998w = rfq3aa8.gmzPK) == LNd998w.TERMINATED) {
            return gU39Hcg;
        }
        if (!gU39Hcg.vo5p9AUA && lNd998w == LNd998w.BLOCKING) {
            return gU39Hcg;
        }
        rfq3aa8.vskcqLTQ = true;
        return rfq3aa8.njNibPNp.eszJ2B0a(gU39Hcg, z10);
    }

    public final void n84TFkA9(long j10) {
        if (gA0EO() || eTQUrp(j10)) {
            return;
        }
        gA0EO();
    }

    public final RFQ3AA8 oZ7qYn() {
        Thread threadCurrentThread = Thread.currentThread();
        RFQ3AA8 rfq3aa8 = threadCurrentThread instanceof RFQ3AA8 ? (RFQ3AA8) threadCurrentThread : null;
        if (rfq3aa8 == null || !Intrinsics.areEqual(MY3jR.this, this)) {
            return null;
        }
        return rfq3aa8;
    }

    public final int osx7Pl0E() {
        synchronized (this.vskcqLTQ) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j10 = i2VlO.get(this);
                int i10 = (int) (j10 & 2097151);
                int iCoerceAtLeast = RangesKt.coerceAtLeast(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
                if (iCoerceAtLeast >= this.njNibPNp) {
                    return 0;
                }
                if (i10 >= this.vo5p9AUA) {
                    return 0;
                }
                int i11 = ((int) (qLLw0g().get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.vskcqLTQ.aXYSYCVY(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this, i11);
                this.vskcqLTQ.eLbhX59K(i11, rfq3aa8);
                if (i11 != ((int) (2097151 & i2VlO.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = iCoerceAtLeast + 1;
                rfq3aa8.start();
                return i12;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    public final void oyaOvpOs(long j10) throws InterruptedException {
        int i10;
        GU39Hcg gU39HcgIvfTYNl;
        if (zigsCJW.compareAndSet(this, 0, 1)) {
            RFQ3AA8 rfq3aa8OZ7qYn = oZ7qYn();
            synchronized (this.vskcqLTQ) {
                i10 = (int) (qLLw0g().get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    Object objAXYSYCVY = this.vskcqLTQ.aXYSYCVY(i11);
                    Intrinsics.checkNotNull(objAXYSYCVY);
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) objAXYSYCVY;
                    if (rfq3aa8 != rfq3aa8OZ7qYn) {
                        while (rfq3aa8.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(rfq3aa8);
                            rfq3aa8.join(j10);
                        }
                        rfq3aa8.njNibPNp.zPJpxWz(this.fdmP9GD);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.fdmP9GD.aXYSYCVY();
            this.xINpNt2d.aXYSYCVY();
            while (true) {
                if (rfq3aa8OZ7qYn == null) {
                    gU39HcgIvfTYNl = (GU39Hcg) this.xINpNt2d.ivfTYNl();
                    if (gU39HcgIvfTYNl == null && (gU39HcgIvfTYNl = (GU39Hcg) this.fdmP9GD.ivfTYNl()) == null) {
                        break;
                    }
                } else {
                    gU39HcgIvfTYNl = rfq3aa8OZ7qYn.ivfTYNl(true);
                    if (gU39HcgIvfTYNl == null) {
                        gU39HcgIvfTYNl = (GU39Hcg) this.xINpNt2d.ivfTYNl();
                        if (gU39HcgIvfTYNl == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                rtsRj(gU39HcgIvfTYNl);
            }
            if (rfq3aa8OZ7qYn != null) {
                rfq3aa8OZ7qYn.jAM6dcNA(LNd998w.TERMINATED);
            }
            dNE3s.set(this, 0L);
            i2VlO.set(this, 0L);
        }
    }

    public final boolean rJCQt16(RFQ3AA8 rfq3aa8) {
        long j10;
        int iOsx7Pl0E;
        if (rfq3aa8.dUI84() != ca3iT) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = dNE3s;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            iOsx7Pl0E = rfq3aa8.osx7Pl0E();
            rfq3aa8.yxejkub(this.vskcqLTQ.aXYSYCVY((int) (2097151 & j10)));
        } while (!dNE3s.compareAndSet(this, j10, ((2097152 + j10) & (-2097152)) | ((long) iOsx7Pl0E)));
        return true;
    }

    public final void rjljd6i(Runnable runnable, boolean z10, boolean z11) {
        kotlinx.coroutines.RFQ3AA8.eszJ2B0a();
        GU39Hcg gU39HcgDUI84 = dUI84(runnable, z10);
        boolean z12 = gU39HcgDUI84.vo5p9AUA;
        long jAddAndGet = z12 ? i2VlO.addAndGet(this, 2097152L) : 0L;
        GU39Hcg gU39HcgMK94T = mK94T(oZ7qYn(), gU39HcgDUI84, z11);
        if (gU39HcgMK94T != null && !ivfTYNl(gU39HcgMK94T)) {
            throw new RejectedExecutionException(this.zYD7SXW6 + " was terminated");
        }
        if (z12) {
            n84TFkA9(jAddAndGet);
        } else {
            bsO5Vo();
        }
    }

    public final void rtsRj(GU39Hcg gU39Hcg) {
        try {
            gU39Hcg.run();
            kotlinx.coroutines.RFQ3AA8.eszJ2B0a();
        } catch (Throwable th2) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            } finally {
                kotlinx.coroutines.RFQ3AA8.eszJ2B0a();
            }
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iEszJ2B0a = this.vskcqLTQ.eszJ2B0a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iEszJ2B0a; i15++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.vskcqLTQ.aXYSYCVY(i15);
            if (rfq3aa8 != null) {
                int iRjljd6i = rfq3aa8.njNibPNp.rjljd6i();
                int i16 = AAnYcst.eszJ2B0a[rfq3aa8.gmzPK.ordinal()];
                if (i16 == 1) {
                    i12++;
                } else if (i16 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iRjljd6i);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i16 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(iRjljd6i);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i16 == 4) {
                    i13++;
                    if (iRjljd6i > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(iRjljd6i);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i16 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i14++;
                }
            }
        }
        long j10 = i2VlO.get(this);
        return this.zYD7SXW6 + '@' + FsJiNjAN.aXYSYCVY(this) + "[Pool Size {core = " + this.njNibPNp + ", max = " + this.vo5p9AUA + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.xINpNt2d.eLbhX59K() + ", global blocking queue size = " + this.fdmP9GD.eLbhX59K() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.njNibPNp - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    public final int uYRSwDm(RFQ3AA8 rfq3aa8) {
        Object objDUI84 = rfq3aa8.dUI84();
        while (objDUI84 != ca3iT) {
            if (objDUI84 == null) {
                return 0;
            }
            RFQ3AA8 rfq3aa9 = (RFQ3AA8) objDUI84;
            int iOsx7Pl0E = rfq3aa9.osx7Pl0E();
            if (iOsx7Pl0E != 0) {
                return iOsx7Pl0E;
            }
            objDUI84 = rfq3aa9.dUI84();
        }
        return -1;
    }

    public final RFQ3AA8 yxejkub() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = dNE3s;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.vskcqLTQ.aXYSYCVY((int) (2097151 & j10));
            if (rfq3aa8 == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int iUYRSwDm = uYRSwDm(rfq3aa8);
            if (iUYRSwDm >= 0 && dNE3s.compareAndSet(this, j10, ((long) iUYRSwDm) | j11)) {
                rfq3aa8.yxejkub(ca3iT);
                return rfq3aa8;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends Thread {
        public static final /* synthetic */ AtomicIntegerFieldUpdater dNE3s = AtomicIntegerFieldUpdater.newUpdater(RFQ3AA8.class, "workerCtl$volatile");
        public int fdmP9GD;
        public LNd998w gmzPK;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        public final Bv3FS njNibPNp;
        public final Ref.ObjectRef vo5p9AUA;
        public boolean vskcqLTQ;
        private volatile /* synthetic */ int workerCtl$volatile;
        public long xINpNt2d;
        public long zYD7SXW6;

        public RFQ3AA8() {
            setDaemon(true);
            setContextClassLoader(MY3jR.this.getClass().getClassLoader());
            this.njNibPNp = new Bv3FS();
            this.vo5p9AUA = new Ref.ObjectRef();
            this.gmzPK = LNd998w.DORMANT;
            this.nextParkedWorker = MY3jR.ca3iT;
            int iNanoTime = (int) System.nanoTime();
            this.fdmP9GD = iNanoTime == 0 ? 42 : iNanoTime;
        }

        public final void aXYSYCVY(GU39Hcg gU39Hcg) {
            this.zYD7SXW6 = 0L;
            if (this.gmzPK == LNd998w.PARKING) {
                this.gmzPK = LNd998w.BLOCKING;
            }
            if (!gU39Hcg.vo5p9AUA) {
                MY3jR.this.rtsRj(gU39Hcg);
                return;
            }
            if (jAM6dcNA(LNd998w.BLOCKING)) {
                MY3jR.this.bsO5Vo();
            }
            MY3jR.this.rtsRj(gU39Hcg);
            MY3jR.qLLw0g().addAndGet(MY3jR.this, -2097152L);
            if (this.gmzPK != LNd998w.TERMINATED) {
                this.gmzPK = LNd998w.DORMANT;
            }
        }

        public final Object dUI84() {
            return this.nextParkedWorker;
        }

        public final GU39Hcg eLbhX59K(boolean z10) {
            GU39Hcg gU39HcgQ1ORKN;
            GU39Hcg gU39HcgQ1ORKN2;
            if (z10) {
                boolean z11 = zPJpxWz(MY3jR.this.njNibPNp * 2) == 0;
                if (z11 && (gU39HcgQ1ORKN2 = q1ORKN()) != null) {
                    return gU39HcgQ1ORKN2;
                }
                GU39Hcg gU39HcgQLLw0g = this.njNibPNp.qLLw0g();
                if (gU39HcgQLLw0g != null) {
                    return gU39HcgQLLw0g;
                }
                if (!z11 && (gU39HcgQ1ORKN = q1ORKN()) != null) {
                    return gU39HcgQ1ORKN;
                }
            } else {
                GU39Hcg gU39HcgQ1ORKN3 = q1ORKN();
                if (gU39HcgQ1ORKN3 != null) {
                    return gU39HcgQ1ORKN3;
                }
            }
            return rtsRj(3);
        }

        public final GU39Hcg ivfTYNl(boolean z10) {
            return mTWLV() ? eLbhX59K(z10) : zDWsfFRp();
        }

        public final boolean jAM6dcNA(LNd998w lNd998w) {
            LNd998w lNd998w2 = this.gmzPK;
            boolean z10 = lNd998w2 == LNd998w.CPU_ACQUIRED;
            if (z10) {
                MY3jR.qLLw0g().addAndGet(MY3jR.this, 4398046511104L);
            }
            if (lNd998w2 != lNd998w) {
                this.gmzPK = lNd998w;
            }
            return z10;
        }

        public final boolean mTWLV() {
            long j10;
            if (this.gmzPK == LNd998w.CPU_ACQUIRED) {
                return true;
            }
            MY3jR mY3jR = MY3jR.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterQLLw0g = MY3jR.qLLw0g();
            do {
                j10 = atomicLongFieldUpdaterQLLw0g.get(mY3jR);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!MY3jR.qLLw0g().compareAndSet(mY3jR, j10, j10 - 4398046511104L));
            this.gmzPK = LNd998w.CPU_ACQUIRED;
            return true;
        }

        public final int osx7Pl0E() {
            return this.indexInArray;
        }

        public final void oyaOvpOs() {
            MY3jR mY3jR = MY3jR.this;
            synchronized (mY3jR.vskcqLTQ) {
                try {
                    if (mY3jR.isTerminated()) {
                        return;
                    }
                    if (((int) (MY3jR.qLLw0g().get(mY3jR) & 2097151)) <= mY3jR.njNibPNp) {
                        return;
                    }
                    if (dNE3s.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        uYRSwDm(0);
                        mY3jR.jAM6dcNA(this, i10, 0);
                        int andDecrement = (int) (MY3jR.qLLw0g().getAndDecrement(mY3jR) & 2097151);
                        if (andDecrement != i10) {
                            Object objAXYSYCVY = mY3jR.vskcqLTQ.aXYSYCVY(andDecrement);
                            Intrinsics.checkNotNull(objAXYSYCVY);
                            RFQ3AA8 rfq3aa8 = (RFQ3AA8) objAXYSYCVY;
                            mY3jR.vskcqLTQ.eLbhX59K(i10, rfq3aa8);
                            rfq3aa8.uYRSwDm(i10);
                            mY3jR.jAM6dcNA(rfq3aa8, andDecrement, i10);
                        }
                        mY3jR.vskcqLTQ.eLbhX59K(andDecrement, null);
                        Unit unit = Unit.INSTANCE;
                        this.gmzPK = LNd998w.TERMINATED;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final GU39Hcg q1ORKN() {
            if (zPJpxWz(2) == 0) {
                GU39Hcg gU39Hcg = (GU39Hcg) MY3jR.this.xINpNt2d.ivfTYNl();
                return gU39Hcg != null ? gU39Hcg : (GU39Hcg) MY3jR.this.fdmP9GD.ivfTYNl();
            }
            GU39Hcg gU39Hcg2 = (GU39Hcg) MY3jR.this.fdmP9GD.ivfTYNl();
            return gU39Hcg2 != null ? gU39Hcg2 : (GU39Hcg) MY3jR.this.xINpNt2d.ivfTYNl();
        }

        public final void qLLw0g() {
            if (this.zYD7SXW6 == 0) {
                this.zYD7SXW6 = System.nanoTime() + MY3jR.this.gmzPK;
            }
            LockSupport.parkNanos(MY3jR.this.gmzPK);
            if (System.nanoTime() - this.zYD7SXW6 >= 0) {
                this.zYD7SXW6 = 0L;
                oyaOvpOs();
            }
        }

        public final void rJCQt16() {
            if (!rjljd6i()) {
                MY3jR.this.rJCQt16(this);
                return;
            }
            dNE3s.set(this, -1);
            while (rjljd6i() && dNE3s.get(this) == -1 && !MY3jR.this.isTerminated() && this.gmzPK != LNd998w.TERMINATED) {
                jAM6dcNA(LNd998w.PARKING);
                Thread.interrupted();
                qLLw0g();
            }
        }

        public final boolean rjljd6i() {
            return this.nextParkedWorker != MY3jR.ca3iT;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final GU39Hcg rtsRj(int i10) {
            int i11 = (int) (MY3jR.qLLw0g().get(MY3jR.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int iZPJpxWz = zPJpxWz(i11);
            MY3jR mY3jR = MY3jR.this;
            long jMin = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                iZPJpxWz++;
                if (iZPJpxWz > i11) {
                    iZPJpxWz = 1;
                }
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) mY3jR.vskcqLTQ.aXYSYCVY(iZPJpxWz);
                if (rfq3aa8 != null && rfq3aa8 != this) {
                    long jJAM6dcNA = rfq3aa8.njNibPNp.jAM6dcNA(i10, this.vo5p9AUA);
                    if (jJAM6dcNA == -1) {
                        Ref.ObjectRef objectRef = this.vo5p9AUA;
                        GU39Hcg gU39Hcg = (GU39Hcg) objectRef.element;
                        objectRef.element = null;
                        return gU39Hcg;
                    }
                    if (jJAM6dcNA > 0) {
                        jMin = Math.min(jMin, jJAM6dcNA);
                    }
                }
            }
            if (jMin == LongCompanionObject.MAX_VALUE) {
                jMin = 0;
            }
            this.xINpNt2d = jMin;
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            uTIfLNK0();
        }

        public final void uTIfLNK0() {
            loop0: while (true) {
                boolean z10 = false;
                while (true) {
                    if (MY3jR.this.isTerminated() || this.gmzPK == LNd998w.TERMINATED) {
                        break loop0;
                    }
                    GU39Hcg gU39HcgIvfTYNl = ivfTYNl(this.vskcqLTQ);
                    if (gU39HcgIvfTYNl != null) {
                        this.xINpNt2d = 0L;
                        aXYSYCVY(gU39HcgIvfTYNl);
                        break;
                    }
                    this.vskcqLTQ = false;
                    if (this.xINpNt2d == 0) {
                        rJCQt16();
                    } else {
                        if (z10) {
                            jAM6dcNA(LNd998w.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.xINpNt2d);
                            this.xINpNt2d = 0L;
                            break;
                        }
                        z10 = true;
                    }
                }
            }
            jAM6dcNA(LNd998w.TERMINATED);
        }

        public final void uYRSwDm(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(MY3jR.this.zYD7SXW6);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void yxejkub(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final GU39Hcg zDWsfFRp() {
            GU39Hcg gU39HcgQ1ORKN = this.njNibPNp.q1ORKN();
            if (gU39HcgQ1ORKN != null) {
                return gU39HcgQ1ORKN;
            }
            GU39Hcg gU39Hcg = (GU39Hcg) MY3jR.this.fdmP9GD.ivfTYNl();
            return gU39Hcg == null ? rtsRj(1) : gU39Hcg;
        }

        public final int zPJpxWz(int i10) {
            int i11 = this.fdmP9GD;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.fdmP9GD = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & IntCompanionObject.MAX_VALUE) % i10;
        }

        public RFQ3AA8(MY3jR mY3jR, int i10) {
            this();
            uYRSwDm(i10);
        }
    }
}
