package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.IntCompanionObject;
import nxhfvpq.Lx1jI;
import nxhfvpq.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean MEASURE = false;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.1.4";
    private static W7Cnq5 sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected androidx.constraintlayout.widget.AAnYcst mConstraintLayoutSpec;
    private RFQ3AA8 mConstraintSet;
    private int mConstraintSetId;
    private LNd998w mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected nxhfvpq.XbU7b mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    AAnYcst mMeasurer;
    private olb60wb.N1vNRFSd mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<nxhfvpq.N1vNRFSd> mTempMapIdToWidget;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements rygu31.AAnYcst.InterfaceC2225AAnYcst {
        public int aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public ConstraintLayout eszJ2B0a;
        public int ivfTYNl;
        public int osx7Pl0E;
        public int zDWsfFRp;

        public AAnYcst(ConstraintLayout constraintLayout) {
            this.eszJ2B0a = constraintLayout;
        }

        @Override // rygu31.AAnYcst.InterfaceC2225AAnYcst
        public final void aXYSYCVY(nxhfvpq.N1vNRFSd n1vNRFSd, rygu31.AAnYcst.MY3jR mY3jR) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i10;
            if (n1vNRFSd == null) {
                return;
            }
            if (n1vNRFSd.wZvYQ() == 8 && !n1vNRFSd.ajI4U()) {
                mY3jR.ivfTYNl = 0;
                mY3jR.osx7Pl0E = 0;
                mY3jR.dUI84 = 0;
                return;
            }
            if (n1vNRFSd.ydGaB1bU() == null) {
                return;
            }
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = mY3jR.eszJ2B0a;
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = mY3jR.aXYSYCVY;
            int i11 = mY3jR.eLbhX59K;
            int i12 = mY3jR.zDWsfFRp;
            int i13 = this.aXYSYCVY + this.eLbhX59K;
            int i14 = this.zDWsfFRp;
            View view = (View) n1vNRFSd.n84TFkA9();
            int[] iArr = MY3jR.eszJ2B0a;
            int i15 = iArr[aAnYcst.ordinal()];
            if (i15 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            } else if (i15 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.osx7Pl0E, i14, -2);
            } else if (i15 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.osx7Pl0E, i14 + n1vNRFSd.jdF33N(), -1);
            } else if (i15 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.osx7Pl0E, i14, -2);
                boolean z10 = n1vNRFSd.sMxPLer == 1;
                int i16 = mY3jR.zPJpxWz;
                if (i16 == rygu31.AAnYcst.MY3jR.q1ORKN || i16 == rygu31.AAnYcst.MY3jR.uTIfLNK0) {
                    boolean z11 = view.getMeasuredHeight() == n1vNRFSd.mK94T();
                    if (mY3jR.zPJpxWz == rygu31.AAnYcst.MY3jR.uTIfLNK0 || !z10 || ((z10 && z11) || (view instanceof Placeholder) || n1vNRFSd.pGHyP())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(n1vNRFSd.akPTh9t(), 1073741824);
                    }
                }
            }
            int i17 = iArr[aAnYcst2.ordinal()];
            if (i17 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else if (i17 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.dUI84, i13, -2);
            } else if (i17 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.dUI84, i13 + n1vNRFSd.kOOHmYh(), -1);
            } else if (i17 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.dUI84, i13, -2);
                boolean z12 = n1vNRFSd.c1pvtY == 1;
                int i18 = mY3jR.zPJpxWz;
                if (i18 == rygu31.AAnYcst.MY3jR.q1ORKN || i18 == rygu31.AAnYcst.MY3jR.uTIfLNK0) {
                    boolean z13 = view.getMeasuredWidth() == n1vNRFSd.akPTh9t();
                    if (mY3jR.zPJpxWz == rygu31.AAnYcst.MY3jR.uTIfLNK0 || !z12 || ((z12 && z13) || (view instanceof Placeholder) || n1vNRFSd.zgyCN88q())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(n1vNRFSd.mK94T(), 1073741824);
                    }
                }
            }
            nxhfvpq.XbU7b xbU7b = (nxhfvpq.XbU7b) n1vNRFSd.ydGaB1bU();
            if (xbU7b != null && Lx1jI.aXYSYCVY(ConstraintLayout.this.mOptimizationLevel, 256) && view.getMeasuredWidth() == n1vNRFSd.akPTh9t() && view.getMeasuredWidth() < xbU7b.akPTh9t() && view.getMeasuredHeight() == n1vNRFSd.mK94T() && view.getMeasuredHeight() < xbU7b.mK94T() && view.getBaseline() == n1vNRFSd.jAM6dcNA() && !n1vNRFSd.rCZ0V() && zDWsfFRp(n1vNRFSd.gA0EO(), iMakeMeasureSpec, n1vNRFSd.akPTh9t()) && zDWsfFRp(n1vNRFSd.fk0tr(), iMakeMeasureSpec2, n1vNRFSd.mK94T())) {
                mY3jR.ivfTYNl = n1vNRFSd.akPTh9t();
                mY3jR.osx7Pl0E = n1vNRFSd.mK94T();
                mY3jR.dUI84 = n1vNRFSd.jAM6dcNA();
                return;
            }
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
            boolean z14 = aAnYcst == aAnYcst3;
            boolean z15 = aAnYcst2 == aAnYcst3;
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst4 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT;
            boolean z16 = aAnYcst2 == aAnYcst4 || aAnYcst2 == nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
            boolean z17 = aAnYcst == aAnYcst4 || aAnYcst == nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
            boolean z18 = z14 && n1vNRFSd.baBvqf > 0.0f;
            boolean z19 = z15 && n1vNRFSd.baBvqf > 0.0f;
            if (view == null) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i19 = mY3jR.zPJpxWz;
            if (i19 != rygu31.AAnYcst.MY3jR.q1ORKN && i19 != rygu31.AAnYcst.MY3jR.uTIfLNK0 && z14 && n1vNRFSd.sMxPLer == 0 && z15 && n1vNRFSd.c1pvtY == 0) {
                i10 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof VirtualLayout) && (n1vNRFSd instanceof VVpVRy)) {
                    ((VirtualLayout) view).sMxPLer((VVpVRy) n1vNRFSd, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                n1vNRFSd.nCkWf(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i20 = n1vNRFSd.mK94T;
                iMax = i20 > 0 ? Math.max(i20, measuredWidth) : measuredWidth;
                int i21 = n1vNRFSd.eTQUrp;
                if (i21 > 0) {
                    iMax = Math.min(i21, iMax);
                }
                int i22 = n1vNRFSd.wtGiK9b;
                iMax2 = i22 > 0 ? Math.max(i22, measuredHeight) : measuredHeight;
                boolean z20 = z17;
                int i23 = n1vNRFSd.jdF33N;
                if (i23 > 0) {
                    iMax2 = Math.min(i23, iMax2);
                }
                if (!Lx1jI.aXYSYCVY(ConstraintLayout.this.mOptimizationLevel, 1)) {
                    if (z18 && z16) {
                        iMax = (int) ((iMax2 * n1vNRFSd.baBvqf) + 0.5f);
                    } else if (z19 && z20) {
                        iMax2 = (int) ((iMax / n1vNRFSd.baBvqf) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    n1vNRFSd.nCkWf(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i10 = -1;
            }
            boolean z21 = baseline != i10;
            mY3jR.rjljd6i = (iMax == mY3jR.eLbhX59K && iMax2 == mY3jR.zDWsfFRp) ? false : true;
            if (layoutParams.zlPyDfl) {
                z21 = true;
            }
            if (z21 && baseline != -1 && n1vNRFSd.jAM6dcNA() != baseline) {
                mY3jR.rjljd6i = true;
            }
            mY3jR.ivfTYNl = iMax;
            mY3jR.osx7Pl0E = iMax2;
            mY3jR.oZ7qYn = z21;
            mY3jR.dUI84 = baseline;
        }

        public void eLbhX59K(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.aXYSYCVY = i12;
            this.eLbhX59K = i13;
            this.zDWsfFRp = i14;
            this.ivfTYNl = i15;
            this.osx7Pl0E = i10;
            this.dUI84 = i11;
        }

        @Override // rygu31.AAnYcst.InterfaceC2225AAnYcst
        public final void eszJ2B0a() {
            int childCount = this.eszJ2B0a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.eszJ2B0a.getChildAt(i10);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).aXYSYCVY(this.eszJ2B0a);
                }
            }
            int size = this.eszJ2B0a.mConstraintHelpers.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((ConstraintHelper) this.eszJ2B0a.mConstraintHelpers.get(i11)).jAM6dcNA(this.eszJ2B0a);
                }
            }
        }

        public final boolean zDWsfFRp(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i12 == size;
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[nxhfvpq.N1vNRFSd.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[nxhfvpq.N1vNRFSd.AAnYcst.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new nxhfvpq.XbU7b();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = IntCompanionObject.MAX_VALUE;
        this.mMaxHeight = IntCompanionObject.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new AAnYcst(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        ivfTYNl(null, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static W7Cnq5 getSharedValues() {
        if (sSharedValues == null) {
            sSharedValues = new W7Cnq5();
        }
        return sSharedValues;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    public void applyConstraintsFromLayoutParams(boolean z10, View view, nxhfvpq.N1vNRFSd n1vNRFSd, LayoutParams layoutParams, SparseArray<nxhfvpq.N1vNRFSd> sparseArray) {
        nxhfvpq.N1vNRFSd n1vNRFSd2;
        nxhfvpq.N1vNRFSd n1vNRFSd3;
        nxhfvpq.N1vNRFSd n1vNRFSd4;
        nxhfvpq.N1vNRFSd n1vNRFSd5;
        LayoutParams layoutParams2;
        nxhfvpq.N1vNRFSd n1vNRFSd6;
        float f10;
        int i10;
        layoutParams.eLbhX59K();
        layoutParams.pIeOLUO0 = false;
        n1vNRFSd.yRR2N(view.getVisibility());
        if (layoutParams.supclA) {
            n1vNRFSd.ixFdeR(true);
            n1vNRFSd.yRR2N(8);
        }
        n1vNRFSd.r5PETn(view);
        if (view instanceof ConstraintHelper) {
            ((ConstraintHelper) view).mTWLV(n1vNRFSd, this.mLayoutWidget.fxjjp3L());
        }
        if (layoutParams.oFBLnx7) {
            nxhfvpq.GU39Hcg gU39Hcg = (nxhfvpq.GU39Hcg) n1vNRFSd;
            int i11 = layoutParams.zgyCN88q;
            int i12 = layoutParams.ax4dV;
            float f11 = layoutParams.asrpyB;
            if (f11 != -1.0f) {
                gU39Hcg.wsnPLH(f11);
                return;
            } else if (i11 != -1) {
                gU39Hcg.hdY4U1I(i11);
                return;
            } else {
                if (i12 != -1) {
                    gU39Hcg.q621agW(i12);
                    return;
                }
                return;
            }
        }
        int i13 = layoutParams.qCP0O;
        int i14 = layoutParams.e13FQ6;
        int i15 = layoutParams.ajI4U;
        int i16 = layoutParams.yRhi0ouT;
        int i17 = layoutParams.iQPti;
        int i18 = layoutParams.rCZ0V;
        float f12 = layoutParams.pGHyP;
        int i19 = layoutParams.mTWLV;
        if (i19 != -1) {
            nxhfvpq.N1vNRFSd n1vNRFSd7 = sparseArray.get(i19);
            if (n1vNRFSd7 != null) {
                n1vNRFSd.uTIfLNK0(n1vNRFSd7, layoutParams.jAM6dcNA, layoutParams.rJCQt16);
            }
            n1vNRFSd6 = n1vNRFSd;
            layoutParams2 = layoutParams;
        } else {
            if (i13 != -1) {
                nxhfvpq.N1vNRFSd n1vNRFSd8 = sparseArray.get(i13);
                if (n1vNRFSd8 != null) {
                    nxhfvpq.LNd998w.AAnYcst aAnYcst = nxhfvpq.LNd998w.AAnYcst.LEFT;
                    n1vNRFSd.gbFHS2(aAnYcst, n1vNRFSd8, aAnYcst, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i17);
                }
            } else if (i14 != -1 && (n1vNRFSd2 = sparseArray.get(i14)) != null) {
                n1vNRFSd.gbFHS2(nxhfvpq.LNd998w.AAnYcst.LEFT, n1vNRFSd2, nxhfvpq.LNd998w.AAnYcst.RIGHT, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i17);
            }
            if (i15 != -1) {
                nxhfvpq.N1vNRFSd n1vNRFSd9 = sparseArray.get(i15);
                if (n1vNRFSd9 != null) {
                    n1vNRFSd.gbFHS2(nxhfvpq.LNd998w.AAnYcst.RIGHT, n1vNRFSd9, nxhfvpq.LNd998w.AAnYcst.LEFT, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i18);
                }
            } else if (i16 != -1 && (n1vNRFSd3 = sparseArray.get(i16)) != null) {
                nxhfvpq.LNd998w.AAnYcst aAnYcst2 = nxhfvpq.LNd998w.AAnYcst.RIGHT;
                n1vNRFSd.gbFHS2(aAnYcst2, n1vNRFSd3, aAnYcst2, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i18);
            }
            int i20 = layoutParams.rjljd6i;
            if (i20 != -1) {
                nxhfvpq.N1vNRFSd n1vNRFSd10 = sparseArray.get(i20);
                if (n1vNRFSd10 != null) {
                    nxhfvpq.LNd998w.AAnYcst aAnYcst3 = nxhfvpq.LNd998w.AAnYcst.TOP;
                    n1vNRFSd.gbFHS2(aAnYcst3, n1vNRFSd10, aAnYcst3, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.c1pvtY);
                }
            } else {
                int i21 = layoutParams.zPJpxWz;
                if (i21 != -1 && (n1vNRFSd4 = sparseArray.get(i21)) != null) {
                    n1vNRFSd.gbFHS2(nxhfvpq.LNd998w.AAnYcst.TOP, n1vNRFSd4, nxhfvpq.LNd998w.AAnYcst.BOTTOM, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.c1pvtY);
                }
            }
            int i22 = layoutParams.qLLw0g;
            if (i22 != -1) {
                nxhfvpq.N1vNRFSd n1vNRFSd11 = sparseArray.get(i22);
                if (n1vNRFSd11 != null) {
                    n1vNRFSd.gbFHS2(nxhfvpq.LNd998w.AAnYcst.BOTTOM, n1vNRFSd11, nxhfvpq.LNd998w.AAnYcst.TOP, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.mK94T);
                }
            } else {
                int i23 = layoutParams.q1ORKN;
                if (i23 != -1 && (n1vNRFSd5 = sparseArray.get(i23)) != null) {
                    nxhfvpq.LNd998w.AAnYcst aAnYcst4 = nxhfvpq.LNd998w.AAnYcst.BOTTOM;
                    n1vNRFSd.gbFHS2(aAnYcst4, n1vNRFSd5, aAnYcst4, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.mK94T);
                }
            }
            int i24 = layoutParams.uTIfLNK0;
            if (i24 != -1) {
                layoutParams2 = layoutParams;
                oZ7qYn(n1vNRFSd, layoutParams2, sparseArray, i24, nxhfvpq.LNd998w.AAnYcst.BASELINE);
            } else {
                layoutParams2 = layoutParams;
                int i25 = layoutParams2.uYRSwDm;
                if (i25 != -1) {
                    oZ7qYn(n1vNRFSd, layoutParams2, sparseArray, i25, nxhfvpq.LNd998w.AAnYcst.TOP);
                } else {
                    int i26 = layoutParams2.yxejkub;
                    if (i26 != -1) {
                        oZ7qYn(n1vNRFSd, layoutParams2, sparseArray, i26, nxhfvpq.LNd998w.AAnYcst.BOTTOM);
                        n1vNRFSd6 = n1vNRFSd;
                    }
                    if (f12 >= 0.0f) {
                        n1vNRFSd6.sxIF4R1(f12);
                    }
                    f10 = layoutParams2.egsKh;
                    if (f10 >= 0.0f) {
                        n1vNRFSd6.kuaYnerb(f10);
                    }
                }
            }
            n1vNRFSd6 = n1vNRFSd;
            if (f12 >= 0.0f) {
                n1vNRFSd6.sxIF4R1(f12);
            }
            f10 = layoutParams2.egsKh;
            if (f10 >= 0.0f) {
                n1vNRFSd6.kuaYnerb(f10);
            }
        }
        if (z10 && ((i10 = layoutParams2.jNLC3lHE) != -1 || layoutParams2.kOOHmYh != -1)) {
            n1vNRFSd6.fJF5ikJ(i10, layoutParams2.kOOHmYh);
        }
        if (layoutParams2.pXVfQS) {
            n1vNRFSd6.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.FIXED);
            n1vNRFSd6.tF6en9aP(((ViewGroup.MarginLayoutParams) layoutParams2).width);
            if (((ViewGroup.MarginLayoutParams) layoutParams2).width == -2) {
                n1vNRFSd6.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).width == -1) {
            if (layoutParams2.akPTh9t) {
                n1vNRFSd6.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT);
            } else {
                n1vNRFSd6.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT);
            }
            n1vNRFSd6.rJCQt16(nxhfvpq.LNd998w.AAnYcst.LEFT).dUI84 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
            n1vNRFSd6.rJCQt16(nxhfvpq.LNd998w.AAnYcst.RIGHT).dUI84 = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
        } else {
            n1vNRFSd6.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT);
            n1vNRFSd6.tF6en9aP(0);
        }
        if (layoutParams2.baBvqf) {
            n1vNRFSd6.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.FIXED);
            n1vNRFSd6.tV9jQB5(((ViewGroup.MarginLayoutParams) layoutParams2).height);
            if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -2) {
                n1vNRFSd6.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -1) {
            if (layoutParams2.oqgjooY) {
                n1vNRFSd6.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT);
            } else {
                n1vNRFSd6.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT);
            }
            n1vNRFSd6.rJCQt16(nxhfvpq.LNd998w.AAnYcst.TOP).dUI84 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
            n1vNRFSd6.rJCQt16(nxhfvpq.LNd998w.AAnYcst.BOTTOM).dUI84 = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        } else {
            n1vNRFSd6.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT);
            n1vNRFSd6.tV9jQB5(0);
        }
        n1vNRFSd6.o2Yc6s8(layoutParams2.ceTXybVl);
        n1vNRFSd6.k85yoboL(layoutParams2.myMyVU);
        n1vNRFSd6.iqeJCB(layoutParams2.sgXstV);
        n1vNRFSd6.hFmLjv(layoutParams2.ydGaB1bU);
        n1vNRFSd6.k3b39g5(layoutParams2.aNB31q);
        n1vNRFSd6.leZeY(layoutParams2.dhljW);
        n1vNRFSd6.jQ1un5PA(layoutParams2.fIz14cTt, layoutParams2.m7KrVcu, layoutParams2.hOK23P5, layoutParams2.gOqrBax);
        n1vNRFSd6.pe41HzYS(layoutParams2.sVizei, layoutParams2.rrOpSI, layoutParams2.yiLiUsMh, layoutParams2.bzHsCEa);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final void dUI84() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            nxhfvpq.N1vNRFSd viewWidget = getViewWidget(getChildAt(i10));
            if (viewWidget != null) {
                viewWidget.cNOKsX();
            }
        }
        if (zIsInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    zDWsfFRp(childAt.getId()).pfHToxF(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.mConstraintSetId != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = getChildAt(i12);
                if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof Constraints)) {
                    this.mConstraintSet = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        RFQ3AA8 rfq3aa8 = this.mConstraintSet;
        if (rfq3aa8 != null) {
            rfq3aa8.qLLw0g(this, true);
        }
        this.mLayoutWidget.hykDcAq();
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.mConstraintHelpers.get(i13).oyaOvpOs(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt3 = getChildAt(i14);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).eLbhX59K(this);
            }
        }
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt4 = getChildAt(i15);
            this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt5 = getChildAt(i16);
            nxhfvpq.N1vNRFSd viewWidget2 = getViewWidget(childAt5);
            if (viewWidget2 != null) {
                LayoutParams layoutParams = (LayoutParams) childAt5.getLayoutParams();
                this.mLayoutWidget.eLbhX59K(viewWidget2);
                applyConstraintsFromLayoutParams(zIsInEditMode, childAt5, viewWidget2, layoutParams, this.mTempMapIdToWidget);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.mConstraintHelpers.get(i10).rtsRj(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    public void fillMetrics(olb60wb.N1vNRFSd n1vNRFSd) {
        this.mLayoutWidget.p5ixf7A(n1vNRFSd);
    }

    @Override // android.view.View
    public void forceLayout() {
        osx7Pl0E();
        super.forceLayout();
    }

    public Object getDesignInformation(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.t6NhO2();
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        if (this.mLayoutWidget.yxejkub == null) {
            int id3 = getId();
            if (id3 != -1) {
                this.mLayoutWidget.yxejkub = getContext().getResources().getResourceEntryName(id3);
            } else {
                this.mLayoutWidget.yxejkub = "parent";
            }
        }
        if (this.mLayoutWidget.bsO5Vo() == null) {
            nxhfvpq.XbU7b xbU7b = this.mLayoutWidget;
            xbU7b.pfHToxF(xbU7b.yxejkub);
            this.mLayoutWidget.bsO5Vo();
        }
        for (nxhfvpq.N1vNRFSd n1vNRFSd : this.mLayoutWidget.owktvLvb()) {
            View view = (View) n1vNRFSd.n84TFkA9();
            if (view != null) {
                if (n1vNRFSd.yxejkub == null && (id2 = view.getId()) != -1) {
                    n1vNRFSd.yxejkub = getContext().getResources().getResourceEntryName(id2);
                }
                if (n1vNRFSd.bsO5Vo() == null) {
                    n1vNRFSd.pfHToxF(n1vNRFSd.yxejkub);
                    n1vNRFSd.bsO5Vo();
                }
            }
        }
        this.mLayoutWidget.m7KrVcu(sb2);
        return sb2.toString();
    }

    public View getViewById(int i10) {
        return this.mChildrenByIds.get(i10);
    }

    public final nxhfvpq.N1vNRFSd getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).k1RnCK1W;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof LayoutParams) {
            return ((LayoutParams) view.getLayoutParams()).k1RnCK1W;
        }
        return null;
    }

    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public final void ivfTYNl(AttributeSet attributeSet, int i10, int i11) {
        this.mLayoutWidget.r5PETn(this);
        this.mLayoutWidget.rOicYIrx(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ConstraintLayout_Layout, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == XbU7b.ConstraintLayout_Layout_android_minWidth) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == XbU7b.ConstraintLayout_Layout_android_minHeight) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == XbU7b.ConstraintLayout_Layout_android_maxWidth) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == XbU7b.ConstraintLayout_Layout_android_maxHeight) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == XbU7b.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == XbU7b.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == XbU7b.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
                        this.mConstraintSet = rfq3aa8;
                        rfq3aa8.egsKh(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.dQccS3(this.mOptimizationLevel);
    }

    public void loadLayoutDescription(int i10) {
        if (i10 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.AAnYcst(getContext(), this, i10);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    public final void oZ7qYn(nxhfvpq.N1vNRFSd n1vNRFSd, LayoutParams layoutParams, SparseArray sparseArray, int i10, nxhfvpq.LNd998w.AAnYcst aAnYcst) {
        View view = this.mChildrenByIds.get(i10);
        nxhfvpq.N1vNRFSd n1vNRFSd2 = (nxhfvpq.N1vNRFSd) sparseArray.get(i10);
        if (n1vNRFSd2 == null || view == null || !(view.getLayoutParams() instanceof LayoutParams)) {
            return;
        }
        layoutParams.zlPyDfl = true;
        nxhfvpq.LNd998w.AAnYcst aAnYcst2 = nxhfvpq.LNd998w.AAnYcst.BASELINE;
        if (aAnYcst == aAnYcst2) {
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.zlPyDfl = true;
            layoutParams2.k1RnCK1W.xAepMXB(true);
        }
        n1vNRFSd.rJCQt16(aAnYcst2).aXYSYCVY(n1vNRFSd2.rJCQt16(aAnYcst), layoutParams.jdF33N, layoutParams.wtGiK9b, true);
        n1vNRFSd.xAepMXB(true);
        n1vNRFSd.rJCQt16(nxhfvpq.LNd998w.AAnYcst.TOP).rJCQt16();
        n1vNRFSd.rJCQt16(nxhfvpq.LNd998w.AAnYcst.BOTTOM).rJCQt16();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            nxhfvpq.N1vNRFSd n1vNRFSd = layoutParams.k1RnCK1W;
            if ((childAt.getVisibility() != 8 || layoutParams.oFBLnx7 || layoutParams.gbFHS2 || layoutParams.cn2fu || zIsInEditMode) && !layoutParams.supclA) {
                int iOqgjooY = n1vNRFSd.oqgjooY();
                int iHtsFy = n1vNRFSd.htsFy();
                int iAkPTh9t = n1vNRFSd.akPTh9t() + iOqgjooY;
                int iMK94T = n1vNRFSd.mK94T() + iHtsFy;
                childAt.layout(iOqgjooY, iHtsFy, iAkPTh9t, iMK94T);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iOqgjooY, iHtsFy, iAkPTh9t, iMK94T);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.mConstraintHelpers.get(i15).rJCQt16(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.mOnMeasureWidthMeasureSpec == i10) {
            int i12 = this.mOnMeasureHeightMeasureSpec;
        }
        if (!this.mDirtyHierarchy) {
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                if (getChildAt(i13).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
            }
        }
        this.mOnMeasureWidthMeasureSpec = i10;
        this.mOnMeasureHeightMeasureSpec = i11;
        this.mLayoutWidget.aaT6EaG(isRtl());
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            if (rjljd6i()) {
                this.mLayoutWidget.hOufK();
            }
        }
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i10, i11);
        resolveMeasuredDimension(i10, i11, this.mLayoutWidget.akPTh9t(), this.mLayoutWidget.mK94T(), this.mLayoutWidget.xaBTL6e(), this.mLayoutWidget.zY0gbzI());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        nxhfvpq.N1vNRFSd viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof nxhfvpq.GU39Hcg)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            nxhfvpq.GU39Hcg gU39Hcg = new nxhfvpq.GU39Hcg();
            layoutParams.k1RnCK1W = gU39Hcg;
            layoutParams.oFBLnx7 = true;
            gU39Hcg.mdZSo(layoutParams.wZvYQ);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.bsO5Vo();
            ((LayoutParams) view.getLayoutParams()).gbFHS2 = true;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        this.mLayoutWidget.iH2Sq1o7(getViewWidget(view));
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public final void osx7Pl0E() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    public void parseLayoutDescription(int i10) {
        this.mConstraintLayoutSpec = new androidx.constraintlayout.widget.AAnYcst(getContext(), this, i10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        osx7Pl0E();
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        AAnYcst aAnYcst = this.mMeasurer;
        int i14 = aAnYcst.ivfTYNl;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + aAnYcst.zDWsfFRp, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    public void resolveSystem(nxhfvpq.XbU7b xbU7b, int i10, int i11, int i12) {
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i14 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.mMeasurer.eLbhX59K(i11, i12, iMax, iMax2, paddingWidth, i14);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (isRtl()) {
                i13 = iMax4;
            }
            int i15 = size - paddingWidth;
            int i16 = size2 - i14;
            setSelfDimensionBehaviour(xbU7b, mode, i15, mode2, i16);
            xbU7b.lAA5v0F(i10, mode, i15, mode2, i16, this.mLastMeasureWidth, this.mLastMeasureHeight, i13, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i13 = iMax3;
        int i17 = size - paddingWidth;
        int i18 = size2 - i14;
        setSelfDimensionBehaviour(xbU7b, mode, i17, mode2, i18);
        xbU7b.lAA5v0F(i10, mode, i17, mode2, i18, this.mLastMeasureWidth, this.mLastMeasureHeight, i13, iMax);
    }

    public final boolean rjljd6i() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            dUI84();
        }
        return z10;
    }

    public void setConstraintSet(RFQ3AA8 rfq3aa8) {
        this.mConstraintSet = rfq3aa8;
    }

    public void setDesignInformation(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.mDesignIds.put(strSubstring, num);
        }
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.mChildrenByIds.remove(getId());
        super.setId(i10);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(LNd998w lNd998w) {
        androidx.constraintlayout.widget.AAnYcst aAnYcst = this.mConstraintLayoutSpec;
        if (aAnYcst != null) {
            aAnYcst.eLbhX59K(lNd998w);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.mOptimizationLevel = i10;
        this.mLayoutWidget.dQccS3(i10);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 nxhfvpq.N1vNRFSd$AAnYcst) = (r2v3 nxhfvpq.N1vNRFSd$AAnYcst), (r2v0 nxhfvpq.N1vNRFSd$AAnYcst) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    public void setSelfDimensionBehaviour(nxhfvpq.XbU7b xbU7b, int i10, int i11, int i12, int i13) {
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst;
        AAnYcst aAnYcst2 = this.mMeasurer;
        int i14 = aAnYcst2.ivfTYNl;
        int i15 = aAnYcst2.zDWsfFRp;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            aAnYcst = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.mMinWidth);
            }
        } else if (i10 == 0) {
            aAnYcst = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.mMinWidth) : 0;
        } else if (i10 != 1073741824) {
            aAnYcst = aAnYcst3;
        } else {
            i11 = Math.min(this.mMaxWidth - i15, i11);
            aAnYcst = aAnYcst3;
        }
        if (i12 == Integer.MIN_VALUE) {
            aAnYcst3 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.mMinHeight);
            }
        } else if (i12 == 0) {
            aAnYcst3 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.mMinHeight);
            } else {
                i13 = 0;
            }
        } else if (i12 != 1073741824) {
            i13 = 0;
        } else {
            i13 = Math.min(this.mMaxHeight - i14, i13);
        }
        if (i11 != xbU7b.akPTh9t() || i13 != xbU7b.mK94T()) {
            xbU7b.kHUok5hr();
        }
        xbU7b.qTUhfZ(0);
        xbU7b.eS7gMnr(0);
        xbU7b.g6RGH0(this.mMaxWidth - i15);
        xbU7b.wzitIAJ8(this.mMaxHeight - i14);
        xbU7b.e0iijGfH(0);
        xbU7b.fDw2PHn(0);
        xbU7b.rxiMtKDl(aAnYcst);
        xbU7b.tF6en9aP(i11);
        xbU7b.iQJlO(aAnYcst3);
        xbU7b.tV9jQB5(i13);
        xbU7b.e0iijGfH(this.mMinWidth - i15);
        xbU7b.fDw2PHn(this.mMinHeight - i14);
    }

    public void setState(int i10, int i11, int i12) {
        androidx.constraintlayout.widget.AAnYcst aAnYcst = this.mConstraintLayoutSpec;
        if (aAnYcst != null) {
            aAnYcst.zDWsfFRp(i10, i11, i12);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public final nxhfvpq.N1vNRFSd zDWsfFRp(int i10) {
        if (i10 == 0) {
            return this.mLayoutWidget;
        }
        View viewFindViewById = this.mChildrenByIds.get(i10);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i10)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.mLayoutWidget;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((LayoutParams) viewFindViewById.getLayoutParams()).k1RnCK1W;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new nxhfvpq.XbU7b();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = IntCompanionObject.MAX_VALUE;
        this.mMaxHeight = IntCompanionObject.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new AAnYcst(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        ivfTYNl(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new nxhfvpq.XbU7b();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = IntCompanionObject.MAX_VALUE;
        this.mMaxHeight = IntCompanionObject.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new AAnYcst(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        ivfTYNl(attributeSet, i10, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new nxhfvpq.XbU7b();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = IntCompanionObject.MAX_VALUE;
        this.mMaxHeight = IntCompanionObject.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new AAnYcst(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        ivfTYNl(attributeSet, i10, i11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int aNB31q;
        public int aXYSYCVY;
        public int ajI4U;
        public boolean akPTh9t;
        public float asrpyB;
        public int ax4dV;
        public boolean baBvqf;
        public int bsO5Vo;
        public float bzHsCEa;
        public int c1pvtY;
        public String ceTXybVl;
        public boolean cn2fu;
        public float d3penA;
        public int dUI84;
        public int dhljW;
        public int e13FQ6;
        public int eImdmIyv;
        public float eLbhX59K;
        public int eTQUrp;
        public float egsKh;
        public int eszJ2B0a;
        public int f4bPf;
        public int fIz14cTt;
        public boolean fk0tr;
        public boolean gA0EO;
        public float gOqrBax;
        public boolean gbFHS2;
        public int hOK23P5;
        public String htsFy;
        public int iQPti;
        public int ivfTYNl;
        public float jAM6dcNA;
        public int jNLC3lHE;
        public int jdF33N;
        public nxhfvpq.N1vNRFSd k1RnCK1W;
        public int kOOHmYh;
        public int m7KrVcu;
        public int mK94T;
        public int mTWLV;
        public float myMyVU;
        public int n84TFkA9;
        public int nyeBEo;
        public boolean oFBLnx7;
        public int oZ7qYn;
        public boolean oqgjooY;
        public int osx7Pl0E;
        public int oyaOvpOs;
        public float pGHyP;
        public boolean pIeOLUO0;
        public boolean pXVfQS;
        public int q1ORKN;
        public int qCP0O;
        public int qLLw0g;
        public int rCZ0V;
        public int rJCQt16;
        public int rjljd6i;
        public int rrOpSI;
        public int rtsRj;
        public int sMxPLer;
        public int sVizei;
        public float sgXstV;
        public boolean supclA;
        public int uTIfLNK0;
        public int uYRSwDm;
        public int wZvYQ;
        public int wtGiK9b;
        public int yRhi0ouT;
        public int ydGaB1bU;
        public int yiLiUsMh;
        public int yxejkub;
        public float z3luKc;
        public boolean zDWsfFRp;
        public int zPJpxWz;
        public int zgyCN88q;
        public boolean zlPyDfl;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR {
            public static final SparseIntArray eszJ2B0a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                eszJ2B0a = sparseIntArray;
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintWidth, 64);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintHeight, 65);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_guidelineUseRtl, 67);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_marginBaseline, 54);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_constraintTag, 51);
                sparseIntArray.append(XbU7b.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.eszJ2B0a = -1;
            this.aXYSYCVY = -1;
            this.eLbhX59K = -1.0f;
            this.zDWsfFRp = true;
            this.ivfTYNl = -1;
            this.osx7Pl0E = -1;
            this.dUI84 = -1;
            this.oZ7qYn = -1;
            this.rjljd6i = -1;
            this.zPJpxWz = -1;
            this.qLLw0g = -1;
            this.q1ORKN = -1;
            this.uTIfLNK0 = -1;
            this.uYRSwDm = -1;
            this.yxejkub = -1;
            this.mTWLV = -1;
            this.rJCQt16 = 0;
            this.jAM6dcNA = 0.0f;
            this.rtsRj = -1;
            this.oyaOvpOs = -1;
            this.n84TFkA9 = -1;
            this.bsO5Vo = -1;
            this.sMxPLer = Integer.MIN_VALUE;
            this.c1pvtY = Integer.MIN_VALUE;
            this.eImdmIyv = Integer.MIN_VALUE;
            this.mK94T = Integer.MIN_VALUE;
            this.eTQUrp = Integer.MIN_VALUE;
            this.nyeBEo = Integer.MIN_VALUE;
            this.wtGiK9b = Integer.MIN_VALUE;
            this.jdF33N = 0;
            this.gA0EO = true;
            this.fk0tr = true;
            this.z3luKc = 0.5f;
            this.egsKh = 0.5f;
            this.ceTXybVl = null;
            this.d3penA = 0.0f;
            this.f4bPf = 1;
            this.myMyVU = -1.0f;
            this.sgXstV = -1.0f;
            this.ydGaB1bU = 0;
            this.aNB31q = 0;
            this.fIz14cTt = 0;
            this.sVizei = 0;
            this.m7KrVcu = 0;
            this.rrOpSI = 0;
            this.hOK23P5 = 0;
            this.yiLiUsMh = 0;
            this.gOqrBax = 1.0f;
            this.bzHsCEa = 1.0f;
            this.jNLC3lHE = -1;
            this.kOOHmYh = -1;
            this.wZvYQ = -1;
            this.akPTh9t = false;
            this.oqgjooY = false;
            this.htsFy = null;
            this.dhljW = 0;
            this.pXVfQS = true;
            this.baBvqf = true;
            this.zlPyDfl = false;
            this.oFBLnx7 = false;
            this.gbFHS2 = false;
            this.supclA = false;
            this.cn2fu = false;
            this.qCP0O = -1;
            this.e13FQ6 = -1;
            this.ajI4U = -1;
            this.yRhi0ouT = -1;
            this.iQPti = Integer.MIN_VALUE;
            this.rCZ0V = Integer.MIN_VALUE;
            this.pGHyP = 0.5f;
            this.k1RnCK1W = new nxhfvpq.N1vNRFSd();
            this.pIeOLUO0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = MY3jR.eszJ2B0a.get(index);
                switch (i11) {
                    case 1:
                        this.wZvYQ = typedArrayObtainStyledAttributes.getInt(index, this.wZvYQ);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.mTWLV);
                        this.mTWLV = resourceId;
                        if (resourceId == -1) {
                            this.mTWLV = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.rJCQt16 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.rJCQt16);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.jAM6dcNA) % 360.0f;
                        this.jAM6dcNA = f10;
                        if (f10 < 0.0f) {
                            this.jAM6dcNA = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.eszJ2B0a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.eszJ2B0a);
                        break;
                    case 6:
                        this.aXYSYCVY = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.aXYSYCVY);
                        break;
                    case 7:
                        this.eLbhX59K = typedArrayObtainStyledAttributes.getFloat(index, this.eLbhX59K);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.ivfTYNl);
                        this.ivfTYNl = resourceId2;
                        if (resourceId2 == -1) {
                            this.ivfTYNl = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.osx7Pl0E);
                        this.osx7Pl0E = resourceId3;
                        if (resourceId3 == -1) {
                            this.osx7Pl0E = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.dUI84);
                        this.dUI84 = resourceId4;
                        if (resourceId4 == -1) {
                            this.dUI84 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.oZ7qYn);
                        this.oZ7qYn = resourceId5;
                        if (resourceId5 == -1) {
                            this.oZ7qYn = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.rjljd6i);
                        this.rjljd6i = resourceId6;
                        if (resourceId6 == -1) {
                            this.rjljd6i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.zPJpxWz);
                        this.zPJpxWz = resourceId7;
                        if (resourceId7 == -1) {
                            this.zPJpxWz = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.qLLw0g);
                        this.qLLw0g = resourceId8;
                        if (resourceId8 == -1) {
                            this.qLLw0g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.q1ORKN);
                        this.q1ORKN = resourceId9;
                        if (resourceId9 == -1) {
                            this.q1ORKN = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.uTIfLNK0);
                        this.uTIfLNK0 = resourceId10;
                        if (resourceId10 == -1) {
                            this.uTIfLNK0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.rtsRj);
                        this.rtsRj = resourceId11;
                        if (resourceId11 == -1) {
                            this.rtsRj = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.oyaOvpOs);
                        this.oyaOvpOs = resourceId12;
                        if (resourceId12 == -1) {
                            this.oyaOvpOs = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.n84TFkA9);
                        this.n84TFkA9 = resourceId13;
                        if (resourceId13 == -1) {
                            this.n84TFkA9 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.bsO5Vo);
                        this.bsO5Vo = resourceId14;
                        if (resourceId14 == -1) {
                            this.bsO5Vo = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.sMxPLer = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.sMxPLer);
                        break;
                    case 22:
                        this.c1pvtY = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.c1pvtY);
                        break;
                    case 23:
                        this.eImdmIyv = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.eImdmIyv);
                        break;
                    case 24:
                        this.mK94T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.mK94T);
                        break;
                    case 25:
                        this.eTQUrp = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.eTQUrp);
                        break;
                    case 26:
                        this.nyeBEo = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.nyeBEo);
                        break;
                    case 27:
                        this.akPTh9t = typedArrayObtainStyledAttributes.getBoolean(index, this.akPTh9t);
                        break;
                    case 28:
                        this.oqgjooY = typedArrayObtainStyledAttributes.getBoolean(index, this.oqgjooY);
                        break;
                    case 29:
                        this.z3luKc = typedArrayObtainStyledAttributes.getFloat(index, this.z3luKc);
                        break;
                    case 30:
                        this.egsKh = typedArrayObtainStyledAttributes.getFloat(index, this.egsKh);
                        break;
                    case 31:
                        this.fIz14cTt = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.sVizei = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 33:
                        try {
                            this.m7KrVcu = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.m7KrVcu);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.m7KrVcu) == -2) {
                                this.m7KrVcu = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.hOK23P5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.hOK23P5);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.hOK23P5) == -2) {
                                this.hOK23P5 = -2;
                            }
                        }
                        break;
                    case 35:
                        this.gOqrBax = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.gOqrBax));
                        this.fIz14cTt = 2;
                        break;
                    case 36:
                        try {
                            this.rrOpSI = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.rrOpSI);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.rrOpSI) == -2) {
                                this.rrOpSI = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.yiLiUsMh = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.yiLiUsMh);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.yiLiUsMh) == -2) {
                                this.yiLiUsMh = -2;
                            }
                        }
                        break;
                    case 38:
                        this.bzHsCEa = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.bzHsCEa));
                        this.sVizei = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                RFQ3AA8.sgXstV(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.myMyVU = typedArrayObtainStyledAttributes.getFloat(index, this.myMyVU);
                                break;
                            case 46:
                                this.sgXstV = typedArrayObtainStyledAttributes.getFloat(index, this.sgXstV);
                                break;
                            case 47:
                                this.ydGaB1bU = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.aNB31q = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.jNLC3lHE = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.jNLC3lHE);
                                break;
                            case 50:
                                this.kOOHmYh = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.kOOHmYh);
                                break;
                            case 51:
                                this.htsFy = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.uYRSwDm);
                                this.uYRSwDm = resourceId15;
                                if (resourceId15 == -1) {
                                    this.uYRSwDm = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.yxejkub);
                                this.yxejkub = resourceId16;
                                if (resourceId16 == -1) {
                                    this.yxejkub = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.jdF33N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.jdF33N);
                                break;
                            case 55:
                                this.wtGiK9b = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.wtGiK9b);
                                break;
                            default:
                                switch (i11) {
                                    case 64:
                                        RFQ3AA8.f4bPf(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.gA0EO = true;
                                        break;
                                    case 65:
                                        RFQ3AA8.f4bPf(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.fk0tr = true;
                                        break;
                                    case 66:
                                        this.dhljW = typedArrayObtainStyledAttributes.getInt(index, this.dhljW);
                                        break;
                                    case 67:
                                        this.zDWsfFRp = typedArrayObtainStyledAttributes.getBoolean(index, this.zDWsfFRp);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            eLbhX59K();
        }

        public nxhfvpq.N1vNRFSd aXYSYCVY() {
            return this.k1RnCK1W;
        }

        public void eLbhX59K() {
            this.oFBLnx7 = false;
            this.pXVfQS = true;
            this.baBvqf = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.akPTh9t) {
                this.pXVfQS = false;
                if (this.fIz14cTt == 0) {
                    this.fIz14cTt = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.oqgjooY) {
                this.baBvqf = false;
                if (this.sVizei == 0) {
                    this.sVizei = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.pXVfQS = false;
                if (i10 == 0 && this.fIz14cTt == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.akPTh9t = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.baBvqf = false;
                if (i11 == 0 && this.sVizei == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.oqgjooY = true;
                }
            }
            if (this.eLbhX59K == -1.0f && this.eszJ2B0a == -1 && this.aXYSYCVY == -1) {
                return;
            }
            this.oFBLnx7 = true;
            this.pXVfQS = true;
            this.baBvqf = true;
            if (!(this.k1RnCK1W instanceof nxhfvpq.GU39Hcg)) {
                this.k1RnCK1W = new nxhfvpq.GU39Hcg();
            }
            ((nxhfvpq.GU39Hcg) this.k1RnCK1W).mdZSo(this.wZvYQ);
        }

        public String eszJ2B0a() {
            return this.htsFy;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:38:0x007a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x008d  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.ajI4U = -1;
            this.yRhi0ouT = -1;
            this.qCP0O = -1;
            this.e13FQ6 = -1;
            this.iQPti = this.sMxPLer;
            this.rCZ0V = this.eImdmIyv;
            float f10 = this.z3luKc;
            this.pGHyP = f10;
            int i17 = this.eszJ2B0a;
            this.zgyCN88q = i17;
            int i18 = this.aXYSYCVY;
            this.ax4dV = i18;
            float f11 = this.eLbhX59K;
            this.asrpyB = f11;
            if (z11) {
                int i19 = this.rtsRj;
                if (i19 != -1) {
                    this.ajI4U = i19;
                } else {
                    int i20 = this.oyaOvpOs;
                    if (i20 != -1) {
                        this.yRhi0ouT = i20;
                    } else {
                        i11 = this.n84TFkA9;
                        if (i11 != -1) {
                            this.e13FQ6 = i11;
                            z10 = true;
                        }
                        i12 = this.bsO5Vo;
                        if (i12 != -1) {
                            this.qCP0O = i12;
                            z10 = true;
                        }
                        i13 = this.eTQUrp;
                        if (i13 != Integer.MIN_VALUE) {
                            this.rCZ0V = i13;
                        }
                        i14 = this.nyeBEo;
                        if (i14 != Integer.MIN_VALUE) {
                            this.iQPti = i14;
                        }
                        if (z10) {
                            this.pGHyP = 1.0f - f10;
                        }
                        if (this.oFBLnx7 && this.wZvYQ == 1 && this.zDWsfFRp) {
                            if (f11 != -1.0f) {
                                this.asrpyB = 1.0f - f11;
                                this.zgyCN88q = -1;
                                this.ax4dV = -1;
                            } else if (i17 != -1) {
                                this.ax4dV = i17;
                                this.zgyCN88q = -1;
                                this.asrpyB = -1.0f;
                            } else if (i18 != -1) {
                                this.zgyCN88q = i18;
                                this.ax4dV = -1;
                                this.asrpyB = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.n84TFkA9;
                if (i11 != -1) {
                    this.e13FQ6 = i11;
                    z10 = true;
                }
                i12 = this.bsO5Vo;
                if (i12 != -1) {
                    this.qCP0O = i12;
                    z10 = true;
                }
                i13 = this.eTQUrp;
                if (i13 != Integer.MIN_VALUE) {
                    this.rCZ0V = i13;
                }
                i14 = this.nyeBEo;
                if (i14 != Integer.MIN_VALUE) {
                    this.iQPti = i14;
                }
                if (z10) {
                    this.pGHyP = 1.0f - f10;
                }
                if (this.oFBLnx7) {
                    if (f11 != -1.0f) {
                        this.asrpyB = 1.0f - f11;
                        this.zgyCN88q = -1;
                        this.ax4dV = -1;
                    } else if (i17 != -1) {
                        this.ax4dV = i17;
                        this.zgyCN88q = -1;
                        this.asrpyB = -1.0f;
                    } else if (i18 != -1) {
                        this.zgyCN88q = i18;
                        this.ax4dV = -1;
                        this.asrpyB = -1.0f;
                    }
                }
            } else {
                int i21 = this.rtsRj;
                if (i21 != -1) {
                    this.e13FQ6 = i21;
                }
                int i22 = this.oyaOvpOs;
                if (i22 != -1) {
                    this.qCP0O = i22;
                }
                int i23 = this.n84TFkA9;
                if (i23 != -1) {
                    this.ajI4U = i23;
                }
                int i24 = this.bsO5Vo;
                if (i24 != -1) {
                    this.yRhi0ouT = i24;
                }
                int i25 = this.eTQUrp;
                if (i25 != Integer.MIN_VALUE) {
                    this.iQPti = i25;
                }
                int i26 = this.nyeBEo;
                if (i26 != Integer.MIN_VALUE) {
                    this.rCZ0V = i26;
                }
            }
            if (this.n84TFkA9 == -1 && this.bsO5Vo == -1 && this.oyaOvpOs == -1 && this.rtsRj == -1) {
                int i27 = this.dUI84;
                if (i27 != -1) {
                    this.ajI4U = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.oZ7qYn;
                    if (i28 != -1) {
                        this.yRhi0ouT = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.ivfTYNl;
                if (i29 != -1) {
                    this.qCP0O = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.osx7Pl0E;
                if (i30 != -1) {
                    this.e13FQ6 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.eszJ2B0a = -1;
            this.aXYSYCVY = -1;
            this.eLbhX59K = -1.0f;
            this.zDWsfFRp = true;
            this.ivfTYNl = -1;
            this.osx7Pl0E = -1;
            this.dUI84 = -1;
            this.oZ7qYn = -1;
            this.rjljd6i = -1;
            this.zPJpxWz = -1;
            this.qLLw0g = -1;
            this.q1ORKN = -1;
            this.uTIfLNK0 = -1;
            this.uYRSwDm = -1;
            this.yxejkub = -1;
            this.mTWLV = -1;
            this.rJCQt16 = 0;
            this.jAM6dcNA = 0.0f;
            this.rtsRj = -1;
            this.oyaOvpOs = -1;
            this.n84TFkA9 = -1;
            this.bsO5Vo = -1;
            this.sMxPLer = Integer.MIN_VALUE;
            this.c1pvtY = Integer.MIN_VALUE;
            this.eImdmIyv = Integer.MIN_VALUE;
            this.mK94T = Integer.MIN_VALUE;
            this.eTQUrp = Integer.MIN_VALUE;
            this.nyeBEo = Integer.MIN_VALUE;
            this.wtGiK9b = Integer.MIN_VALUE;
            this.jdF33N = 0;
            this.gA0EO = true;
            this.fk0tr = true;
            this.z3luKc = 0.5f;
            this.egsKh = 0.5f;
            this.ceTXybVl = null;
            this.d3penA = 0.0f;
            this.f4bPf = 1;
            this.myMyVU = -1.0f;
            this.sgXstV = -1.0f;
            this.ydGaB1bU = 0;
            this.aNB31q = 0;
            this.fIz14cTt = 0;
            this.sVizei = 0;
            this.m7KrVcu = 0;
            this.rrOpSI = 0;
            this.hOK23P5 = 0;
            this.yiLiUsMh = 0;
            this.gOqrBax = 1.0f;
            this.bzHsCEa = 1.0f;
            this.jNLC3lHE = -1;
            this.kOOHmYh = -1;
            this.wZvYQ = -1;
            this.akPTh9t = false;
            this.oqgjooY = false;
            this.htsFy = null;
            this.dhljW = 0;
            this.pXVfQS = true;
            this.baBvqf = true;
            this.zlPyDfl = false;
            this.oFBLnx7 = false;
            this.gbFHS2 = false;
            this.supclA = false;
            this.cn2fu = false;
            this.qCP0O = -1;
            this.e13FQ6 = -1;
            this.ajI4U = -1;
            this.yRhi0ouT = -1;
            this.iQPti = Integer.MIN_VALUE;
            this.rCZ0V = Integer.MIN_VALUE;
            this.pGHyP = 0.5f;
            this.k1RnCK1W = new nxhfvpq.N1vNRFSd();
            this.pIeOLUO0 = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.eszJ2B0a = -1;
            this.aXYSYCVY = -1;
            this.eLbhX59K = -1.0f;
            this.zDWsfFRp = true;
            this.ivfTYNl = -1;
            this.osx7Pl0E = -1;
            this.dUI84 = -1;
            this.oZ7qYn = -1;
            this.rjljd6i = -1;
            this.zPJpxWz = -1;
            this.qLLw0g = -1;
            this.q1ORKN = -1;
            this.uTIfLNK0 = -1;
            this.uYRSwDm = -1;
            this.yxejkub = -1;
            this.mTWLV = -1;
            this.rJCQt16 = 0;
            this.jAM6dcNA = 0.0f;
            this.rtsRj = -1;
            this.oyaOvpOs = -1;
            this.n84TFkA9 = -1;
            this.bsO5Vo = -1;
            this.sMxPLer = Integer.MIN_VALUE;
            this.c1pvtY = Integer.MIN_VALUE;
            this.eImdmIyv = Integer.MIN_VALUE;
            this.mK94T = Integer.MIN_VALUE;
            this.eTQUrp = Integer.MIN_VALUE;
            this.nyeBEo = Integer.MIN_VALUE;
            this.wtGiK9b = Integer.MIN_VALUE;
            this.jdF33N = 0;
            this.gA0EO = true;
            this.fk0tr = true;
            this.z3luKc = 0.5f;
            this.egsKh = 0.5f;
            this.ceTXybVl = null;
            this.d3penA = 0.0f;
            this.f4bPf = 1;
            this.myMyVU = -1.0f;
            this.sgXstV = -1.0f;
            this.ydGaB1bU = 0;
            this.aNB31q = 0;
            this.fIz14cTt = 0;
            this.sVizei = 0;
            this.m7KrVcu = 0;
            this.rrOpSI = 0;
            this.hOK23P5 = 0;
            this.yiLiUsMh = 0;
            this.gOqrBax = 1.0f;
            this.bzHsCEa = 1.0f;
            this.jNLC3lHE = -1;
            this.kOOHmYh = -1;
            this.wZvYQ = -1;
            this.akPTh9t = false;
            this.oqgjooY = false;
            this.htsFy = null;
            this.dhljW = 0;
            this.pXVfQS = true;
            this.baBvqf = true;
            this.zlPyDfl = false;
            this.oFBLnx7 = false;
            this.gbFHS2 = false;
            this.supclA = false;
            this.cn2fu = false;
            this.qCP0O = -1;
            this.e13FQ6 = -1;
            this.ajI4U = -1;
            this.yRhi0ouT = -1;
            this.iQPti = Integer.MIN_VALUE;
            this.rCZ0V = Integer.MIN_VALUE;
            this.pGHyP = 0.5f;
            this.k1RnCK1W = new nxhfvpq.N1vNRFSd();
            this.pIeOLUO0 = false;
        }
    }
}
