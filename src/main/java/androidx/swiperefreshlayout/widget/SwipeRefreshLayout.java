package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.core.view.AfGFIA;
import androidx.core.view.B7egvu;
import androidx.core.view.EY5bX;
import androidx.core.view.GMtmhHQ;
import androidx.core.view.Qq2TyU2J;
import androidx.core.view.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SwipeRefreshLayout extends ViewGroup implements Qq2TyU2J, EY5bX, GMtmhHQ {
    public static final int[] pl7gz = {R.attr.enabled};
    public int aunfN;
    public int bBHqyf;
    public float c7YX1WU9;
    public float cOkM2;
    public boolean ca3iT;
    public final int[] dNE3s;
    public int egwiL;
    public float fdmP9GD;
    public Animation gWHlGdCk;
    public boolean gmzPK;
    public androidx.swiperefreshlayout.widget.MY3jR gzG2nSGx;
    public androidx.swiperefreshlayout.widget.AAnYcst hPPIn;
    public final int[] i2VlO;
    public int iAc5tE;
    public final Animation iKLSkMU1;
    public int jac3rpKK;
    public boolean jjhZYMmG;
    public boolean kEFka3;
    public Animation.AnimationListener kTQyJgB;
    public int lw3QOa;
    public int lxTJQA;
    public boolean mmRtg;
    public final DecelerateInterpolator nhkrxQ;
    public View njNibPNp;
    public final ZKBAd pz7TsV;
    public boolean qLTwSRg;
    public final Animation qfNLGfG;
    public Animation rNBr2J6;
    public float sRtu3PUY;
    public Animation tEbMphw;
    public Animation tsE7SX;
    public int unpHX;
    public JQAVH vo5p9AUA;
    public final AfGFIA vskcqLTQ;
    public Animation vzUOf;
    public boolean xDFeab8G;
    public float xINpNt2d;
    public int xnFvJEz;
    public boolean ytgMq;
    public int zYD7SXW6;
    public final int[] zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends Animation {
        public AAnYcst() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg extends Animation {
        public GU39Hcg() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f11 = swipeRefreshLayout.c7YX1WU9;
            swipeRefreshLayout.setAnimationProgress(f11 + ((-f11) * f10));
            SwipeRefreshLayout.this.qLLw0g(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface HicDZW {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface JQAVH {
        void gOqrBax();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends Animation {
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public LNd998w(int i10, int i11) {
            this.njNibPNp = i10;
            this.vo5p9AUA = i11;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            androidx.swiperefreshlayout.widget.AAnYcst aAnYcst = SwipeRefreshLayout.this.hPPIn;
            int i10 = this.njNibPNp;
            aAnYcst.setAlpha((int) (i10 + ((this.vo5p9AUA - i10) * f10)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends Animation {
        public RFQ3AA8() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends Animation {
        public W7Cnq5() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.qLLw0g(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends Animation {
        public XbU7b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = !swipeRefreshLayout.jjhZYMmG ? swipeRefreshLayout.jac3rpKK - Math.abs(swipeRefreshLayout.unpHX) : swipeRefreshLayout.jac3rpKK;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i10 = swipeRefreshLayout2.lxTJQA;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i10 + ((int) ((iAbs - i10) * f10))) - swipeRefreshLayout2.gzG2nSGx.getTop());
            SwipeRefreshLayout.this.hPPIn.ivfTYNl(1.0f - f10);
        }
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    private void q1ORKN(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.lw3QOa) {
            this.lw3QOa = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void setColorViewAlpha(int i10) {
        this.gzG2nSGx.getBackground().setAlpha(i10);
        this.hPPIn.setAlpha(i10);
    }

    public final void aXYSYCVY(int i10, Animation.AnimationListener animationListener) {
        if (this.qLTwSRg) {
            oyaOvpOs(i10, animationListener);
            return;
        }
        this.lxTJQA = i10;
        this.iKLSkMU1.reset();
        this.iKLSkMU1.setDuration(200L);
        this.iKLSkMU1.setInterpolator(this.nhkrxQ);
        if (animationListener != null) {
            this.gzG2nSGx.aXYSYCVY(animationListener);
        }
        this.gzG2nSGx.clearAnimation();
        this.gzG2nSGx.startAnimation(this.iKLSkMU1);
    }

    public final void dUI84(float f10) {
        if (f10 > this.xINpNt2d) {
            uYRSwDm(true, true);
            return;
        }
        this.gmzPK = false;
        this.hPPIn.zPJpxWz(0.0f, 0.0f);
        aXYSYCVY(this.xnFvJEz, !this.qLTwSRg ? new N1vNRFSd() : null);
        this.hPPIn.zDWsfFRp(false);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.pz7TsV.eszJ2B0a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.pz7TsV.aXYSYCVY(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.pz7TsV.eLbhX59K(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.pz7TsV.osx7Pl0E(i10, i11, i12, i13, iArr);
    }

    public boolean eLbhX59K() {
        View view = this.njNibPNp;
        return view instanceof ListView ? androidx.core.widget.HicDZW.eszJ2B0a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    public final void eszJ2B0a(int i10, Animation.AnimationListener animationListener) {
        this.lxTJQA = i10;
        this.qfNLGfG.reset();
        this.qfNLGfG.setDuration(200L);
        this.qfNLGfG.setInterpolator(this.nhkrxQ);
        if (animationListener != null) {
            this.gzG2nSGx.aXYSYCVY(animationListener);
        }
        this.gzG2nSGx.clearAnimation();
        this.gzG2nSGx.startAnimation(this.qfNLGfG);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.aunfN;
        if (i12 < 0) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        return i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.vskcqLTQ.eszJ2B0a();
    }

    public int getProgressCircleDiameter() {
        return this.iAc5tE;
    }

    public int getProgressViewEndOffset() {
        return this.jac3rpKK;
    }

    public int getProgressViewStartOffset() {
        return this.unpHX;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.pz7TsV.qLLw0g();
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.pz7TsV.uTIfLNK0();
    }

    public void ivfTYNl(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        if (i14 == 0) {
            this.pz7TsV.ivfTYNl(i10, i11, i12, i13, iArr, i14, iArr2);
        }
    }

    public final void jAM6dcNA() {
        this.tsE7SX = yxejkub(this.hPPIn.getAlpha(), 76);
    }

    public final void mTWLV(float f10) {
        float f11 = this.sRtu3PUY;
        float f12 = f10 - f11;
        int i10 = this.zYD7SXW6;
        if (f12 <= i10 || this.ytgMq) {
            return;
        }
        this.cOkM2 = f11 + i10;
        this.ytgMq = true;
        this.hPPIn.setAlpha(76);
    }

    public final void n84TFkA9(Animation.AnimationListener animationListener) {
        this.gzG2nSGx.setVisibility(0);
        this.hPPIn.setAlpha(255);
        AAnYcst aAnYcst = new AAnYcst();
        this.tEbMphw = aAnYcst;
        aAnYcst.setDuration(this.bBHqyf);
        if (animationListener != null) {
            this.gzG2nSGx.aXYSYCVY(animationListener);
        }
        this.gzG2nSGx.clearAnimation();
        this.gzG2nSGx.startAnimation(this.tEbMphw);
    }

    public final boolean oZ7qYn(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uTIfLNK0();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0051  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        osx7Pl0E();
        int actionMasked = motionEvent.getActionMasked();
        if (this.kEFka3 && actionMasked == 0) {
            this.kEFka3 = false;
        }
        if (!isEnabled() || this.kEFka3 || eLbhX59K() || this.gmzPK || this.ca3iT) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.unpHX - this.gzG2nSGx.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.lw3QOa = pointerId;
            this.ytgMq = false;
            int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            this.sRtu3PUY = motionEvent.getY(iFindPointerIndex2);
        } else if (actionMasked == 1) {
            this.ytgMq = false;
            this.lw3QOa = -1;
        } else if (actionMasked == 2) {
            int i10 = this.lw3QOa;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) < 0) {
                return false;
            }
            mTWLV(motionEvent.getY(iFindPointerIndex));
        } else if (actionMasked == 3) {
            this.ytgMq = false;
            this.lw3QOa = -1;
        } else if (actionMasked == 6) {
            q1ORKN(motionEvent);
        }
        return this.ytgMq;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.njNibPNp == null) {
            osx7Pl0E();
        }
        View view = this.njNibPNp;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.gzG2nSGx.getMeasuredWidth();
        int measuredHeight2 = this.gzG2nSGx.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.xnFvJEz;
        this.gzG2nSGx.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.njNibPNp == null) {
            osx7Pl0E();
        }
        View view = this.njNibPNp;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.gzG2nSGx.measure(View.MeasureSpec.makeMeasureSpec(this.iAc5tE, 1073741824), View.MeasureSpec.makeMeasureSpec(this.iAc5tE, 1073741824));
        this.aunfN = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.gzG2nSGx) {
                this.aunfN = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // androidx.core.view.Qq2TyU2J
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i14 != 0) {
            return;
        }
        int i15 = iArr[1];
        ivfTYNl(i10, i11, i12, i13, this.i2VlO, i14, iArr);
        int i16 = i13 - (iArr[1] - i15);
        int i17 = i16 == 0 ? i13 + this.i2VlO[1] : i16;
        if (i17 >= 0 || eLbhX59K()) {
            return;
        }
        float fAbs = this.fdmP9GD + Math.abs(i17);
        this.fdmP9GD = fAbs;
        zPJpxWz(fAbs);
        iArr[1] = iArr[1] + i16;
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setRefreshing(savedState.njNibPNp);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.gmzPK);
    }

    @Override // androidx.core.view.EY5bX
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            return onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    @Override // androidx.core.view.EY5bX
    public void onStopNestedScroll(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.kEFka3 && actionMasked == 0) {
            this.kEFka3 = false;
        }
        if (!isEnabled() || this.kEFka3 || eLbhX59K() || this.gmzPK || this.ca3iT) {
            return false;
        }
        if (actionMasked == 0) {
            this.lw3QOa = motionEvent.getPointerId(0);
            this.ytgMq = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.lw3QOa);
                if (iFindPointerIndex < 0) {
                    return false;
                }
                if (this.ytgMq) {
                    float y10 = (motionEvent.getY(iFindPointerIndex) - this.cOkM2) * 0.5f;
                    this.ytgMq = false;
                    dUI84(y10);
                }
                this.lw3QOa = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.lw3QOa);
                if (iFindPointerIndex2 < 0) {
                    return false;
                }
                float y11 = motionEvent.getY(iFindPointerIndex2);
                mTWLV(y11);
                if (this.ytgMq) {
                    float f10 = (y11 - this.cOkM2) * 0.5f;
                    if (f10 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    zPJpxWz(f10);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        return false;
                    }
                    this.lw3QOa = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    q1ORKN(motionEvent);
                }
            }
        }
        return true;
    }

    public final void osx7Pl0E() {
        if (this.njNibPNp == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.gzG2nSGx)) {
                    this.njNibPNp = childAt;
                    return;
                }
            }
        }
    }

    public final void oyaOvpOs(int i10, Animation.AnimationListener animationListener) {
        this.lxTJQA = i10;
        this.c7YX1WU9 = this.gzG2nSGx.getScaleX();
        GU39Hcg gU39Hcg = new GU39Hcg();
        this.gWHlGdCk = gU39Hcg;
        gU39Hcg.setDuration(150L);
        if (animationListener != null) {
            this.gzG2nSGx.aXYSYCVY(animationListener);
        }
        this.gzG2nSGx.clearAnimation();
        this.gzG2nSGx.startAnimation(this.gWHlGdCk);
    }

    public void qLLw0g(float f10) {
        int i10 = this.lxTJQA;
        setTargetOffsetTopAndBottom((i10 + ((int) ((this.unpHX - i10) * f10))) - this.gzG2nSGx.getTop());
    }

    public final void rJCQt16() {
        this.rNBr2J6 = yxejkub(this.hPPIn.getAlpha(), 255);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent;
        View view = this.njNibPNp;
        if (view == null || B7egvu.gOqrBax(view)) {
            super.requestDisallowInterceptTouchEvent(z10);
        } else {
            if (this.xDFeab8G || (parent = getParent()) == null) {
                return;
            }
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    public boolean rjljd6i() {
        return this.gmzPK;
    }

    public void rtsRj(Animation.AnimationListener animationListener) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.vzUOf = rfq3aa8;
        rfq3aa8.setDuration(150L);
        this.gzG2nSGx.aXYSYCVY(animationListener);
        this.gzG2nSGx.clearAnimation();
        this.gzG2nSGx.startAnimation(this.vzUOf);
    }

    public void setAnimationProgress(float f10) {
        this.gzG2nSGx.setScaleX(f10);
        this.gzG2nSGx.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        osx7Pl0E();
        this.hPPIn.osx7Pl0E(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = fc6oya3h.RFQ3AA8.eLbhX59K(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.xINpNt2d = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        uTIfLNK0();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z10) {
        this.xDFeab8G = z10;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.pz7TsV.uYRSwDm(z10);
    }

    public void setOnRefreshListener(JQAVH jqavh) {
        this.vo5p9AUA = jqavh;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.gzG2nSGx.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), i10));
    }

    public void setProgressViewEndTarget(boolean z10, int i10) {
        this.jac3rpKK = i10;
        this.qLTwSRg = z10;
        this.gzG2nSGx.invalidate();
    }

    public void setProgressViewOffset(boolean z10, int i10, int i11) {
        this.qLTwSRg = z10;
        this.unpHX = i10;
        this.jac3rpKK = i11;
        this.jjhZYMmG = true;
        uTIfLNK0();
        this.gmzPK = false;
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.gmzPK == z10) {
            uYRSwDm(z10, false);
            return;
        }
        this.gmzPK = z10;
        setTargetOffsetTopAndBottom((!this.jjhZYMmG ? this.jac3rpKK + this.unpHX : this.jac3rpKK) - this.xnFvJEz);
        this.mmRtg = false;
        n84TFkA9(this.kTQyJgB);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i10 == 0) {
                this.iAc5tE = (int) (displayMetrics.density * 56.0f);
            } else {
                this.iAc5tE = (int) (displayMetrics.density * 40.0f);
            }
            this.gzG2nSGx.setImageDrawable(null);
            this.hPPIn.q1ORKN(i10);
            this.gzG2nSGx.setImageDrawable(this.hPPIn);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.egwiL = i10;
    }

    public void setTargetOffsetTopAndBottom(int i10) {
        this.gzG2nSGx.bringToFront();
        B7egvu.akPTh9t(this.gzG2nSGx, i10);
        this.xnFvJEz = this.gzG2nSGx.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return this.pz7TsV.mTWLV(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.pz7TsV.jAM6dcNA();
    }

    public void uTIfLNK0() {
        this.gzG2nSGx.clearAnimation();
        this.hPPIn.stop();
        this.gzG2nSGx.setVisibility(8);
        setColorViewAlpha(255);
        if (this.qLTwSRg) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.unpHX - this.xnFvJEz);
        }
        this.xnFvJEz = this.gzG2nSGx.getTop();
    }

    public final void uYRSwDm(boolean z10, boolean z11) {
        if (this.gmzPK != z10) {
            this.mmRtg = z11;
            osx7Pl0E();
            this.gmzPK = z10;
            if (z10) {
                eszJ2B0a(this.xnFvJEz, this.kTQyJgB);
            } else {
                rtsRj(this.kTQyJgB);
            }
        }
    }

    public final Animation yxejkub(int i10, int i11) {
        LNd998w lNd998w = new LNd998w(i10, i11);
        lNd998w.setDuration(300L);
        this.gzG2nSGx.aXYSYCVY(null);
        this.gzG2nSGx.clearAnimation();
        this.gzG2nSGx.startAnimation(lNd998w);
        return lNd998w;
    }

    public final void zDWsfFRp() {
        this.gzG2nSGx = new androidx.swiperefreshlayout.widget.MY3jR(getContext());
        androidx.swiperefreshlayout.widget.AAnYcst aAnYcst = new androidx.swiperefreshlayout.widget.AAnYcst(getContext());
        this.hPPIn = aAnYcst;
        aAnYcst.q1ORKN(1);
        this.gzG2nSGx.setImageDrawable(this.hPPIn);
        this.gzG2nSGx.setVisibility(8);
        addView(this.gzG2nSGx);
    }

    public final void zPJpxWz(float f10) {
        this.hPPIn.zDWsfFRp(true);
        float fMin = Math.min(1.0f, Math.abs(f10 / this.xINpNt2d));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f10) - this.xINpNt2d;
        int i10 = this.egwiL;
        if (i10 <= 0) {
            i10 = this.jjhZYMmG ? this.jac3rpKK - this.unpHX : this.jac3rpKK;
        }
        float f11 = i10;
        double dMax = Math.max(0.0f, Math.min(fAbs, f11 * 2.0f) / f11) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i11 = this.unpHX + ((int) ((f11 * fMin) + (f11 * fPow * 2.0f)));
        if (this.gzG2nSGx.getVisibility() != 0) {
            this.gzG2nSGx.setVisibility(0);
        }
        if (!this.qLTwSRg) {
            this.gzG2nSGx.setScaleX(1.0f);
            this.gzG2nSGx.setScaleY(1.0f);
        }
        if (this.qLTwSRg) {
            setAnimationProgress(Math.min(1.0f, f10 / this.xINpNt2d));
        }
        if (f10 < this.xINpNt2d) {
            if (this.hPPIn.getAlpha() > 76 && !oZ7qYn(this.tsE7SX)) {
                jAM6dcNA();
            }
        } else if (this.hPPIn.getAlpha() < 255 && !oZ7qYn(this.rNBr2J6)) {
            rJCQt16();
        }
        this.hPPIn.zPJpxWz(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.hPPIn.ivfTYNl(Math.min(1.0f, fMax));
        this.hPPIn.dUI84((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.xnFvJEz);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public final boolean njNibPNp;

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

        public SavedState(Parcelable parcelable, boolean z10) {
            super(parcelable);
            this.njNibPNp = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.njNibPNp ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.njNibPNp = parcel.readByte() != 0;
        }
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = false;
        this.xINpNt2d = -1.0f;
        this.dNE3s = new int[2];
        this.i2VlO = new int[2];
        this.zigsCJW = new int[2];
        this.lw3QOa = -1;
        this.aunfN = -1;
        this.kTQyJgB = new MY3jR();
        this.qfNLGfG = new XbU7b();
        this.iKLSkMU1 = new W7Cnq5();
        this.zYD7SXW6 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.bBHqyf = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.nhkrxQ = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.iAc5tE = (int) (displayMetrics.density * 40.0f);
        zDWsfFRp();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.jac3rpKK = i10;
        this.xINpNt2d = i10;
        this.vskcqLTQ = new AfGFIA(this);
        this.pz7TsV = new ZKBAd(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.iAc5tE;
        this.xnFvJEz = i11;
        this.unpHX = i11;
        qLLw0g(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pl7gz);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.fdmP9GD;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = (int) f10;
                    this.fdmP9GD = 0.0f;
                } else {
                    this.fdmP9GD = f10 - f11;
                    iArr[1] = i11;
                }
                zPJpxWz(this.fdmP9GD);
            }
        }
        if (this.jjhZYMmG && i11 > 0 && this.fdmP9GD == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.gzG2nSGx.setVisibility(8);
        }
        int[] iArr2 = this.dNE3s;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.vskcqLTQ.aXYSYCVY(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.fdmP9GD = 0.0f;
        this.ca3iT = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.kEFka3 || this.gmzPK || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.vskcqLTQ.zDWsfFRp(view);
        this.ca3iT = false;
        float f10 = this.fdmP9GD;
        if (f10 > 0.0f) {
            dUI84(f10);
            this.fdmP9GD = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        onNestedScroll(view, i10, i11, i12, i13, i14, this.zigsCJW);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        onNestedScroll(view, i10, i11, i12, i13, 0, this.zigsCJW);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Animation.AnimationListener {
        public MY3jR() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            JQAVH jqavh;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.gmzPK) {
                swipeRefreshLayout.uTIfLNK0();
                return;
            }
            swipeRefreshLayout.hPPIn.setAlpha(255);
            SwipeRefreshLayout.this.hPPIn.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.mmRtg && (jqavh = swipeRefreshLayout2.vo5p9AUA) != null) {
                jqavh.gOqrBax();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.xnFvJEz = swipeRefreshLayout3.gzG2nSGx.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Animation.AnimationListener {
        public N1vNRFSd() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.qLTwSRg) {
                return;
            }
            swipeRefreshLayout.rtsRj(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public void setOnChildScrollUpCallback(HicDZW hicDZW) {
    }
}
