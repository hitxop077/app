package p257ib;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O5Z56VT6 {
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final boolean aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final /* synthetic */ AtomicReferenceArray zDWsfFRp;
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final /* synthetic */ AtomicReferenceFieldUpdater osx7Pl0E = AtomicReferenceFieldUpdater.newUpdater(O5Z56VT6.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater dUI84 = AtomicLongFieldUpdater.newUpdater(O5Z56VT6.class, "_state$volatile");
    public static final EY5bX oZ7qYn = new EY5bX("REMOVE_FROZEN");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int eszJ2B0a;

        public AAnYcst(int i10) {
            this.eszJ2B0a = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long aXYSYCVY(long j10, int i10) {
            return zDWsfFRp(j10, 1073741823L) | ((long) i10);
        }

        public final long eLbhX59K(long j10, int i10) {
            return zDWsfFRp(j10, 1152921503533105152L) | (((long) i10) << 30);
        }

        public final int eszJ2B0a(long j10) {
            return (j10 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long zDWsfFRp(long j10, long j11) {
            return j10 & (~j11);
        }

        public MY3jR() {
        }
    }

    public O5Z56VT6(int i10, boolean z10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
        int i11 = i10 - 1;
        this.eLbhX59K = i11;
        this.zDWsfFRp = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final O5Z56VT6 aXYSYCVY(long j10) {
        O5Z56VT6 o5z56vt6 = new O5Z56VT6(this.eszJ2B0a * 2, this.aXYSYCVY);
        int i10 = (int) (1073741823 & j10);
        int i11 = (int) ((1152921503533105152L & j10) >> 30);
        while (true) {
            int i12 = this.eLbhX59K;
            if ((i10 & i12) == (i12 & i11)) {
                dUI84.set(o5z56vt6, ivfTYNl.zDWsfFRp(j10, 1152921504606846976L));
                return o5z56vt6;
            }
            Object aAnYcst = osx7Pl0E().get(this.eLbhX59K & i10);
            if (aAnYcst == null) {
                aAnYcst = new AAnYcst(i10);
            }
            o5z56vt6.osx7Pl0E().set(o5z56vt6.eLbhX59K & i10, aAnYcst);
            i10++;
        }
    }

    public final int dUI84() {
        long j10 = dUI84.get(this);
        return (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j10))) & 1073741823;
    }

    public final O5Z56VT6 eLbhX59K(long j10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = osx7Pl0E;
        while (true) {
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) atomicReferenceFieldUpdater.get(this);
            if (o5z56vt6 != null) {
                return o5z56vt6;
            }
            androidx.concurrent.futures.AAnYcst.eszJ2B0a(osx7Pl0E, this, null, aXYSYCVY(j10));
        }
    }

    public final int eszJ2B0a(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = dUI84;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return ivfTYNl.eszJ2B0a(j10);
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.eLbhX59K;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (!this.aXYSYCVY && osx7Pl0E().get(i11 & i12) != null) {
                int i13 = this.eszJ2B0a;
                if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                    return 1;
                }
            } else if (dUI84.compareAndSet(this, j10, ivfTYNl.eLbhX59K(j10, (i11 + 1) & 1073741823))) {
                osx7Pl0E().set(i11 & i12, obj);
                O5Z56VT6 o5z56vt6IvfTYNl = this;
                while ((dUI84.get(o5z56vt6IvfTYNl) & 1152921504606846976L) != 0 && (o5z56vt6IvfTYNl = o5z56vt6IvfTYNl.q1ORKN().ivfTYNl(i11, obj)) != null) {
                }
                return 0;
            }
        }
    }

    public final O5Z56VT6 ivfTYNl(int i10, Object obj) {
        Object obj2 = osx7Pl0E().get(this.eLbhX59K & i10);
        if (!(obj2 instanceof AAnYcst) || ((AAnYcst) obj2).eszJ2B0a != i10) {
            return null;
        }
        osx7Pl0E().set(i10 & this.eLbhX59K, obj);
        return this;
    }

    public final /* synthetic */ AtomicReferenceArray osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public final O5Z56VT6 q1ORKN() {
        return eLbhX59K(qLLw0g());
    }

    public final long qLLw0g() {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = dUI84;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            j11 = 1152921504606846976L | j10;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j11));
        return j11;
    }

    public final Object uTIfLNK0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = dUI84;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j10) != 0) {
                return oZ7qYn;
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = this.eLbhX59K;
            if ((((int) ((1152921503533105152L & j10) >> 30)) & i11) == (i11 & i10)) {
                return null;
            }
            Object obj = osx7Pl0E().get(this.eLbhX59K & i10);
            if (obj == null) {
                if (this.aXYSYCVY) {
                    return null;
                }
            } else {
                if (obj instanceof AAnYcst) {
                    return null;
                }
                int i12 = (i10 + 1) & 1073741823;
                if (dUI84.compareAndSet(this, j10, ivfTYNl.aXYSYCVY(j10, i12))) {
                    osx7Pl0E().set(this.eLbhX59K & i10, null);
                    return obj;
                }
                if (this.aXYSYCVY) {
                    O5Z56VT6 o5z56vt6UYRSwDm = this;
                    do {
                        o5z56vt6UYRSwDm = o5z56vt6UYRSwDm.uYRSwDm(i10, i12);
                    } while (o5z56vt6UYRSwDm != null);
                    return obj;
                }
            }
        }
    }

    public final O5Z56VT6 uYRSwDm(int i10, int i11) {
        long j10;
        int i12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = dUI84;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            i12 = (int) (1073741823 & j10);
            if ((1152921504606846976L & j10) != 0) {
                return q1ORKN();
            }
        } while (!dUI84.compareAndSet(this, j10, ivfTYNl.aXYSYCVY(j10, i11)));
        osx7Pl0E().set(this.eLbhX59K & i12, null);
        return null;
    }

    public final boolean zDWsfFRp() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = dUI84;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, 2305843009213693952L | j10));
        return true;
    }

    public final boolean zPJpxWz() {
        long j10 = dUI84.get(this);
        return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }
}
