package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.VI3TfJlk implements RecyclerView.RkdvoZ.AAnYcst {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final MY3jR mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final AAnYcst mLayoutChunkResult;
    private RFQ3AA8 mLayoutState;
    int mOrientation;
    JmXmcSi mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public boolean aXYSYCVY;
        public boolean eLbhX59K;
        public int eszJ2B0a;
        public boolean zDWsfFRp;

        public void eszJ2B0a() {
            this.eszJ2B0a = 0;
            this.aXYSYCVY = false;
            this.eLbhX59K = false;
            this.zDWsfFRp = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public int aXYSYCVY;
        public int eLbhX59K;
        public JmXmcSi eszJ2B0a;
        public boolean ivfTYNl;
        public boolean zDWsfFRp;

        public MY3jR() {
            ivfTYNl();
        }

        public void aXYSYCVY(View view, int i10) {
            if (this.zDWsfFRp) {
                this.eLbhX59K = this.eszJ2B0a.zDWsfFRp(view) + this.eszJ2B0a.mTWLV();
            } else {
                this.eLbhX59K = this.eszJ2B0a.dUI84(view);
            }
            this.aXYSYCVY = i10;
        }

        public void eLbhX59K(View view, int i10) {
            int iMTWLV = this.eszJ2B0a.mTWLV();
            if (iMTWLV >= 0) {
                aXYSYCVY(view, i10);
                return;
            }
            this.aXYSYCVY = i10;
            if (this.zDWsfFRp) {
                int iRjljd6i = (this.eszJ2B0a.rjljd6i() - iMTWLV) - this.eszJ2B0a.zDWsfFRp(view);
                this.eLbhX59K = this.eszJ2B0a.rjljd6i() - iRjljd6i;
                if (iRjljd6i > 0) {
                    int iIvfTYNl = this.eLbhX59K - this.eszJ2B0a.ivfTYNl(view);
                    int iUYRSwDm = this.eszJ2B0a.uYRSwDm();
                    int iMin = iIvfTYNl - (iUYRSwDm + Math.min(this.eszJ2B0a.dUI84(view) - iUYRSwDm, 0));
                    if (iMin < 0) {
                        this.eLbhX59K += Math.min(iRjljd6i, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iDUI84 = this.eszJ2B0a.dUI84(view);
            int iUYRSwDm2 = iDUI84 - this.eszJ2B0a.uYRSwDm();
            this.eLbhX59K = iDUI84;
            if (iUYRSwDm2 > 0) {
                int iRjljd6i2 = (this.eszJ2B0a.rjljd6i() - Math.min(0, (this.eszJ2B0a.rjljd6i() - iMTWLV) - this.eszJ2B0a.zDWsfFRp(view))) - (iDUI84 + this.eszJ2B0a.ivfTYNl(view));
                if (iRjljd6i2 < 0) {
                    this.eLbhX59K -= Math.min(iUYRSwDm2, -iRjljd6i2);
                }
            }
        }

        public void eszJ2B0a() {
            this.eLbhX59K = this.zDWsfFRp ? this.eszJ2B0a.rjljd6i() : this.eszJ2B0a.uYRSwDm();
        }

        public void ivfTYNl() {
            this.aXYSYCVY = -1;
            this.eLbhX59K = Integer.MIN_VALUE;
            this.zDWsfFRp = false;
            this.ivfTYNl = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.aXYSYCVY + ", mCoordinate=" + this.eLbhX59K + ", mLayoutFromEnd=" + this.zDWsfFRp + ", mValid=" + this.ivfTYNl + '}';
        }

        public boolean zDWsfFRp(View view, RecyclerView.IMpOqqn iMpOqqn) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
            return !layoutParams.eLbhX59K() && layoutParams.eszJ2B0a() >= 0 && layoutParams.eszJ2B0a() < iMpOqqn.aXYSYCVY();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public int aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public int ivfTYNl;
        public int osx7Pl0E;
        public int qLLw0g;
        public boolean uTIfLNK0;
        public int zDWsfFRp;
        public boolean eszJ2B0a = true;
        public int oZ7qYn = 0;
        public int rjljd6i = 0;
        public boolean zPJpxWz = false;
        public List q1ORKN = null;

        public void aXYSYCVY(View view) {
            View viewOsx7Pl0E = osx7Pl0E(view);
            if (viewOsx7Pl0E == null) {
                this.zDWsfFRp = -1;
            } else {
                this.zDWsfFRp = ((RecyclerView.LayoutParams) viewOsx7Pl0E.getLayoutParams()).eszJ2B0a();
            }
        }

        public boolean eLbhX59K(RecyclerView.IMpOqqn iMpOqqn) {
            int i10 = this.zDWsfFRp;
            return i10 >= 0 && i10 < iMpOqqn.aXYSYCVY();
        }

        public void eszJ2B0a() {
            aXYSYCVY(null);
        }

        public final View ivfTYNl() {
            int size = this.q1ORKN.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = ((RecyclerView.GMtmhHQ) this.q1ORKN.get(i10)).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (!layoutParams.eLbhX59K() && this.zDWsfFRp == layoutParams.eszJ2B0a()) {
                    aXYSYCVY(view);
                    return view;
                }
            }
            return null;
        }

        public View osx7Pl0E(View view) {
            int iEszJ2B0a;
            int size = this.q1ORKN.size();
            View view2 = null;
            int i10 = IntCompanionObject.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = ((RecyclerView.GMtmhHQ) this.q1ORKN.get(i11)).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.eLbhX59K() && (iEszJ2B0a = (layoutParams.eszJ2B0a() - this.zDWsfFRp) * this.ivfTYNl) >= 0 && iEszJ2B0a < i10) {
                    if (iEszJ2B0a == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i10 = iEszJ2B0a;
                }
            }
            return view2;
        }

        public View zDWsfFRp(RecyclerView.Jg4Z0Io9 jg4Z0Io9) {
            if (this.q1ORKN != null) {
                return ivfTYNl();
            }
            View viewYxejkub = jg4Z0Io9.yxejkub(this.zDWsfFRp);
            this.zDWsfFRp += this.ivfTYNl;
            return viewYxejkub;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public boolean gmzPK;
        public int njNibPNp;
        public int vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        }

        public SavedState() {
        }

        public void aXYSYCVY() {
            this.njNibPNp = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean eszJ2B0a() {
            return this.njNibPNp >= 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.njNibPNp);
            parcel.writeInt(this.vo5p9AUA);
            parcel.writeInt(this.gmzPK ? 1 : 0);
        }

        public SavedState(Parcel parcel) {
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = parcel.readInt();
            this.gmzPK = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.njNibPNp = savedState.njNibPNp;
            this.vo5p9AUA = savedState.vo5p9AUA;
            this.gmzPK = savedState.gmzPK;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    private View gA0EO() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    private View jdF33N() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    public final void aNB31q(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, MY3jR mY3jR) {
        if (ydGaB1bU(iMpOqqn, mY3jR) || sgXstV(jg4Z0Io9, iMpOqqn, mY3jR)) {
            return;
        }
        mY3jR.eszJ2B0a();
        mY3jR.aXYSYCVY = this.mStackFromEnd ? iMpOqqn.aXYSYCVY() - 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public final int bsO5Vo(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return H8UuVVi.aXYSYCVY(iMpOqqn, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    public final View c1pvtY() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    public void calculateExtraLayoutSpace(RecyclerView.IMpOqqn iMpOqqn, int[] iArr) {
        int i10;
        int extraLayoutSpace = getExtraLayoutSpace(iMpOqqn);
        if (this.mLayoutState.osx7Pl0E == -1) {
            i10 = 0;
        } else {
            i10 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    public final void ceTXybVl(RecyclerView.Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                removeAndRecycleViewAt(i10, jg4Z0Io9);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                removeAndRecycleViewAt(i12, jg4Z0Io9);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void collectAdjacentPrefetchPositions(int i10, int i11, RecyclerView.IMpOqqn iMpOqqn, RecyclerView.VI3TfJlk.RFQ3AA8 rfq3aa8) {
        if (this.mOrientation != 0) {
            i10 = i11;
        }
        if (getChildCount() == 0 || i10 == 0) {
            return;
        }
        ensureLayoutState();
        fIz14cTt(i10 > 0 ? 1 : -1, Math.abs(i10), true, iMpOqqn);
        collectPrefetchPositionsForLayoutState(iMpOqqn, this.mLayoutState, rfq3aa8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void collectInitialPrefetchPositions(int i10, RecyclerView.VI3TfJlk.RFQ3AA8 rfq3aa8) {
        boolean z10;
        int i11;
        SavedState savedState = this.mPendingSavedState;
        if (savedState == null || !savedState.eszJ2B0a()) {
            myMyVU();
            z10 = this.mShouldReverseLayout;
            i11 = this.mPendingScrollPosition;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.mPendingSavedState;
            z10 = savedState2.gmzPK;
            i11 = savedState2.njNibPNp;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.mInitialPrefetchItemCount && i11 >= 0 && i11 < i10; i13++) {
            rfq3aa8.eszJ2B0a(i11, 0);
            i11 += i12;
        }
    }

    public void collectPrefetchPositionsForLayoutState(RecyclerView.IMpOqqn iMpOqqn, RFQ3AA8 rfq3aa8, RecyclerView.VI3TfJlk.RFQ3AA8 rfq3aa9) {
        int i10 = rfq3aa8.zDWsfFRp;
        if (i10 < 0 || i10 >= iMpOqqn.aXYSYCVY()) {
            return;
        }
        rfq3aa9.eszJ2B0a(i10, Math.max(0, rfq3aa8.dUI84));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollExtent(RecyclerView.IMpOqqn iMpOqqn) {
        return n84TFkA9(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollOffset(RecyclerView.IMpOqqn iMpOqqn) {
        return bsO5Vo(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollRange(RecyclerView.IMpOqqn iMpOqqn) {
        return sMxPLer(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RkdvoZ.AAnYcst
    public PointF computeScrollVectorForPosition(int i10) {
        if (getChildCount() == 0) {
            return null;
        }
        int i11 = (i10 < getPosition(getChildAt(0))) != this.mShouldReverseLayout ? -1 : 1;
        return this.mOrientation == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollExtent(RecyclerView.IMpOqqn iMpOqqn) {
        return n84TFkA9(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollOffset(RecyclerView.IMpOqqn iMpOqqn) {
        return bsO5Vo(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollRange(RecyclerView.IMpOqqn iMpOqqn) {
        return sMxPLer(iMpOqqn);
    }

    public int convertFocusDirectionToLayoutDirection(int i10) {
        if (i10 == 1) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.mOrientation == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.mOrientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.mOrientation == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.mOrientation == 0 ? 1 : Integer.MIN_VALUE;
    }

    public RFQ3AA8 createLayoutState() {
        return new RFQ3AA8();
    }

    public final void d3penA(RecyclerView.Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        int childCount = getChildCount();
        if (i10 < 0) {
            return;
        }
        int iOZ7qYn = (this.mOrientationHelper.oZ7qYn() - i10) + i11;
        if (this.mShouldReverseLayout) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (this.mOrientationHelper.dUI84(childAt) < iOZ7qYn || this.mOrientationHelper.jAM6dcNA(childAt) < iOZ7qYn) {
                    ceTXybVl(jg4Z0Io9, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = childCount - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View childAt2 = getChildAt(i14);
            if (this.mOrientationHelper.dUI84(childAt2) < iOZ7qYn || this.mOrientationHelper.jAM6dcNA(childAt2) < iOZ7qYn) {
                ceTXybVl(jg4Z0Io9, i13, i14);
                return;
            }
        }
    }

    public final View eImdmIyv() {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    public final View eTQUrp() {
        return this.mShouldReverseLayout ? eImdmIyv() : c1pvtY();
    }

    public final void egsKh(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RFQ3AA8 rfq3aa8) {
        if (!rfq3aa8.eszJ2B0a || rfq3aa8.uTIfLNK0) {
            return;
        }
        int i10 = rfq3aa8.dUI84;
        int i11 = rfq3aa8.rjljd6i;
        if (rfq3aa8.osx7Pl0E == -1) {
            d3penA(jg4Z0Io9, i10, i11);
        } else {
            f4bPf(jg4Z0Io9, i10, i11);
        }
    }

    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public final void f4bPf(RecyclerView.Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int childCount = getChildCount();
        if (!this.mShouldReverseLayout) {
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                if (this.mOrientationHelper.zDWsfFRp(childAt) > i12 || this.mOrientationHelper.rJCQt16(childAt) > i12) {
                    ceTXybVl(jg4Z0Io9, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = childCount - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View childAt2 = getChildAt(i15);
            if (this.mOrientationHelper.zDWsfFRp(childAt2) > i12 || this.mOrientationHelper.rJCQt16(childAt2) > i12) {
                ceTXybVl(jg4Z0Io9, i14, i15);
                return;
            }
        }
    }

    public final void fIz14cTt(int i10, int i11, boolean z10, RecyclerView.IMpOqqn iMpOqqn) {
        int iUYRSwDm;
        this.mLayoutState.uTIfLNK0 = resolveIsInfinite();
        this.mLayoutState.osx7Pl0E = i10;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(iMpOqqn, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]);
        int iMax2 = Math.max(0, this.mReusableIntPair[1]);
        boolean z11 = i10 == 1;
        RFQ3AA8 rfq3aa8 = this.mLayoutState;
        int i12 = z11 ? iMax2 : iMax;
        rfq3aa8.oZ7qYn = i12;
        if (!z11) {
            iMax = iMax2;
        }
        rfq3aa8.rjljd6i = iMax;
        if (z11) {
            rfq3aa8.oZ7qYn = i12 + this.mOrientationHelper.zPJpxWz();
            View viewJdF33N = jdF33N();
            RFQ3AA8 rfq3aa9 = this.mLayoutState;
            rfq3aa9.ivfTYNl = this.mShouldReverseLayout ? -1 : 1;
            int position = getPosition(viewJdF33N);
            RFQ3AA8 rfq3aa10 = this.mLayoutState;
            rfq3aa9.zDWsfFRp = position + rfq3aa10.ivfTYNl;
            rfq3aa10.aXYSYCVY = this.mOrientationHelper.zDWsfFRp(viewJdF33N);
            iUYRSwDm = this.mOrientationHelper.zDWsfFRp(viewJdF33N) - this.mOrientationHelper.rjljd6i();
        } else {
            View viewGA0EO = gA0EO();
            this.mLayoutState.oZ7qYn += this.mOrientationHelper.uYRSwDm();
            RFQ3AA8 rfq3aa11 = this.mLayoutState;
            rfq3aa11.ivfTYNl = this.mShouldReverseLayout ? 1 : -1;
            int position2 = getPosition(viewGA0EO);
            RFQ3AA8 rfq3aa12 = this.mLayoutState;
            rfq3aa11.zDWsfFRp = position2 + rfq3aa12.ivfTYNl;
            rfq3aa12.aXYSYCVY = this.mOrientationHelper.dUI84(viewGA0EO);
            iUYRSwDm = (-this.mOrientationHelper.dUI84(viewGA0EO)) + this.mOrientationHelper.uYRSwDm();
        }
        RFQ3AA8 rfq3aa13 = this.mLayoutState;
        rfq3aa13.eLbhX59K = i11;
        if (z10) {
            rfq3aa13.eLbhX59K = i11 - iUYRSwDm;
        }
        rfq3aa13.dUI84 = iUYRSwDm;
    }

    public int fill(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RFQ3AA8 rfq3aa8, RecyclerView.IMpOqqn iMpOqqn, boolean z10) {
        int i10 = rfq3aa8.eLbhX59K;
        int i11 = rfq3aa8.dUI84;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                rfq3aa8.dUI84 = i11 + i10;
            }
            egsKh(jg4Z0Io9, rfq3aa8);
        }
        int i12 = rfq3aa8.eLbhX59K + rfq3aa8.oZ7qYn;
        AAnYcst aAnYcst = this.mLayoutChunkResult;
        while (true) {
            if ((!rfq3aa8.uTIfLNK0 && i12 <= 0) || !rfq3aa8.eLbhX59K(iMpOqqn)) {
                break;
            }
            aAnYcst.eszJ2B0a();
            layoutChunk(jg4Z0Io9, iMpOqqn, rfq3aa8, aAnYcst);
            if (!aAnYcst.aXYSYCVY) {
                rfq3aa8.aXYSYCVY += aAnYcst.eszJ2B0a * rfq3aa8.osx7Pl0E;
                if (!aAnYcst.eLbhX59K || rfq3aa8.q1ORKN != null || !iMpOqqn.osx7Pl0E()) {
                    int i13 = rfq3aa8.eLbhX59K;
                    int i14 = aAnYcst.eszJ2B0a;
                    rfq3aa8.eLbhX59K = i13 - i14;
                    i12 -= i14;
                }
                int i15 = rfq3aa8.dUI84;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + aAnYcst.eszJ2B0a;
                    rfq3aa8.dUI84 = i16;
                    int i17 = rfq3aa8.eLbhX59K;
                    if (i17 < 0) {
                        rfq3aa8.dUI84 = i16 + i17;
                    }
                    egsKh(jg4Z0Io9, rfq3aa8);
                }
                if (z10 && aAnYcst.zDWsfFRp) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - rfq3aa8.eLbhX59K;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findFirstVisibleChildClosestToEnd(boolean z10, boolean z11) {
        return this.mShouldReverseLayout ? findOneVisibleChild(0, getChildCount(), z10, z11) : findOneVisibleChild(getChildCount() - 1, -1, z10, z11);
    }

    public View findFirstVisibleChildClosestToStart(boolean z10, boolean z11) {
        return this.mShouldReverseLayout ? findOneVisibleChild(getChildCount() - 1, -1, z10, z11) : findOneVisibleChild(0, getChildCount(), z10, z11);
    }

    public int findFirstVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int i10, int i11) {
        int i12;
        int i13;
        ensureLayoutState();
        if (i11 <= i10 && i11 >= i10) {
            return getChildAt(i10);
        }
        if (this.mOrientationHelper.dUI84(getChildAt(i10)) < this.mOrientationHelper.uYRSwDm()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.eszJ2B0a(i10, i11, i12, i13) : this.mVerticalBoundCheck.eszJ2B0a(i10, i11, i12, i13);
    }

    public View findOneVisibleChild(int i10, int i11, boolean z10, boolean z11) {
        ensureLayoutState();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.eszJ2B0a(i10, i11, i12, i13) : this.mVerticalBoundCheck.eszJ2B0a(i10, i11, i12, i13);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    public View findReferenceChild(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, boolean z10, boolean z11) {
        int i10;
        int childCount;
        int i11;
        ensureLayoutState();
        int childCount2 = getChildCount();
        if (z11) {
            childCount = getChildCount() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = childCount2;
            childCount = 0;
            i11 = 1;
        }
        int iAXYSYCVY = iMpOqqn.aXYSYCVY();
        int iUYRSwDm = this.mOrientationHelper.uYRSwDm();
        int iRjljd6i = this.mOrientationHelper.rjljd6i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (childCount != i10) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            int iDUI84 = this.mOrientationHelper.dUI84(childAt);
            int iZDWsfFRp = this.mOrientationHelper.zDWsfFRp(childAt);
            if (position >= 0 && position < iAXYSYCVY) {
                if (!((RecyclerView.LayoutParams) childAt.getLayoutParams()).eLbhX59K()) {
                    boolean z12 = iZDWsfFRp <= iUYRSwDm && iDUI84 < iUYRSwDm;
                    boolean z13 = iDUI84 >= iRjljd6i && iZDWsfFRp > iRjljd6i;
                    if (!z12 && !z13) {
                        return childAt;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = childAt;
                        } else if (view == null) {
                            view = childAt;
                        }
                    } else if (z12) {
                        view2 = childAt;
                    } else if (view == null) {
                        view = childAt;
                    }
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            childCount += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public View findViewByPosition(int i10) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i10 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i10) {
                return childAt;
            }
        }
        return super.findViewByPosition(i10);
    }

    public final void fk0tr(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, int i10, int i11) {
        if (!iMpOqqn.oZ7qYn() || getChildCount() == 0 || iMpOqqn.osx7Pl0E() || !supportsPredictiveItemAnimations()) {
            return;
        }
        List listQLLw0g = jg4Z0Io9.qLLw0g();
        int size = listQLLw0g.size();
        int position = getPosition(getChildAt(0));
        int iIvfTYNl = 0;
        int iIvfTYNl2 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.GMtmhHQ gMtmhHQ = (RecyclerView.GMtmhHQ) listQLLw0g.get(i12);
            if (!gMtmhHQ.isRemoved()) {
                if ((gMtmhHQ.getLayoutPosition() < position) != this.mShouldReverseLayout) {
                    iIvfTYNl += this.mOrientationHelper.ivfTYNl(gMtmhHQ.itemView);
                } else {
                    iIvfTYNl2 += this.mOrientationHelper.ivfTYNl(gMtmhHQ.itemView);
                }
            }
        }
        this.mLayoutState.q1ORKN = listQLLw0g;
        if (iIvfTYNl > 0) {
            rrOpSI(getPosition(gA0EO()), i10);
            RFQ3AA8 rfq3aa8 = this.mLayoutState;
            rfq3aa8.oZ7qYn = iIvfTYNl;
            rfq3aa8.eLbhX59K = 0;
            rfq3aa8.eszJ2B0a();
            fill(jg4Z0Io9, this.mLayoutState, iMpOqqn, false);
        }
        if (iIvfTYNl2 > 0) {
            sVizei(getPosition(jdF33N()), i11);
            RFQ3AA8 rfq3aa9 = this.mLayoutState;
            rfq3aa9.oZ7qYn = iIvfTYNl2;
            rfq3aa9.eLbhX59K = 0;
            rfq3aa9.eszJ2B0a();
            fill(jg4Z0Io9, this.mLayoutState, iMpOqqn, false);
        }
        this.mLayoutState.q1ORKN = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Deprecated
    public int getExtraLayoutSpace(RecyclerView.IMpOqqn iMpOqqn) {
        if (iMpOqqn.zDWsfFRp()) {
            return this.mOrientationHelper.yxejkub();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    public final void hOK23P5(MY3jR mY3jR) {
        rrOpSI(mY3jR.aXYSYCVY, mY3jR.eLbhX59K);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public void layoutChunk(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, RFQ3AA8 rfq3aa8, AAnYcst aAnYcst) {
        int iOsx7Pl0E;
        int i10;
        int i11;
        int i12;
        int paddingLeft;
        int iOsx7Pl0E2;
        int i13;
        int i14;
        View viewZDWsfFRp = rfq3aa8.zDWsfFRp(jg4Z0Io9);
        if (viewZDWsfFRp == null) {
            aAnYcst.aXYSYCVY = true;
            return;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewZDWsfFRp.getLayoutParams();
        if (rfq3aa8.q1ORKN == null) {
            if (this.mShouldReverseLayout == (rfq3aa8.osx7Pl0E == -1)) {
                addView(viewZDWsfFRp);
            } else {
                addView(viewZDWsfFRp, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (rfq3aa8.osx7Pl0E == -1)) {
                addDisappearingView(viewZDWsfFRp);
            } else {
                addDisappearingView(viewZDWsfFRp, 0);
            }
        }
        measureChildWithMargins(viewZDWsfFRp, 0, 0);
        aAnYcst.eszJ2B0a = this.mOrientationHelper.ivfTYNl(viewZDWsfFRp);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                iOsx7Pl0E2 = getWidth() - getPaddingRight();
                paddingLeft = iOsx7Pl0E2 - this.mOrientationHelper.osx7Pl0E(viewZDWsfFRp);
            } else {
                paddingLeft = getPaddingLeft();
                iOsx7Pl0E2 = this.mOrientationHelper.osx7Pl0E(viewZDWsfFRp) + paddingLeft;
            }
            if (rfq3aa8.osx7Pl0E == -1) {
                i14 = rfq3aa8.aXYSYCVY;
                i13 = i14 - aAnYcst.eszJ2B0a;
            } else {
                i13 = rfq3aa8.aXYSYCVY;
                i14 = aAnYcst.eszJ2B0a + i13;
            }
            int i15 = paddingLeft;
            i12 = i13;
            i11 = i15;
            iOsx7Pl0E = i14;
            i10 = iOsx7Pl0E2;
        } else {
            int paddingTop = getPaddingTop();
            iOsx7Pl0E = this.mOrientationHelper.osx7Pl0E(viewZDWsfFRp) + paddingTop;
            if (rfq3aa8.osx7Pl0E == -1) {
                int i16 = rfq3aa8.aXYSYCVY;
                i11 = i16 - aAnYcst.eszJ2B0a;
                i10 = i16;
            } else {
                int i17 = rfq3aa8.aXYSYCVY;
                i10 = aAnYcst.eszJ2B0a + i17;
                i11 = i17;
            }
            i12 = paddingTop;
        }
        layoutDecoratedWithMargins(viewZDWsfFRp, i11, i12, i10, iOsx7Pl0E);
        if (layoutParams.eLbhX59K() || layoutParams.aXYSYCVY()) {
            aAnYcst.eLbhX59K = true;
        }
        aAnYcst.zDWsfFRp = viewZDWsfFRp.hasFocusable();
    }

    public final void m7KrVcu(MY3jR mY3jR) {
        sVizei(mY3jR.aXYSYCVY, mY3jR.eLbhX59K);
    }

    public final View mK94T() {
        return this.mShouldReverseLayout ? c1pvtY() : eImdmIyv();
    }

    public final void myMyVU() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    public final int n84TFkA9(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return H8UuVVi.eszJ2B0a(iMpOqqn, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public final int nyeBEo(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, boolean z10) {
        int iRjljd6i;
        int iRjljd6i2 = this.mOrientationHelper.rjljd6i() - i10;
        if (iRjljd6i2 <= 0) {
            return 0;
        }
        int i11 = -scrollBy(-iRjljd6i2, jg4Z0Io9, iMpOqqn);
        int i12 = i10 + i11;
        if (!z10 || (iRjljd6i = this.mOrientationHelper.rjljd6i() - i12) <= 0) {
            return i11;
        }
        this.mOrientationHelper.rtsRj(iRjljd6i);
        return iRjljd6i + i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Jg4Z0Io9 jg4Z0Io9) {
        super.onDetachedFromWindow(recyclerView, jg4Z0Io9);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(jg4Z0Io9);
            jg4Z0Io9.eLbhX59K();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public View onFocusSearchFailed(View view, int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        int iConvertFocusDirectionToLayoutDirection;
        myMyVU();
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        fIz14cTt(iConvertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.yxejkub() * MAX_SCROLL_FACTOR), false, iMpOqqn);
        RFQ3AA8 rfq3aa8 = this.mLayoutState;
        rfq3aa8.dUI84 = Integer.MIN_VALUE;
        rfq3aa8.eszJ2B0a = false;
        fill(jg4Z0Io9, rfq3aa8, iMpOqqn, true);
        View viewETQUrp = iConvertFocusDirectionToLayoutDirection == -1 ? eTQUrp() : mK94T();
        View viewGA0EO = iConvertFocusDirectionToLayoutDirection == -1 ? gA0EO() : jdF33N();
        if (!viewGA0EO.hasFocusable()) {
            return viewETQUrp;
        }
        if (viewETQUrp == null) {
            return null;
        }
        return viewGA0EO;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onLayoutChildren(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iNyeBEo;
        int i14;
        View viewFindViewByPosition;
        int iDUI84;
        int iRjljd6i;
        int i15 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && iMpOqqn.aXYSYCVY() == 0) {
            removeAndRecycleAllViews(jg4Z0Io9);
            return;
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.eszJ2B0a()) {
            this.mPendingScrollPosition = this.mPendingSavedState.njNibPNp;
        }
        ensureLayoutState();
        this.mLayoutState.eszJ2B0a = false;
        myMyVU();
        View focusedChild = getFocusedChild();
        MY3jR mY3jR = this.mAnchorInfo;
        if (!mY3jR.ivfTYNl || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            mY3jR.ivfTYNl();
            MY3jR mY3jR2 = this.mAnchorInfo;
            mY3jR2.zDWsfFRp = this.mShouldReverseLayout ^ this.mStackFromEnd;
            aNB31q(jg4Z0Io9, iMpOqqn, mY3jR2);
            this.mAnchorInfo.ivfTYNl = true;
        } else if (focusedChild != null && (this.mOrientationHelper.dUI84(focusedChild) >= this.mOrientationHelper.rjljd6i() || this.mOrientationHelper.zDWsfFRp(focusedChild) <= this.mOrientationHelper.uYRSwDm())) {
            this.mAnchorInfo.eLbhX59K(focusedChild, getPosition(focusedChild));
        }
        RFQ3AA8 rfq3aa8 = this.mLayoutState;
        rfq3aa8.osx7Pl0E = rfq3aa8.qLLw0g >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(iMpOqqn, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.uYRSwDm();
        int iMax2 = Math.max(0, this.mReusableIntPair[1]) + this.mOrientationHelper.zPJpxWz();
        if (iMpOqqn.osx7Pl0E() && (i14 = this.mPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (viewFindViewByPosition = findViewByPosition(i14)) != null) {
            if (this.mShouldReverseLayout) {
                iRjljd6i = this.mOrientationHelper.rjljd6i() - this.mOrientationHelper.zDWsfFRp(viewFindViewByPosition);
                iDUI84 = this.mPendingScrollPositionOffset;
            } else {
                iDUI84 = this.mOrientationHelper.dUI84(viewFindViewByPosition) - this.mOrientationHelper.uYRSwDm();
                iRjljd6i = this.mPendingScrollPositionOffset;
            }
            int i16 = iRjljd6i - iDUI84;
            if (i16 > 0) {
                iMax += i16;
            } else {
                iMax2 -= i16;
            }
        }
        MY3jR mY3jR3 = this.mAnchorInfo;
        if (!mY3jR3.zDWsfFRp ? !this.mShouldReverseLayout : this.mShouldReverseLayout) {
            i15 = 1;
        }
        onAnchorReady(jg4Z0Io9, iMpOqqn, mY3jR3, i15);
        detachAndScrapAttachedViews(jg4Z0Io9);
        this.mLayoutState.uTIfLNK0 = resolveIsInfinite();
        this.mLayoutState.zPJpxWz = iMpOqqn.osx7Pl0E();
        this.mLayoutState.rjljd6i = 0;
        MY3jR mY3jR4 = this.mAnchorInfo;
        if (mY3jR4.zDWsfFRp) {
            hOK23P5(mY3jR4);
            RFQ3AA8 rfq3aa9 = this.mLayoutState;
            rfq3aa9.oZ7qYn = iMax;
            fill(jg4Z0Io9, rfq3aa9, iMpOqqn, false);
            RFQ3AA8 rfq3aa10 = this.mLayoutState;
            i11 = rfq3aa10.aXYSYCVY;
            int i17 = rfq3aa10.zDWsfFRp;
            int i18 = rfq3aa10.eLbhX59K;
            if (i18 > 0) {
                iMax2 += i18;
            }
            m7KrVcu(this.mAnchorInfo);
            RFQ3AA8 rfq3aa11 = this.mLayoutState;
            rfq3aa11.oZ7qYn = iMax2;
            rfq3aa11.zDWsfFRp += rfq3aa11.ivfTYNl;
            fill(jg4Z0Io9, rfq3aa11, iMpOqqn, false);
            RFQ3AA8 rfq3aa12 = this.mLayoutState;
            i10 = rfq3aa12.aXYSYCVY;
            int i19 = rfq3aa12.eLbhX59K;
            if (i19 > 0) {
                rrOpSI(i17, i11);
                RFQ3AA8 rfq3aa13 = this.mLayoutState;
                rfq3aa13.oZ7qYn = i19;
                fill(jg4Z0Io9, rfq3aa13, iMpOqqn, false);
                i11 = this.mLayoutState.aXYSYCVY;
            }
        } else {
            m7KrVcu(mY3jR4);
            RFQ3AA8 rfq3aa14 = this.mLayoutState;
            rfq3aa14.oZ7qYn = iMax2;
            fill(jg4Z0Io9, rfq3aa14, iMpOqqn, false);
            RFQ3AA8 rfq3aa15 = this.mLayoutState;
            i10 = rfq3aa15.aXYSYCVY;
            int i20 = rfq3aa15.zDWsfFRp;
            int i21 = rfq3aa15.eLbhX59K;
            if (i21 > 0) {
                iMax += i21;
            }
            hOK23P5(this.mAnchorInfo);
            RFQ3AA8 rfq3aa16 = this.mLayoutState;
            rfq3aa16.oZ7qYn = iMax;
            rfq3aa16.zDWsfFRp += rfq3aa16.ivfTYNl;
            fill(jg4Z0Io9, rfq3aa16, iMpOqqn, false);
            RFQ3AA8 rfq3aa17 = this.mLayoutState;
            i11 = rfq3aa17.aXYSYCVY;
            int i22 = rfq3aa17.eLbhX59K;
            if (i22 > 0) {
                sVizei(i20, i10);
                RFQ3AA8 rfq3aa18 = this.mLayoutState;
                rfq3aa18.oZ7qYn = i22;
                fill(jg4Z0Io9, rfq3aa18, iMpOqqn, false);
                i10 = this.mLayoutState.aXYSYCVY;
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int iNyeBEo2 = nyeBEo(i10, jg4Z0Io9, iMpOqqn, true);
                i12 = i11 + iNyeBEo2;
                i13 = i10 + iNyeBEo2;
                iNyeBEo = wtGiK9b(i12, jg4Z0Io9, iMpOqqn, false);
            } else {
                int iWtGiK9b = wtGiK9b(i11, jg4Z0Io9, iMpOqqn, true);
                i12 = i11 + iWtGiK9b;
                i13 = i10 + iWtGiK9b;
                iNyeBEo = nyeBEo(i13, jg4Z0Io9, iMpOqqn, false);
            }
            i11 = i12 + iNyeBEo;
            i10 = i13 + iNyeBEo;
        }
        fk0tr(jg4Z0Io9, iMpOqqn, i11, i10);
        if (iMpOqqn.osx7Pl0E()) {
            this.mAnchorInfo.ivfTYNl();
        } else {
            this.mOrientationHelper.oyaOvpOs();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onLayoutCompleted(RecyclerView.IMpOqqn iMpOqqn) {
        super.onLayoutCompleted(iMpOqqn);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.ivfTYNl();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.aXYSYCVY();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.aXYSYCVY();
            return savedState;
        }
        ensureLayoutState();
        boolean z10 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
        savedState.gmzPK = z10;
        if (z10) {
            View viewJdF33N = jdF33N();
            savedState.vo5p9AUA = this.mOrientationHelper.rjljd6i() - this.mOrientationHelper.zDWsfFRp(viewJdF33N);
            savedState.njNibPNp = getPosition(viewJdF33N);
            return savedState;
        }
        View viewGA0EO = gA0EO();
        savedState.njNibPNp = getPosition(viewGA0EO);
        savedState.vo5p9AUA = this.mOrientationHelper.dUI84(viewGA0EO) - this.mOrientationHelper.uYRSwDm();
        return savedState;
    }

    public void prepareForDrop(View view, View view2, int i10, int i11) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        myMyVU();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        byte b10 = position < position2 ? (byte) 1 : (byte) -1;
        if (this.mShouldReverseLayout) {
            if (b10 == 1) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.rjljd6i() - (this.mOrientationHelper.dUI84(view2) + this.mOrientationHelper.ivfTYNl(view)));
                return;
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.rjljd6i() - this.mOrientationHelper.zDWsfFRp(view2));
                return;
            }
        }
        if (b10 == -1) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.dUI84(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.zDWsfFRp(view2) - this.mOrientationHelper.ivfTYNl(view));
        }
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.q1ORKN() == 0 && this.mOrientationHelper.oZ7qYn() == 0;
    }

    public final void rrOpSI(int i10, int i11) {
        this.mLayoutState.eLbhX59K = i11 - this.mOrientationHelper.uYRSwDm();
        RFQ3AA8 rfq3aa8 = this.mLayoutState;
        rfq3aa8.zDWsfFRp = i10;
        rfq3aa8.ivfTYNl = this.mShouldReverseLayout ? 1 : -1;
        rfq3aa8.osx7Pl0E = -1;
        rfq3aa8.aXYSYCVY = i11;
        rfq3aa8.dUI84 = Integer.MIN_VALUE;
    }

    public final int sMxPLer(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return H8UuVVi.eLbhX59K(iMpOqqn, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public final void sVizei(int i10, int i11) {
        this.mLayoutState.eLbhX59K = this.mOrientationHelper.rjljd6i() - i11;
        RFQ3AA8 rfq3aa8 = this.mLayoutState;
        rfq3aa8.ivfTYNl = this.mShouldReverseLayout ? -1 : 1;
        rfq3aa8.zDWsfFRp = i10;
        rfq3aa8.osx7Pl0E = 1;
        rfq3aa8.aXYSYCVY = i11;
        rfq3aa8.dUI84 = Integer.MIN_VALUE;
    }

    public int scrollBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.eszJ2B0a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int iAbs = Math.abs(i10);
        fIz14cTt(i11, iAbs, true, iMpOqqn);
        RFQ3AA8 rfq3aa8 = this.mLayoutState;
        int iFill = rfq3aa8.dUI84 + fill(jg4Z0Io9, rfq3aa8, iMpOqqn, false);
        if (iFill < 0) {
            return 0;
        }
        if (iAbs > iFill) {
            i10 = i11 * iFill;
        }
        this.mOrientationHelper.rtsRj(-i10);
        this.mLayoutState.qLLw0g = i10;
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int scrollHorizontallyBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i10, jg4Z0Io9, iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void scrollToPosition(int i10) {
        this.mPendingScrollPosition = i10;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.aXYSYCVY();
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i10, int i11) {
        this.mPendingScrollPosition = i10;
        this.mPendingScrollPositionOffset = i11;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.aXYSYCVY();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int scrollVerticallyBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i10, jg4Z0Io9, iMpOqqn);
    }

    public void setInitialPrefetchItemCount(int i10) {
        this.mInitialPrefetchItemCount = i10;
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        assertNotInLayoutOrScroll(null);
        if (i10 != this.mOrientation || this.mOrientationHelper == null) {
            JmXmcSi jmXmcSiAXYSYCVY = JmXmcSi.aXYSYCVY(this, i10);
            this.mOrientationHelper = jmXmcSiAXYSYCVY;
            this.mAnchorInfo.eszJ2B0a = jmXmcSiAXYSYCVY;
            this.mOrientation = i10;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z10) {
        this.mRecycleChildrenOnDetach = z10;
    }

    public void setReverseLayout(boolean z10) {
        assertNotInLayoutOrScroll(null);
        if (z10 == this.mReverseLayout) {
            return;
        }
        this.mReverseLayout = z10;
        requestLayout();
    }

    public void setSmoothScrollbarEnabled(boolean z10) {
        this.mSmoothScrollbarEnabled = z10;
    }

    public void setStackFromEnd(boolean z10) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd == z10) {
            return;
        }
        this.mStackFromEnd = z10;
        requestLayout();
    }

    public final boolean sgXstV(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, MY3jR mY3jR) {
        View viewFindReferenceChild;
        boolean z10 = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && mY3jR.zDWsfFRp(focusedChild, iMpOqqn)) {
            mY3jR.eLbhX59K(focusedChild, getPosition(focusedChild));
            return true;
        }
        boolean z11 = this.mLastStackFromEnd;
        boolean z12 = this.mStackFromEnd;
        if (z11 != z12 || (viewFindReferenceChild = findReferenceChild(jg4Z0Io9, iMpOqqn, mY3jR.zDWsfFRp, z12)) == null) {
            return false;
        }
        mY3jR.aXYSYCVY(viewFindReferenceChild, getPosition(viewFindReferenceChild));
        if (!iMpOqqn.osx7Pl0E() && supportsPredictiveItemAnimations()) {
            int iDUI84 = this.mOrientationHelper.dUI84(viewFindReferenceChild);
            int iZDWsfFRp = this.mOrientationHelper.zDWsfFRp(viewFindReferenceChild);
            int iUYRSwDm = this.mOrientationHelper.uYRSwDm();
            int iRjljd6i = this.mOrientationHelper.rjljd6i();
            boolean z13 = iZDWsfFRp <= iUYRSwDm && iDUI84 < iUYRSwDm;
            if (iDUI84 >= iRjljd6i && iZDWsfFRp > iRjljd6i) {
                z10 = true;
            }
            if (z13 || z10) {
                if (mY3jR.zDWsfFRp) {
                    iUYRSwDm = iRjljd6i;
                }
                mY3jR.eLbhX59K = iUYRSwDm;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn, int i10) {
        U080F u080f = new U080F(recyclerView.getContext());
        u080f.setTargetPosition(i10);
        startSmoothScroll(u080f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void validateChildOrder() {
        getChildCount();
        if (getChildCount() < 1) {
            return;
        }
        int position = getPosition(getChildAt(0));
        int iDUI84 = this.mOrientationHelper.dUI84(getChildAt(0));
        if (this.mShouldReverseLayout) {
            for (int i10 = 1; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                int position2 = getPosition(childAt);
                int iDUI85 = this.mOrientationHelper.dUI84(childAt);
                if (position2 < position) {
                    z3luKc();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("detected invalid position. loc invalid? ");
                    sb2.append(iDUI85 < iDUI84);
                    throw new RuntimeException(sb2.toString());
                }
                if (iDUI85 > iDUI84) {
                    z3luKc();
                    throw new RuntimeException("detected invalid location");
                }
            }
            return;
        }
        for (int i11 = 1; i11 < getChildCount(); i11++) {
            View childAt2 = getChildAt(i11);
            int position3 = getPosition(childAt2);
            int iDUI86 = this.mOrientationHelper.dUI84(childAt2);
            if (position3 < position) {
                z3luKc();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("detected invalid position. loc invalid? ");
                sb3.append(iDUI86 < iDUI84);
                throw new RuntimeException(sb3.toString());
            }
            if (iDUI86 < iDUI84) {
                z3luKc();
                throw new RuntimeException("detected invalid location");
            }
        }
    }

    public final int wtGiK9b(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, boolean z10) {
        int iUYRSwDm;
        int iUYRSwDm2 = i10 - this.mOrientationHelper.uYRSwDm();
        if (iUYRSwDm2 <= 0) {
            return 0;
        }
        int i11 = -scrollBy(iUYRSwDm2, jg4Z0Io9, iMpOqqn);
        int i12 = i10 + i11;
        if (!z10 || (iUYRSwDm = i12 - this.mOrientationHelper.uYRSwDm()) <= 0) {
            return i11;
        }
        this.mOrientationHelper.rtsRj(-iUYRSwDm);
        return i11 - iUYRSwDm;
    }

    public final boolean ydGaB1bU(RecyclerView.IMpOqqn iMpOqqn, MY3jR mY3jR) {
        int i10;
        if (!iMpOqqn.osx7Pl0E() && (i10 = this.mPendingScrollPosition) != -1) {
            if (i10 >= 0 && i10 < iMpOqqn.aXYSYCVY()) {
                mY3jR.aXYSYCVY = this.mPendingScrollPosition;
                SavedState savedState = this.mPendingSavedState;
                if (savedState != null && savedState.eszJ2B0a()) {
                    boolean z10 = this.mPendingSavedState.gmzPK;
                    mY3jR.zDWsfFRp = z10;
                    if (z10) {
                        mY3jR.eLbhX59K = this.mOrientationHelper.rjljd6i() - this.mPendingSavedState.vo5p9AUA;
                    } else {
                        mY3jR.eLbhX59K = this.mOrientationHelper.uYRSwDm() + this.mPendingSavedState.vo5p9AUA;
                    }
                    return true;
                }
                if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) {
                    boolean z11 = this.mShouldReverseLayout;
                    mY3jR.zDWsfFRp = z11;
                    if (z11) {
                        mY3jR.eLbhX59K = this.mOrientationHelper.rjljd6i() - this.mPendingScrollPositionOffset;
                    } else {
                        mY3jR.eLbhX59K = this.mOrientationHelper.uYRSwDm() + this.mPendingScrollPositionOffset;
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0) {
                        mY3jR.zDWsfFRp = (this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout;
                    }
                    mY3jR.eszJ2B0a();
                } else {
                    if (this.mOrientationHelper.ivfTYNl(viewFindViewByPosition) > this.mOrientationHelper.yxejkub()) {
                        mY3jR.eszJ2B0a();
                        return true;
                    }
                    if (this.mOrientationHelper.dUI84(viewFindViewByPosition) - this.mOrientationHelper.uYRSwDm() < 0) {
                        mY3jR.eLbhX59K = this.mOrientationHelper.uYRSwDm();
                        mY3jR.zDWsfFRp = false;
                        return true;
                    }
                    if (this.mOrientationHelper.rjljd6i() - this.mOrientationHelper.zDWsfFRp(viewFindViewByPosition) < 0) {
                        mY3jR.eLbhX59K = this.mOrientationHelper.rjljd6i();
                        mY3jR.zDWsfFRp = true;
                        return true;
                    }
                    mY3jR.eLbhX59K = mY3jR.zDWsfFRp ? this.mOrientationHelper.zDWsfFRp(viewFindViewByPosition) + this.mOrientationHelper.mTWLV() : this.mOrientationHelper.dUI84(viewFindViewByPosition);
                }
                return true;
            }
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        }
        return false;
    }

    public final void z3luKc() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            getPosition(childAt);
            this.mOrientationHelper.dUI84(childAt);
        }
    }

    public LinearLayoutManager(Context context, int i10, boolean z10) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new MY3jR();
        this.mLayoutChunkResult = new AAnYcst();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i10);
        setReverseLayout(z10);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new MY3jR();
        this.mLayoutChunkResult = new AAnYcst();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.VI3TfJlk.LNd998w properties = RecyclerView.VI3TfJlk.getProperties(context, attributeSet, i10, i11);
        setOrientation(properties.eszJ2B0a);
        setReverseLayout(properties.eLbhX59K);
        setStackFromEnd(properties.zDWsfFRp);
    }

    public void onAnchorReady(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, MY3jR mY3jR, int i10) {
    }
}
