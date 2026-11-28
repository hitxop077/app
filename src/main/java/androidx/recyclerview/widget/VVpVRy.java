package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy implements Runnable {
    public long gmzPK;
    public long vo5p9AUA;
    public static final ThreadLocal xINpNt2d = new ThreadLocal();
    public static Comparator fdmP9GD = new MY3jR();
    public ArrayList njNibPNp = new ArrayList();
    public ArrayList zYD7SXW6 = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements RecyclerView.VI3TfJlk.RFQ3AA8 {
        public int aXYSYCVY;
        public int[] eLbhX59K;
        public int eszJ2B0a;
        public int zDWsfFRp;

        public void aXYSYCVY() {
            int[] iArr = this.eLbhX59K;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.zDWsfFRp = 0;
        }

        public void eLbhX59K(RecyclerView recyclerView, boolean z10) {
            this.zDWsfFRp = 0;
            int[] iArr = this.eLbhX59K;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.VI3TfJlk vI3TfJlk = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || vI3TfJlk == null || !vI3TfJlk.isItemPrefetchEnabled()) {
                return;
            }
            if (z10) {
                if (!recyclerView.mAdapterHelper.mTWLV()) {
                    vI3TfJlk.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                vI3TfJlk.collectAdjacentPrefetchPositions(this.eszJ2B0a, this.aXYSYCVY, recyclerView.mState, this);
            }
            int i10 = this.zDWsfFRp;
            if (i10 > vI3TfJlk.mPrefetchMaxCountObserved) {
                vI3TfJlk.mPrefetchMaxCountObserved = i10;
                vI3TfJlk.mPrefetchMaxObservedInInitialPrefetch = z10;
                recyclerView.mRecycler.fIz14cTt();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk.RFQ3AA8
        public void eszJ2B0a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.zDWsfFRp;
            int i13 = i12 * 2;
            int[] iArr = this.eLbhX59K;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.eLbhX59K = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.eLbhX59K = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.eLbhX59K;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.zDWsfFRp++;
        }

        public void ivfTYNl(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        public boolean zDWsfFRp(int i10) {
            if (this.eLbhX59K != null) {
                int i11 = this.zDWsfFRp * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.eLbhX59K[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
            RecyclerView recyclerView = rfq3aa8.zDWsfFRp;
            if ((recyclerView == null) != (rfq3aa9.zDWsfFRp == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = rfq3aa8.eszJ2B0a;
            if (z10 != rfq3aa9.eszJ2B0a) {
                return z10 ? -1 : 1;
            }
            int i10 = rfq3aa9.aXYSYCVY - rfq3aa8.aXYSYCVY;
            if (i10 != 0) {
                return i10;
            }
            int i11 = rfq3aa8.eLbhX59K - rfq3aa9.eLbhX59K;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public int aXYSYCVY;
        public int eLbhX59K;
        public boolean eszJ2B0a;
        public int ivfTYNl;
        public RecyclerView zDWsfFRp;

        public void eszJ2B0a() {
            this.eszJ2B0a = false;
            this.aXYSYCVY = 0;
            this.eLbhX59K = 0;
            this.zDWsfFRp = null;
            this.ivfTYNl = 0;
        }
    }

    public static boolean ivfTYNl(RecyclerView recyclerView, int i10) {
        int iZPJpxWz = recyclerView.mChildHelper.zPJpxWz();
        for (int i11 = 0; i11 < iZPJpxWz; i11++) {
            RecyclerView.GMtmhHQ childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.rjljd6i(i11));
            if (childViewHolderInt.mPosition == i10 && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    public final void aXYSYCVY() {
        RFQ3AA8 rfq3aa8;
        int size = this.njNibPNp.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = (RecyclerView) this.njNibPNp.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.eLbhX59K(recyclerView, false);
                i10 += recyclerView.mPrefetchRegistry.zDWsfFRp;
            }
        }
        this.zYD7SXW6.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = (RecyclerView) this.njNibPNp.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                AAnYcst aAnYcst = recyclerView2.mPrefetchRegistry;
                int iAbs = Math.abs(aAnYcst.eszJ2B0a) + Math.abs(aAnYcst.aXYSYCVY);
                for (int i14 = 0; i14 < aAnYcst.zDWsfFRp * 2; i14 += 2) {
                    if (i12 >= this.zYD7SXW6.size()) {
                        rfq3aa8 = new RFQ3AA8();
                        this.zYD7SXW6.add(rfq3aa8);
                    } else {
                        rfq3aa8 = (RFQ3AA8) this.zYD7SXW6.get(i12);
                    }
                    int[] iArr = aAnYcst.eLbhX59K;
                    int i15 = iArr[i14 + 1];
                    rfq3aa8.eszJ2B0a = i15 <= iAbs;
                    rfq3aa8.aXYSYCVY = iAbs;
                    rfq3aa8.eLbhX59K = i15;
                    rfq3aa8.zDWsfFRp = recyclerView2;
                    rfq3aa8.ivfTYNl = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.zYD7SXW6, fdmP9GD);
    }

    public void dUI84(long j10) {
        aXYSYCVY();
        zDWsfFRp(j10);
    }

    public final void eLbhX59K(RFQ3AA8 rfq3aa8, long j10) {
        RecyclerView.GMtmhHQ gMtmhHQRjljd6i = rjljd6i(rfq3aa8.zDWsfFRp, rfq3aa8.ivfTYNl, rfq3aa8.eszJ2B0a ? LongCompanionObject.MAX_VALUE : j10);
        if (gMtmhHQRjljd6i == null || gMtmhHQRjljd6i.mNestedRecyclerView == null || !gMtmhHQRjljd6i.isBound() || gMtmhHQRjljd6i.isInvalid()) {
            return;
        }
        oZ7qYn(gMtmhHQRjljd6i.mNestedRecyclerView.get(), j10);
    }

    public void eszJ2B0a(RecyclerView recyclerView) {
        if (RecyclerView.sDebugAssertionsEnabled && this.njNibPNp.contains(recyclerView)) {
            throw new IllegalStateException("RecyclerView already present in worker list!");
        }
        this.njNibPNp.add(recyclerView);
    }

    public final void oZ7qYn(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.zPJpxWz() != 0) {
            recyclerView.removeAndRecycleViews();
        }
        AAnYcst aAnYcst = recyclerView.mPrefetchRegistry;
        aAnYcst.eLbhX59K(recyclerView, true);
        if (aAnYcst.zDWsfFRp != 0) {
            try {
                p4g65ppv.VI3TfJlk.eszJ2B0a("RV Nested Prefetch");
                recyclerView.mState.dUI84(recyclerView.mAdapter);
                for (int i10 = 0; i10 < aAnYcst.zDWsfFRp * 2; i10 += 2) {
                    rjljd6i(recyclerView, aAnYcst.eLbhX59K[i10], j10);
                }
                p4g65ppv.VI3TfJlk.aXYSYCVY();
            } catch (Throwable th2) {
                p4g65ppv.VI3TfJlk.aXYSYCVY();
                throw th2;
            }
        }
    }

    public void osx7Pl0E(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.sDebugAssertionsEnabled && !this.njNibPNp.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.vo5p9AUA == 0) {
                this.vo5p9AUA = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        recyclerView.mPrefetchRegistry.ivfTYNl(i10, i11);
    }

    public final RecyclerView.GMtmhHQ rjljd6i(RecyclerView recyclerView, int i10, long j10) {
        if (ivfTYNl(recyclerView, i10)) {
            return null;
        }
        RecyclerView.Jg4Z0Io9 jg4Z0Io9 = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.GMtmhHQ gMtmhHQYdGaB1bU = jg4Z0Io9.ydGaB1bU(i10, false, j10);
            if (gMtmhHQYdGaB1bU != null) {
                if (!gMtmhHQYdGaB1bU.isBound() || gMtmhHQYdGaB1bU.isInvalid()) {
                    jg4Z0Io9.eszJ2B0a(gMtmhHQYdGaB1bU, false);
                } else {
                    jg4Z0Io9.z3luKc(gMtmhHQYdGaB1bU.itemView);
                }
            }
            return gMtmhHQYdGaB1bU;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            p4g65ppv.VI3TfJlk.eszJ2B0a("RV Prefetch");
            if (!this.njNibPNp.isEmpty()) {
                int size = this.njNibPNp.size();
                long jMax = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = (RecyclerView) this.njNibPNp.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    dUI84(TimeUnit.MILLISECONDS.toNanos(jMax) + this.gmzPK);
                }
            }
        } finally {
            this.vo5p9AUA = 0L;
            p4g65ppv.VI3TfJlk.aXYSYCVY();
        }
    }

    public final void zDWsfFRp(long j10) {
        for (int i10 = 0; i10 < this.zYD7SXW6.size(); i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.zYD7SXW6.get(i10);
            if (rfq3aa8.zDWsfFRp == null) {
                return;
            }
            eLbhX59K(rfq3aa8, j10);
            rfq3aa8.eszJ2B0a();
        }
    }

    public void zPJpxWz(RecyclerView recyclerView) {
        boolean zRemove = this.njNibPNp.remove(recyclerView);
        if (RecyclerView.sDebugAssertionsEnabled && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }
}
