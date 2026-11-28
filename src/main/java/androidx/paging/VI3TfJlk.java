package androidx.paging;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk {
    public int aXYSYCVY;
    public int eszJ2B0a;
    public LksRT6 ivfTYNl;
    public boolean osx7Pl0E;
    public final ArrayDeque eLbhX59K = new ArrayDeque();
    public final GMtmhHQ zDWsfFRp = new GMtmhHQ();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RkdvoZ.values().length];
            try {
                iArr[RkdvoZ.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RkdvoZ.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RkdvoZ.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final List aXYSYCVY() {
        if (!this.osx7Pl0E) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        LksRT6 lksRT6ZDWsfFRp = this.zDWsfFRp.zDWsfFRp();
        if (this.eLbhX59K.isEmpty()) {
            arrayList.add(new RNKsLmd.RFQ3AA8(lksRT6ZDWsfFRp, this.ivfTYNl));
            return arrayList;
        }
        arrayList.add(RNKsLmd.AAnYcst.dUI84.eLbhX59K(CollectionsKt.toList(this.eLbhX59K), this.eszJ2B0a, this.aXYSYCVY, lksRT6ZDWsfFRp, this.ivfTYNl));
        return arrayList;
    }

    public final void eLbhX59K(RNKsLmd.AAnYcst aAnYcst) {
        this.zDWsfFRp.aXYSYCVY(aAnYcst.uTIfLNK0());
        this.ivfTYNl = aAnYcst.rjljd6i();
        int i10 = MY3jR.eszJ2B0a[aAnYcst.oZ7qYn().ordinal()];
        if (i10 == 1) {
            this.eszJ2B0a = aAnYcst.q1ORKN();
            Iterator<Integer> it2 = RangesKt.downTo(aAnYcst.zPJpxWz().size() - 1, 0).iterator();
            while (it2.hasNext()) {
                this.eLbhX59K.addFirst(aAnYcst.zPJpxWz().get(((IntIterator) it2).nextInt()));
            }
            return;
        }
        if (i10 == 2) {
            this.aXYSYCVY = aAnYcst.qLLw0g();
            this.eLbhX59K.addAll(aAnYcst.zPJpxWz());
        } else {
            if (i10 != 3) {
                return;
            }
            this.eLbhX59K.clear();
            this.aXYSYCVY = aAnYcst.qLLw0g();
            this.eszJ2B0a = aAnYcst.q1ORKN();
            this.eLbhX59K.addAll(aAnYcst.zPJpxWz());
        }
    }

    public final void eszJ2B0a(RNKsLmd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.osx7Pl0E = true;
        if (event instanceof RNKsLmd.AAnYcst) {
            eLbhX59K((RNKsLmd.AAnYcst) event);
            return;
        }
        if (event instanceof RNKsLmd.MY3jR) {
            ivfTYNl((RNKsLmd.MY3jR) event);
        } else if (event instanceof RNKsLmd.RFQ3AA8) {
            zDWsfFRp((RNKsLmd.RFQ3AA8) event);
        } else if (event instanceof RNKsLmd.LNd998w) {
            osx7Pl0E((RNKsLmd.LNd998w) event);
        }
    }

    public final void ivfTYNl(RNKsLmd.MY3jR mY3jR) {
        this.zDWsfFRp.eLbhX59K(mY3jR.ivfTYNl(), H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY());
        int i10 = MY3jR.eszJ2B0a[mY3jR.ivfTYNl().ordinal()];
        int i11 = 0;
        if (i10 == 1) {
            this.eszJ2B0a = mY3jR.rjljd6i();
            int iOZ7qYn = mY3jR.oZ7qYn();
            while (i11 < iOZ7qYn) {
                this.eLbhX59K.removeFirst();
                i11++;
            }
            return;
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Page drop type must be prepend or append");
        }
        this.aXYSYCVY = mY3jR.rjljd6i();
        int iOZ7qYn2 = mY3jR.oZ7qYn();
        while (i11 < iOZ7qYn2) {
            this.eLbhX59K.removeLast();
            i11++;
        }
    }

    public final void osx7Pl0E(RNKsLmd.LNd998w lNd998w) {
        if (lNd998w.dUI84() != null) {
            this.zDWsfFRp.aXYSYCVY(lNd998w.dUI84());
        }
        if (lNd998w.osx7Pl0E() != null) {
            this.ivfTYNl = lNd998w.osx7Pl0E();
        }
        this.eLbhX59K.clear();
        this.aXYSYCVY = 0;
        this.eszJ2B0a = 0;
        this.eLbhX59K.add(new FtRxP0tp(0, lNd998w.ivfTYNl()));
    }

    public final void zDWsfFRp(RNKsLmd.RFQ3AA8 rfq3aa8) {
        this.zDWsfFRp.aXYSYCVY(rfq3aa8.osx7Pl0E());
        this.ivfTYNl = rfq3aa8.ivfTYNl();
    }
}
