package p257ib;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CWlPQz9u {
    public static final /* synthetic */ AtomicIntegerFieldUpdater aXYSYCVY = AtomicIntegerFieldUpdater.newUpdater(CWlPQz9u.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public BgOcqi[] eszJ2B0a;

    public final BgOcqi aXYSYCVY() {
        BgOcqi[] bgOcqiArr = this.eszJ2B0a;
        if (bgOcqiArr != null) {
            return bgOcqiArr[0];
        }
        return null;
    }

    public final BgOcqi[] dUI84() {
        BgOcqi[] bgOcqiArr = this.eszJ2B0a;
        if (bgOcqiArr == null) {
            BgOcqi[] bgOcqiArr2 = new BgOcqi[4];
            this.eszJ2B0a = bgOcqiArr2;
            return bgOcqiArr2;
        }
        if (eLbhX59K() < bgOcqiArr.length) {
            return bgOcqiArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(bgOcqiArr, eLbhX59K() * 2);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        BgOcqi[] bgOcqiArr3 = (BgOcqi[]) objArrCopyOf;
        this.eszJ2B0a = bgOcqiArr3;
        return bgOcqiArr3;
    }

    public final int eLbhX59K() {
        return aXYSYCVY.get(this);
    }

    public final void eszJ2B0a(BgOcqi bgOcqi) {
        bgOcqi.dUI84(this);
        BgOcqi[] bgOcqiArrDUI84 = dUI84();
        int iELbhX59K = eLbhX59K();
        qLLw0g(iELbhX59K + 1);
        bgOcqiArrDUI84[iELbhX59K] = bgOcqi;
        bgOcqi.setIndex(iELbhX59K);
        uTIfLNK0(iELbhX59K);
    }

    public final boolean ivfTYNl() {
        return eLbhX59K() == 0;
    }

    public final boolean oZ7qYn(BgOcqi bgOcqi) {
        boolean z10;
        synchronized (this) {
            if (bgOcqi.osx7Pl0E() == null) {
                z10 = false;
            } else {
                rjljd6i(bgOcqi.getIndex());
                z10 = true;
            }
        }
        return z10;
    }

    public final BgOcqi osx7Pl0E() {
        BgOcqi bgOcqiAXYSYCVY;
        synchronized (this) {
            bgOcqiAXYSYCVY = aXYSYCVY();
        }
        return bgOcqiAXYSYCVY;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    public final void q1ORKN(int i10) {
        while (true) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            if (i12 >= eLbhX59K()) {
                return;
            }
            BgOcqi[] bgOcqiArr = this.eszJ2B0a;
            Intrinsics.checkNotNull(bgOcqiArr);
            int i13 = i11 + 2;
            if (i13 < eLbhX59K()) {
                BgOcqi bgOcqi = bgOcqiArr[i13];
                Intrinsics.checkNotNull(bgOcqi);
                BgOcqi bgOcqi2 = bgOcqiArr[i12];
                Intrinsics.checkNotNull(bgOcqi2);
                if (((Comparable) bgOcqi).compareTo(bgOcqi2) >= 0) {
                    i13 = i12;
                }
            } else {
                i13 = i12;
            }
            BgOcqi bgOcqi3 = bgOcqiArr[i10];
            Intrinsics.checkNotNull(bgOcqi3);
            BgOcqi bgOcqi4 = bgOcqiArr[i13];
            Intrinsics.checkNotNull(bgOcqi4);
            if (((Comparable) bgOcqi3).compareTo(bgOcqi4) <= 0) {
                return;
            }
            uYRSwDm(i10, i13);
            i10 = i13;
        }
    }

    public final void qLLw0g(int i10) {
        aXYSYCVY.set(this, i10);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    public final BgOcqi rjljd6i(int i10) {
        BgOcqi[] bgOcqiArr = this.eszJ2B0a;
        Intrinsics.checkNotNull(bgOcqiArr);
        qLLw0g(eLbhX59K() - 1);
        if (i10 < eLbhX59K()) {
            uYRSwDm(i10, eLbhX59K());
            int i11 = (i10 - 1) / 2;
            if (i10 > 0) {
                BgOcqi bgOcqi = bgOcqiArr[i10];
                Intrinsics.checkNotNull(bgOcqi);
                BgOcqi bgOcqi2 = bgOcqiArr[i11];
                Intrinsics.checkNotNull(bgOcqi2);
                if (((Comparable) bgOcqi).compareTo(bgOcqi2) < 0) {
                    uYRSwDm(i10, i11);
                    uTIfLNK0(i11);
                } else {
                    q1ORKN(i10);
                }
            } else {
                q1ORKN(i10);
            }
        }
        BgOcqi bgOcqi3 = bgOcqiArr[eLbhX59K()];
        Intrinsics.checkNotNull(bgOcqi3);
        bgOcqi3.dUI84(null);
        bgOcqi3.setIndex(-1);
        bgOcqiArr[eLbhX59K()] = null;
        return bgOcqi3;
    }

    public final void uTIfLNK0(int i10) {
        while (i10 > 0) {
            BgOcqi[] bgOcqiArr = this.eszJ2B0a;
            Intrinsics.checkNotNull(bgOcqiArr);
            int i11 = (i10 - 1) / 2;
            BgOcqi bgOcqi = bgOcqiArr[i11];
            Intrinsics.checkNotNull(bgOcqi);
            BgOcqi bgOcqi2 = bgOcqiArr[i10];
            Intrinsics.checkNotNull(bgOcqi2);
            if (((Comparable) bgOcqi).compareTo(bgOcqi2) <= 0) {
                return;
            }
            uYRSwDm(i10, i11);
            i10 = i11;
        }
    }

    public final void uYRSwDm(int i10, int i11) {
        BgOcqi[] bgOcqiArr = this.eszJ2B0a;
        Intrinsics.checkNotNull(bgOcqiArr);
        BgOcqi bgOcqi = bgOcqiArr[i11];
        Intrinsics.checkNotNull(bgOcqi);
        BgOcqi bgOcqi2 = bgOcqiArr[i10];
        Intrinsics.checkNotNull(bgOcqi2);
        bgOcqiArr[i10] = bgOcqi;
        bgOcqiArr[i11] = bgOcqi2;
        bgOcqi.setIndex(i10);
        bgOcqi2.setIndex(i11);
    }

    public final BgOcqi zPJpxWz() {
        BgOcqi bgOcqiRjljd6i;
        synchronized (this) {
            bgOcqiRjljd6i = eLbhX59K() > 0 ? rjljd6i(0) : null;
        }
        return bgOcqiRjljd6i;
    }
}
