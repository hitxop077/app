package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.JmXmcSi;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.U080F;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class FlexboxLayoutManager extends RecyclerView.VI3TfJlk implements com.google.android.flexbox.MY3jR, RecyclerView.RkdvoZ.AAnYcst {
    public static final Rect jac3rpKK = new Rect();
    public final Context aunfN;
    public AAnYcst bBHqyf;
    public int c7YX1WU9;
    public JmXmcSi cOkM2;
    public RFQ3AA8 ca3iT;
    public final com.google.android.flexbox.RFQ3AA8 dNE3s;
    public boolean fdmP9GD;
    public int gmzPK;
    public SparseArray gzG2nSGx;
    public RecyclerView.Jg4Z0Io9 i2VlO;
    public int kEFka3;
    public int lw3QOa;
    public View lxTJQA;
    public boolean nhkrxQ;
    public int njNibPNp;
    public List pz7TsV;
    public int qLTwSRg;
    public SavedState sRtu3PUY;
    public com.google.android.flexbox.RFQ3AA8.AAnYcst unpHX;
    public int vo5p9AUA;
    public boolean vskcqLTQ;
    public int xINpNt2d;
    public JmXmcSi xnFvJEz;
    public int ytgMq;
    public int zYD7SXW6;
    public RecyclerView.IMpOqqn zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst {
        public int aXYSYCVY;
        public boolean dUI84;
        public int eLbhX59K;
        public int eszJ2B0a;
        public boolean ivfTYNl;
        public boolean osx7Pl0E;
        public int zDWsfFRp;

        public AAnYcst() {
            this.zDWsfFRp = 0;
        }

        public static /* synthetic */ int q1ORKN(AAnYcst aAnYcst, int i10) {
            int i11 = aAnYcst.zDWsfFRp + i10;
            aAnYcst.zDWsfFRp = i11;
            return i11;
        }

        public final void jAM6dcNA() {
            if (FlexboxLayoutManager.this.uYRSwDm() || !FlexboxLayoutManager.this.fdmP9GD) {
                this.eLbhX59K = this.ivfTYNl ? FlexboxLayoutManager.this.xnFvJEz.rjljd6i() : FlexboxLayoutManager.this.xnFvJEz.uYRSwDm();
            } else {
                this.eLbhX59K = this.ivfTYNl ? FlexboxLayoutManager.this.xnFvJEz.rjljd6i() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.xnFvJEz.uYRSwDm();
            }
        }

        public final void oyaOvpOs() {
            this.eszJ2B0a = -1;
            this.aXYSYCVY = -1;
            this.eLbhX59K = Integer.MIN_VALUE;
            this.osx7Pl0E = false;
            this.dUI84 = false;
            if (FlexboxLayoutManager.this.uYRSwDm()) {
                if (FlexboxLayoutManager.this.vo5p9AUA == 0) {
                    this.ivfTYNl = FlexboxLayoutManager.this.njNibPNp == 1;
                    return;
                } else {
                    this.ivfTYNl = FlexboxLayoutManager.this.vo5p9AUA == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.vo5p9AUA == 0) {
                this.ivfTYNl = FlexboxLayoutManager.this.njNibPNp == 3;
            } else {
                this.ivfTYNl = FlexboxLayoutManager.this.vo5p9AUA == 2;
            }
        }

        public final void rtsRj(View view) {
            JmXmcSi jmXmcSi = FlexboxLayoutManager.this.vo5p9AUA == 0 ? FlexboxLayoutManager.this.cOkM2 : FlexboxLayoutManager.this.xnFvJEz;
            if (FlexboxLayoutManager.this.uYRSwDm() || !FlexboxLayoutManager.this.fdmP9GD) {
                if (this.ivfTYNl) {
                    this.eLbhX59K = jmXmcSi.zDWsfFRp(view) + jmXmcSi.mTWLV();
                } else {
                    this.eLbhX59K = jmXmcSi.dUI84(view);
                }
            } else if (this.ivfTYNl) {
                this.eLbhX59K = jmXmcSi.dUI84(view) + jmXmcSi.mTWLV();
            } else {
                this.eLbhX59K = jmXmcSi.zDWsfFRp(view);
            }
            this.eszJ2B0a = FlexboxLayoutManager.this.getPosition(view);
            this.dUI84 = false;
            int[] iArr = FlexboxLayoutManager.this.dNE3s.eLbhX59K;
            int i10 = this.eszJ2B0a;
            if (i10 == -1) {
                i10 = 0;
            }
            int i11 = iArr[i10];
            this.aXYSYCVY = i11 != -1 ? i11 : 0;
            if (FlexboxLayoutManager.this.pz7TsV.size() > this.aXYSYCVY) {
                this.eszJ2B0a = ((com.google.android.flexbox.AAnYcst) FlexboxLayoutManager.this.pz7TsV.get(this.aXYSYCVY)).yxejkub;
            }
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.eszJ2B0a + ", mFlexLinePosition=" + this.aXYSYCVY + ", mCoordinate=" + this.eLbhX59K + ", mPerpendicularCoordinate=" + this.zDWsfFRp + ", mLayoutFromEnd=" + this.ivfTYNl + ", mValid=" + this.osx7Pl0E + ", mAssignedFromSavedState=" + this.dUI84 + '}';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public boolean aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public int eszJ2B0a;
        public int ivfTYNl;
        public int oZ7qYn;
        public int osx7Pl0E;
        public int rjljd6i;
        public int zDWsfFRp;
        public boolean zPJpxWz;

        public RFQ3AA8() {
            this.oZ7qYn = 1;
            this.rjljd6i = 1;
        }

        public static /* synthetic */ int bsO5Vo(RFQ3AA8 rfq3aa8, int i10) {
            int i11 = rfq3aa8.zDWsfFRp - i10;
            rfq3aa8.zDWsfFRp = i11;
            return i11;
        }

        public static /* synthetic */ int eLbhX59K(RFQ3AA8 rfq3aa8, int i10) {
            int i11 = rfq3aa8.ivfTYNl + i10;
            rfq3aa8.ivfTYNl = i11;
            return i11;
        }

        public static /* synthetic */ int n84TFkA9(RFQ3AA8 rfq3aa8, int i10) {
            int i11 = rfq3aa8.zDWsfFRp + i10;
            rfq3aa8.zDWsfFRp = i11;
            return i11;
        }

        public static /* synthetic */ int q1ORKN(RFQ3AA8 rfq3aa8) {
            int i10 = rfq3aa8.eLbhX59K;
            rfq3aa8.eLbhX59K = i10 + 1;
            return i10;
        }

        public static /* synthetic */ int rJCQt16(RFQ3AA8 rfq3aa8, int i10) {
            int i11 = rfq3aa8.osx7Pl0E + i10;
            rfq3aa8.osx7Pl0E = i11;
            return i11;
        }

        public static /* synthetic */ int rjljd6i(RFQ3AA8 rfq3aa8, int i10) {
            int i11 = rfq3aa8.eszJ2B0a - i10;
            rfq3aa8.eszJ2B0a = i11;
            return i11;
        }

        public static /* synthetic */ int uTIfLNK0(RFQ3AA8 rfq3aa8) {
            int i10 = rfq3aa8.eLbhX59K;
            rfq3aa8.eLbhX59K = i10 - 1;
            return i10;
        }

        public static /* synthetic */ int uYRSwDm(RFQ3AA8 rfq3aa8, int i10) {
            int i11 = rfq3aa8.eLbhX59K + i10;
            rfq3aa8.eLbhX59K = i11;
            return i11;
        }

        public static /* synthetic */ int zDWsfFRp(RFQ3AA8 rfq3aa8, int i10) {
            int i11 = rfq3aa8.ivfTYNl - i10;
            rfq3aa8.ivfTYNl = i11;
            return i11;
        }

        public final boolean jdF33N(RecyclerView.IMpOqqn iMpOqqn, List list) {
            int i10;
            int i11 = this.zDWsfFRp;
            return i11 >= 0 && i11 < iMpOqqn.aXYSYCVY() && (i10 = this.eLbhX59K) >= 0 && i10 < list.size();
        }

        public String toString() {
            return "LayoutState{mAvailable=" + this.eszJ2B0a + ", mFlexLinePosition=" + this.eLbhX59K + ", mPosition=" + this.zDWsfFRp + ", mOffset=" + this.ivfTYNl + ", mScrollingOffset=" + this.osx7Pl0E + ", mLastScrollDelta=" + this.dUI84 + ", mItemDirection=" + this.oZ7qYn + ", mLayoutDirection=" + this.rjljd6i + '}';
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    private void dhljW(RecyclerView.Jg4Z0Io9 jg4Z0Io9, int i10, int i11) {
        while (i11 >= i10) {
            removeAndRecycleViewAt(i11, jg4Z0Io9);
            i11--;
        }
    }

    private void ensureLayoutState() {
        if (this.ca3iT == null) {
            this.ca3iT = new RFQ3AA8();
        }
    }

    private int fIz14cTt(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, boolean z10) {
        int iBzHsCEa;
        int iRjljd6i;
        if (uYRSwDm() || !this.fdmP9GD) {
            int iRjljd6i2 = this.xnFvJEz.rjljd6i() - i10;
            if (iRjljd6i2 <= 0) {
                return 0;
            }
            iBzHsCEa = -bzHsCEa(-iRjljd6i2, jg4Z0Io9, iMpOqqn);
        } else {
            int iUYRSwDm = i10 - this.xnFvJEz.uYRSwDm();
            if (iUYRSwDm <= 0) {
                return 0;
            }
            iBzHsCEa = bzHsCEa(iUYRSwDm, jg4Z0Io9, iMpOqqn);
        }
        int i11 = i10 + iBzHsCEa;
        if (!z10 || (iRjljd6i = this.xnFvJEz.rjljd6i() - i11) <= 0) {
            return iBzHsCEa;
        }
        this.xnFvJEz.rtsRj(iRjljd6i);
        return iRjljd6i + iBzHsCEa;
    }

    private int fk0tr(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iAXYSYCVY = iMpOqqn.aXYSYCVY();
        View viewD3penA = d3penA(iAXYSYCVY);
        View viewMyMyVU = myMyVU(iAXYSYCVY);
        if (iMpOqqn.aXYSYCVY() != 0 && viewD3penA != null && viewMyMyVU != null) {
            int position = getPosition(viewD3penA);
            int position2 = getPosition(viewMyMyVU);
            int iAbs = Math.abs(this.xnFvJEz.zDWsfFRp(viewMyMyVU) - this.xnFvJEz.dUI84(viewD3penA));
            int[] iArr = this.dNE3s.eLbhX59K;
            int i10 = iArr[position];
            if (i10 != 0 && i10 != -1) {
                return Math.round((i10 * (iAbs / ((iArr[position2] - i10) + 1))) + (this.xnFvJEz.uYRSwDm() - this.xnFvJEz.dUI84(viewD3penA)));
            }
        }
        return 0;
    }

    private int gA0EO(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iAXYSYCVY = iMpOqqn.aXYSYCVY();
        egsKh();
        View viewD3penA = d3penA(iAXYSYCVY);
        View viewMyMyVU = myMyVU(iAXYSYCVY);
        if (iMpOqqn.aXYSYCVY() == 0 || viewD3penA == null || viewMyMyVU == null) {
            return 0;
        }
        return Math.min(this.xnFvJEz.yxejkub(), this.xnFvJEz.zDWsfFRp(viewMyMyVU) - this.xnFvJEz.dUI84(viewD3penA));
    }

    private View rrOpSI() {
        return getChildAt(0);
    }

    public static boolean rtsRj(int i10, int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (i12 > 0 && i10 != i12) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i10;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i10;
        }
        return true;
    }

    private int sVizei(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, boolean z10) {
        int iBzHsCEa;
        int iUYRSwDm;
        if (uYRSwDm() || !this.fdmP9GD) {
            int iUYRSwDm2 = i10 - this.xnFvJEz.uYRSwDm();
            if (iUYRSwDm2 <= 0) {
                return 0;
            }
            iBzHsCEa = -bzHsCEa(iUYRSwDm2, jg4Z0Io9, iMpOqqn);
        } else {
            int iRjljd6i = this.xnFvJEz.rjljd6i() - i10;
            if (iRjljd6i <= 0) {
                return 0;
            }
            iBzHsCEa = bzHsCEa(-iRjljd6i, jg4Z0Io9, iMpOqqn);
        }
        int i11 = i10 + iBzHsCEa;
        if (!z10 || (iUYRSwDm = i11 - this.xnFvJEz.uYRSwDm()) <= 0) {
            return iBzHsCEa;
        }
        this.xnFvJEz.rtsRj(-iUYRSwDm);
        return iBzHsCEa - iUYRSwDm;
    }

    private boolean shouldMeasureChild(View view, int i10, int i11, RecyclerView.LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && rtsRj(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) layoutParams).width) && rtsRj(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    private int z3luKc(RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iAXYSYCVY = iMpOqqn.aXYSYCVY();
        View viewD3penA = d3penA(iAXYSYCVY);
        View viewMyMyVU = myMyVU(iAXYSYCVY);
        if (iMpOqqn.aXYSYCVY() == 0 || viewD3penA == null || viewMyMyVU == null) {
            return 0;
        }
        return (int) ((Math.abs(this.xnFvJEz.zDWsfFRp(viewMyMyVU) - this.xnFvJEz.dUI84(viewD3penA)) / ((findLastVisibleItemPosition() - findFirstVisibleItemPosition()) + 1)) * iMpOqqn.aXYSYCVY());
    }

    public final View aNB31q(int i10, int i11, int i12) {
        int position;
        egsKh();
        ensureLayoutState();
        int iUYRSwDm = this.xnFvJEz.uYRSwDm();
        int iRjljd6i = this.xnFvJEz.rjljd6i();
        int i13 = i11 > i10 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i12) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).eLbhX59K()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.xnFvJEz.dUI84(childAt) >= iUYRSwDm && this.xnFvJEz.zDWsfFRp(childAt) <= iRjljd6i) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i10 += i13;
        }
        return view != null ? view : view2;
    }

    @Override // com.google.android.flexbox.MY3jR
    public void aXYSYCVY(View view, int i10, int i11, com.google.android.flexbox.AAnYcst aAnYcst) {
        calculateItemDecorationsForChild(view, jac3rpKK);
        if (uYRSwDm()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            aAnYcst.ivfTYNl += leftDecorationWidth;
            aAnYcst.osx7Pl0E += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            aAnYcst.ivfTYNl += topDecorationHeight;
            aAnYcst.osx7Pl0E += topDecorationHeight;
        }
    }

    public final boolean ajI4U(RecyclerView.IMpOqqn iMpOqqn, AAnYcst aAnYcst, SavedState savedState) {
        int i10;
        View childAt;
        if (!iMpOqqn.osx7Pl0E() && (i10 = this.ytgMq) != -1) {
            if (i10 >= 0 && i10 < iMpOqqn.aXYSYCVY()) {
                aAnYcst.eszJ2B0a = this.ytgMq;
                aAnYcst.aXYSYCVY = this.dNE3s.eLbhX59K[aAnYcst.eszJ2B0a];
                SavedState savedState2 = this.sRtu3PUY;
                if (savedState2 != null && savedState2.dUI84(iMpOqqn.aXYSYCVY())) {
                    aAnYcst.eLbhX59K = this.xnFvJEz.uYRSwDm() + savedState.vo5p9AUA;
                    aAnYcst.dUI84 = true;
                    aAnYcst.aXYSYCVY = -1;
                    return true;
                }
                if (this.lw3QOa != Integer.MIN_VALUE) {
                    if (uYRSwDm() || !this.fdmP9GD) {
                        aAnYcst.eLbhX59K = this.xnFvJEz.uYRSwDm() + this.lw3QOa;
                    } else {
                        aAnYcst.eLbhX59K = this.lw3QOa - this.xnFvJEz.zPJpxWz();
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.ytgMq);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
                        aAnYcst.ivfTYNl = this.ytgMq < getPosition(childAt);
                    }
                    aAnYcst.jAM6dcNA();
                } else {
                    if (this.xnFvJEz.ivfTYNl(viewFindViewByPosition) > this.xnFvJEz.yxejkub()) {
                        aAnYcst.jAM6dcNA();
                        return true;
                    }
                    if (this.xnFvJEz.dUI84(viewFindViewByPosition) - this.xnFvJEz.uYRSwDm() < 0) {
                        aAnYcst.eLbhX59K = this.xnFvJEz.uYRSwDm();
                        aAnYcst.ivfTYNl = false;
                        return true;
                    }
                    if (this.xnFvJEz.rjljd6i() - this.xnFvJEz.zDWsfFRp(viewFindViewByPosition) < 0) {
                        aAnYcst.eLbhX59K = this.xnFvJEz.rjljd6i();
                        aAnYcst.ivfTYNl = true;
                        return true;
                    }
                    aAnYcst.eLbhX59K = aAnYcst.ivfTYNl ? this.xnFvJEz.zDWsfFRp(viewFindViewByPosition) + this.xnFvJEz.mTWLV() : this.xnFvJEz.dUI84(viewFindViewByPosition);
                }
                return true;
            }
            this.ytgMq = -1;
            this.lw3QOa = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110  */
    /* JADX WARN: Code duplicated, block: B:53:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0149  */
    public final int akPTh9t(com.google.android.flexbox.AAnYcst aAnYcst, RFQ3AA8 rfq3aa8) {
        float f10;
        float f11;
        float f12;
        float measuredWidth;
        float measuredWidth2;
        float fMax;
        int iAXYSYCVY;
        int i10;
        int i11;
        float f13;
        View viewELbhX59K;
        float f14;
        int iEImdmIyv;
        int iC1pvtY;
        LayoutParams layoutParams;
        float leftDecorationWidth;
        float rightDecorationWidth;
        int topDecorationHeight;
        com.google.android.flexbox.AAnYcst aAnYcst2 = aAnYcst;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int width = getWidth();
        int i12 = rfq3aa8.ivfTYNl;
        if (rfq3aa8.rjljd6i == -1) {
            i12 -= aAnYcst2.dUI84;
        }
        int i13 = i12;
        int i14 = rfq3aa8.zDWsfFRp;
        int i15 = this.gmzPK;
        int i16 = 1;
        if (i15 == 0) {
            f10 = paddingLeft;
            f11 = width - paddingRight;
        } else {
            if (i15 != 1) {
                if (i15 == 2) {
                    int i17 = aAnYcst2.ivfTYNl;
                    f10 = paddingLeft + ((width - i17) / 2.0f);
                    f11 = (width - paddingRight) - ((width - i17) / 2.0f);
                } else if (i15 == 3) {
                    f10 = paddingLeft;
                    int i18 = aAnYcst2.oZ7qYn;
                    f12 = (width - aAnYcst2.ivfTYNl) / (i18 != 1 ? i18 - 1 : 1.0f);
                    f11 = width - paddingRight;
                } else if (i15 == 4) {
                    int i19 = aAnYcst2.oZ7qYn;
                    f12 = i19 != 0 ? (width - aAnYcst2.ivfTYNl) / i19 : 0.0f;
                    float f15 = f12 / 2.0f;
                    f10 = paddingLeft + f15;
                    f11 = (width - paddingRight) - f15;
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.gmzPK);
                    }
                    int i20 = aAnYcst2.oZ7qYn;
                    f12 = i20 != 0 ? (width - aAnYcst2.ivfTYNl) / (i20 + 1) : 0.0f;
                    f10 = paddingLeft + f12;
                    f11 = (width - paddingRight) - f12;
                }
                measuredWidth = f10 - this.bBHqyf.zDWsfFRp;
                measuredWidth2 = f11 - this.bBHqyf.zDWsfFRp;
                fMax = Math.max(f12, 0.0f);
                iAXYSYCVY = aAnYcst2.aXYSYCVY();
                i10 = 0;
                i11 = i14;
                while (i11 < i14 + iAXYSYCVY) {
                    f13 = measuredWidth2;
                    viewELbhX59K = eLbhX59K(i11);
                    if (viewELbhX59K == null) {
                        measuredWidth2 = f13;
                        f14 = fMax;
                    } else {
                        if (rfq3aa8.rjljd6i == i16) {
                            calculateItemDecorationsForChild(viewELbhX59K, jac3rpKK);
                            addView(viewELbhX59K);
                        } else {
                            calculateItemDecorationsForChild(viewELbhX59K, jac3rpKK);
                            addView(viewELbhX59K, i10);
                            i10++;
                        }
                        int i21 = i10;
                        com.google.android.flexbox.RFQ3AA8 rfq3aa9 = this.dNE3s;
                        f14 = fMax;
                        long j10 = rfq3aa9.zDWsfFRp[i11];
                        iEImdmIyv = rfq3aa9.eImdmIyv(j10);
                        iC1pvtY = this.dNE3s.c1pvtY(j10);
                        layoutParams = (LayoutParams) viewELbhX59K.getLayoutParams();
                        if (shouldMeasureChild(viewELbhX59K, iEImdmIyv, iC1pvtY, layoutParams)) {
                            viewELbhX59K.measure(iEImdmIyv, iC1pvtY);
                        }
                        leftDecorationWidth = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + getLeftDecorationWidth(viewELbhX59K);
                        rightDecorationWidth = f13 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getRightDecorationWidth(viewELbhX59K));
                        topDecorationHeight = i13 + getTopDecorationHeight(viewELbhX59K);
                        if (this.fdmP9GD) {
                            this.dNE3s.sVizei(viewELbhX59K, aAnYcst2, Math.round(rightDecorationWidth) - viewELbhX59K.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), viewELbhX59K.getMeasuredHeight() + topDecorationHeight);
                        } else {
                            this.dNE3s.sVizei(viewELbhX59K, aAnYcst, Math.round(leftDecorationWidth), topDecorationHeight, viewELbhX59K.getMeasuredWidth() + Math.round(leftDecorationWidth), topDecorationHeight + viewELbhX59K.getMeasuredHeight());
                        }
                        measuredWidth = leftDecorationWidth + viewELbhX59K.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getRightDecorationWidth(viewELbhX59K) + f14;
                        i10 = i21;
                        measuredWidth2 = rightDecorationWidth - (((viewELbhX59K.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + getLeftDecorationWidth(viewELbhX59K)) + f14);
                    }
                    i11++;
                    aAnYcst2 = aAnYcst;
                    fMax = f14;
                    i16 = 1;
                }
                RFQ3AA8.uYRSwDm(rfq3aa8, this.ca3iT.rjljd6i);
                return aAnYcst.eszJ2B0a();
            }
            int i22 = aAnYcst2.ivfTYNl;
            float f16 = (width - i22) + paddingRight;
            f11 = i22 - paddingLeft;
            f10 = f16;
        }
        f12 = 0.0f;
        measuredWidth = f10 - this.bBHqyf.zDWsfFRp;
        measuredWidth2 = f11 - this.bBHqyf.zDWsfFRp;
        fMax = Math.max(f12, 0.0f);
        iAXYSYCVY = aAnYcst2.aXYSYCVY();
        i10 = 0;
        i11 = i14;
        while (i11 < i14 + iAXYSYCVY) {
            f13 = measuredWidth2;
            viewELbhX59K = eLbhX59K(i11);
            if (viewELbhX59K == null) {
                measuredWidth2 = f13;
                f14 = fMax;
            } else {
                if (rfq3aa8.rjljd6i == i16) {
                    calculateItemDecorationsForChild(viewELbhX59K, jac3rpKK);
                    addView(viewELbhX59K);
                } else {
                    calculateItemDecorationsForChild(viewELbhX59K, jac3rpKK);
                    addView(viewELbhX59K, i10);
                    i10++;
                }
                int i23 = i10;
                com.google.android.flexbox.RFQ3AA8 rfq3aa10 = this.dNE3s;
                f14 = fMax;
                long j11 = rfq3aa10.zDWsfFRp[i11];
                iEImdmIyv = rfq3aa10.eImdmIyv(j11);
                iC1pvtY = this.dNE3s.c1pvtY(j11);
                layoutParams = (LayoutParams) viewELbhX59K.getLayoutParams();
                if (shouldMeasureChild(viewELbhX59K, iEImdmIyv, iC1pvtY, layoutParams)) {
                    viewELbhX59K.measure(iEImdmIyv, iC1pvtY);
                }
                leftDecorationWidth = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + getLeftDecorationWidth(viewELbhX59K);
                rightDecorationWidth = f13 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getRightDecorationWidth(viewELbhX59K));
                topDecorationHeight = i13 + getTopDecorationHeight(viewELbhX59K);
                if (this.fdmP9GD) {
                    this.dNE3s.sVizei(viewELbhX59K, aAnYcst2, Math.round(rightDecorationWidth) - viewELbhX59K.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), viewELbhX59K.getMeasuredHeight() + topDecorationHeight);
                } else {
                    this.dNE3s.sVizei(viewELbhX59K, aAnYcst, Math.round(leftDecorationWidth), topDecorationHeight, viewELbhX59K.getMeasuredWidth() + Math.round(leftDecorationWidth), topDecorationHeight + viewELbhX59K.getMeasuredHeight());
                }
                measuredWidth = leftDecorationWidth + viewELbhX59K.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getRightDecorationWidth(viewELbhX59K) + f14;
                i10 = i23;
                measuredWidth2 = rightDecorationWidth - (((viewELbhX59K.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) + getLeftDecorationWidth(viewELbhX59K)) + f14);
            }
            i11++;
            aAnYcst2 = aAnYcst;
            fMax = f14;
            i16 = 1;
        }
        RFQ3AA8.uYRSwDm(rfq3aa8, this.ca3iT.rjljd6i);
        return aAnYcst.eszJ2B0a();
    }

    public final void ax4dV(AAnYcst aAnYcst, boolean z10, boolean z11) {
        if (z11) {
            zlPyDfl();
        } else {
            this.ca3iT.aXYSYCVY = false;
        }
        if (uYRSwDm() || !this.fdmP9GD) {
            this.ca3iT.eszJ2B0a = aAnYcst.eLbhX59K - this.xnFvJEz.uYRSwDm();
        } else {
            this.ca3iT.eszJ2B0a = (this.lxTJQA.getWidth() - aAnYcst.eLbhX59K) - this.xnFvJEz.uYRSwDm();
        }
        this.ca3iT.zDWsfFRp = aAnYcst.eszJ2B0a;
        this.ca3iT.oZ7qYn = 1;
        this.ca3iT.rjljd6i = -1;
        this.ca3iT.ivfTYNl = aAnYcst.eLbhX59K;
        this.ca3iT.osx7Pl0E = Integer.MIN_VALUE;
        this.ca3iT.eLbhX59K = aAnYcst.aXYSYCVY;
        if (!z10 || aAnYcst.aXYSYCVY <= 0 || this.pz7TsV.size() <= aAnYcst.aXYSYCVY) {
            return;
        }
        com.google.android.flexbox.AAnYcst aAnYcst2 = (com.google.android.flexbox.AAnYcst) this.pz7TsV.get(aAnYcst.aXYSYCVY);
        RFQ3AA8.uTIfLNK0(this.ca3iT);
        RFQ3AA8.bsO5Vo(this.ca3iT, aAnYcst2.aXYSYCVY());
    }

    public final void baBvqf(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RFQ3AA8 rfq3aa8) {
        int childCount;
        View childAt;
        if (rfq3aa8.osx7Pl0E < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(0)) == null) {
            return;
        }
        int i10 = this.dNE3s.eLbhX59K[getPosition(childAt)];
        int i11 = -1;
        if (i10 == -1) {
            return;
        }
        com.google.android.flexbox.AAnYcst aAnYcst = (com.google.android.flexbox.AAnYcst) this.pz7TsV.get(i10);
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2 != null) {
                if (!wtGiK9b(childAt2, rfq3aa8.osx7Pl0E)) {
                    break;
                }
                if (aAnYcst.mTWLV != getPosition(childAt2)) {
                    continue;
                } else if (i10 >= this.pz7TsV.size() - 1) {
                    i11 = i12;
                    break;
                } else {
                    i10 += rfq3aa8.rjljd6i;
                    aAnYcst = (com.google.android.flexbox.AAnYcst) this.pz7TsV.get(i10);
                    i11 = i12;
                }
            }
        }
        dhljW(jg4Z0Io9, 0, i11);
    }

    public final int bzHsCEa(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        egsKh();
        int i11 = 1;
        this.ca3iT.zPJpxWz = true;
        boolean z10 = !uYRSwDm() && this.fdmP9GD;
        if (!z10 ? i10 <= 0 : i10 >= 0) {
            i11 = -1;
        }
        int iAbs = Math.abs(i10);
        pGHyP(i11, iAbs);
        int iCeTXybVl = this.ca3iT.osx7Pl0E + ceTXybVl(jg4Z0Io9, iMpOqqn, this.ca3iT);
        if (iCeTXybVl < 0) {
            return 0;
        }
        if (z10) {
            if (iAbs > iCeTXybVl) {
                i10 = (-i11) * iCeTXybVl;
            }
        } else if (iAbs > iCeTXybVl) {
            i10 = i11 * iCeTXybVl;
        }
        this.xnFvJEz.rtsRj(-i10);
        this.ca3iT.dUI84 = i10;
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean canScrollHorizontally() {
        if (this.vo5p9AUA == 0) {
            return uYRSwDm();
        }
        if (!uYRSwDm()) {
            return true;
        }
        int width = getWidth();
        View view = this.lxTJQA;
        return width > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean canScrollVertically() {
        if (this.vo5p9AUA == 0) {
            return !uYRSwDm();
        }
        if (!uYRSwDm()) {
            int height = getHeight();
            View view = this.lxTJQA;
            if (height <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    public final int ceTXybVl(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn, RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.osx7Pl0E != Integer.MIN_VALUE) {
            if (rfq3aa8.eszJ2B0a < 0) {
                RFQ3AA8.rJCQt16(rfq3aa8, rfq3aa8.eszJ2B0a);
            }
            htsFy(jg4Z0Io9, rfq3aa8);
        }
        int i10 = rfq3aa8.eszJ2B0a;
        int iEszJ2B0a = rfq3aa8.eszJ2B0a;
        boolean zUYRSwDm = uYRSwDm();
        int iWZvYQ = 0;
        while (true) {
            if ((iEszJ2B0a <= 0 && !this.ca3iT.aXYSYCVY) || !rfq3aa8.jdF33N(iMpOqqn, this.pz7TsV)) {
                break;
            }
            com.google.android.flexbox.AAnYcst aAnYcst = (com.google.android.flexbox.AAnYcst) this.pz7TsV.get(rfq3aa8.eLbhX59K);
            rfq3aa8.zDWsfFRp = aAnYcst.yxejkub;
            iWZvYQ += wZvYQ(aAnYcst, rfq3aa8);
            if (zUYRSwDm || !this.fdmP9GD) {
                RFQ3AA8.eLbhX59K(rfq3aa8, aAnYcst.eszJ2B0a() * rfq3aa8.rjljd6i);
            } else {
                RFQ3AA8.zDWsfFRp(rfq3aa8, aAnYcst.eszJ2B0a() * rfq3aa8.rjljd6i);
            }
            iEszJ2B0a -= aAnYcst.eszJ2B0a();
        }
        RFQ3AA8.rjljd6i(rfq3aa8, iWZvYQ);
        if (rfq3aa8.osx7Pl0E != Integer.MIN_VALUE) {
            RFQ3AA8.rJCQt16(rfq3aa8, iWZvYQ);
            if (rfq3aa8.eszJ2B0a < 0) {
                RFQ3AA8.rJCQt16(rfq3aa8, rfq3aa8.eszJ2B0a);
            }
            htsFy(jg4Z0Io9, rfq3aa8);
        }
        return i10 - rfq3aa8.eszJ2B0a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void cn2fu(int i10) {
        if (i10 == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i11 = this.vo5p9AUA;
        if (i11 != i10) {
            if (i11 == 0 || i10 == 0) {
                removeAllViews();
                jdF33N();
            }
            this.vo5p9AUA = i10;
            this.xnFvJEz = null;
            this.cOkM2 = null;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollExtent(RecyclerView.IMpOqqn iMpOqqn) {
        return gA0EO(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollOffset(RecyclerView.IMpOqqn iMpOqqn) {
        return fk0tr(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeHorizontalScrollRange(RecyclerView.IMpOqqn iMpOqqn) {
        return z3luKc(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RkdvoZ.AAnYcst
    public PointF computeScrollVectorForPosition(int i10) {
        View childAt;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        int i11 = i10 < getPosition(childAt) ? -1 : 1;
        return uYRSwDm() ? new PointF(0.0f, i11) : new PointF(i11, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollExtent(RecyclerView.IMpOqqn iMpOqqn) {
        return gA0EO(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollOffset(RecyclerView.IMpOqqn iMpOqqn) {
        return fk0tr(iMpOqqn);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int computeVerticalScrollRange(RecyclerView.IMpOqqn iMpOqqn) {
        return z3luKc(iMpOqqn);
    }

    public final View d3penA(int i10) {
        View viewANB31q = aNB31q(0, getChildCount(), i10);
        if (viewANB31q == null) {
            return null;
        }
        int i11 = this.dNE3s.eLbhX59K[getPosition(viewANB31q)];
        if (i11 == -1) {
            return null;
        }
        return f4bPf(viewANB31q, (com.google.android.flexbox.AAnYcst) this.pz7TsV.get(i11));
    }

    @Override // com.google.android.flexbox.MY3jR
    public View dUI84(int i10) {
        return eLbhX59K(i10);
    }

    public final boolean e13FQ6(RecyclerView.IMpOqqn iMpOqqn, AAnYcst aAnYcst) {
        if (getChildCount() == 0) {
            return false;
        }
        View viewMyMyVU = aAnYcst.ivfTYNl ? myMyVU(iMpOqqn.aXYSYCVY()) : d3penA(iMpOqqn.aXYSYCVY());
        if (viewMyMyVU == null) {
            return false;
        }
        aAnYcst.rtsRj(viewMyMyVU);
        if (iMpOqqn.osx7Pl0E() || !supportsPredictiveItemAnimations()) {
            return true;
        }
        if (this.xnFvJEz.dUI84(viewMyMyVU) < this.xnFvJEz.rjljd6i() && this.xnFvJEz.zDWsfFRp(viewMyMyVU) >= this.xnFvJEz.uYRSwDm()) {
            return true;
        }
        aAnYcst.eLbhX59K = aAnYcst.ivfTYNl ? this.xnFvJEz.rjljd6i() : this.xnFvJEz.uYRSwDm();
        return true;
    }

    @Override // com.google.android.flexbox.MY3jR
    public View eLbhX59K(int i10) {
        View view = (View) this.gzG2nSGx.get(i10);
        return view != null ? view : this.i2VlO.yxejkub(i10);
    }

    public final void egsKh() {
        if (this.xnFvJEz != null) {
            return;
        }
        if (uYRSwDm()) {
            if (this.vo5p9AUA == 0) {
                this.xnFvJEz = JmXmcSi.eszJ2B0a(this);
                this.cOkM2 = JmXmcSi.eLbhX59K(this);
                return;
            } else {
                this.xnFvJEz = JmXmcSi.eLbhX59K(this);
                this.cOkM2 = JmXmcSi.eszJ2B0a(this);
                return;
            }
        }
        if (this.vo5p9AUA == 0) {
            this.xnFvJEz = JmXmcSi.eLbhX59K(this);
            this.cOkM2 = JmXmcSi.eszJ2B0a(this);
        } else {
            this.xnFvJEz = JmXmcSi.eszJ2B0a(this);
            this.cOkM2 = JmXmcSi.eLbhX59K(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public final View f4bPf(View view, com.google.android.flexbox.AAnYcst aAnYcst) {
        boolean zUYRSwDm = uYRSwDm();
        int i10 = aAnYcst.oZ7qYn;
        for (int i11 = 1; i11 < i10; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.fdmP9GD || zUYRSwDm) {
                    if (this.xnFvJEz.dUI84(view) > this.xnFvJEz.dUI84(childAt)) {
                        view = childAt;
                    }
                } else if (this.xnFvJEz.zDWsfFRp(view) < this.xnFvJEz.zDWsfFRp(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public int findFirstVisibleItemPosition() {
        View viewYdGaB1bU = ydGaB1bU(0, getChildCount(), false);
        if (viewYdGaB1bU == null) {
            return -1;
        }
        return getPosition(viewYdGaB1bU);
    }

    public int findLastVisibleItemPosition() {
        View viewYdGaB1bU = ydGaB1bU(getChildCount() - 1, -1, false);
        if (viewYdGaB1bU == null) {
            return -1;
        }
        return getPosition(viewYdGaB1bU);
    }

    public final int gOqrBax(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    public void gbFHS2(int i10) {
        int i11 = this.zYD7SXW6;
        if (i11 != i10) {
            if (i11 == 4 || i10 == 4) {
                removeAllViews();
                jdF33N();
            }
            this.zYD7SXW6 = i10;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getAlignItems() {
        return this.zYD7SXW6;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getFlexDirection() {
        return this.njNibPNp;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getFlexItemCount() {
        return this.zigsCJW.aXYSYCVY();
    }

    @Override // com.google.android.flexbox.MY3jR
    public List getFlexLinesInternal() {
        return this.pz7TsV;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getFlexWrap() {
        return this.vo5p9AUA;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getLargestMainSize() {
        if (this.pz7TsV.size() == 0) {
            return 0;
        }
        int size = this.pz7TsV.size();
        int iMax = Integer.MIN_VALUE;
        for (int i10 = 0; i10 < size; i10++) {
            iMax = Math.max(iMax, ((com.google.android.flexbox.AAnYcst) this.pz7TsV.get(i10)).ivfTYNl);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getMaxLine() {
        return this.xINpNt2d;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int getSumOfCrossSize() {
        int size = this.pz7TsV.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += ((com.google.android.flexbox.AAnYcst) this.pz7TsV.get(i11)).dUI84;
        }
        return i10;
    }

    public final int hOK23P5(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    public final void htsFy(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.zPJpxWz) {
            if (rfq3aa8.rjljd6i == -1) {
                pXVfQS(jg4Z0Io9, rfq3aa8);
            } else {
                baBvqf(jg4Z0Io9, rfq3aa8);
            }
        }
    }

    public final void iQPti(int i10) {
        if (i10 >= findLastVisibleItemPosition()) {
            return;
        }
        int childCount = getChildCount();
        this.dNE3s.oyaOvpOs(childCount);
        this.dNE3s.n84TFkA9(childCount);
        this.dNE3s.rtsRj(childCount);
        if (i10 >= this.dNE3s.eLbhX59K.length) {
            return;
        }
        this.c7YX1WU9 = i10;
        View viewRrOpSI = rrOpSI();
        if (viewRrOpSI == null) {
            return;
        }
        this.ytgMq = getPosition(viewRrOpSI);
        if (uYRSwDm() || !this.fdmP9GD) {
            this.lw3QOa = this.xnFvJEz.dUI84(viewRrOpSI) - this.xnFvJEz.uYRSwDm();
        } else {
            this.lw3QOa = this.xnFvJEz.zDWsfFRp(viewRrOpSI) + this.xnFvJEz.zPJpxWz();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int ivfTYNl(int i10, int i11, int i12) {
        return RecyclerView.VI3TfJlk.getChildMeasureSpec(getHeight(), getHeightMode(), i11, i12, canScrollVertically());
    }

    public final int jNLC3lHE(int i10) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        egsKh();
        boolean zUYRSwDm = uYRSwDm();
        View view = this.lxTJQA;
        int width = zUYRSwDm ? view.getWidth() : view.getHeight();
        int width2 = zUYRSwDm ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i10);
            if (i10 < 0) {
                return -Math.min((width2 + this.bBHqyf.zDWsfFRp) - width, iAbs);
            }
            if (this.bBHqyf.zDWsfFRp + i10 > 0) {
                return -this.bBHqyf.zDWsfFRp;
            }
        } else {
            if (i10 > 0) {
                return Math.min((width2 - this.bBHqyf.zDWsfFRp) - width, i10);
            }
            if (this.bBHqyf.zDWsfFRp + i10 < 0) {
                return -this.bBHqyf.zDWsfFRp;
            }
        }
        return i10;
    }

    public final void jdF33N() {
        this.pz7TsV.clear();
        this.bBHqyf.oyaOvpOs();
        this.bBHqyf.zDWsfFRp = 0;
    }

    public final boolean kOOHmYh(View view, boolean z10) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int iHOK23P5 = hOK23P5(view);
        int iGOqrBax = gOqrBax(view);
        int iYiLiUsMh = yiLiUsMh(view);
        int iM7KrVcu = m7KrVcu(view);
        boolean z11 = paddingLeft <= iHOK23P5 && width >= iYiLiUsMh;
        boolean z12 = iHOK23P5 >= width || iYiLiUsMh >= paddingLeft;
        boolean z13 = paddingTop <= iGOqrBax && height >= iM7KrVcu;
        boolean z14 = iGOqrBax >= height || iM7KrVcu >= paddingTop;
        if (z10) {
            return z11 && z13;
        }
        return z12 && z14;
    }

    public final int m7KrVcu(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    public final View myMyVU(int i10) {
        View viewANB31q = aNB31q(getChildCount() - 1, -1, i10);
        if (viewANB31q == null) {
            return null;
        }
        return sgXstV(viewANB31q, (com.google.android.flexbox.AAnYcst) this.pz7TsV.get(this.dNE3s.eLbhX59K[getPosition(viewANB31q)]));
    }

    public final boolean nyeBEo(View view, int i10) {
        if (uYRSwDm() || !this.fdmP9GD) {
            return this.xnFvJEz.dUI84(view) >= this.xnFvJEz.oZ7qYn() - i10;
        }
        return this.xnFvJEz.zDWsfFRp(view) <= i10;
    }

    public final void oFBLnx7() {
        int layoutDirection = getLayoutDirection();
        int i10 = this.njNibPNp;
        if (i10 == 0) {
            this.fdmP9GD = layoutDirection == 1;
            this.vskcqLTQ = this.vo5p9AUA == 2;
            return;
        }
        if (i10 == 1) {
            this.fdmP9GD = layoutDirection != 1;
            this.vskcqLTQ = this.vo5p9AUA == 2;
            return;
        }
        if (i10 == 2) {
            boolean z10 = layoutDirection == 1;
            this.fdmP9GD = z10;
            if (this.vo5p9AUA == 2) {
                this.fdmP9GD = !z10;
            }
            this.vskcqLTQ = false;
            return;
        }
        if (i10 != 3) {
            this.fdmP9GD = false;
            this.vskcqLTQ = false;
            return;
        }
        boolean z11 = layoutDirection == 1;
        this.fdmP9GD = z11;
        if (this.vo5p9AUA == 2) {
            this.fdmP9GD = !z11;
        }
        this.vskcqLTQ = true;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int oZ7qYn(View view, int i10, int i11) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (uYRSwDm()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onAdapterChanged(RecyclerView.GU39Hcg gU39Hcg, RecyclerView.GU39Hcg gU39Hcg2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.lxTJQA = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Jg4Z0Io9 jg4Z0Io9) {
        super.onDetachedFromWindow(recyclerView, jg4Z0Io9);
        if (this.nhkrxQ) {
            removeAndRecycleAllViews(jg4Z0Io9);
            jg4Z0Io9.eLbhX59K();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsAdded(recyclerView, i10, i11);
        iQPti(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        super.onItemsMoved(recyclerView, i10, i11, i12);
        iQPti(Math.min(i10, i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsRemoved(recyclerView, i10, i11);
        iQPti(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        super.onItemsUpdated(recyclerView, i10, i11, obj);
        iQPti(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onLayoutChildren(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        int i10;
        int i11;
        this.i2VlO = jg4Z0Io9;
        this.zigsCJW = iMpOqqn;
        int iAXYSYCVY = iMpOqqn.aXYSYCVY();
        if (iAXYSYCVY == 0 && iMpOqqn.osx7Pl0E()) {
            return;
        }
        oFBLnx7();
        egsKh();
        ensureLayoutState();
        this.dNE3s.oyaOvpOs(iAXYSYCVY);
        this.dNE3s.n84TFkA9(iAXYSYCVY);
        this.dNE3s.rtsRj(iAXYSYCVY);
        this.ca3iT.zPJpxWz = false;
        SavedState savedState = this.sRtu3PUY;
        if (savedState != null && savedState.dUI84(iAXYSYCVY)) {
            this.ytgMq = this.sRtu3PUY.njNibPNp;
        }
        if (!this.bBHqyf.osx7Pl0E || this.ytgMq != -1 || this.sRtu3PUY != null) {
            this.bBHqyf.oyaOvpOs();
            yRhi0ouT(iMpOqqn, this.bBHqyf);
            this.bBHqyf.osx7Pl0E = true;
        }
        detachAndScrapAttachedViews(jg4Z0Io9);
        if (this.bBHqyf.ivfTYNl) {
            ax4dV(this.bBHqyf, false, true);
        } else {
            zgyCN88q(this.bBHqyf, false, true);
        }
        rCZ0V(iAXYSYCVY);
        ceTXybVl(jg4Z0Io9, iMpOqqn, this.ca3iT);
        if (this.bBHqyf.ivfTYNl) {
            i11 = this.ca3iT.ivfTYNl;
            zgyCN88q(this.bBHqyf, true, false);
            ceTXybVl(jg4Z0Io9, iMpOqqn, this.ca3iT);
            i10 = this.ca3iT.ivfTYNl;
        } else {
            i10 = this.ca3iT.ivfTYNl;
            ax4dV(this.bBHqyf, true, false);
            ceTXybVl(jg4Z0Io9, iMpOqqn, this.ca3iT);
            i11 = this.ca3iT.ivfTYNl;
        }
        if (getChildCount() > 0) {
            if (this.bBHqyf.ivfTYNl) {
                sVizei(i11 + fIz14cTt(i10, jg4Z0Io9, iMpOqqn, true), jg4Z0Io9, iMpOqqn, false);
            } else {
                fIz14cTt(i10 + sVizei(i11, jg4Z0Io9, iMpOqqn, true), jg4Z0Io9, iMpOqqn, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onLayoutCompleted(RecyclerView.IMpOqqn iMpOqqn) {
        super.onLayoutCompleted(iMpOqqn);
        this.sRtu3PUY = null;
        this.ytgMq = -1;
        this.lw3QOa = Integer.MIN_VALUE;
        this.c7YX1WU9 = -1;
        this.bBHqyf.oyaOvpOs();
        this.gzG2nSGx.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.sRtu3PUY = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public Parcelable onSaveInstanceState() {
        if (this.sRtu3PUY != null) {
            return new SavedState(this.sRtu3PUY);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.oZ7qYn();
            return savedState;
        }
        View viewRrOpSI = rrOpSI();
        savedState.njNibPNp = getPosition(viewRrOpSI);
        savedState.vo5p9AUA = this.xnFvJEz.dUI84(viewRrOpSI) - this.xnFvJEz.uYRSwDm();
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:48:0x011d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0128  */
    /* JADX WARN: Code duplicated, block: B:53:0x0142  */
    /* JADX WARN: Code duplicated, block: B:55:0x0146  */
    /* JADX WARN: Code duplicated, block: B:56:0x0164  */
    /* JADX WARN: Code duplicated, block: B:57:0x0181  */
    /* JADX WARN: Code duplicated, block: B:59:0x0187  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a4  */
    public final int oqgjooY(com.google.android.flexbox.AAnYcst aAnYcst, RFQ3AA8 rfq3aa8) {
        float f10;
        float f11;
        float f12;
        float measuredHeight;
        float measuredHeight2;
        float fMax;
        int iAXYSYCVY;
        int i10;
        int i11;
        float f13;
        View viewELbhX59K;
        float f14;
        int iEImdmIyv;
        int iC1pvtY;
        LayoutParams layoutParams;
        float topDecorationHeight;
        float bottomDecorationHeight;
        int leftDecorationWidth;
        int rightDecorationWidth;
        boolean z10;
        boolean z11;
        com.google.android.flexbox.AAnYcst aAnYcst2 = aAnYcst;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i12 = rfq3aa8.ivfTYNl;
        int i13 = rfq3aa8.ivfTYNl;
        if (rfq3aa8.rjljd6i == -1) {
            int i14 = aAnYcst2.dUI84;
            i12 -= i14;
            i13 += i14;
        }
        int i15 = i12;
        int i16 = i13;
        int i17 = rfq3aa8.zDWsfFRp;
        int i18 = this.gmzPK;
        boolean z12 = true;
        if (i18 == 0) {
            f10 = paddingTop;
            f11 = height - paddingBottom;
        } else {
            if (i18 != 1) {
                if (i18 == 2) {
                    int i19 = aAnYcst2.ivfTYNl;
                    f10 = paddingTop + ((height - i19) / 2.0f);
                    f11 = (height - paddingBottom) - ((height - i19) / 2.0f);
                } else if (i18 == 3) {
                    f10 = paddingTop;
                    int i20 = aAnYcst2.oZ7qYn;
                    f12 = (height - aAnYcst2.ivfTYNl) / (i20 != 1 ? i20 - 1 : 1.0f);
                    f11 = height - paddingBottom;
                } else if (i18 == 4) {
                    int i21 = aAnYcst2.oZ7qYn;
                    f12 = i21 != 0 ? (height - aAnYcst2.ivfTYNl) / i21 : 0.0f;
                    float f15 = f12 / 2.0f;
                    f10 = paddingTop + f15;
                    f11 = (height - paddingBottom) - f15;
                } else {
                    if (i18 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.gmzPK);
                    }
                    int i22 = aAnYcst2.oZ7qYn;
                    f12 = i22 != 0 ? (height - aAnYcst2.ivfTYNl) / (i22 + 1) : 0.0f;
                    f10 = paddingTop + f12;
                    f11 = (height - paddingBottom) - f12;
                }
                measuredHeight = f10 - this.bBHqyf.zDWsfFRp;
                measuredHeight2 = f11 - this.bBHqyf.zDWsfFRp;
                fMax = Math.max(f12, 0.0f);
                iAXYSYCVY = aAnYcst2.aXYSYCVY();
                i10 = 0;
                i11 = i17;
                while (i11 < i17 + iAXYSYCVY) {
                    f13 = measuredHeight2;
                    viewELbhX59K = eLbhX59K(i11);
                    if (viewELbhX59K == null) {
                        measuredHeight2 = f13;
                        z11 = z12;
                        f14 = fMax;
                    } else {
                        com.google.android.flexbox.RFQ3AA8 rfq3aa9 = this.dNE3s;
                        f14 = fMax;
                        long j10 = rfq3aa9.zDWsfFRp[i11];
                        iEImdmIyv = rfq3aa9.eImdmIyv(j10);
                        iC1pvtY = this.dNE3s.c1pvtY(j10);
                        layoutParams = (LayoutParams) viewELbhX59K.getLayoutParams();
                        if (shouldMeasureChild(viewELbhX59K, iEImdmIyv, iC1pvtY, layoutParams)) {
                            viewELbhX59K.measure(iEImdmIyv, iC1pvtY);
                        }
                        topDecorationHeight = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getTopDecorationHeight(viewELbhX59K);
                        bottomDecorationHeight = f13 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getBottomDecorationHeight(viewELbhX59K));
                        if (rfq3aa8.rjljd6i == 1) {
                            calculateItemDecorationsForChild(viewELbhX59K, jac3rpKK);
                            addView(viewELbhX59K);
                        } else {
                            calculateItemDecorationsForChild(viewELbhX59K, jac3rpKK);
                            addView(viewELbhX59K, i10);
                            i10++;
                        }
                        int i23 = i10;
                        leftDecorationWidth = getLeftDecorationWidth(viewELbhX59K) + i15;
                        rightDecorationWidth = i16 - getRightDecorationWidth(viewELbhX59K);
                        z10 = this.fdmP9GD;
                        if (z10) {
                            z11 = true;
                            if (this.vskcqLTQ) {
                                this.dNE3s.m7KrVcu(viewELbhX59K, aAnYcst, z10, leftDecorationWidth, Math.round(bottomDecorationHeight) - viewELbhX59K.getMeasuredHeight(), leftDecorationWidth + viewELbhX59K.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                            } else {
                                this.dNE3s.m7KrVcu(viewELbhX59K, aAnYcst, z10, leftDecorationWidth, Math.round(topDecorationHeight), leftDecorationWidth + viewELbhX59K.getMeasuredWidth(), viewELbhX59K.getMeasuredHeight() + Math.round(topDecorationHeight));
                            }
                        } else if (this.vskcqLTQ) {
                            z11 = true;
                            this.dNE3s.m7KrVcu(viewELbhX59K, aAnYcst2, z10, rightDecorationWidth - viewELbhX59K.getMeasuredWidth(), Math.round(bottomDecorationHeight) - viewELbhX59K.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                        } else {
                            z11 = true;
                            this.dNE3s.m7KrVcu(viewELbhX59K, aAnYcst, z10, rightDecorationWidth - viewELbhX59K.getMeasuredWidth(), Math.round(topDecorationHeight), rightDecorationWidth, viewELbhX59K.getMeasuredHeight() + Math.round(topDecorationHeight));
                        }
                        measuredHeight = topDecorationHeight + viewELbhX59K.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getBottomDecorationHeight(viewELbhX59K) + f14;
                        i10 = i23;
                        measuredHeight2 = bottomDecorationHeight - (((viewELbhX59K.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + getTopDecorationHeight(viewELbhX59K)) + f14);
                    }
                    i11++;
                    aAnYcst2 = aAnYcst;
                    fMax = f14;
                    z12 = z11;
                }
                RFQ3AA8.uYRSwDm(rfq3aa8, this.ca3iT.rjljd6i);
                return aAnYcst.eszJ2B0a();
            }
            int i24 = aAnYcst2.ivfTYNl;
            float f16 = (height - i24) + paddingBottom;
            f11 = i24 - paddingTop;
            f10 = f16;
        }
        f12 = 0.0f;
        measuredHeight = f10 - this.bBHqyf.zDWsfFRp;
        measuredHeight2 = f11 - this.bBHqyf.zDWsfFRp;
        fMax = Math.max(f12, 0.0f);
        iAXYSYCVY = aAnYcst2.aXYSYCVY();
        i10 = 0;
        i11 = i17;
        while (i11 < i17 + iAXYSYCVY) {
            f13 = measuredHeight2;
            viewELbhX59K = eLbhX59K(i11);
            if (viewELbhX59K == null) {
                measuredHeight2 = f13;
                z11 = z12;
                f14 = fMax;
            } else {
                com.google.android.flexbox.RFQ3AA8 rfq3aa10 = this.dNE3s;
                f14 = fMax;
                long j11 = rfq3aa10.zDWsfFRp[i11];
                iEImdmIyv = rfq3aa10.eImdmIyv(j11);
                iC1pvtY = this.dNE3s.c1pvtY(j11);
                layoutParams = (LayoutParams) viewELbhX59K.getLayoutParams();
                if (shouldMeasureChild(viewELbhX59K, iEImdmIyv, iC1pvtY, layoutParams)) {
                    viewELbhX59K.measure(iEImdmIyv, iC1pvtY);
                }
                topDecorationHeight = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getTopDecorationHeight(viewELbhX59K);
                bottomDecorationHeight = f13 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getBottomDecorationHeight(viewELbhX59K));
                if (rfq3aa8.rjljd6i == 1) {
                    calculateItemDecorationsForChild(viewELbhX59K, jac3rpKK);
                    addView(viewELbhX59K);
                } else {
                    calculateItemDecorationsForChild(viewELbhX59K, jac3rpKK);
                    addView(viewELbhX59K, i10);
                    i10++;
                }
                int i25 = i10;
                leftDecorationWidth = getLeftDecorationWidth(viewELbhX59K) + i15;
                rightDecorationWidth = i16 - getRightDecorationWidth(viewELbhX59K);
                z10 = this.fdmP9GD;
                if (z10) {
                    z11 = true;
                    if (this.vskcqLTQ) {
                        this.dNE3s.m7KrVcu(viewELbhX59K, aAnYcst, z10, leftDecorationWidth, Math.round(bottomDecorationHeight) - viewELbhX59K.getMeasuredHeight(), leftDecorationWidth + viewELbhX59K.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                    } else {
                        this.dNE3s.m7KrVcu(viewELbhX59K, aAnYcst, z10, leftDecorationWidth, Math.round(topDecorationHeight), leftDecorationWidth + viewELbhX59K.getMeasuredWidth(), viewELbhX59K.getMeasuredHeight() + Math.round(topDecorationHeight));
                    }
                } else if (this.vskcqLTQ) {
                    z11 = true;
                    this.dNE3s.m7KrVcu(viewELbhX59K, aAnYcst2, z10, rightDecorationWidth - viewELbhX59K.getMeasuredWidth(), Math.round(bottomDecorationHeight) - viewELbhX59K.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                } else {
                    z11 = true;
                    this.dNE3s.m7KrVcu(viewELbhX59K, aAnYcst, z10, rightDecorationWidth - viewELbhX59K.getMeasuredWidth(), Math.round(topDecorationHeight), rightDecorationWidth, viewELbhX59K.getMeasuredHeight() + Math.round(topDecorationHeight));
                }
                measuredHeight = topDecorationHeight + viewELbhX59K.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getBottomDecorationHeight(viewELbhX59K) + f14;
                i10 = i25;
                measuredHeight2 = bottomDecorationHeight - (((viewELbhX59K.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + getTopDecorationHeight(viewELbhX59K)) + f14);
            }
            i11++;
            aAnYcst2 = aAnYcst;
            fMax = f14;
            z12 = z11;
        }
        RFQ3AA8.uYRSwDm(rfq3aa8, this.ca3iT.rjljd6i);
        return aAnYcst.eszJ2B0a();
    }

    @Override // com.google.android.flexbox.MY3jR
    public int osx7Pl0E(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (uYRSwDm()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    public final void pGHyP(int i10, int i11) {
        this.ca3iT.rjljd6i = i10;
        boolean zUYRSwDm = uYRSwDm();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z10 = !zUYRSwDm && this.fdmP9GD;
        if (i10 == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt == null) {
                return;
            }
            this.ca3iT.ivfTYNl = this.xnFvJEz.zDWsfFRp(childAt);
            int position = getPosition(childAt);
            View viewSgXstV = sgXstV(childAt, (com.google.android.flexbox.AAnYcst) this.pz7TsV.get(this.dNE3s.eLbhX59K[position]));
            this.ca3iT.oZ7qYn = 1;
            RFQ3AA8 rfq3aa8 = this.ca3iT;
            rfq3aa8.zDWsfFRp = position + rfq3aa8.oZ7qYn;
            if (this.dNE3s.eLbhX59K.length <= this.ca3iT.zDWsfFRp) {
                this.ca3iT.eLbhX59K = -1;
            } else {
                RFQ3AA8 rfq3aa9 = this.ca3iT;
                rfq3aa9.eLbhX59K = this.dNE3s.eLbhX59K[rfq3aa9.zDWsfFRp];
            }
            if (z10) {
                this.ca3iT.ivfTYNl = this.xnFvJEz.dUI84(viewSgXstV);
                this.ca3iT.osx7Pl0E = (-this.xnFvJEz.dUI84(viewSgXstV)) + this.xnFvJEz.uYRSwDm();
                RFQ3AA8 rfq3aa10 = this.ca3iT;
                rfq3aa10.osx7Pl0E = Math.max(rfq3aa10.osx7Pl0E, 0);
            } else {
                this.ca3iT.ivfTYNl = this.xnFvJEz.zDWsfFRp(viewSgXstV);
                this.ca3iT.osx7Pl0E = this.xnFvJEz.zDWsfFRp(viewSgXstV) - this.xnFvJEz.rjljd6i();
            }
            if ((this.ca3iT.eLbhX59K == -1 || this.ca3iT.eLbhX59K > this.pz7TsV.size() - 1) && this.ca3iT.zDWsfFRp <= getFlexItemCount()) {
                int i12 = i11 - this.ca3iT.osx7Pl0E;
                this.unpHX.eszJ2B0a();
                if (i12 > 0) {
                    if (zUYRSwDm) {
                        this.dNE3s.zDWsfFRp(this.unpHX, iMakeMeasureSpec, iMakeMeasureSpec2, i12, this.ca3iT.zDWsfFRp, this.pz7TsV);
                    } else {
                        this.dNE3s.dUI84(this.unpHX, iMakeMeasureSpec, iMakeMeasureSpec2, i12, this.ca3iT.zDWsfFRp, this.pz7TsV);
                    }
                    this.dNE3s.rJCQt16(iMakeMeasureSpec, iMakeMeasureSpec2, this.ca3iT.zDWsfFRp);
                    this.dNE3s.kOOHmYh(this.ca3iT.zDWsfFRp);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            if (childAt2 == null) {
                return;
            }
            this.ca3iT.ivfTYNl = this.xnFvJEz.dUI84(childAt2);
            int position2 = getPosition(childAt2);
            View viewF4bPf = f4bPf(childAt2, (com.google.android.flexbox.AAnYcst) this.pz7TsV.get(this.dNE3s.eLbhX59K[position2]));
            this.ca3iT.oZ7qYn = 1;
            int i13 = this.dNE3s.eLbhX59K[position2];
            if (i13 == -1) {
                i13 = 0;
            }
            if (i13 > 0) {
                this.ca3iT.zDWsfFRp = position2 - ((com.google.android.flexbox.AAnYcst) this.pz7TsV.get(i13 - 1)).aXYSYCVY();
            } else {
                this.ca3iT.zDWsfFRp = -1;
            }
            this.ca3iT.eLbhX59K = i13 > 0 ? i13 - 1 : 0;
            if (z10) {
                this.ca3iT.ivfTYNl = this.xnFvJEz.zDWsfFRp(viewF4bPf);
                this.ca3iT.osx7Pl0E = this.xnFvJEz.zDWsfFRp(viewF4bPf) - this.xnFvJEz.rjljd6i();
                RFQ3AA8 rfq3aa11 = this.ca3iT;
                rfq3aa11.osx7Pl0E = Math.max(rfq3aa11.osx7Pl0E, 0);
            } else {
                this.ca3iT.ivfTYNl = this.xnFvJEz.dUI84(viewF4bPf);
                this.ca3iT.osx7Pl0E = (-this.xnFvJEz.dUI84(viewF4bPf)) + this.xnFvJEz.uYRSwDm();
            }
        }
        RFQ3AA8 rfq3aa12 = this.ca3iT;
        rfq3aa12.eszJ2B0a = i11 - rfq3aa12.osx7Pl0E;
    }

    public final void pXVfQS(RecyclerView.Jg4Z0Io9 jg4Z0Io9, RFQ3AA8 rfq3aa8) {
        int childCount;
        int i10;
        View childAt;
        int i11;
        if (rfq3aa8.osx7Pl0E < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt((i10 = childCount - 1))) == null || (i11 = this.dNE3s.eLbhX59K[getPosition(childAt)]) == -1) {
            return;
        }
        com.google.android.flexbox.AAnYcst aAnYcst = (com.google.android.flexbox.AAnYcst) this.pz7TsV.get(i11);
        for (int i12 = i10; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            if (childAt2 != null) {
                if (!nyeBEo(childAt2, rfq3aa8.osx7Pl0E)) {
                    break;
                }
                if (aAnYcst.yxejkub != getPosition(childAt2)) {
                    continue;
                } else if (i11 <= 0) {
                    childCount = i12;
                    break;
                } else {
                    i11 += rfq3aa8.rjljd6i;
                    aAnYcst = (com.google.android.flexbox.AAnYcst) this.pz7TsV.get(i11);
                    childCount = i12;
                }
            }
        }
        dhljW(jg4Z0Io9, childCount, i10);
    }

    public void qCP0O(int i10) {
        if (this.gmzPK != i10) {
            this.gmzPK = i10;
            requestLayout();
        }
    }

    public final void rCZ0V(int i10) {
        int i11;
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z10 = false;
        if (uYRSwDm()) {
            int i13 = this.qLTwSRg;
            if (i13 != Integer.MIN_VALUE && i13 != width) {
                z10 = true;
            }
            i11 = this.ca3iT.aXYSYCVY ? this.aunfN.getResources().getDisplayMetrics().heightPixels : this.ca3iT.eszJ2B0a;
        } else {
            int i14 = this.kEFka3;
            if (i14 != Integer.MIN_VALUE && i14 != height) {
                z10 = true;
            }
            i11 = this.ca3iT.aXYSYCVY ? this.aunfN.getResources().getDisplayMetrics().widthPixels : this.ca3iT.eszJ2B0a;
        }
        int i15 = i11;
        this.qLTwSRg = width;
        this.kEFka3 = height;
        int i16 = this.c7YX1WU9;
        if (i16 == -1 && (this.ytgMq != -1 || z10)) {
            if (this.bBHqyf.ivfTYNl) {
                return;
            }
            this.pz7TsV.clear();
            this.unpHX.eszJ2B0a();
            if (uYRSwDm()) {
                this.dNE3s.ivfTYNl(this.unpHX, iMakeMeasureSpec, iMakeMeasureSpec2, i15, this.bBHqyf.eszJ2B0a, this.pz7TsV);
            } else {
                this.dNE3s.oZ7qYn(this.unpHX, iMakeMeasureSpec, iMakeMeasureSpec2, i15, this.bBHqyf.eszJ2B0a, this.pz7TsV);
            }
            this.pz7TsV = this.unpHX.eszJ2B0a;
            this.dNE3s.mTWLV(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.dNE3s.jNLC3lHE();
            AAnYcst aAnYcst = this.bBHqyf;
            aAnYcst.aXYSYCVY = this.dNE3s.eLbhX59K[aAnYcst.eszJ2B0a];
            this.ca3iT.eLbhX59K = this.bBHqyf.aXYSYCVY;
            return;
        }
        int iMin = i16 != -1 ? Math.min(i16, this.bBHqyf.eszJ2B0a) : this.bBHqyf.eszJ2B0a;
        this.unpHX.eszJ2B0a();
        if (!uYRSwDm()) {
            i12 = iMin;
            if (this.pz7TsV.size() > 0) {
                this.dNE3s.zPJpxWz(this.pz7TsV, i12);
                iMin = i12;
                this.dNE3s.aXYSYCVY(this.unpHX, iMakeMeasureSpec2, iMakeMeasureSpec, i15, iMin, this.bBHqyf.eszJ2B0a, this.pz7TsV);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                i12 = iMin;
            } else {
                this.dNE3s.rtsRj(i10);
                this.dNE3s.dUI84(this.unpHX, iMakeMeasureSpec, iMakeMeasureSpec2, i15, 0, this.pz7TsV);
            }
        } else if (this.pz7TsV.size() > 0) {
            this.dNE3s.zPJpxWz(this.pz7TsV, iMin);
            this.dNE3s.aXYSYCVY(this.unpHX, iMakeMeasureSpec, iMakeMeasureSpec2, i15, iMin, this.bBHqyf.eszJ2B0a, this.pz7TsV);
            i12 = iMin;
        } else {
            i12 = iMin;
            this.dNE3s.rtsRj(i10);
            this.dNE3s.zDWsfFRp(this.unpHX, iMakeMeasureSpec, iMakeMeasureSpec2, i15, 0, this.pz7TsV);
        }
        this.pz7TsV = this.unpHX.eszJ2B0a;
        this.dNE3s.rJCQt16(iMakeMeasureSpec, iMakeMeasureSpec2, i12);
        this.dNE3s.kOOHmYh(i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int scrollHorizontallyBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (!uYRSwDm() || this.vo5p9AUA == 0) {
            int iBzHsCEa = bzHsCEa(i10, jg4Z0Io9, iMpOqqn);
            this.gzG2nSGx.clear();
            return iBzHsCEa;
        }
        int iJNLC3lHE = jNLC3lHE(i10);
        AAnYcst.q1ORKN(this.bBHqyf, iJNLC3lHE);
        this.cOkM2.rtsRj(-iJNLC3lHE);
        return iJNLC3lHE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void scrollToPosition(int i10) {
        this.ytgMq = i10;
        this.lw3QOa = Integer.MIN_VALUE;
        SavedState savedState = this.sRtu3PUY;
        if (savedState != null) {
            savedState.oZ7qYn();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public int scrollVerticallyBy(int i10, RecyclerView.Jg4Z0Io9 jg4Z0Io9, RecyclerView.IMpOqqn iMpOqqn) {
        if (uYRSwDm() || (this.vo5p9AUA == 0 && !uYRSwDm())) {
            int iBzHsCEa = bzHsCEa(i10, jg4Z0Io9, iMpOqqn);
            this.gzG2nSGx.clear();
            return iBzHsCEa;
        }
        int iJNLC3lHE = jNLC3lHE(i10);
        AAnYcst.q1ORKN(this.bBHqyf, iJNLC3lHE);
        this.cOkM2.rtsRj(-iJNLC3lHE);
        return iJNLC3lHE;
    }

    @Override // com.google.android.flexbox.MY3jR
    public void setFlexLines(List list) {
        this.pz7TsV = list;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    public final View sgXstV(View view, com.google.android.flexbox.AAnYcst aAnYcst) {
        boolean zUYRSwDm = uYRSwDm();
        int childCount = (getChildCount() - aAnYcst.oZ7qYn) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.fdmP9GD || zUYRSwDm) {
                    if (this.xnFvJEz.zDWsfFRp(view) < this.xnFvJEz.zDWsfFRp(childAt)) {
                        view = childAt;
                    }
                } else if (this.xnFvJEz.dUI84(view) > this.xnFvJEz.dUI84(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn, int i10) {
        U080F u080f = new U080F(recyclerView.getContext());
        u080f.setTargetPosition(i10);
        startSmoothScroll(u080f);
    }

    public void supclA(int i10) {
        if (this.njNibPNp != i10) {
            removeAllViews();
            this.njNibPNp = i10;
            this.xnFvJEz = null;
            this.cOkM2 = null;
            jdF33N();
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.MY3jR
    public void uTIfLNK0(int i10, View view) {
        this.gzG2nSGx.put(i10, view);
    }

    @Override // com.google.android.flexbox.MY3jR
    public boolean uYRSwDm() {
        int i10 = this.njNibPNp;
        return i10 == 0 || i10 == 1;
    }

    public final int wZvYQ(com.google.android.flexbox.AAnYcst aAnYcst, RFQ3AA8 rfq3aa8) {
        return uYRSwDm() ? akPTh9t(aAnYcst, rfq3aa8) : oqgjooY(aAnYcst, rfq3aa8);
    }

    public final boolean wtGiK9b(View view, int i10) {
        if (uYRSwDm() || !this.fdmP9GD) {
            return this.xnFvJEz.zDWsfFRp(view) <= i10;
        }
        return this.xnFvJEz.oZ7qYn() - this.xnFvJEz.dUI84(view) <= i10;
    }

    public final void yRhi0ouT(RecyclerView.IMpOqqn iMpOqqn, AAnYcst aAnYcst) {
        if (ajI4U(iMpOqqn, aAnYcst, this.sRtu3PUY) || e13FQ6(iMpOqqn, aAnYcst)) {
            return;
        }
        aAnYcst.jAM6dcNA();
        aAnYcst.eszJ2B0a = 0;
        aAnYcst.aXYSYCVY = 0;
    }

    public final View ydGaB1bU(int i10, int i11, boolean z10) {
        int i12 = i11 > i10 ? 1 : -1;
        while (i10 != i11) {
            View childAt = getChildAt(i10);
            if (kOOHmYh(childAt, z10)) {
                return childAt;
            }
            i10 += i12;
        }
        return null;
    }

    public final int yiLiUsMh(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    @Override // com.google.android.flexbox.MY3jR
    public int zPJpxWz(int i10, int i11, int i12) {
        return RecyclerView.VI3TfJlk.getChildMeasureSpec(getWidth(), getWidthMode(), i11, i12, canScrollHorizontally());
    }

    public final void zgyCN88q(AAnYcst aAnYcst, boolean z10, boolean z11) {
        if (z11) {
            zlPyDfl();
        } else {
            this.ca3iT.aXYSYCVY = false;
        }
        if (uYRSwDm() || !this.fdmP9GD) {
            this.ca3iT.eszJ2B0a = this.xnFvJEz.rjljd6i() - aAnYcst.eLbhX59K;
        } else {
            this.ca3iT.eszJ2B0a = aAnYcst.eLbhX59K - getPaddingRight();
        }
        this.ca3iT.zDWsfFRp = aAnYcst.eszJ2B0a;
        this.ca3iT.oZ7qYn = 1;
        this.ca3iT.rjljd6i = 1;
        this.ca3iT.ivfTYNl = aAnYcst.eLbhX59K;
        this.ca3iT.osx7Pl0E = Integer.MIN_VALUE;
        this.ca3iT.eLbhX59K = aAnYcst.aXYSYCVY;
        if (!z10 || this.pz7TsV.size() <= 1 || aAnYcst.aXYSYCVY < 0 || aAnYcst.aXYSYCVY >= this.pz7TsV.size() - 1) {
            return;
        }
        com.google.android.flexbox.AAnYcst aAnYcst2 = (com.google.android.flexbox.AAnYcst) this.pz7TsV.get(aAnYcst.aXYSYCVY);
        RFQ3AA8.q1ORKN(this.ca3iT);
        RFQ3AA8.n84TFkA9(this.ca3iT, aAnYcst2.aXYSYCVY());
    }

    public final void zlPyDfl() {
        int heightMode = uYRSwDm() ? getHeightMode() : getWidthMode();
        this.ca3iT.aXYSYCVY = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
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

        public final boolean dUI84(int i10) {
            int i11 = this.njNibPNp;
            return i11 >= 0 && i11 < i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final void oZ7qYn() {
            this.njNibPNp = -1;
        }

        public String toString() {
            return "SavedState{mAnchorPosition=" + this.njNibPNp + ", mAnchorOffset=" + this.vo5p9AUA + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.njNibPNp);
            parcel.writeInt(this.vo5p9AUA);
        }

        public SavedState() {
        }

        public SavedState(Parcel parcel) {
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = parcel.readInt();
        }

        public SavedState(SavedState savedState) {
            this.njNibPNp = savedState.njNibPNp;
            this.vo5p9AUA = savedState.vo5p9AUA;
        }
    }

    public FlexboxLayoutManager(Context context, int i10, int i11) {
        this.xINpNt2d = -1;
        this.pz7TsV = new ArrayList();
        this.dNE3s = new com.google.android.flexbox.RFQ3AA8(this);
        this.bBHqyf = new AAnYcst();
        this.ytgMq = -1;
        this.lw3QOa = Integer.MIN_VALUE;
        this.qLTwSRg = Integer.MIN_VALUE;
        this.kEFka3 = Integer.MIN_VALUE;
        this.gzG2nSGx = new SparseArray();
        this.c7YX1WU9 = -1;
        this.unpHX = new com.google.android.flexbox.RFQ3AA8.AAnYcst();
        supclA(i10);
        cn2fu(i11);
        gbFHS2(4);
        this.aunfN = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.VI3TfJlk
    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsUpdated(recyclerView, i10, i11);
        iQPti(i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new MY3jR();
        public boolean bBHqyf;
        public int ca3iT;
        public int dNE3s;
        public float fdmP9GD;
        public int i2VlO;
        public float pz7TsV;
        public int vskcqLTQ;
        public float xINpNt2d;
        public int zigsCJW;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i10) {
                return new LayoutParams[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.xINpNt2d = 0.0f;
            this.fdmP9GD = 1.0f;
            this.vskcqLTQ = -1;
            this.pz7TsV = -1.0f;
            this.zigsCJW = 16777215;
            this.ca3iT = 16777215;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int dQccS3() {
            return this.zigsCJW;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int dSqtT() {
            return this.vskcqLTQ;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int e6rmnLZn() {
            return this.ca3iT;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int gbFHS2() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean lRish() {
            return this.bBHqyf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int ouycaSm() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float owktvLvb() {
            return this.fdmP9GD;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int tV9jQB5() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int wZvYQ() {
            return this.dNE3s;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeFloat(this.xINpNt2d);
            parcel.writeFloat(this.fdmP9GD);
            parcel.writeInt(this.vskcqLTQ);
            parcel.writeFloat(this.pz7TsV);
            parcel.writeInt(this.dNE3s);
            parcel.writeInt(this.i2VlO);
            parcel.writeInt(this.zigsCJW);
            parcel.writeInt(this.ca3iT);
            parcel.writeByte(this.bBHqyf ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.FlexItem
        public float xaBTL6e() {
            return this.pz7TsV;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int xh7Miikf() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int yFlnvGrD() {
            return this.i2VlO;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float zY0gbzI() {
            return this.xINpNt2d;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void znIff(int i10) {
            this.i2VlO = i10;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void zqwV0(int i10) {
            this.dNE3s = i10;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.xINpNt2d = 0.0f;
            this.fdmP9GD = 1.0f;
            this.vskcqLTQ = -1;
            this.pz7TsV = -1.0f;
            this.zigsCJW = 16777215;
            this.ca3iT = 16777215;
        }

        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.xINpNt2d = 0.0f;
            this.fdmP9GD = 1.0f;
            this.vskcqLTQ = -1;
            this.pz7TsV = -1.0f;
            this.zigsCJW = 16777215;
            this.ca3iT = 16777215;
            this.xINpNt2d = parcel.readFloat();
            this.fdmP9GD = parcel.readFloat();
            this.vskcqLTQ = parcel.readInt();
            this.pz7TsV = parcel.readFloat();
            this.dNE3s = parcel.readInt();
            this.i2VlO = parcel.readInt();
            this.zigsCJW = parcel.readInt();
            this.ca3iT = parcel.readInt();
            this.bBHqyf = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.xINpNt2d = -1;
        this.pz7TsV = new ArrayList();
        this.dNE3s = new com.google.android.flexbox.RFQ3AA8(this);
        this.bBHqyf = new AAnYcst();
        this.ytgMq = -1;
        this.lw3QOa = Integer.MIN_VALUE;
        this.qLTwSRg = Integer.MIN_VALUE;
        this.kEFka3 = Integer.MIN_VALUE;
        this.gzG2nSGx = new SparseArray();
        this.c7YX1WU9 = -1;
        this.unpHX = new com.google.android.flexbox.RFQ3AA8.AAnYcst();
        RecyclerView.VI3TfJlk.LNd998w properties = RecyclerView.VI3TfJlk.getProperties(context, attributeSet, i10, i11);
        int i12 = properties.eszJ2B0a;
        if (i12 != 0) {
            if (i12 == 1) {
                if (properties.eLbhX59K) {
                    supclA(3);
                } else {
                    supclA(2);
                }
            }
        } else if (properties.eLbhX59K) {
            supclA(1);
        } else {
            supclA(0);
        }
        cn2fu(1);
        gbFHS2(4);
        this.aunfN = context;
    }

    @Override // com.google.android.flexbox.MY3jR
    public void q1ORKN(com.google.android.flexbox.AAnYcst aAnYcst) {
    }
}
