package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    private static final boolean DEBUG = false;
    public static final int DEFAULT_SPAN_COUNT = -1;
    private static final String TAG = "GridLayoutManager";
    int[] mCachedBorders;
    final Rect mDecorInsets;
    boolean mPendingSpanCountChange;
    final SparseIntArray mPreLayoutSpanIndexCache;
    final SparseIntArray mPreLayoutSpanSizeCache;
    View[] mSet;
    int mSpanCount;
    AAnYcst mSpanSizeLookup;
    private boolean mUsingSpansToEstimateScrollBarDimensions;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        final SparseIntArray mSpanIndexCache = new SparseIntArray();
        final SparseIntArray mSpanGroupIndexCache = new SparseIntArray();
        private boolean mCacheSpanIndices = false;
        private boolean mCacheSpanGroupIndices = false;

        public static int findFirstKeyLessThan(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        public int getCachedSpanGroupIndex(int i10, int i11) {
            if (!this.mCacheSpanGroupIndices) {
                return getSpanGroupIndex(i10, i11);
            }
            int i12 = this.mSpanGroupIndexCache.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int spanGroupIndex = getSpanGroupIndex(i10, i11);
            this.mSpanGroupIndexCache.put(i10, spanGroupIndex);
            return spanGroupIndex;
        }

        public int getCachedSpanIndex(int i10, int i11) {
            if (!this.mCacheSpanIndices) {
                return getSpanIndex(i10, i11);
            }
            int i12 = this.mSpanIndexCache.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int spanIndex = getSpanIndex(i10, i11);
            this.mSpanIndexCache.put(i10, spanIndex);
            return spanIndex;
        }

        public int getSpanGroupIndex(int i10, int i11) {
            int i12;
            int i13;
            int cachedSpanIndex;
            int iFindFirstKeyLessThan;
            if (!this.mCacheSpanGroupIndices || (iFindFirstKeyLessThan = findFirstKeyLessThan(this.mSpanGroupIndexCache, i10)) == -1) {
                i12 = 0;
                i13 = 0;
                cachedSpanIndex = 0;
            } else {
                i12 = this.mSpanGroupIndexCache.get(iFindFirstKeyLessThan);
                i13 = iFindFirstKeyLessThan + 1;
                cachedSpanIndex = getCachedSpanIndex(iFindFirstKeyLessThan, i11) + getSpanSize(iFindFirstKeyLessThan);
                if (cachedSpanIndex == i11) {
                    i12++;
                    cachedSpanIndex = 0;
                }
            }
            int spanSize = getSpanSize(i10);
            while (i13 < i10) {
                int spanSize2 = getSpanSize(i13);
                cachedSpanIndex += spanSize2;
                if (cachedSpanIndex == i11) {
                    i12++;
                    cachedSpanIndex = 0;
                } else if (cachedSpanIndex > i11) {
                    i12++;
                    cachedSpanIndex = spanSize2;
                }
                i13++;
            }
            return cachedSpanIndex + spanSize > i11 ? i12 + 1 : i12;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0024  */
        /* JADX WARN: Code duplicated, block: B:14:0x002b  */
        /* JADX WARN: Code duplicated, block: B:15:0x002d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x002f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public int getSpanIndex(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.getSpanSize(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.mCacheSpanIndices
                if (r2 == 0) goto L20
                android.util.SparseIntArray r2 = r5.mSpanIndexCache
                int r2 = findFirstKeyLessThan(r2, r6)
                if (r2 < 0) goto L20
                android.util.SparseIntArray r3 = r5.mSpanIndexCache
                int r3 = r3.get(r2)
                int r4 = r5.getSpanSize(r2)
                int r3 = r3 + r4
                goto L30
            L20:
                r2 = r1
                r3 = r2
            L22:
                if (r2 >= r6) goto L33
                int r4 = r5.getSpanSize(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L2d
                r3 = r1
                goto L30
            L2d:
                if (r3 <= r7) goto L30
                r3 = r4
            L30:
                int r2 = r2 + 1
                goto L22
            L33:
                int r0 = r0 + r3
                if (r0 > r7) goto L37
                return r3
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.AAnYcst.getSpanIndex(int, int):int");
        }

        public abstract int getSpanSize(int i10);

        public void invalidateSpanGroupIndexCache() {
            this.mSpanGroupIndexCache.clear();
        }

        public void invalidateSpanIndexCache() {
            this.mSpanIndexCache.clear();
        }

        public boolean isSpanGroupIndexCacheEnabled() {
            return this.mCacheSpanGroupIndices;
        }

        public boolean isSpanIndexCacheEnabled() {
            return this.mCacheSpanIndices;
        }

        public void setSpanGroupIndexCacheEnabled(boolean z10) {
            if (!z10) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanGroupIndices = z10;
        }

        public void setSpanIndexCacheEnabled(boolean z10) {
            if (!z10) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanIndices = z10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AAnYcst
        public int getSpanIndex(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AAnYcst
        public int getSpanSize(int i10) {
            return 1;
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mPendingSpanCountChange = false;
        this.mSpanCount = -1;
        this.mPreLayoutSpanSizeCache = new SparseIntArray();
        this.mPreLayoutSpanIndexCache = new SparseIntArray();
        this.mSpanSizeLookup = new MY3jR();
        this.mDecorInsets = new Rect();
        setSpanCount(RecyclerView.VI3TfJlk.getProperties(context, attributeSet, i10, i11).aXYSYCVY);
    }

    public static int[] calculateItemBorders(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    public final void akPTh9t(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, LinearLayoutManager.MY3jR mY3jR, int i10) {
        boolean z10 = i10 == 1;
        int iDhljW = dhljW(jg4Z0Io9, iMpOqqn, mY3jR.aXYSYCVY);
        if (z10) {
            while (iDhljW > 0) {
                int i11 = mY3jR.aXYSYCVY;
                if (i11 <= 0) {
                    return;
                }
                int i12 = i11 - 1;
                mY3jR.aXYSYCVY = i12;
                iDhljW = dhljW(jg4Z0Io9, iMpOqqn, i12);
            }
            return;
        }
        int iAXYSYCVY = iMpOqqn.aXYSYCVY() - 1;
        int i13 = mY3jR.aXYSYCVY;
        while (i13 < iAXYSYCVY) {
            int i14 = i13 + 1;
            int iDhljW2 = dhljW(jg4Z0Io9, iMpOqqn, i14);
            if (iDhljW2 <= iDhljW) {
                break;
            }
            i13 = i14;
            iDhljW = iDhljW2;
        }
        mY3jR.aXYSYCVY = i13;
    }

    public final void baBvqf(float f10, int i10) {
        bzHsCEa(Math.max(Math.round(f10 * this.mSpanCount), i10));
    }

    public final void bzHsCEa(int i10) {
        this.mCachedBorders = calculateItemBorders(this.mCachedBorders, this.mSpanCount, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void collectPrefetchPositionsForLayoutState(RecyclerView.IMpOqqn iMpOqqn, LinearLayoutManager.RFQ3AA8 rfq3aa8, RecyclerView.VI3TfJlk.RFQ3AA8 rfq3aa9) {
        int spanSize = this.mSpanCount;
        for (int i10 = 0; i10 < this.mSpanCount && rfq3aa8.eLbhX59K(iMpOqqn) && spanSize > 0; i10++) {
            int i11 = rfq3aa8.zDWsfFRp;
            rfq3aa9.eszJ2B0a(i11, Math.max(0, rfq3aa8.dUI84));
            spanSize -= this.mSpanSizeLookup.getSpanSize(i11);
            rfq3aa8.zDWsfFRp += rfq3aa8.ivfTYNl;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollOffset(RecyclerView.IMpOqqn iMpOqqn) {
        return this.mUsingSpansToEstimateScrollBarDimensions ? kOOHmYh(iMpOqqn) : super.computeHorizontalScrollOffset(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollRange(RecyclerView.IMpOqqn iMpOqqn) {
        return this.mUsingSpansToEstimateScrollBarDimensions ? wZvYQ(iMpOqqn) : super.computeHorizontalScrollRange(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollOffset(RecyclerView.IMpOqqn iMpOqqn) {
        return this.mUsingSpansToEstimateScrollBarDimensions ? kOOHmYh(iMpOqqn) : super.computeVerticalScrollOffset(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollRange(RecyclerView.IMpOqqn iMpOqqn) {
        return this.mUsingSpansToEstimateScrollBarDimensions ? wZvYQ(iMpOqqn) : super.computeVerticalScrollRange(iMpOqqn);
    }

    public final int dhljW(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, int i10) {
        if (!iMpOqqn.osx7Pl0E()) {
            return this.mSpanSizeLookup.getCachedSpanIndex(i10, this.mSpanCount);
        }
        int i11 = this.mPreLayoutSpanIndexCache.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iOsx7Pl0E = jg4Z0Io9.osx7Pl0E(i10);
        if (iOsx7Pl0E == -1) {
            return 0;
        }
        return this.mSpanSizeLookup.getCachedSpanIndex(iOsx7Pl0E, this.mSpanCount);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View findReferenceChild(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, boolean z10, boolean z11) {
        int i10;
        int childCount;
        int childCount2 = getChildCount();
        int i11 = 1;
        if (z11) {
            childCount = getChildCount() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = childCount2;
            childCount = 0;
        }
        int iAXYSYCVY = iMpOqqn.aXYSYCVY();
        ensureLayoutState();
        int iUYRSwDm = this.mOrientationHelper.uYRSwDm();
        int iRjljd6i = this.mOrientationHelper.rjljd6i();
        View view = null;
        View view2 = null;
        while (childCount != i10) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            if (position >= 0 && position < iAXYSYCVY && dhljW(jg4Z0Io9, iMpOqqn, position) == 0) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).eLbhX59K()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.dUI84(childAt) < iRjljd6i && this.mOrientationHelper.zDWsfFRp(childAt) >= iUYRSwDm) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            childCount += i11;
        }
        return view != null ? view : view2;
    }

    public final void gOqrBax() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i10).getLayoutParams();
            int iEszJ2B0a = layoutParams.eszJ2B0a();
            this.mPreLayoutSpanSizeCache.put(iEszJ2B0a, layoutParams.osx7Pl0E());
            this.mPreLayoutSpanIndexCache.put(iEszJ2B0a, layoutParams.ivfTYNl());
        }
    }

    public final void gbFHS2() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        bzHsCEa(height - paddingTop);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int getColumnCountForAccessibility(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (this.mOrientation == 1) {
            return this.mSpanCount;
        }
        if (iMpOqqn.aXYSYCVY() < 1) {
            return 0;
        }
        return htsFy(jg4Z0Io9, iMpOqqn, iMpOqqn.aXYSYCVY() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int getRowCountForAccessibility(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (this.mOrientation == 0) {
            return this.mSpanCount;
        }
        if (iMpOqqn.aXYSYCVY() < 1) {
            return 0;
        }
        return htsFy(jg4Z0Io9, iMpOqqn, iMpOqqn.aXYSYCVY() - 1) + 1;
    }

    public int getSpaceForSpanRange(int i10, int i11) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.mCachedBorders;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.mCachedBorders;
        int i12 = this.mSpanCount;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    public int getSpanCount() {
        return this.mSpanCount;
    }

    public AAnYcst getSpanSizeLookup() {
        return this.mSpanSizeLookup;
    }

    public final int htsFy(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, int i10) {
        if (!iMpOqqn.osx7Pl0E()) {
            return this.mSpanSizeLookup.getCachedSpanGroupIndex(i10, this.mSpanCount);
        }
        int iOsx7Pl0E = jg4Z0Io9.osx7Pl0E(i10);
        if (iOsx7Pl0E == -1) {
            return 0;
        }
        return this.mSpanSizeLookup.getCachedSpanGroupIndex(iOsx7Pl0E, this.mSpanCount);
    }

    public boolean isUsingSpansToEstimateScrollbarDimensions() {
        return this.mUsingSpansToEstimateScrollBarDimensions;
    }

    public final void jNLC3lHE() {
        this.mPreLayoutSpanSizeCache.clear();
        this.mPreLayoutSpanIndexCache.clear();
    }

    public final int kOOHmYh(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() != 0 && iMpOqqn.aXYSYCVY() != 0) {
            ensureLayoutState();
            boolean zIsSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!zIsSmoothScrollbarEnabled, true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!zIsSmoothScrollbarEnabled, true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                int cachedSpanGroupIndex = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.mSpanCount);
                int cachedSpanGroupIndex2 = this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.mSpanCount);
                int iMax = this.mShouldReverseLayout ? Math.max(0, ((this.mSpanSizeLookup.getCachedSpanGroupIndex(iMpOqqn.aXYSYCVY() - 1, this.mSpanCount) + 1) - Math.max(cachedSpanGroupIndex, cachedSpanGroupIndex2)) - 1) : Math.max(0, Math.min(cachedSpanGroupIndex, cachedSpanGroupIndex2));
                if (zIsSmoothScrollbarEnabled) {
                    return Math.round((iMax * (Math.abs(this.mOrientationHelper.zDWsfFRp(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.dUI84(viewFindFirstVisibleChildClosestToStart)) / ((this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.mSpanCount) - this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.mSpanCount)) + 1))) + (this.mOrientationHelper.uYRSwDm() - this.mOrientationHelper.dUI84(viewFindFirstVisibleChildClosestToStart)));
                }
                return iMax;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void layoutChunk(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, LinearLayoutManager.RFQ3AA8 rfq3aa8, LinearLayoutManager.AAnYcst aAnYcst) {
        int i10;
        int i11;
        int paddingLeft;
        int paddingTop;
        int iOsx7Pl0E;
        int iOsx7Pl0E2;
        int i12;
        int childMeasureSpec;
        int childMeasureSpec2;
        View viewZDWsfFRp;
        int iUTIfLNK0 = this.mOrientationHelper.uTIfLNK0();
        boolean z10 = iUTIfLNK0 != 1073741824;
        int i13 = getChildCount() > 0 ? this.mCachedBorders[this.mSpanCount] : 0;
        if (z10) {
            gbFHS2();
        }
        boolean z11 = rfq3aa8.ivfTYNl == 1;
        int iDhljW = this.mSpanCount;
        if (!z11) {
            iDhljW = dhljW(jg4Z0Io9, iMpOqqn, rfq3aa8.zDWsfFRp) + pXVfQS(jg4Z0Io9, iMpOqqn, rfq3aa8.zDWsfFRp);
        }
        int i14 = 0;
        while (i14 < this.mSpanCount && rfq3aa8.eLbhX59K(iMpOqqn) && iDhljW > 0) {
            int i15 = rfq3aa8.zDWsfFRp;
            int iPXVfQS = pXVfQS(jg4Z0Io9, iMpOqqn, i15);
            if (iPXVfQS > this.mSpanCount) {
                throw new IllegalArgumentException("Item at position " + i15 + " requires " + iPXVfQS + " spans but GridLayoutManager has only " + this.mSpanCount + " spans.");
            }
            iDhljW -= iPXVfQS;
            if (iDhljW < 0 || (viewZDWsfFRp = rfq3aa8.zDWsfFRp(jg4Z0Io9)) == null) {
                break;
            }
            this.mSet[i14] = viewZDWsfFRp;
            i14++;
        }
        if (i14 == 0) {
            aAnYcst.aXYSYCVY = true;
            return;
        }
        yiLiUsMh(jg4Z0Io9, iMpOqqn, i14, z11);
        float f10 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            View view = this.mSet[i17];
            if (rfq3aa8.q1ORKN == null) {
                if (z11) {
                    addView(view);
                } else {
                    addView(view, 0);
                }
            } else if (z11) {
                addDisappearingView(view);
            } else {
                addDisappearingView(view, 0);
            }
            calculateItemDecorationsForChild(view, this.mDecorInsets);
            zlPyDfl(view, iUTIfLNK0, false);
            int iIvfTYNl = this.mOrientationHelper.ivfTYNl(view);
            if (iIvfTYNl > i16) {
                i16 = iIvfTYNl;
            }
            float fOsx7Pl0E = (this.mOrientationHelper.osx7Pl0E(view) * 1.0f) / ((LayoutParams) view.getLayoutParams()).fdmP9GD;
            if (fOsx7Pl0E > f10) {
                f10 = fOsx7Pl0E;
            }
        }
        if (z10) {
            baBvqf(f10, i13);
            i16 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                View view2 = this.mSet[i18];
                zlPyDfl(view2, 1073741824, true);
                int iIvfTYNl2 = this.mOrientationHelper.ivfTYNl(view2);
                if (iIvfTYNl2 > i16) {
                    i16 = iIvfTYNl2;
                }
            }
        }
        for (int i19 = 0; i19 < i14; i19++) {
            View view3 = this.mSet[i19];
            if (this.mOrientationHelper.ivfTYNl(view3) != i16) {
                LayoutParams layoutParams = (LayoutParams) view3.getLayoutParams();
                Rect rect = layoutParams.vo5p9AUA;
                int i20 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                int i21 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                int spaceForSpanRange = getSpaceForSpanRange(layoutParams.xINpNt2d, layoutParams.fdmP9GD);
                if (this.mOrientation == 1) {
                    childMeasureSpec2 = RecyclerView.VI3TfJlk.getChildMeasureSpec(spaceForSpanRange, 1073741824, i21, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    childMeasureSpec = RecyclerView.VI3TfJlk.getChildMeasureSpec(spaceForSpanRange, 1073741824, i20, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
                    childMeasureSpec2 = iMakeMeasureSpec;
                }
                oFBLnx7(view3, childMeasureSpec2, childMeasureSpec, true);
            }
        }
        aAnYcst.eszJ2B0a = i16;
        if (this.mOrientation == 1) {
            if (rfq3aa8.osx7Pl0E == -1) {
                iOsx7Pl0E2 = rfq3aa8.aXYSYCVY;
                i12 = iOsx7Pl0E2 - i16;
            } else {
                i12 = rfq3aa8.aXYSYCVY;
                iOsx7Pl0E2 = i12 + i16;
            }
            paddingTop = i12;
            iOsx7Pl0E = 0;
            paddingLeft = 0;
        } else {
            if (rfq3aa8.osx7Pl0E == -1) {
                i11 = rfq3aa8.aXYSYCVY;
                i10 = i11 - i16;
            } else {
                i10 = rfq3aa8.aXYSYCVY;
                i11 = i10 + i16;
            }
            paddingLeft = i10;
            paddingTop = 0;
            iOsx7Pl0E = i11;
            iOsx7Pl0E2 = 0;
        }
        for (int i22 = 0; i22 < i14; i22++) {
            View view4 = this.mSet[i22];
            LayoutParams layoutParams2 = (LayoutParams) view4.getLayoutParams();
            if (this.mOrientation != 1) {
                paddingTop = this.mCachedBorders[layoutParams2.xINpNt2d] + getPaddingTop();
                iOsx7Pl0E2 = this.mOrientationHelper.osx7Pl0E(view4) + paddingTop;
            } else if (isLayoutRTL()) {
                iOsx7Pl0E = getPaddingLeft() + this.mCachedBorders[this.mSpanCount - layoutParams2.xINpNt2d];
                paddingLeft = iOsx7Pl0E - this.mOrientationHelper.osx7Pl0E(view4);
            } else {
                paddingLeft = this.mCachedBorders[layoutParams2.xINpNt2d] + getPaddingLeft();
                iOsx7Pl0E = this.mOrientationHelper.osx7Pl0E(view4) + paddingLeft;
            }
            int i23 = iOsx7Pl0E2;
            int i24 = paddingTop;
            int i25 = iOsx7Pl0E;
            int i26 = paddingLeft;
            layoutDecoratedWithMargins(view4, i26, i24, i25, i23);
            iOsx7Pl0E2 = i23;
            paddingLeft = i26;
            iOsx7Pl0E = i25;
            paddingTop = i24;
            if (layoutParams2.eLbhX59K() || layoutParams2.aXYSYCVY()) {
                aAnYcst.eLbhX59K = true;
            }
            aAnYcst.zDWsfFRp = view4.hasFocusable() | aAnYcst.zDWsfFRp;
        }
        Arrays.fill(this.mSet, (Object) null);
    }

    public final void oFBLnx7(View view, int i10, int i11, boolean z10) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z10 ? shouldReMeasureChild(view, i10, i11, layoutParams) : shouldMeasureChild(view, i10, i11, layoutParams)) {
            view.measure(i10, i11);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void onAnchorReady(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, LinearLayoutManager.MY3jR mY3jR, int i10) {
        super.onAnchorReady(jg4Z0Io9, iMpOqqn, mY3jR, i10);
        gbFHS2();
        if (iMpOqqn.aXYSYCVY() > 0 && !iMpOqqn.osx7Pl0E()) {
            akPTh9t(jg4Z0Io9, iMpOqqn, mY3jR, i10);
        }
        oqgjooY();
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.Jg4Z0Io9 r26, androidx.recyclerview.widget.RecyclerView.IMpOqqn r27) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$Jg4Z0Io9, androidx.recyclerview.widget.RecyclerView$IMpOqqn):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onInitializeAccessibilityNodeInfo(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, n61oxo9k.LksRT6 lksRT6) {
        super.onInitializeAccessibilityNodeInfo(jg4Z0Io9, iMpOqqn, lksRT6);
        lksRT6.cNOKsX(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, View view, n61oxo9k.LksRT6 lksRT6) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, lksRT6);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int iHtsFy = htsFy(jg4Z0Io9, iMpOqqn, layoutParams2.eszJ2B0a());
        if (this.mOrientation == 0) {
            lksRT6.sgCXktTD(n61oxo9k.LksRT6.W7Cnq5.osx7Pl0E(layoutParams2.ivfTYNl(), layoutParams2.osx7Pl0E(), iHtsFy, 1, false, false));
        } else {
            lksRT6.sgCXktTD(n61oxo9k.LksRT6.W7Cnq5.osx7Pl0E(iHtsFy, 1, layoutParams2.ivfTYNl(), layoutParams2.osx7Pl0E(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        this.mSpanSizeLookup.invalidateSpanIndexCache();
        this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsChanged(RecyclerView recyclerView) {
        this.mSpanSizeLookup.invalidateSpanIndexCache();
        this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.mSpanSizeLookup.invalidateSpanIndexCache();
        this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        this.mSpanSizeLookup.invalidateSpanIndexCache();
        this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.mSpanSizeLookup.invalidateSpanIndexCache();
        this.mSpanSizeLookup.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onLayoutChildren(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (iMpOqqn.osx7Pl0E()) {
            gOqrBax();
        }
        super.onLayoutChildren(jg4Z0Io9, iMpOqqn);
        jNLC3lHE();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onLayoutCompleted(RecyclerView.IMpOqqn iMpOqqn) {
        super.onLayoutCompleted(iMpOqqn);
        this.mPendingSpanCountChange = false;
    }

    public final void oqgjooY() {
        View[] viewArr = this.mSet;
        if (viewArr == null || viewArr.length != this.mSpanCount) {
            this.mSet = new View[this.mSpanCount];
        }
    }

    public final int pXVfQS(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, int i10) {
        if (!iMpOqqn.osx7Pl0E()) {
            return this.mSpanSizeLookup.getSpanSize(i10);
        }
        int i11 = this.mPreLayoutSpanSizeCache.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iOsx7Pl0E = jg4Z0Io9.osx7Pl0E(i10);
        if (iOsx7Pl0E == -1) {
            return 1;
        }
        return this.mSpanSizeLookup.getSpanSize(iOsx7Pl0E);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int scrollHorizontallyBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        gbFHS2();
        oqgjooY();
        return super.scrollHorizontallyBy(i10, jg4Z0Io9, iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int scrollVerticallyBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        gbFHS2();
        oqgjooY();
        return super.scrollVerticallyBy(i10, jg4Z0Io9, iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        int iChooseSize;
        int iChooseSize2;
        if (this.mCachedBorders == null) {
            super.setMeasuredDimension(rect, i10, i11);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            iChooseSize2 = RecyclerView.VI3TfJlk.chooseSize(i11, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.mCachedBorders;
            iChooseSize = RecyclerView.VI3TfJlk.chooseSize(i10, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.VI3TfJlk.chooseSize(i10, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.mCachedBorders;
            iChooseSize2 = RecyclerView.VI3TfJlk.chooseSize(i11, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    public void setSpanCount(int i10) {
        if (i10 == this.mSpanCount) {
            return;
        }
        this.mPendingSpanCountChange = true;
        if (i10 >= 1) {
            this.mSpanCount = i10;
            this.mSpanSizeLookup.invalidateSpanIndexCache();
            requestLayout();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
        }
    }

    public void setSpanSizeLookup(AAnYcst aAnYcst) {
        this.mSpanSizeLookup = aAnYcst;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    public void setUsingSpansToEstimateScrollbarDimensions(boolean z10) {
        this.mUsingSpansToEstimateScrollBarDimensions = z10;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.mPendingSpanCountChange;
    }

    public final int wZvYQ(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() != 0 && iMpOqqn.aXYSYCVY() != 0) {
            ensureLayoutState();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                if (!isSmoothScrollbarEnabled()) {
                    return this.mSpanSizeLookup.getCachedSpanGroupIndex(iMpOqqn.aXYSYCVY() - 1, this.mSpanCount) + 1;
                }
                return (int) (((this.mOrientationHelper.zDWsfFRp(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.dUI84(viewFindFirstVisibleChildClosestToStart)) / ((this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.mSpanCount) - this.mSpanSizeLookup.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.mSpanCount)) + 1)) * (this.mSpanSizeLookup.getCachedSpanGroupIndex(iMpOqqn.aXYSYCVY() - 1, this.mSpanCount) + 1));
            }
        }
        return 0;
    }

    public final void yiLiUsMh(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i13 = 1;
            i12 = i10;
            i11 = 0;
        } else {
            i11 = i10 - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View view = this.mSet[i11];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int iPXVfQS = pXVfQS(jg4Z0Io9, iMpOqqn, getPosition(view));
            layoutParams.fdmP9GD = iPXVfQS;
            layoutParams.xINpNt2d = i14;
            i14 += iPXVfQS;
            i11 += i13;
        }
    }

    public final void zlPyDfl(View view, int i10, boolean z10) {
        int childMeasureSpec;
        int childMeasureSpec2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.vo5p9AUA;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int spaceForSpanRange = getSpaceForSpanRange(layoutParams.xINpNt2d, layoutParams.fdmP9GD);
        if (this.mOrientation == 1) {
            childMeasureSpec2 = RecyclerView.VI3TfJlk.getChildMeasureSpec(spaceForSpanRange, i10, i12, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            childMeasureSpec = RecyclerView.VI3TfJlk.getChildMeasureSpec(this.mOrientationHelper.yxejkub(), getHeightMode(), i11, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            int childMeasureSpec3 = RecyclerView.VI3TfJlk.getChildMeasureSpec(spaceForSpanRange, i10, i11, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            int childMeasureSpec4 = RecyclerView.VI3TfJlk.getChildMeasureSpec(this.mOrientationHelper.yxejkub(), getWidthMode(), i12, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        oFBLnx7(view, childMeasureSpec2, childMeasureSpec, z10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends RecyclerView.LayoutParams {
        public int fdmP9GD;
        public int xINpNt2d;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.xINpNt2d = -1;
            this.fdmP9GD = 0;
        }

        public int ivfTYNl() {
            return this.xINpNt2d;
        }

        public int osx7Pl0E() {
            return this.fdmP9GD;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.xINpNt2d = -1;
            this.fdmP9GD = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.xINpNt2d = -1;
            this.fdmP9GD = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.xINpNt2d = -1;
            this.fdmP9GD = 0;
        }
    }

    public GridLayoutManager(Context context, int i10) {
        super(context);
        this.mPendingSpanCountChange = false;
        this.mSpanCount = -1;
        this.mPreLayoutSpanSizeCache = new SparseIntArray();
        this.mPreLayoutSpanIndexCache = new SparseIntArray();
        this.mSpanSizeLookup = new MY3jR();
        this.mDecorInsets = new Rect();
        setSpanCount(i10);
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.mPendingSpanCountChange = false;
        this.mSpanCount = -1;
        this.mPreLayoutSpanSizeCache = new SparseIntArray();
        this.mPreLayoutSpanIndexCache = new SparseIntArray();
        this.mSpanSizeLookup = new MY3jR();
        this.mDecorInsets = new Rect();
        setSpanCount(i10);
    }
}
