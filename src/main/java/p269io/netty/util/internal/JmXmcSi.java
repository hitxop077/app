package p269io.netty.util.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p269io.netty.util.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class JmXmcSi {
    public static long eszJ2B0a(Class cls, String str) {
        try {
            if (U080F.sVizei()) {
                return U080F.cNOKsX(cls.getDeclaredField(str));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public static int mTWLV(int i10, int i11) {
        if (i10 == 2 || i10 == 4 || (i10 & 1) == 0) {
            return i10 >>> 1;
        }
        throw new SFMiYa(0, -i11);
    }

    public static int osx7Pl0E(int i10) {
        if (i10 == 2 || i10 == 4 || (i10 & 1) == 0) {
            return i10 >>> 1;
        }
        return 0;
    }

    public final int aXYSYCVY() {
        return 2;
    }

    public final int dUI84(p269io.netty.util.JmXmcSi jmXmcSi) {
        return osx7Pl0E(rtsRj().get(jmXmcSi));
    }

    public final boolean eLbhX59K(p269io.netty.util.JmXmcSi jmXmcSi) {
        long jJAM6dcNA = jAM6dcNA();
        int iJdF33N = jJAM6dcNA != -1 ? U080F.jdF33N(jmXmcSi, jJAM6dcNA) : rtsRj().get(jmXmcSi);
        return iJdF33N == 2 || iJdF33N == 4 || iJdF33N == 6 || iJdF33N == 8 || (iJdF33N & 1) == 0;
    }

    public final int ivfTYNl(p269io.netty.util.JmXmcSi jmXmcSi) {
        long jJAM6dcNA = jAM6dcNA();
        return jJAM6dcNA != -1 ? U080F.jdF33N(jmXmcSi, jJAM6dcNA) : rtsRj().get(jmXmcSi);
    }

    public abstract long jAM6dcNA();

    public final boolean oZ7qYn(p269io.netty.util.JmXmcSi jmXmcSi) {
        int iIvfTYNl = ivfTYNl(jmXmcSi);
        if (iIvfTYNl == 2) {
            return rJCQt16(jmXmcSi, 2) || uYRSwDm(jmXmcSi, 1);
        }
        return zDWsfFRp(jmXmcSi, 1, iIvfTYNl, mTWLV(iIvfTYNl, 1));
    }

    public final p269io.netty.util.JmXmcSi q1ORKN(p269io.netty.util.JmXmcSi jmXmcSi, int i10) {
        return uTIfLNK0(jmXmcSi, i10, VVpVRy.osx7Pl0E(i10, "increment") << 1);
    }

    public final p269io.netty.util.JmXmcSi qLLw0g(p269io.netty.util.JmXmcSi jmXmcSi) {
        return uTIfLNK0(jmXmcSi, 1, 2);
    }

    public final boolean rJCQt16(p269io.netty.util.JmXmcSi jmXmcSi, int i10) {
        return rtsRj().compareAndSet(jmXmcSi, i10, 1);
    }

    public final boolean rjljd6i(p269io.netty.util.JmXmcSi jmXmcSi, int i10) {
        int iIvfTYNl = ivfTYNl(jmXmcSi);
        int iMTWLV = mTWLV(iIvfTYNl, VVpVRy.osx7Pl0E(i10, "decrement"));
        if (i10 == iMTWLV) {
            return rJCQt16(jmXmcSi, iIvfTYNl) || uYRSwDm(jmXmcSi, i10);
        }
        return zDWsfFRp(jmXmcSi, i10, iIvfTYNl, iMTWLV);
    }

    public abstract AtomicIntegerFieldUpdater rtsRj();

    public final p269io.netty.util.JmXmcSi uTIfLNK0(p269io.netty.util.JmXmcSi jmXmcSi, int i10, int i11) {
        int andAdd = rtsRj().getAndAdd(jmXmcSi, i11);
        if (andAdd != 2 && andAdd != 4 && (andAdd & 1) != 0) {
            throw new SFMiYa(0, i10);
        }
        if ((andAdd > 0 || andAdd + i11 < 0) && (andAdd < 0 || andAdd + i11 >= andAdd)) {
            return jmXmcSi;
        }
        rtsRj().getAndAdd(jmXmcSi, -i11);
        throw new SFMiYa(osx7Pl0E(andAdd), i10);
    }

    public final boolean uYRSwDm(p269io.netty.util.JmXmcSi jmXmcSi, int i10) {
        while (true) {
            int i11 = rtsRj().get(jmXmcSi);
            int iMTWLV = mTWLV(i11, i10);
            if (i10 == iMTWLV) {
                if (rJCQt16(jmXmcSi, i11)) {
                    return true;
                }
            } else {
                if (i10 >= iMTWLV) {
                    throw new SFMiYa(iMTWLV, -i10);
                }
                if (rtsRj().compareAndSet(jmXmcSi, i11, i11 - (i10 << 1))) {
                    return false;
                }
            }
            Thread.yield();
        }
    }

    public void yxejkub(p269io.netty.util.JmXmcSi jmXmcSi) {
        long jJAM6dcNA = jAM6dcNA();
        if (jJAM6dcNA == -1) {
            rtsRj().set(jmXmcSi, aXYSYCVY());
        } else {
            U080F.r5PETn(jmXmcSi, jJAM6dcNA, aXYSYCVY());
        }
    }

    public final boolean zDWsfFRp(p269io.netty.util.JmXmcSi jmXmcSi, int i10, int i11, int i12) {
        if (i10 >= i12 || !rtsRj().compareAndSet(jmXmcSi, i11, i11 - (i10 << 1))) {
            return uYRSwDm(jmXmcSi, i10);
        }
        return false;
    }

    public final void zPJpxWz(p269io.netty.util.JmXmcSi jmXmcSi) {
        rtsRj().lazySet(jmXmcSi, aXYSYCVY());
    }
}
