package kotlinx.coroutines;

import Z1.RXa.UMYqOM;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class VaiTyLF extends ROakya implements AL02fFI {
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater xINpNt2d = AtomicReferenceFieldUpdater.newUpdater(VaiTyLF.class, Object.class, UMYqOM.sfSPCgkuhGmPxFr);
    public static final /* synthetic */ AtomicReferenceFieldUpdater fdmP9GD = AtomicReferenceFieldUpdater.newUpdater(VaiTyLF.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater vskcqLTQ = AtomicIntegerFieldUpdater.newUpdater(VaiTyLF.class, "_isCompleted$volatile");

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class AAnYcst extends RFQ3AA8 {
        public final Runnable gmzPK;

        public AAnYcst(long j10, Runnable runnable) {
            super(j10);
            this.gmzPK = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.gmzPK.run();
        }

        @Override // kotlinx.coroutines.VaiTyLF.RFQ3AA8
        public String toString() {
            return super.toString() + this.gmzPK;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class LNd998w extends p257ib.CWlPQz9u {
        public long eLbhX59K;

        public LNd998w(long j10) {
            this.eLbhX59K = j10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public final class MY3jR extends RFQ3AA8 {
        public final SFMiYa gmzPK;

        public MY3jR(long j10, SFMiYa sFMiYa) {
            super(j10);
            this.gmzPK = sFMiYa;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.gmzPK.fk0tr(VaiTyLF.this, Unit.INSTANCE);
        }

        @Override // kotlinx.coroutines.VaiTyLF.RFQ3AA8
        public String toString() {
            return super.toString() + this.gmzPK;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static abstract class RFQ3AA8 implements Runnable, Comparable, IJQvNt, p257ib.BgOcqi {
        private volatile Object _heap;
        public long njNibPNp;
        public int vo5p9AUA = -1;

        public RFQ3AA8(long j10) {
            this.njNibPNp = j10;
        }

        @Override // p257ib.BgOcqi
        public void dUI84(p257ib.CWlPQz9u cWlPQz9u) {
            if (this._heap == BcXKTU.eszJ2B0a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = cWlPQz9u;
        }

        @Override // kotlinx.coroutines.IJQvNt
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == BcXKTU.eszJ2B0a) {
                        return;
                    }
                    LNd998w lNd998w = obj instanceof LNd998w ? (LNd998w) obj : null;
                    if (lNd998w != null) {
                        lNd998w.oZ7qYn(this);
                    }
                    this._heap = BcXKTU.eszJ2B0a;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p257ib.BgOcqi
        public int getIndex() {
            return this.vo5p9AUA;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public int compareTo(RFQ3AA8 rfq3aa8) {
            long j10 = this.njNibPNp - rfq3aa8.njNibPNp;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        @Override // p257ib.BgOcqi
        public p257ib.CWlPQz9u osx7Pl0E() {
            Object obj = this._heap;
            if (obj instanceof p257ib.CWlPQz9u) {
                return (p257ib.CWlPQz9u) obj;
            }
            return null;
        }

        public final int rjljd6i(long j10, LNd998w lNd998w, VaiTyLF vaiTyLF) {
            synchronized (this) {
                if (this._heap == BcXKTU.eszJ2B0a) {
                    return 2;
                }
                synchronized (lNd998w) {
                    try {
                        RFQ3AA8 rfq3aa8 = (RFQ3AA8) lNd998w.aXYSYCVY();
                        if (vaiTyLF.yxejkub()) {
                            return 1;
                        }
                        if (rfq3aa8 == null) {
                            lNd998w.eLbhX59K = j10;
                        } else {
                            long j11 = rfq3aa8.njNibPNp;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - lNd998w.eLbhX59K > 0) {
                                lNd998w.eLbhX59K = j10;
                            }
                        }
                        long j12 = this.njNibPNp;
                        long j13 = lNd998w.eLbhX59K;
                        if (j12 - j13 < 0) {
                            this.njNibPNp = j13;
                        }
                        lNd998w.eszJ2B0a(this);
                        return 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // p257ib.BgOcqi
        public void setIndex(int i10) {
            this.vo5p9AUA = i10;
        }

        public String toString() {
            return "Delayed[nanos=" + this.njNibPNp + ']';
        }

        public final boolean zPJpxWz(long j10) {
            return j10 - this.njNibPNp >= 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean yxejkub() {
        return vskcqLTQ.get(this) == 1;
    }

    public final void bYzRfh() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = xINpNt2d;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(xINpNt2d, this, null, BcXKTU.aXYSYCVY)) {
                    return;
                }
            } else if (obj instanceof p257ib.O5Z56VT6) {
                ((p257ib.O5Z56VT6) obj).zDWsfFRp();
                return;
            } else {
                if (obj == BcXKTU.aXYSYCVY) {
                    return;
                }
                p257ib.O5Z56VT6 o5z56vt6 = new p257ib.O5Z56VT6(8, true);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                o5z56vt6.eszJ2B0a((Runnable) obj);
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(xINpNt2d, this, obj, o5z56vt6)) {
                    return;
                }
            }
        }
    }

    public void e0iijGfH(Runnable runnable) {
        xtDvlagA();
        if (k3b39g5(runnable)) {
            jQ1un5PA();
        } else {
            Kuh1mAB7.pz7TsV.e0iijGfH(runnable);
        }
    }

    public final Runnable fDw2PHn() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = xINpNt2d;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof p257ib.O5Z56VT6) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                p257ib.O5Z56VT6 o5z56vt6 = (p257ib.O5Z56VT6) obj;
                Object objUTIfLNK0 = o5z56vt6.uTIfLNK0();
                if (objUTIfLNK0 != p257ib.O5Z56VT6.oZ7qYn) {
                    return (Runnable) objUTIfLNK0;
                }
                androidx.concurrent.futures.AAnYcst.eszJ2B0a(xINpNt2d, this, obj, o5z56vt6.q1ORKN());
            } else {
                if (obj == BcXKTU.aXYSYCVY) {
                    return null;
                }
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(xINpNt2d, this, obj, null)) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public final void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        e0iijGfH(runnable);
    }

    public final void jAMNa31d() {
        RFQ3AA8 rfq3aa8;
        kotlinx.coroutines.RFQ3AA8.eszJ2B0a();
        long jNanoTime = System.nanoTime();
        while (true) {
            LNd998w lNd998w = (LNd998w) fdmP9GD.get(this);
            if (lNd998w == null || (rfq3aa8 = (RFQ3AA8) lNd998w.zPJpxWz()) == null) {
                return;
            } else {
                hFmLjv(jNanoTime, rfq3aa8);
            }
        }
    }

    @Override // kotlinx.coroutines.PNhZ1c
    public long k1RnCK1W() {
        RFQ3AA8 rfq3aa8;
        if (super.k1RnCK1W() == 0) {
            return 0L;
        }
        Object obj = xINpNt2d.get(this);
        if (obj != null) {
            if (!(obj instanceof p257ib.O5Z56VT6)) {
                if (obj == BcXKTU.aXYSYCVY) {
                    return LongCompanionObject.MAX_VALUE;
                }
                return 0L;
            }
            if (!((p257ib.O5Z56VT6) obj).zPJpxWz()) {
                return 0L;
            }
        }
        LNd998w lNd998w = (LNd998w) fdmP9GD.get(this);
        if (lNd998w == null || (rfq3aa8 = (RFQ3AA8) lNd998w.osx7Pl0E()) == null) {
            return LongCompanionObject.MAX_VALUE;
        }
        long j10 = rfq3aa8.njNibPNp;
        kotlinx.coroutines.RFQ3AA8.eszJ2B0a();
        return RangesKt.coerceAtLeast(j10 - System.nanoTime(), 0L);
    }

    public final boolean k3b39g5(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = xINpNt2d;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (yxejkub()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(xINpNt2d, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof p257ib.O5Z56VT6) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                p257ib.O5Z56VT6 o5z56vt6 = (p257ib.O5Z56VT6) obj;
                int iEszJ2B0a = o5z56vt6.eszJ2B0a(runnable);
                if (iEszJ2B0a == 0) {
                    return true;
                }
                if (iEszJ2B0a == 1) {
                    androidx.concurrent.futures.AAnYcst.eszJ2B0a(xINpNt2d, this, obj, o5z56vt6.q1ORKN());
                } else if (iEszJ2B0a == 2) {
                    return false;
                }
            } else {
                if (obj == BcXKTU.aXYSYCVY) {
                    return false;
                }
                p257ib.O5Z56VT6 o5z56vt7 = new p257ib.O5Z56VT6(8, true);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Runnable");
                o5z56vt7.eszJ2B0a((Runnable) obj);
                o5z56vt7.eszJ2B0a(runnable);
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(xINpNt2d, this, obj, o5z56vt7)) {
                    return true;
                }
            }
        }
    }

    public final void kHUok5hr(boolean z10) {
        vskcqLTQ.set(this, z10 ? 1 : 0);
    }

    @Override // kotlinx.coroutines.AL02fFI
    public void osx7Pl0E(long j10, SFMiYa sFMiYa) {
        long jELbhX59K = BcXKTU.eLbhX59K(j10);
        if (jELbhX59K < DurationKt.MAX_MILLIS) {
            kotlinx.coroutines.RFQ3AA8.eszJ2B0a();
            long jNanoTime = System.nanoTime();
            MY3jR mY3jR = new MY3jR(jELbhX59K + jNanoTime, sFMiYa);
            vY04b(jNanoTime, mY3jR);
            NUIvmoc.eszJ2B0a(sFMiYa, mY3jR);
        }
    }

    public boolean owktvLvb() {
        if (!r5PETn()) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) fdmP9GD.get(this);
        if (lNd998w != null && !lNd998w.ivfTYNl()) {
            return false;
        }
        Object obj = xINpNt2d.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof p257ib.O5Z56VT6) {
            return ((p257ib.O5Z56VT6) obj).zPJpxWz();
        }
        return obj == BcXKTU.aXYSYCVY;
    }

    public final void pRC4y() {
        xINpNt2d.set(this, null);
        fdmP9GD.set(this, null);
    }

    @Override // kotlinx.coroutines.PNhZ1c
    public long rD35B() {
        if (pwNLHN6()) {
            return 0L;
        }
        xtDvlagA();
        Runnable runnableFDw2PHn = fDw2PHn();
        if (runnableFDw2PHn == null) {
            return k1RnCK1W();
        }
        runnableFDw2PHn.run();
        return 0L;
    }

    public IJQvNt rJCQt16(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        return AL02fFI.MY3jR.eszJ2B0a(this, j10, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.PNhZ1c
    public void shutdown() {
        DuA2vx.eszJ2B0a.eLbhX59K();
        kHUok5hr(true);
        bYzRfh();
        while (rD35B() <= 0) {
        }
        jAMNa31d();
    }

    public final int t6NhO2(long j10, RFQ3AA8 rfq3aa8) {
        if (yxejkub()) {
            return 1;
        }
        LNd998w lNd998w = (LNd998w) fdmP9GD.get(this);
        if (lNd998w == null) {
            androidx.concurrent.futures.AAnYcst.eszJ2B0a(fdmP9GD, this, null, new LNd998w(j10));
            Object obj = fdmP9GD.get(this);
            Intrinsics.checkNotNull(obj);
            lNd998w = (LNd998w) obj;
        }
        return rfq3aa8.rjljd6i(j10, lNd998w, this);
    }

    public final void vY04b(long j10, RFQ3AA8 rfq3aa8) {
        int iT6NhO2 = t6NhO2(j10, rfq3aa8);
        if (iT6NhO2 == 0) {
            if (zY0gbzI(rfq3aa8)) {
                jQ1un5PA();
            }
        } else if (iT6NhO2 == 1) {
            hFmLjv(j10, rfq3aa8);
        } else if (iT6NhO2 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    public final void xtDvlagA() {
        p257ib.BgOcqi bgOcqiRjljd6i;
        LNd998w lNd998w = (LNd998w) fdmP9GD.get(this);
        if (lNd998w == null || lNd998w.ivfTYNl()) {
            return;
        }
        kotlinx.coroutines.RFQ3AA8.eszJ2B0a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (lNd998w) {
                try {
                    p257ib.BgOcqi bgOcqiAXYSYCVY = lNd998w.aXYSYCVY();
                    bgOcqiRjljd6i = null;
                    if (bgOcqiAXYSYCVY != null) {
                        RFQ3AA8 rfq3aa8 = (RFQ3AA8) bgOcqiAXYSYCVY;
                        bgOcqiRjljd6i = rfq3aa8.zPJpxWz(jNanoTime) ? k3b39g5(rfq3aa8) : false ? lNd998w.rjljd6i(0) : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (((RFQ3AA8) bgOcqiRjljd6i) != null);
    }

    public final boolean zY0gbzI(RFQ3AA8 rfq3aa8) {
        LNd998w lNd998w = (LNd998w) fdmP9GD.get(this);
        return (lNd998w != null ? (RFQ3AA8) lNd998w.osx7Pl0E() : null) == rfq3aa8;
    }

    public final IJQvNt znIff(long j10, Runnable runnable) {
        long jELbhX59K = BcXKTU.eLbhX59K(j10);
        if (jELbhX59K >= DurationKt.MAX_MILLIS) {
            return CadWAic.njNibPNp;
        }
        kotlinx.coroutines.RFQ3AA8.eszJ2B0a();
        long jNanoTime = System.nanoTime();
        AAnYcst aAnYcst = new AAnYcst(jELbhX59K + jNanoTime, runnable);
        vY04b(jNanoTime, aAnYcst);
        return aAnYcst;
    }
}
