package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.GMtmhHQ;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.IMpOqqn;
import g13xi.Bv3FS;
import g13xi.GU39Hcg;
import g13xi.VVpVRy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n61oxo9k.LksRT6;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import p497q7.SFMiYa;
import q2br1ibc.HicDZW;
import q2br1ibc.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.AttachedBehavior {
    public static final int unpHX = Bv3FS.Widget_Design_AppBarLayout;
    public Integer aunfN;
    public int bBHqyf;
    public Behavior c7YX1WU9;
    public final boolean cOkM2;
    public boolean ca3iT;
    public boolean dNE3s;
    public int fdmP9GD;
    public int gmzPK;
    public Drawable gzG2nSGx;
    public boolean i2VlO;
    public final TimeInterpolator kEFka3;
    public final List lw3QOa;
    public final float lxTJQA;
    public int[] nhkrxQ;
    public int njNibPNp;
    public List pz7TsV;
    public final long qLTwSRg;
    public ValueAnimator sRtu3PUY;
    public int vo5p9AUA;
    public HTDmd vskcqLTQ;
    public boolean xINpNt2d;
    public WeakReference xnFvJEz;
    public ValueAnimator.AnimatorUpdateListener ytgMq;
    public int zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void onOffsetChanged(AppBarLayout appBarLayout, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends HeaderBehavior<T> {
        public ValueAnimator bBHqyf;
        public WeakReference cOkM2;
        public int ca3iT;
        public RFQ3AA8 sRtu3PUY;
        public SavedState xnFvJEz;
        public int zigsCJW;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends androidx.core.view.MY3jR {
            public final /* synthetic */ CoordinatorLayout aXYSYCVY;
            public final /* synthetic */ AppBarLayout eszJ2B0a;

            public AAnYcst(AppBarLayout appBarLayout, CoordinatorLayout coordinatorLayout) {
                this.eszJ2B0a = appBarLayout;
                this.aXYSYCVY = coordinatorLayout;
            }

            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
                View viewNyeBEo;
                super.onInitializeAccessibilityNodeInfo(view, lksRT6);
                lksRT6.cNOKsX(ScrollView.class.getName());
                if (this.eszJ2B0a.getTotalScrollRange() == 0 || (viewNyeBEo = BaseBehavior.this.nyeBEo(this.aXYSYCVY)) == null || !BaseBehavior.this.c1pvtY(this.eszJ2B0a)) {
                    return;
                }
                if (BaseBehavior.this.rjljd6i() != (-this.eszJ2B0a.getTotalScrollRange())) {
                    lksRT6.aXYSYCVY(LksRT6.MY3jR.rJCQt16);
                    lksRT6.ixFdeR(true);
                }
                if (BaseBehavior.this.rjljd6i() != 0) {
                    if (!viewNyeBEo.canScrollVertically(-1)) {
                        lksRT6.aXYSYCVY(LksRT6.MY3jR.jAM6dcNA);
                        lksRT6.ixFdeR(true);
                    } else if ((-this.eszJ2B0a.getDownNestedPreScrollRange()) != 0) {
                        lksRT6.aXYSYCVY(LksRT6.MY3jR.jAM6dcNA);
                        lksRT6.ixFdeR(true);
                    }
                }
            }

            @Override // androidx.core.view.MY3jR
            public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
                if (i10 == 4096) {
                    this.eszJ2B0a.setExpanded(false);
                    return true;
                }
                if (i10 != 8192) {
                    return super.performAccessibilityAction(view, i10, bundle);
                }
                if (BaseBehavior.this.rjljd6i() != 0) {
                    View viewNyeBEo = BaseBehavior.this.nyeBEo(this.aXYSYCVY);
                    if (!viewNyeBEo.canScrollVertically(-1)) {
                        this.eszJ2B0a.setExpanded(true);
                        return true;
                    }
                    int i11 = -this.eszJ2B0a.getDownNestedPreScrollRange();
                    if (i11 != 0) {
                        BaseBehavior.this.onNestedPreScroll(this.aXYSYCVY, this.eszJ2B0a, viewNyeBEo, 0, i11, new int[]{0, 0}, 1);
                        return true;
                    }
                }
                return false;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public class MY3jR implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ AppBarLayout aXYSYCVY;
            public final /* synthetic */ CoordinatorLayout eszJ2B0a;

            public MY3jR(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.eszJ2B0a = coordinatorLayout;
                this.aXYSYCVY = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.q1ORKN(this.eszJ2B0a, this.aXYSYCVY, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public static abstract class RFQ3AA8 {
            public abstract boolean eszJ2B0a(AppBarLayout appBarLayout);
        }

        public BaseBehavior() {
        }

        public static View mK94T(AppBarLayout appBarLayout, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        public static boolean sMxPLer(int i10, int i11) {
            return (i10 & i11) == i11;
        }

        public void aNB31q(SavedState savedState, boolean z10) {
            if (this.xnFvJEz == null || z10) {
                this.xnFvJEz = savedState;
            }
        }

        public final boolean bsO5Vo(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view) {
            return appBarLayout.uTIfLNK0() && coordinatorLayout.getHeight() - view.getHeight() <= appBarLayout.getHeight();
        }

        public final boolean c1pvtY(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (((LayoutParams) appBarLayout.getChildAt(i10).getLayoutParams()).eszJ2B0a != 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0026  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ceTXybVl, reason: merged with bridge method [inline-methods] */
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            AppBarLayout appBarLayout2;
            int i13;
            int downNestedPreScrollRange;
            if (i11 == 0) {
                appBarLayout2 = appBarLayout;
            } else {
                if (i11 < 0) {
                    i13 = -appBarLayout.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i13;
                } else {
                    i13 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i14 = i13;
                int i15 = downNestedPreScrollRange;
                if (i14 != i15) {
                    appBarLayout2 = appBarLayout;
                    iArr[1] = qLLw0g(coordinatorLayout, appBarLayout2, i11, i14, i15);
                } else {
                    appBarLayout2 = appBarLayout;
                }
            }
            if (appBarLayout2.rJCQt16()) {
                appBarLayout2.mK94T(appBarLayout2.wtGiK9b(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: d3penA, reason: merged with bridge method [inline-methods] */
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout2;
            int i15;
            if (i13 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                i15 = i13;
                iArr[1] = qLLw0g(coordinatorLayout2, appBarLayout2, i15, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                i15 = i13;
            }
            if (i15 == 0) {
                rJCQt16(coordinatorLayout2, appBarLayout2);
            }
        }

        public final View eImdmIyv(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof GMtmhHQ) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        public final int eTQUrp(AppBarLayout appBarLayout, int i10) {
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (sMxPLer(layoutParams.eLbhX59K(), 32)) {
                    top -= ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    bottom += ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                }
                int i12 = -i10;
                if (top <= i12 && bottom >= i12) {
                    return i11;
                }
            }
            return -1;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: egsKh, reason: merged with bridge method [inline-methods] */
        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) appBarLayout.getLayoutParams())).height != -2) {
                return super.onMeasureChild(coordinatorLayout, appBarLayout, i10, i11, i12, i13);
            }
            coordinatorLayout.onMeasureChild(appBarLayout, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0), i13);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: f4bPf, reason: merged with bridge method [inline-methods] */
        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                aNB31q((SavedState) parcelable, true);
                super.onRestoreInstanceState(coordinatorLayout, appBarLayout, this.xnFvJEz.getSuperState());
            } else {
                super.onRestoreInstanceState(coordinatorLayout, appBarLayout, parcelable);
                this.xnFvJEz = null;
            }
        }

        public SavedState fIz14cTt(Parcelable parcelable, AppBarLayout appBarLayout) {
            int iEszJ2B0a = eszJ2B0a();
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = appBarLayout.getChildAt(i10);
                int bottom = childAt.getBottom() + iEszJ2B0a;
                if (childAt.getTop() + iEszJ2B0a <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.EMPTY_STATE;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z10 = iEszJ2B0a == 0;
                    savedState.vo5p9AUA = z10;
                    savedState.njNibPNp = !z10 && (-iEszJ2B0a) >= appBarLayout.getTotalScrollRange();
                    savedState.gmzPK = i10;
                    savedState.xINpNt2d = bottom == B7egvu.eTQUrp(childAt) + appBarLayout.getTopInset();
                    savedState.zYD7SXW6 = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: fk0tr, reason: merged with bridge method [inline-methods] */
        public void zPJpxWz(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            hOK23P5(coordinatorLayout, appBarLayout);
            if (appBarLayout.rJCQt16()) {
                appBarLayout.mK94T(appBarLayout.wtGiK9b(eImdmIyv(coordinatorLayout)));
            }
        }

        public final int gA0EO(AppBarLayout appBarLayout, int i10) {
            int iAbs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            int topInset = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator interpolatorZDWsfFRp = layoutParams.zDWsfFRp();
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    if (interpolatorZDWsfFRp == null) {
                        break;
                    }
                    int iELbhX59K = layoutParams.eLbhX59K();
                    if ((iELbhX59K & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        if ((iELbhX59K & 2) != 0) {
                            topInset -= B7egvu.eTQUrp(childAt);
                        }
                    }
                    if (B7egvu.sMxPLer(childAt)) {
                        topInset -= appBarLayout.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f10 = topInset;
                    return Integer.signum(i10) * (childAt.getTop() + Math.round(f10 * interpolatorZDWsfFRp.getInterpolation((iAbs - childAt.getTop()) / f10)));
                }
            }
            return i10;
        }

        public final void hOK23P5(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int topInset = appBarLayout.getTopInset() + appBarLayout.getPaddingTop();
            int iRjljd6i = rjljd6i() - topInset;
            int iETQUrp = eTQUrp(appBarLayout, iRjljd6i);
            if (iETQUrp >= 0) {
                View childAt = appBarLayout.getChildAt(iETQUrp);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int iELbhX59K = layoutParams.eLbhX59K();
                if ((iELbhX59K & 17) == 17) {
                    int topInset2 = -childAt.getTop();
                    int iETQUrp2 = -childAt.getBottom();
                    if (iETQUrp == 0 && B7egvu.sMxPLer(appBarLayout) && B7egvu.sMxPLer(childAt)) {
                        topInset2 -= appBarLayout.getTopInset();
                    }
                    if (sMxPLer(iELbhX59K, 2)) {
                        iETQUrp2 += B7egvu.eTQUrp(childAt);
                    } else if (sMxPLer(iELbhX59K, 5)) {
                        int iETQUrp3 = B7egvu.eTQUrp(childAt) + iETQUrp2;
                        if (iRjljd6i < iETQUrp3) {
                            topInset2 = iETQUrp3;
                        } else {
                            iETQUrp2 = iETQUrp3;
                        }
                    }
                    if (sMxPLer(iELbhX59K, 32)) {
                        topInset2 += ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        iETQUrp2 -= ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    jAM6dcNA(coordinatorLayout, appBarLayout, znp7wap.MY3jR.eLbhX59K(oyaOvpOs(iRjljd6i, iETQUrp2, topInset2) + topInset, -appBarLayout.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        public final void jAM6dcNA(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, float f10) {
            int iAbs = Math.abs(rjljd6i() - i10);
            float fAbs = Math.abs(f10);
            rtsRj(coordinatorLayout, appBarLayout, i10, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f));
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: jdF33N, reason: merged with bridge method [inline-methods] */
        public int oZ7qYn(AppBarLayout appBarLayout) {
            return appBarLayout.getTotalScrollRange();
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: m7KrVcu, reason: merged with bridge method [inline-methods] */
        public int uTIfLNK0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, int i12) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout2;
            int iRjljd6i = rjljd6i();
            int i13 = 0;
            if (i11 == 0 || iRjljd6i < i11 || iRjljd6i > i12) {
                coordinatorLayout2 = coordinatorLayout;
                appBarLayout2 = appBarLayout;
                this.zigsCJW = 0;
            } else {
                int iELbhX59K = znp7wap.MY3jR.eLbhX59K(i10, i11, i12);
                if (iRjljd6i != iELbhX59K) {
                    int iGA0EO = appBarLayout.qLLw0g() ? gA0EO(appBarLayout, iELbhX59K) : iELbhX59K;
                    boolean zELbhX59K = eLbhX59K(iGA0EO);
                    int i14 = iRjljd6i - iELbhX59K;
                    this.zigsCJW = iELbhX59K - iGA0EO;
                    if (zELbhX59K) {
                        while (i13 < appBarLayout.getChildCount()) {
                            LayoutParams layoutParams = (LayoutParams) appBarLayout.getChildAt(i13).getLayoutParams();
                            RFQ3AA8 rfq3aa8AXYSYCVY = layoutParams.aXYSYCVY();
                            if (rfq3aa8AXYSYCVY != null && (layoutParams.eLbhX59K() & 1) != 0) {
                                rfq3aa8AXYSYCVY.eszJ2B0a(appBarLayout, appBarLayout.getChildAt(i13), eszJ2B0a());
                            }
                            i13++;
                        }
                    }
                    if (!zELbhX59K && appBarLayout.qLLw0g()) {
                        coordinatorLayout.dispatchDependentViewsChanged(appBarLayout);
                    }
                    appBarLayout.rtsRj(eszJ2B0a());
                    coordinatorLayout2 = coordinatorLayout;
                    appBarLayout2 = appBarLayout;
                    yiLiUsMh(coordinatorLayout2, appBarLayout2, iELbhX59K, iELbhX59K < iRjljd6i ? -1 : 1, false);
                    i13 = i14;
                } else {
                    coordinatorLayout2 = coordinatorLayout;
                    appBarLayout2 = appBarLayout;
                }
            }
            rJCQt16(coordinatorLayout2, appBarLayout2);
            return i13;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: myMyVU, reason: merged with bridge method [inline-methods] */
        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(coordinatorLayout, appBarLayout);
            SavedState savedStateFIz14cTt = fIz14cTt(parcelableOnSaveInstanceState, appBarLayout);
            return savedStateFIz14cTt == null ? parcelableOnSaveInstanceState : savedStateFIz14cTt;
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
        public boolean zDWsfFRp(AppBarLayout appBarLayout) {
            RFQ3AA8 rfq3aa8 = this.sRtu3PUY;
            if (rfq3aa8 != null) {
                return rfq3aa8.eszJ2B0a(appBarLayout);
            }
            WeakReference weakReference = this.cOkM2;
            if (weakReference == null) {
                return true;
            }
            View view = (View) weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        public final View nyeBEo(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.LayoutParams) childAt.getLayoutParams()).getBehavior() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        public final int oyaOvpOs(int i10, int i11, int i12) {
            return i10 < (i11 + i12) / 2 ? i11 : i12;
        }

        public final void rJCQt16(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            if (B7egvu.fIz14cTt(coordinatorLayout)) {
                return;
            }
            B7egvu.iQPti(coordinatorLayout, new AAnYcst(appBarLayout, coordinatorLayout));
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        public int rjljd6i() {
            return eszJ2B0a() + this.zigsCJW;
        }

        public final boolean rrOpSI(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            List<View> dependents = coordinatorLayout.getDependents(appBarLayout);
            int size = dependents.size();
            for (int i10 = 0; i10 < size; i10++) {
                CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) dependents.get(i10).getLayoutParams()).getBehavior();
                if (behavior instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) behavior).dUI84() != 0;
                }
            }
            return false;
        }

        public final void rtsRj(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11) {
            int iRjljd6i = rjljd6i();
            if (iRjljd6i == i10) {
                ValueAnimator valueAnimator = this.bBHqyf;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.bBHqyf.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.bBHqyf;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.bBHqyf = valueAnimator3;
                valueAnimator3.setInterpolator(dkax3h0.MY3jR.ivfTYNl);
                this.bBHqyf.addUpdateListener(new MY3jR(coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.bBHqyf.setDuration(Math.min(i11, SFMiYa.REQUEST_CODE_SEND_FEEDBACK));
            this.bBHqyf.setIntValues(iRjljd6i, i10);
            this.bBHqyf.start();
        }

        public void sVizei(RFQ3AA8 rfq3aa8) {
            this.sRtu3PUY = rfq3aa8;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: sgXstV, reason: merged with bridge method [inline-methods] */
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i10, int i11) {
            ValueAnimator valueAnimator;
            boolean z10 = (i10 & 2) != 0 && (appBarLayout.rJCQt16() || bsO5Vo(coordinatorLayout, appBarLayout, view));
            if (z10 && (valueAnimator = this.bBHqyf) != null) {
                valueAnimator.cancel();
            }
            this.cOkM2 = null;
            this.ca3iT = i11;
            return z10;
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: wtGiK9b, reason: merged with bridge method [inline-methods] */
        public int dUI84(AppBarLayout appBarLayout) {
            return (-appBarLayout.getDownNestedScrollRange()) + appBarLayout.getTopInset();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ydGaB1bU, reason: merged with bridge method [inline-methods] */
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
            if (this.ca3iT == 0 || i10 == 1) {
                hOK23P5(coordinatorLayout, appBarLayout);
                if (appBarLayout.rJCQt16()) {
                    appBarLayout.mK94T(appBarLayout.wtGiK9b(view));
                }
            }
            this.cOkM2 = new WeakReference(view);
        }

        public final void yiLiUsMh(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, boolean z10) {
            View viewMK94T = mK94T(appBarLayout, i10);
            boolean zWtGiK9b = false;
            if (viewMK94T != null) {
                int iELbhX59K = ((LayoutParams) viewMK94T.getLayoutParams()).eLbhX59K();
                if ((iELbhX59K & 1) != 0) {
                    int iETQUrp = B7egvu.eTQUrp(viewMK94T);
                    if (i11 <= 0 || (iELbhX59K & 12) == 0 ? !((iELbhX59K & 2) == 0 || (-i10) < (viewMK94T.getBottom() - iETQUrp) - appBarLayout.getTopInset()) : (-i10) >= (viewMK94T.getBottom() - iETQUrp) - appBarLayout.getTopInset()) {
                        zWtGiK9b = true;
                    }
                }
            }
            if (appBarLayout.rJCQt16()) {
                zWtGiK9b = appBarLayout.wtGiK9b(eImdmIyv(coordinatorLayout));
            }
            boolean zMK94T = appBarLayout.mK94T(zWtGiK9b);
            if (z10 || (zMK94T && rrOpSI(coordinatorLayout, appBarLayout))) {
                if (appBarLayout.getBackground() != null) {
                    appBarLayout.getBackground().jumpToCurrentState();
                }
                if (appBarLayout.getForeground() != null) {
                    appBarLayout.getForeground().jumpToCurrentState();
                }
                if (appBarLayout.getStateListAnimator() != null) {
                    appBarLayout.getStateListAnimator().jumpToCurrentState();
                }
            }
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: z3luKc, reason: merged with bridge method [inline-methods] */
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, appBarLayout, i10);
            int pendingAction = appBarLayout.getPendingAction();
            SavedState savedState = this.xnFvJEz;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z10 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i11 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z10) {
                            jAM6dcNA(coordinatorLayout, appBarLayout, i11, 0.0f);
                        } else {
                            q1ORKN(coordinatorLayout, appBarLayout, i11);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z10) {
                            jAM6dcNA(coordinatorLayout, appBarLayout, 0, 0.0f);
                        } else {
                            q1ORKN(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (savedState.njNibPNp) {
                q1ORKN(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (savedState.vo5p9AUA) {
                q1ORKN(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(savedState.gmzPK);
                q1ORKN(coordinatorLayout, appBarLayout, (-childAt.getBottom()) + (this.xnFvJEz.xINpNt2d ? B7egvu.eTQUrp(childAt) + appBarLayout.getTopInset() : Math.round(childAt.getHeight() * this.xnFvJEz.zYD7SXW6)));
            }
            appBarLayout.sMxPLer();
            this.xnFvJEz = null;
            eLbhX59K(znp7wap.MY3jR.eLbhX59K(eszJ2B0a(), -appBarLayout.getTotalScrollRange(), 0));
            yiLiUsMh(coordinatorLayout, appBarLayout, eszJ2B0a(), 0, true);
            appBarLayout.rtsRj(eszJ2B0a());
            rJCQt16(coordinatorLayout, appBarLayout);
            return zOnLayoutChild;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
            public int gmzPK;
            public boolean njNibPNp;
            public boolean vo5p9AUA;
            public boolean xINpNt2d;
            public float zYD7SXW6;

            /* JADX INFO: compiled from: Obfuscated */
            public class MY3jR implements Parcelable.ClassLoaderCreator {
                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new SavedState(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i10) {
                    return new SavedState[i10];
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return new SavedState(parcel, null);
                }
            }

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.njNibPNp = parcel.readByte() != 0;
                this.vo5p9AUA = parcel.readByte() != 0;
                this.gmzPK = parcel.readInt();
                this.zYD7SXW6 = parcel.readFloat();
                this.xINpNt2d = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.njNibPNp ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.vo5p9AUA ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.gmzPK);
                parcel.writeFloat(this.zYD7SXW6);
                parcel.writeByte(this.xINpNt2d ? (byte) 1 : (byte) 0);
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public static abstract class MY3jR extends BaseBehavior.RFQ3AA8 {
        }

        public Behavior() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ceTXybVl */
        public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            super.onNestedPreScroll(coordinatorLayout, appBarLayout, view, i10, i11, iArr, i12);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: d3penA */
        public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            super.onNestedScroll(coordinatorLayout, appBarLayout, view, i10, i11, i12, i13, i14, iArr);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean eLbhX59K(int i10) {
            return super.eLbhX59K(i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: egsKh */
        public /* bridge */ /* synthetic */ boolean onMeasureChild(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            return super.onMeasureChild(coordinatorLayout, appBarLayout, i10, i11, i12, i13);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ int eszJ2B0a() {
            return super.eszJ2B0a();
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: f4bPf */
        public /* bridge */ /* synthetic */ void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.onRestoreInstanceState(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: myMyVU */
        public /* bridge */ /* synthetic */ Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.onSaveInstanceState(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.onTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void sVizei(BaseBehavior.RFQ3AA8 rfq3aa8) {
            super.sVizei(rfq3aa8);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: sgXstV */
        public /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i10, int i11) {
            return super.onStartNestedScroll(coordinatorLayout, appBarLayout, view, view2, i10, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: ydGaB1bU */
        public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
            super.onStopNestedScroll(coordinatorLayout, appBarLayout, view, i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: z3luKc */
        public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            return super.onLayoutChild(coordinatorLayout, appBarLayout, i10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class LNd998w extends RFQ3AA8 {
        public final Rect eszJ2B0a = new Rect();
        public final Rect aXYSYCVY = new Rect();

        public static void aXYSYCVY(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.RFQ3AA8
        public void eszJ2B0a(AppBarLayout appBarLayout, View view, float f10) {
            aXYSYCVY(this.eszJ2B0a, appBarLayout, view);
            float fAbs = this.eszJ2B0a.top - Math.abs(f10);
            if (fAbs > 0.0f) {
                B7egvu.pIeOLUO0(view, null);
                view.setTranslationY(0.0f);
                view.setVisibility(0);
                return;
            }
            float fAXYSYCVY = 1.0f - znp7wap.MY3jR.aXYSYCVY(Math.abs(fAbs / this.eszJ2B0a.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.eszJ2B0a.height() * 0.3f) * (1.0f - (fAXYSYCVY * fAXYSYCVY)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.aXYSYCVY);
            this.aXYSYCVY.offset(0, (int) (-fHeight));
            if (fHeight >= this.aXYSYCVY.height()) {
                view.setVisibility(4);
            } else {
                view.setVisibility(0);
            }
            B7egvu.pIeOLUO0(view, this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class MY3jR implements RNKsLmd {
        public MY3jR() {
        }

        @Override // androidx.core.view.RNKsLmd
        public HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
            return AppBarLayout.this.oyaOvpOs(hTDmd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface N1vNRFSd extends AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class RFQ3AA8 {
        public abstract void eszJ2B0a(AppBarLayout appBarLayout, View view, float f10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        public ScrollingViewBehavior() {
        }

        public static int uYRSwDm(AppBarLayout appBarLayout) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) appBarLayout.getLayoutParams()).getBehavior();
            if (behavior instanceof BaseBehavior) {
                return ((BaseBehavior) behavior).rjljd6i();
            }
            return 0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        public final void mTWLV(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.rJCQt16()) {
                    appBarLayout.mK94T(appBarLayout.wtGiK9b(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        public int oZ7qYn(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.oZ7qYn(view);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            yxejkub(view, view2);
            mTWLV(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                B7egvu.iQPti(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
            return super.onLayoutChild(coordinatorLayout, view, i10);
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
            return super.onMeasureChild(coordinatorLayout, view, i10, i11, i12, i13);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            AppBarLayout appBarLayoutZDWsfFRp = zDWsfFRp(coordinatorLayout.getDependencies(view));
            if (appBarLayoutZDWsfFRp != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.zYD7SXW6;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    appBarLayoutZDWsfFRp.setExpanded(false, !z10);
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        public float osx7Pl0E(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iUYRSwDm = uYRSwDm(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iUYRSwDm > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iUYRSwDm / i10) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public AppBarLayout zDWsfFRp(List list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) list.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        public final void yxejkub(View view, View view2) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) view2.getLayoutParams()).getBehavior();
            if (behavior instanceof BaseBehavior) {
                B7egvu.akPTh9t(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) behavior).zigsCJW) + rjljd6i()) - ivfTYNl(view2));
            }
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.ScrollingViewBehavior_Layout);
            qLLw0g(typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void aXYSYCVY(AppBarLayout appBarLayout, ColorStateList colorStateList, ColorStateList colorStateList2, HicDZW hicDZW, Integer num, ValueAnimator valueAnimator) {
        Integer num2;
        appBarLayout.getClass();
        int iZPJpxWz = rhrh7l5.MY3jR.zPJpxWz(colorStateList.getDefaultColor(), colorStateList2.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
        hicDZW.oqgjooY(ColorStateList.valueOf(iZPJpxWz));
        if (appBarLayout.gzG2nSGx != null && (num2 = appBarLayout.aunfN) != null && num2.equals(num)) {
            kvnq9ju.MY3jR.uYRSwDm(appBarLayout.gzG2nSGx, iZPJpxWz);
        }
        if (appBarLayout.lw3QOa.isEmpty()) {
            return;
        }
        Iterator it2 = appBarLayout.lw3QOa.iterator();
        while (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            if (hicDZW.c1pvtY() != null) {
                throw null;
            }
        }
    }

    public static /* synthetic */ void eszJ2B0a(AppBarLayout appBarLayout, HicDZW hicDZW, ValueAnimator valueAnimator) {
        appBarLayout.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        hicDZW.akPTh9t(fFloatValue);
        Drawable drawable = appBarLayout.gzG2nSGx;
        if (drawable instanceof HicDZW) {
            ((HicDZW) drawable).akPTh9t(fFloatValue);
        }
        Iterator it2 = appBarLayout.lw3QOa.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            hicDZW.eTQUrp();
            throw null;
        }
    }

    public void bsO5Vo(N1vNRFSd n1vNRFSd) {
        n84TFkA9(n1vNRFSd);
    }

    public final void c1pvtY(boolean z10, boolean z11, boolean z12) {
        this.fdmP9GD = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final View dUI84(View view) {
        int i10;
        if (this.xnFvJEz == null && (i10 = this.bBHqyf) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i10) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.bBHqyf);
            }
            if (viewFindViewById != null) {
                this.xnFvJEz = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.xnFvJEz;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (nyeBEo()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.njNibPNp);
            this.gzG2nSGx.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.gzG2nSGx;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final boolean eImdmIyv(boolean z10) {
        if (this.i2VlO == z10) {
            return false;
        }
        this.i2VlO = z10;
        refreshDrawableState();
        return true;
    }

    public void eLbhX59K(AAnYcst aAnYcst) {
        if (this.pz7TsV == null) {
            this.pz7TsV = new ArrayList();
        }
        if (aAnYcst == null || this.pz7TsV.contains(aAnYcst)) {
            return;
        }
        this.pz7TsV.add(aAnYcst);
    }

    public boolean eTQUrp(boolean z10, boolean z11) {
        if (!z11 || this.zigsCJW == z10) {
            return false;
        }
        this.zigsCJW = z10;
        refreshDrawableState();
        if (!jAM6dcNA()) {
            return true;
        }
        if (this.cOkM2) {
            gA0EO(z10 ? 0.0f : 1.0f, z10 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.ca3iT) {
            return true;
        }
        gA0EO(z10 ? 0.0f : this.lxTJQA, z10 ? this.lxTJQA : 0.0f);
        return true;
    }

    public final void fk0tr() {
        setWillNotDraw(!nyeBEo());
    }

    public final void gA0EO(float f10, float f11) {
        ValueAnimator valueAnimator = this.sRtu3PUY;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        this.sRtu3PUY = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.qLTwSRg);
        this.sRtu3PUY.setInterpolator(this.kEFka3);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.ytgMq;
        if (animatorUpdateListener != null) {
            this.sRtu3PUY.addUpdateListener(animatorUpdateListener);
        }
        this.sRtu3PUY.start();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    public CoordinatorLayout.Behavior<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.c7YX1WU9 = behavior;
        return behavior;
    }

    public int getDownNestedPreScrollRange() {
        int iMin;
        int iETQUrp;
        int i10 = this.gmzPK;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = layoutParams.eszJ2B0a;
                if ((i12 & 5) != 5) {
                    if (i11 > 0) {
                        break;
                    }
                } else {
                    int i13 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    if ((i12 & 8) != 0) {
                        iETQUrp = B7egvu.eTQUrp(childAt);
                    } else {
                        if ((i12 & 2) != 0) {
                            iETQUrp = measuredHeight - B7egvu.eTQUrp(childAt);
                        } else {
                            iMin = i13 + measuredHeight;
                        }
                        if (childCount == 0 && B7egvu.sMxPLer(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                        i11 += iMin;
                    }
                    iMin = i13 + iETQUrp;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i11 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i11);
        this.gmzPK = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i10 = this.zYD7SXW6;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iETQUrp = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                int i12 = layoutParams.eszJ2B0a;
                if ((i12 & 1) == 0) {
                    break;
                }
                iETQUrp += measuredHeight;
                if ((i12 & 2) != 0) {
                    iETQUrp -= B7egvu.eTQUrp(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iETQUrp);
        this.zYD7SXW6 = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.bBHqyf;
    }

    public HicDZW getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof HicDZW) {
            return (HicDZW) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iETQUrp = B7egvu.eTQUrp(this);
        if (iETQUrp == 0) {
            int childCount = getChildCount();
            iETQUrp = childCount >= 1 ? B7egvu.eTQUrp(getChildAt(childCount - 1)) : 0;
            if (iETQUrp == 0) {
                return getHeight() / 3;
            }
        }
        return (iETQUrp * 2) + topInset;
    }

    public int getPendingAction() {
        return this.fdmP9GD;
    }

    public Drawable getStatusBarForeground() {
        return this.gzG2nSGx;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        HTDmd hTDmd = this.vskcqLTQ;
        if (hTDmd != null) {
            return hTDmd.uTIfLNK0();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.vo5p9AUA;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int iETQUrp = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i12 = layoutParams.eszJ2B0a;
                if ((i12 & 1) == 0) {
                    break;
                }
                iETQUrp += measuredHeight + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                if (i11 == 0 && B7egvu.sMxPLer(childAt)) {
                    iETQUrp -= getTopInset();
                }
                if ((i12 & 2) != 0) {
                    iETQUrp -= B7egvu.eTQUrp(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iETQUrp);
        this.vo5p9AUA = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public final void ivfTYNl() {
        WeakReference weakReference = this.xnFvJEz;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.xnFvJEz = null;
    }

    public final boolean jAM6dcNA() {
        return getBackground() instanceof HicDZW;
    }

    public final boolean jdF33N() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !B7egvu.sMxPLer(childAt)) {
                return true;
            }
        }
        return false;
    }

    public boolean mK94T(boolean z10) {
        return eTQUrp(z10, !this.dNE3s);
    }

    public final void mTWLV() {
        Behavior behavior = this.c7YX1WU9;
        BaseBehavior.SavedState savedStateFIz14cTt = (behavior == null || this.vo5p9AUA == -1 || this.fdmP9GD != 0) ? null : behavior.fIz14cTt(AbsSavedState.EMPTY_STATE, this);
        this.vo5p9AUA = -1;
        this.gmzPK = -1;
        this.zYD7SXW6 = -1;
        if (savedStateFIz14cTt != null) {
            this.c7YX1WU9.aNB31q(savedStateFIz14cTt, false);
        }
    }

    public void n84TFkA9(AAnYcst aAnYcst) {
        List list = this.pz7TsV;
        if (list == null || aAnYcst == null) {
            return;
        }
        list.remove(aAnYcst);
    }

    public final boolean nyeBEo() {
        return this.gzG2nSGx != null && getTopInset() > 0;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        JQAVH.ivfTYNl(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        if (this.nhkrxQ == null) {
            this.nhkrxQ = new int[4];
        }
        int[] iArr = this.nhkrxQ;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.i2VlO;
        int i11 = g13xi.RFQ3AA8.state_liftable;
        if (!z10) {
            i11 = -i11;
        }
        iArr[0] = i11;
        iArr[1] = (z10 && this.zigsCJW) ? g13xi.RFQ3AA8.state_lifted : -g13xi.RFQ3AA8.state_lifted;
        int i12 = g13xi.RFQ3AA8.state_collapsible;
        if (!z10) {
            i12 = -i12;
        }
        iArr[2] = i12;
        iArr[3] = (z10 && this.zigsCJW) ? g13xi.RFQ3AA8.state_collapsed : -g13xi.RFQ3AA8.state_collapsed;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ivfTYNl();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        boolean z11 = true;
        if (B7egvu.sMxPLer(this) && jdF33N()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                B7egvu.akPTh9t(getChildAt(childCount), topInset);
            }
        }
        mTWLV();
        this.xINpNt2d = false;
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            if (((LayoutParams) getChildAt(i14).getLayoutParams()).zDWsfFRp() != null) {
                this.xINpNt2d = true;
                break;
            }
        }
        Drawable drawable = this.gzG2nSGx;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.dNE3s) {
            return;
        }
        if (!this.ca3iT && !q1ORKN()) {
            z11 = false;
        }
        eImdmIyv(z11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824 && B7egvu.sMxPLer(this) && jdF33N()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = znp7wap.MY3jR.eLbhX59K(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i11));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        mTWLV();
    }

    public final Integer osx7Pl0E() {
        Drawable drawable = this.gzG2nSGx;
        if (drawable instanceof HicDZW) {
            return Integer.valueOf(((HicDZW) drawable).eTQUrp());
        }
        ColorStateList colorStateListDUI84 = ojf0p.LNd998w.dUI84(drawable);
        if (colorStateListDUI84 != null) {
            return Integer.valueOf(colorStateListDUI84.getDefaultColor());
        }
        return null;
    }

    public HTDmd oyaOvpOs(HTDmd hTDmd) {
        HTDmd hTDmd2 = B7egvu.sMxPLer(this) ? hTDmd : null;
        if (!wodoxfe.LNd998w.eszJ2B0a(this.vskcqLTQ, hTDmd2)) {
            this.vskcqLTQ = hTDmd2;
            fk0tr();
            requestLayout();
        }
        return hTDmd;
    }

    public final boolean q1ORKN() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((LayoutParams) getChildAt(i10).getLayoutParams()).ivfTYNl()) {
                return true;
            }
        }
        return false;
    }

    public boolean qLLw0g() {
        return this.xINpNt2d;
    }

    public boolean rJCQt16() {
        return this.ca3iT;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void rtsRj(int i10) {
        this.njNibPNp = i10;
        if (!willNotDraw()) {
            B7egvu.zlPyDfl(this);
        }
        List list = this.pz7TsV;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                AAnYcst aAnYcst = (AAnYcst) this.pz7TsV.get(i11);
                if (aAnYcst != null) {
                    aAnYcst.onOffsetChanged(this, i10);
                }
            }
        }
    }

    public void sMxPLer() {
        this.fdmP9GD = 0;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        JQAVH.zDWsfFRp(this, f10);
    }

    public void setExpanded(boolean z10) {
        setExpanded(z10, B7egvu.yiLiUsMh(this));
    }

    public void setLiftOnScroll(boolean z10) {
        this.ca3iT = z10;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.bBHqyf = -1;
        if (view == null) {
            ivfTYNl();
        } else {
            this.xnFvJEz = new WeakReference(view);
        }
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.bBHqyf = i10;
        ivfTYNl();
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.dNE3s = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 != 1) {
            throw new IllegalArgumentException(YiyAhAFssd.PBtqiaheirkaUL);
        }
        super.setOrientation(i10);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.gzG2nSGx;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.gzG2nSGx = drawable != null ? drawable.mutate() : null;
            this.aunfN = osx7Pl0E();
            Drawable drawable3 = this.gzG2nSGx;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.gzG2nSGx.setState(getDrawableState());
                }
                kvnq9ju.MY3jR.uTIfLNK0(this.gzG2nSGx, B7egvu.mK94T(this));
                this.gzG2nSGx.setVisible(getVisibility() == 0, false);
                this.gzG2nSGx.setCallback(this);
            }
            fk0tr();
            B7egvu.zlPyDfl(this);
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        com.google.android.material.appbar.N1vNRFSd.aXYSYCVY(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.gzG2nSGx;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    public boolean uTIfLNK0() {
        return getTotalScrollRange() != 0;
    }

    public final void uYRSwDm(final HicDZW hicDZW, final ColorStateList colorStateList, final ColorStateList colorStateList2) {
        final Integer numOsx7Pl0E = rhrh7l5.MY3jR.osx7Pl0E(getContext(), g13xi.RFQ3AA8.colorSurface);
        this.ytgMq = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.AAnYcst
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.aXYSYCVY(this.eszJ2B0a, colorStateList, colorStateList2, hicDZW, numOsx7Pl0E, valueAnimator);
            }
        };
        B7egvu.ax4dV(this, hicDZW);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.gzG2nSGx;
    }

    public boolean wtGiK9b(View view) {
        View viewDUI84 = dUI84(view);
        if (viewDUI84 != null) {
            view = viewDUI84;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    public final void yxejkub(Context context, final HicDZW hicDZW) {
        hicDZW.sVizei(context);
        this.ytgMq = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.RFQ3AA8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AppBarLayout.eszJ2B0a(this.eszJ2B0a, hicDZW, valueAnimator);
            }
        };
        B7egvu.ax4dV(this, hicDZW);
    }

    public void zDWsfFRp(N1vNRFSd n1vNRFSd) {
        eLbhX59K(n1vNRFSd);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new LayoutParams((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.appBarLayoutStyle);
    }

    public void setExpanded(boolean z10, boolean z11) {
        c1pvtY(z10, z11, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBarLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = unpHX;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.vo5p9AUA = -1;
        this.gmzPK = -1;
        this.zYD7SXW6 = -1;
        this.fdmP9GD = 0;
        this.lw3QOa = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        int i12 = Build.VERSION.SDK_INT;
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            com.google.android.material.appbar.N1vNRFSd.eszJ2B0a(this);
        }
        com.google.android.material.appbar.N1vNRFSd.eLbhX59K(this, attributeSet, i10, i11);
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, VVpVRy.AppBarLayout, i10, i11, new int[0]);
        B7egvu.ax4dV(this, typedArrayRjljd6i.getDrawable(VVpVRy.AppBarLayout_android_background));
        ColorStateList colorStateListEszJ2B0a = qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, VVpVRy.AppBarLayout_liftOnScrollColor);
        this.cOkM2 = colorStateListEszJ2B0a != null;
        ColorStateList colorStateListDUI84 = ojf0p.LNd998w.dUI84(getBackground());
        if (colorStateListDUI84 != null) {
            HicDZW hicDZW = new HicDZW();
            hicDZW.oqgjooY(colorStateListDUI84);
            if (colorStateListEszJ2B0a != null) {
                uYRSwDm(hicDZW, colorStateListDUI84, colorStateListEszJ2B0a);
            } else {
                yxejkub(context2, hicDZW);
            }
        }
        this.qLTwSRg = rsd3jae.JQAVH.osx7Pl0E(context2, g13xi.RFQ3AA8.motionDurationMedium2, getResources().getInteger(GU39Hcg.app_bar_elevation_anim_duration));
        this.kEFka3 = rsd3jae.JQAVH.dUI84(context2, g13xi.RFQ3AA8.motionEasingStandardInterpolator, dkax3h0.MY3jR.eszJ2B0a);
        int i13 = VVpVRy.AppBarLayout_expanded;
        if (typedArrayRjljd6i.hasValue(i13)) {
            c1pvtY(typedArrayRjljd6i.getBoolean(i13, false), false, false);
        }
        int i14 = VVpVRy.AppBarLayout_elevation;
        if (typedArrayRjljd6i.hasValue(i14)) {
            com.google.android.material.appbar.N1vNRFSd.aXYSYCVY(this, typedArrayRjljd6i.getDimensionPixelSize(i14, 0));
        }
        if (i12 >= 26) {
            int i15 = VVpVRy.AppBarLayout_android_keyboardNavigationCluster;
            if (typedArrayRjljd6i.hasValue(i15)) {
                setKeyboardNavigationCluster(typedArrayRjljd6i.getBoolean(i15, false));
            }
            int i16 = VVpVRy.AppBarLayout_android_touchscreenBlocksFocus;
            if (typedArrayRjljd6i.hasValue(i16)) {
                setTouchscreenBlocksFocus(typedArrayRjljd6i.getBoolean(i16, false));
            }
        }
        this.lxTJQA = getResources().getDimension(g13xi.N1vNRFSd.design_appbar_elevation);
        this.ca3iT = typedArrayRjljd6i.getBoolean(VVpVRy.AppBarLayout_liftOnScroll, false);
        this.bBHqyf = typedArrayRjljd6i.getResourceId(VVpVRy.AppBarLayout_liftOnScrollTargetViewId, -1);
        setStatusBarForeground(typedArrayRjljd6i.getDrawable(VVpVRy.AppBarLayout_statusBarForeground));
        typedArrayRjljd6i.recycle();
        B7egvu.oG3PNj(this, new MY3jR());
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {
        public RFQ3AA8 aXYSYCVY;
        public Interpolator eLbhX59K;
        public int eszJ2B0a;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.eszJ2B0a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.AppBarLayout_Layout);
            this.eszJ2B0a = typedArrayObtainStyledAttributes.getInt(VVpVRy.AppBarLayout_Layout_layout_scrollFlags, 0);
            osx7Pl0E(typedArrayObtainStyledAttributes.getInt(VVpVRy.AppBarLayout_Layout_layout_scrollEffect, 0));
            int i10 = VVpVRy.AppBarLayout_Layout_layout_scrollInterpolator;
            if (typedArrayObtainStyledAttributes.hasValue(i10)) {
                this.eLbhX59K = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(i10, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public RFQ3AA8 aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public void dUI84(int i10) {
            this.eszJ2B0a = i10;
        }

        public int eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final RFQ3AA8 eszJ2B0a(int i10) {
            if (i10 != 1) {
                return null;
            }
            return new LNd998w();
        }

        public boolean ivfTYNl() {
            int i10 = this.eszJ2B0a;
            return (i10 & 1) == 1 && (i10 & 10) != 0;
        }

        public void osx7Pl0E(int i10) {
            this.aXYSYCVY = eszJ2B0a(i10);
        }

        public Interpolator zDWsfFRp() {
            return this.eLbhX59K;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.eszJ2B0a = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.eszJ2B0a = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.eszJ2B0a = 1;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.eszJ2B0a = 1;
        }
    }
}
