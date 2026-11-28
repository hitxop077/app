package p318kb;

import androidx.concurrent.futures.AAnYcst;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref;
import p738ya.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS {
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    public final AtomicReferenceArray eszJ2B0a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater aXYSYCVY = AtomicReferenceFieldUpdater.newUpdater(Bv3FS.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater eLbhX59K = AtomicIntegerFieldUpdater.newUpdater(Bv3FS.class, "producerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater zDWsfFRp = AtomicIntegerFieldUpdater.newUpdater(Bv3FS.class, "consumerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater ivfTYNl = AtomicIntegerFieldUpdater.newUpdater(Bv3FS.class, "blockingTasksInBuffer$volatile");

    public final GU39Hcg aXYSYCVY(GU39Hcg gU39Hcg) {
        if (ivfTYNl() == 127) {
            return gU39Hcg;
        }
        if (gU39Hcg.vo5p9AUA) {
            ivfTYNl.incrementAndGet(this);
        }
        int i10 = eLbhX59K.get(this) & 127;
        while (this.eszJ2B0a.get(i10) != null) {
            Thread.yield();
        }
        this.eszJ2B0a.lazySet(i10, gU39Hcg);
        eLbhX59K.incrementAndGet(this);
        return null;
    }

    public final void eLbhX59K(GU39Hcg gU39Hcg) {
        if (gU39Hcg == null || !gU39Hcg.vo5p9AUA) {
            return;
        }
        ivfTYNl.decrementAndGet(this);
    }

    public final GU39Hcg eszJ2B0a(GU39Hcg gU39Hcg, boolean z10) {
        if (z10) {
            return aXYSYCVY(gU39Hcg);
        }
        GU39Hcg gU39Hcg2 = (GU39Hcg) aXYSYCVY.getAndSet(this, gU39Hcg);
        if (gU39Hcg2 == null) {
            return null;
        }
        return aXYSYCVY(gU39Hcg2);
    }

    public final int ivfTYNl() {
        return eLbhX59K.get(this) - zDWsfFRp.get(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long jAM6dcNA(int i10, Ref.ObjectRef objectRef) {
        T tUTIfLNK0 = i10 == 3 ? uTIfLNK0() : mTWLV(i10);
        if (tUTIfLNK0 == 0) {
            return rtsRj(i10, objectRef);
        }
        objectRef.element = tUTIfLNK0;
        return -1L;
    }

    public final GU39Hcg mTWLV(int i10) {
        int i11 = zDWsfFRp.get(this);
        int i12 = eLbhX59K.get(this);
        boolean z10 = i10 == 1;
        while (i11 != i12) {
            if (z10 && ivfTYNl.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            GU39Hcg gU39HcgRJCQt16 = rJCQt16(i11, z10);
            if (gU39HcgRJCQt16 != null) {
                return gU39HcgRJCQt16;
            }
            i11 = i13;
        }
        return null;
    }

    public final GU39Hcg q1ORKN() {
        return yxejkub(true);
    }

    public final GU39Hcg qLLw0g() {
        GU39Hcg gU39Hcg = (GU39Hcg) aXYSYCVY.getAndSet(this, null);
        return gU39Hcg == null ? uTIfLNK0() : gU39Hcg;
    }

    public final GU39Hcg rJCQt16(int i10, boolean z10) {
        int i11 = i10 & 127;
        GU39Hcg gU39Hcg = (GU39Hcg) this.eszJ2B0a.get(i11);
        if (gU39Hcg == null || gU39Hcg.vo5p9AUA != z10 || !RFQ3AA8.eszJ2B0a(this.eszJ2B0a, i11, gU39Hcg, null)) {
            return null;
        }
        if (z10) {
            ivfTYNl.decrementAndGet(this);
        }
        return gU39Hcg;
    }

    public final int rjljd6i() {
        return aXYSYCVY.get(this) != null ? ivfTYNl() + 1 : ivfTYNl();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Object, kb.GU39Hcg] */
    public final long rtsRj(int i10, Ref.ObjectRef objectRef) {
        ?? r10;
        do {
            r10 = (GU39Hcg) aXYSYCVY.get(this);
            if (r10 == 0) {
                return -2L;
            }
            if (((r10.vo5p9AUA ? 1 : 2) & i10) == 0) {
                return -2L;
            }
            long jEszJ2B0a = JQAVH.osx7Pl0E.eszJ2B0a() - r10.njNibPNp;
            long j10 = JQAVH.aXYSYCVY;
            if (jEszJ2B0a < j10) {
                return j10 - jEszJ2B0a;
            }
        } while (!AAnYcst.eszJ2B0a(aXYSYCVY, this, r10, null));
        objectRef.element = r10;
        return -1L;
    }

    public final GU39Hcg uTIfLNK0() {
        GU39Hcg gU39Hcg;
        while (true) {
            int i10 = zDWsfFRp.get(this);
            if (i10 - eLbhX59K.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (zDWsfFRp.compareAndSet(this, i10, i10 + 1) && (gU39Hcg = (GU39Hcg) this.eszJ2B0a.getAndSet(i11, null)) != null) {
                eLbhX59K(gU39Hcg);
                return gU39Hcg;
            }
        }
    }

    public final boolean uYRSwDm(LNd998w lNd998w) {
        GU39Hcg gU39HcgUTIfLNK0 = uTIfLNK0();
        if (gU39HcgUTIfLNK0 == null) {
            return false;
        }
        lNd998w.eszJ2B0a(gU39HcgUTIfLNK0);
        return true;
    }

    public final GU39Hcg yxejkub(boolean z10) {
        GU39Hcg gU39Hcg;
        do {
            gU39Hcg = (GU39Hcg) aXYSYCVY.get(this);
            if (gU39Hcg == null || gU39Hcg.vo5p9AUA != z10) {
                int i10 = zDWsfFRp.get(this);
                int i11 = eLbhX59K.get(this);
                while (i10 != i11) {
                    if (z10 && ivfTYNl.get(this) == 0) {
                        return null;
                    }
                    i11--;
                    GU39Hcg gU39HcgRJCQt16 = rJCQt16(i11, z10);
                    if (gU39HcgRJCQt16 != null) {
                        return gU39HcgRJCQt16;
                    }
                }
                return null;
            }
        } while (!AAnYcst.eszJ2B0a(aXYSYCVY, this, gU39Hcg, null));
        return gU39Hcg;
    }

    public final void zPJpxWz(LNd998w lNd998w) {
        GU39Hcg gU39Hcg = (GU39Hcg) aXYSYCVY.getAndSet(this, null);
        if (gU39Hcg != null) {
            lNd998w.eszJ2B0a(gU39Hcg);
        }
        while (uYRSwDm(lNd998w)) {
        }
    }
}
