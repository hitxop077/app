package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.core.view.AfGFIA;
import androidx.core.view.B7egvu;
import androidx.core.view.GMtmhHQ;
import androidx.core.view.ItX6BnZf;
import androidx.core.view.O0DWnU;
import androidx.core.view.Qq2TyU2J;
import androidx.core.view.U080F;
import androidx.core.view.VI3TfJlk;
import androidx.core.view.ZKBAd;
import java.util.ArrayList;
import kotlin.jvm.internal.IntCompanionObject;
import n61oxo9k.IMpOqqn;
import n61oxo9k.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements Qq2TyU2J, GMtmhHQ {
    public int aunfN;
    public VelocityTracker bBHqyf;
    public final AfGFIA c7YX1WU9;
    public boolean cOkM2;
    public boolean ca3iT;
    public boolean dNE3s;
    public N1vNRFSd egwiL;
    public EdgeEffect fdmP9GD;
    public final Rect gmzPK;
    public int gzG2nSGx;
    public final LNd998w hPPIn;
    public boolean i2VlO;
    public float jac3rpKK;
    public final int[] kEFka3;
    public int lw3QOa;
    public SavedState lxTJQA;
    public final int[] nhkrxQ;
    public final float njNibPNp;
    public int pz7TsV;
    public int qLTwSRg;
    public int sRtu3PUY;
    public U080F tEbMphw;
    public final ZKBAd unpHX;
    public long vo5p9AUA;
    public O0DWnU vskcqLTQ;
    public EdgeEffect xINpNt2d;
    public boolean xnFvJEz;
    public int ytgMq;
    public OverScroller zYD7SXW6;
    public View zigsCJW;
    public static final float vzUOf = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final MY3jR tsE7SX = new MY3jR();
    public static final int[] rNBr2J6 = {R.attr.fillViewport};

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst {
        public static boolean eszJ2B0a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements VI3TfJlk {
        public LNd998w() {
        }

        @Override // androidx.core.view.VI3TfJlk
        public boolean aXYSYCVY(float f10) {
            if (f10 == 0.0f) {
                return false;
            }
            eLbhX59K();
            NestedScrollView.this.mTWLV((int) f10);
            return true;
        }

        @Override // androidx.core.view.VI3TfJlk
        public void eLbhX59K() {
            NestedScrollView.this.zYD7SXW6.abortAnimation();
        }

        @Override // androidx.core.view.VI3TfJlk
        public float eszJ2B0a() {
            return -NestedScrollView.this.getVerticalScrollFactorCompat();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends androidx.core.view.MY3jR {
        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            IMpOqqn.eszJ2B0a(accessibilityEvent, nestedScrollView.getScrollX());
            IMpOqqn.aXYSYCVY(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            int scrollRange;
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            lksRT6.cNOKsX(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            lksRT6.ixFdeR(true);
            if (nestedScrollView.getScrollY() > 0) {
                lksRT6.aXYSYCVY(LksRT6.MY3jR.jAM6dcNA);
                lksRT6.aXYSYCVY(LksRT6.MY3jR.wtGiK9b);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                lksRT6.aXYSYCVY(LksRT6.MY3jR.rJCQt16);
                lksRT6.aXYSYCVY(LksRT6.MY3jR.gA0EO);
            }
        }

        @Override // androidx.core.view.MY3jR
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i10 != 4096) {
                if (i10 == 8192 || i10 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.hOK23P5(0, iMax, true);
                    return true;
                }
                if (i10 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.hOK23P5(0, iMin, true);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface N1vNRFSd {
        void eszJ2B0a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 {
        public static void eszJ2B0a(View view, float f10) {
            try {
                view.setFrameContentVelocity(f10);
            } catch (LinkageError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public int njNibPNp;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.njNibPNp + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.njNibPNp);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.njNibPNp = parcel.readInt();
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    private O0DWnU getScrollFeedbackProvider() {
        if (this.vskcqLTQ == null) {
            this.vskcqLTQ = O0DWnU.eszJ2B0a(this);
        }
        return this.vskcqLTQ;
    }

    public static boolean mK94T(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && mK94T((View) parent, view2);
    }

    private static int osx7Pl0E(int i10, int i11, int i12) {
        if (i11 >= i12 || i10 < 0) {
            return 0;
        }
        return i11 + i10 > i12 ? i12 - i11 : i10;
    }

    public final void aNB31q(int i10, int i11) {
        sVizei(i10, i11, 250, false);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public final void bsO5Vo() {
        this.zYD7SXW6 = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.sRtu3PUY = viewConfiguration.getScaledTouchSlop();
        this.ytgMq = viewConfiguration.getScaledMinimumFlingVelocity();
        this.lw3QOa = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public void bzHsCEa(int i10) {
        this.unpHX.rtsRj(i10);
    }

    public final void c1pvtY(int i10, int i11) {
        this.pz7TsV = i10;
        this.qLTwSRg = i11;
        yiLiUsMh(2, 0);
    }

    public final boolean ceTXybVl(int i10, int i11, int i12) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = height + scrollY;
        boolean z10 = false;
        boolean z11 = i10 == 33;
        View viewYxejkub = yxejkub(z11, i11, i12);
        if (viewYxejkub == null) {
            viewYxejkub = this;
        }
        if (i11 < scrollY || i12 > i13) {
            d3penA(z11 ? i11 - scrollY : i12 - i13, 0, 1, true);
            z10 = true;
        }
        if (viewYxejkub != findFocus()) {
            viewYxejkub.requestFocus(i10);
        }
        return z10;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.zYD7SXW6.isFinished()) {
            return;
        }
        this.zYD7SXW6.computeScrollOffset();
        int currY = this.zYD7SXW6.getCurrY();
        int iOZ7qYn = oZ7qYn(currY - this.aunfN);
        this.aunfN = currY;
        int[] iArr = this.nhkrxQ;
        iArr[1] = 0;
        rjljd6i(0, iOZ7qYn, iArr, null, 1);
        int i10 = iOZ7qYn - this.nhkrxQ[1];
        int scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            RFQ3AA8.eszJ2B0a(this, Math.abs(this.zYD7SXW6.getCurrVelocity()));
        }
        if (i10 != 0) {
            int scrollY = getScrollY();
            jdF33N(0, i10, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i11 = i10 - scrollY2;
            int[] iArr2 = this.nhkrxQ;
            iArr2[1] = 0;
            zPJpxWz(0, scrollY2, 0, i11, this.kEFka3, 1, iArr2);
            i10 = i11 - this.nhkrxQ[1];
        }
        if (i10 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                if (i10 < 0) {
                    if (this.xINpNt2d.isFinished()) {
                        this.xINpNt2d.onAbsorb((int) this.zYD7SXW6.getCurrVelocity());
                    }
                } else if (this.fdmP9GD.isFinished()) {
                    this.fdmP9GD.onAbsorb((int) this.zYD7SXW6.getCurrVelocity());
                }
            }
            eszJ2B0a();
        }
        if (this.zYD7SXW6.isFinished()) {
            bzHsCEa(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    public final int d3penA(int i10, int i11, int i12, boolean z10) {
        return f4bPf(i10, -1, null, i11, i12, z10);
    }

    public int dUI84(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i11 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i10 - verticalFadingEdgeLength : i10;
        int i12 = rect.bottom;
        if (i12 > i11 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i11, (childAt.getBottom() + layoutParams.bottomMargin) - i10);
        }
        if (rect.top >= scrollY || i12 >= i11) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i11 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || uYRSwDm(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.unpHX.eszJ2B0a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.unpHX.aXYSYCVY(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return rjljd6i(i10, i11, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.unpHX.osx7Pl0E(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.xINpNt2d.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (AAnYcst.eszJ2B0a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (AAnYcst.eszJ2B0a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.xINpNt2d.setSize(width, height);
            if (this.xINpNt2d.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (this.fdmP9GD.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (AAnYcst.eszJ2B0a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = getPaddingLeft();
        }
        if (AAnYcst.eszJ2B0a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.fdmP9GD.setSize(width2, height2);
        if (this.fdmP9GD.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    public final boolean eImdmIyv(View view) {
        return !eTQUrp(view, 0, getHeight());
    }

    public boolean eLbhX59K(int i10) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !eTQUrp(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i10 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i10 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            d3penA(maxScrollAmount, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.gmzPK);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.gmzPK);
            d3penA(dUI84(this.gmzPK), 0, 1, true);
            viewFindNextFocus.requestFocus(i10);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && eImdmIyv(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    public final boolean eTQUrp(View view, int i10, int i11) {
        view.getDrawingRect(this.gmzPK);
        offsetDescendantRectToMyCoords(view, this.gmzPK);
        return this.gmzPK.bottom + i10 >= getScrollY() && this.gmzPK.top - i10 <= getScrollY() + i11;
    }

    public final void egsKh(boolean z10) {
        if (z10) {
            yiLiUsMh(2, 1);
        } else {
            bzHsCEa(1);
        }
        this.aunfN = getScrollY();
        postInvalidateOnAnimation();
    }

    public final void eszJ2B0a() {
        this.zYD7SXW6.abortAnimation();
        bzHsCEa(1);
    }

    public int f4bPf(int i10, int i11, MotionEvent motionEvent, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        VelocityTracker velocityTracker;
        if (i13 == 1) {
            yiLiUsMh(2, i13);
        }
        boolean z11 = false;
        if (rjljd6i(0, i10, this.nhkrxQ, this.kEFka3, i13)) {
            int i16 = i10 - this.nhkrxQ[1];
            i15 = this.kEFka3[1];
            i14 = i16;
        } else {
            i14 = i10;
            i15 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z12 = zDWsfFRp() && !z10;
        int i17 = i14;
        boolean z13 = jdF33N(0, i14, 0, scrollY, 0, scrollRange, 0, 0, true) && !rtsRj(i13);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().eLbhX59K(motionEvent.getDeviceId(), motionEvent.getSource(), i11, scrollY2);
        }
        int[] iArr = this.nhkrxQ;
        iArr[1] = 0;
        zPJpxWz(0, scrollY2, 0, i17 - scrollY2, this.kEFka3, i13, iArr);
        int i18 = i15 + this.kEFka3[1];
        int i19 = i17 - this.nhkrxQ[1];
        int i20 = scrollY + i19;
        if (i20 < 0) {
            if (z12) {
                XbU7b.oZ7qYn(this.xINpNt2d, (-i19) / getHeight(), i12 / getWidth());
                if (motionEvent != null) {
                    getScrollFeedbackProvider().aXYSYCVY(motionEvent.getDeviceId(), motionEvent.getSource(), i11, true);
                }
                if (!this.fdmP9GD.isFinished()) {
                    this.fdmP9GD.onRelease();
                }
            }
        } else if (i20 > scrollRange && z12) {
            XbU7b.oZ7qYn(this.fdmP9GD, i19 / getHeight(), 1.0f - (i12 / getWidth()));
            if (motionEvent != null) {
                getScrollFeedbackProvider().aXYSYCVY(motionEvent.getDeviceId(), motionEvent.getSource(), i11, false);
            }
            if (!this.xINpNt2d.isFinished()) {
                this.xINpNt2d.onRelease();
            }
        }
        if (this.xINpNt2d.isFinished() && this.fdmP9GD.isFinished()) {
            z11 = z13;
        } else {
            postInvalidateOnAnimation();
        }
        if (z11 && i13 == 0 && (velocityTracker = this.bBHqyf) != null) {
            velocityTracker.clear();
        }
        if (i13 == 1) {
            bzHsCEa(i13);
            this.xINpNt2d.onRelease();
            this.fdmP9GD.onRelease();
        }
        return i18;
    }

    public final void fIz14cTt(int i10, int i11, int i12) {
        sVizei(i10, i11, i12, false);
    }

    public final void fk0tr() {
        VelocityTracker velocityTracker = this.bBHqyf;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.bBHqyf = null;
        }
    }

    public boolean gA0EO(int i10) {
        boolean z10 = i10 == 130;
        int height = getHeight();
        if (z10) {
            this.gmzPK.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.gmzPK;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.gmzPK.top = getScrollY() - height;
            Rect rect2 = this.gmzPK;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.gmzPK;
        int i11 = rect3.top;
        int i12 = height + i11;
        rect3.bottom = i12;
        return ceTXybVl(i10, i11, i12);
    }

    public final boolean gOqrBax(MotionEvent motionEvent) {
        boolean z10;
        if (XbU7b.eLbhX59K(this.xINpNt2d) != 0.0f) {
            XbU7b.oZ7qYn(this.xINpNt2d, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        } else {
            z10 = false;
        }
        if (XbU7b.eLbhX59K(this.fdmP9GD) == 0.0f) {
            return z10;
        }
        XbU7b.oZ7qYn(this.fdmP9GD, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.c7YX1WU9.eszJ2B0a();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.jac3rpKK == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.jac3rpKK = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.jac3rpKK;
    }

    public void hOK23P5(int i10, int i11, boolean z10) {
        rrOpSI(i10, i11, 250, z10);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return rtsRj(0);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.unpHX.uTIfLNK0();
    }

    public final boolean ivfTYNl() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    public final float jAM6dcNA(int i10) {
        double dLog = Math.log((Math.abs(i10) * 0.35f) / (this.njNibPNp * 0.015f));
        float f10 = vzUOf;
        return (float) (((double) (this.njNibPNp * 0.015f)) * Math.exp((((double) f10) / (((double) f10) - 1.0d)) * dLog));
    }

    public boolean jdF33N(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10) {
        boolean z11;
        boolean z12;
        int i18;
        int overScrollMode = getOverScrollMode();
        boolean z13 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z14 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z15 = overScrollMode == 0 || (overScrollMode == 1 && z13);
        boolean z16 = overScrollMode == 0 || (overScrollMode == 1 && z14);
        int i19 = i12 + i10;
        int i20 = !z15 ? 0 : i16;
        int i21 = i13 + i11;
        int i22 = !z16 ? 0 : i17;
        int i23 = -i20;
        int i24 = i20 + i14;
        int i25 = -i22;
        int i26 = i22 + i15;
        if (i19 > i24) {
            i19 = i24;
            z11 = true;
        } else if (i19 < i23) {
            z11 = true;
            i19 = i23;
        } else {
            z11 = false;
        }
        if (i21 > i26) {
            i21 = i26;
            z12 = true;
        } else if (i21 < i25) {
            z12 = true;
            i21 = i25;
        } else {
            z12 = false;
        }
        if (!z12 || rtsRj(1)) {
            i18 = i19;
        } else {
            int i27 = i19;
            this.zYD7SXW6.springBack(i27, i21, 0, 0, 0, getScrollRange());
            i18 = i27;
        }
        onOverScrolled(i18, i21, z11, z12);
        return z11 || z12;
    }

    public final void m7KrVcu(int i10, int i11) {
        rrOpSI(i10, i11, 250, false);
    }

    public void mTWLV(int i10) {
        if (getChildCount() > 0) {
            this.zYD7SXW6.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE, 0, 0);
            egsKh(true);
            if (Build.VERSION.SDK_INT >= 35) {
                RFQ3AA8.eszJ2B0a(this, Math.abs(this.zYD7SXW6.getCurrVelocity()));
            }
        }
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i10, int i11) {
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final void myMyVU(View view) {
        view.getDrawingRect(this.gmzPK);
        offsetDescendantRectToMyCoords(view, this.gmzPK);
        int iDUI84 = dUI84(this.gmzPK);
        if (iDUI84 != 0) {
            scrollBy(0, iDUI84);
        }
    }

    public final void n84TFkA9() {
        VelocityTracker velocityTracker = this.bBHqyf;
        if (velocityTracker == null) {
            this.bBHqyf = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    public final void nyeBEo(int i10, int i11, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.unpHX.ivfTYNl(0, scrollY2, 0, i10 - scrollY2, null, i11, iArr);
    }

    public int oZ7qYn(int i10) {
        int height = getHeight();
        if (i10 > 0 && XbU7b.eLbhX59K(this.xINpNt2d) != 0.0f) {
            int iRound = Math.round(((-height) / 4.0f) * XbU7b.oZ7qYn(this.xINpNt2d, ((-i10) * 4.0f) / height, 0.5f));
            if (iRound != i10) {
                this.xINpNt2d.finish();
            }
            return i10 - iRound;
        }
        if (i10 >= 0 || XbU7b.eLbhX59K(this.fdmP9GD) == 0.0f) {
            return i10;
        }
        float f10 = height;
        int iRound2 = Math.round((f10 / 4.0f) * XbU7b.oZ7qYn(this.fdmP9GD, (i10 * 4.0f) / f10, 0.5f));
        if (iRound2 != i10) {
            this.fdmP9GD.finish();
        }
        return i10 - iRound2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i2VlO = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i10;
        int width;
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.ca3iT) {
            if (ItX6BnZf.osx7Pl0E(motionEvent, 2)) {
                axisValue = motionEvent.getAxisValue(9);
                i10 = 9;
                width = (int) motionEvent.getX();
            } else if (ItX6BnZf.osx7Pl0E(motionEvent, 4194304)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i10 = 26;
                axisValue = axisValue2;
            } else {
                i10 = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != 0.0f) {
                f4bPf(-((int) (axisValue * getVerticalScrollFactorCompat())), i10, motionEvent, width, 1, ItX6BnZf.osx7Pl0E(motionEvent, 8194));
                if (i10 == 0) {
                    return true;
                }
                this.tEbMphw.dUI84(motionEvent, i10);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 2 && this.ca3iT) {
            return true;
        }
        int i10 = action & 255;
        if (i10 == 0) {
            int y10 = (int) motionEvent.getY();
            if (oyaOvpOs((int) motionEvent.getX(), y10)) {
                this.pz7TsV = y10;
                this.qLTwSRg = motionEvent.getPointerId(0);
                n84TFkA9();
                this.bBHqyf.addMovement(motionEvent);
                this.zYD7SXW6.computeScrollOffset();
                if (!gOqrBax(motionEvent) && this.zYD7SXW6.isFinished()) {
                    z10 = false;
                }
                this.ca3iT = z10;
                yiLiUsMh(2, 0);
            } else {
                if (!gOqrBax(motionEvent) && this.zYD7SXW6.isFinished()) {
                    z10 = false;
                }
                this.ca3iT = z10;
                fk0tr();
            }
        } else if (i10 == 1) {
            this.ca3iT = false;
            this.qLTwSRg = -1;
            fk0tr();
            if (this.zYD7SXW6.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            bzHsCEa(0);
        } else if (i10 == 2) {
            int i11 = this.qLTwSRg;
            if (i11 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i11)) != -1) {
                int y11 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y11 - this.pz7TsV) > this.sRtu3PUY && (2 & getNestedScrollAxes()) == 0) {
                    this.ca3iT = true;
                    this.pz7TsV = y11;
                    sMxPLer();
                    this.bBHqyf.addMovement(motionEvent);
                    this.gzG2nSGx = 0;
                    ViewParent parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
        } else if (i10 == 3) {
            this.ca3iT = false;
            this.qLTwSRg = -1;
            fk0tr();
            if (this.zYD7SXW6.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            bzHsCEa(0);
        } else if (i10 == 6) {
            wtGiK9b(motionEvent);
        }
        return this.ca3iT;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int measuredHeight = 0;
        this.dNE3s = false;
        View view = this.zigsCJW;
        if (view != null && mK94T(view, this)) {
            myMyVU(this.zigsCJW);
        }
        this.zigsCJW = null;
        if (!this.i2VlO) {
            if (this.lxTJQA != null) {
                scrollTo(getScrollX(), this.lxTJQA.njNibPNp);
                this.lxTJQA = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iOsx7Pl0E = osx7Pl0E(scrollY, paddingTop, measuredHeight);
            if (iOsx7Pl0E != scrollY) {
                scrollTo(getScrollX(), iOsx7Pl0E);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.i2VlO = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.xnFvJEz && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(0.0f, f11, true);
        mTWLV((int) f11);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        rjljd6i(i10, i11, iArr, null, i12);
    }

    @Override // androidx.core.view.Qq2TyU2J
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        nyeBEo(i13, i14, iArr);
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        this.c7YX1WU9.eLbhX59K(view, view2, i10, i11);
        yiLiUsMh(2, i11);
    }

    @Override // android.view.View
    public void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        super.scrollTo(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (i10 == 2) {
            i10 = 130;
        } else if (i10 == 1) {
            i10 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i10) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i10);
        if (viewFindNextFocus == null || eImdmIyv(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i10, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.lxTJQA = savedState;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.njNibPNp = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
        N1vNRFSd n1vNRFSd = this.egwiL;
        if (n1vNRFSd != null) {
            n1vNRFSd.eszJ2B0a(this, i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !eTQUrp(viewFindFocus, 0, i13)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.gmzPK);
        offsetDescendantRectToMyCoords(viewFindFocus, this.gmzPK);
        qLLw0g(dUI84(this.gmzPK));
    }

    @Override // androidx.core.view.EY5bX
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        return (i10 & 2) != 0;
    }

    @Override // androidx.core.view.EY5bX
    public void onStopNestedScroll(View view, int i10) {
        this.c7YX1WU9.ivfTYNl(view, i10);
        bzHsCEa(i10);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        NestedScrollView nestedScrollView;
        ViewParent parent;
        sMxPLer();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.gzG2nSGx = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.gzG2nSGx);
        if (actionMasked == 0) {
            nestedScrollView = this;
            if (getChildCount() == 0) {
                return false;
            }
            if (nestedScrollView.ca3iT && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!nestedScrollView.zYD7SXW6.isFinished()) {
                eszJ2B0a();
            }
            c1pvtY((int) motionEvent.getY(), motionEvent.getPointerId(0));
        } else if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.qLTwSRg);
                if (iFindPointerIndex != -1) {
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    int i10 = this.pz7TsV - y10;
                    int iZ3luKc = i10 - z3luKc(i10, motionEvent.getX(iFindPointerIndex));
                    if (!this.ca3iT && Math.abs(iZ3luKc) > this.sRtu3PUY) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.ca3iT = true;
                        iZ3luKc = iZ3luKc > 0 ? iZ3luKc - this.sRtu3PUY : iZ3luKc + this.sRtu3PUY;
                    }
                    int i11 = iZ3luKc;
                    if (this.ca3iT) {
                        nestedScrollView = this;
                        int iF4bPf = nestedScrollView.f4bPf(i11, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        nestedScrollView.pz7TsV = y10 - iF4bPf;
                        nestedScrollView.gzG2nSGx += iF4bPf;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.ca3iT && getChildCount() > 0 && this.zYD7SXW6.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                uTIfLNK0();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.pz7TsV = (int) motionEvent.getY(actionIndex);
                this.qLTwSRg = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                wtGiK9b(motionEvent);
                this.pz7TsV = (int) motionEvent.getY(motionEvent.findPointerIndex(this.qLTwSRg));
            }
            nestedScrollView = this;
        } else {
            nestedScrollView = this;
            VelocityTracker velocityTracker = nestedScrollView.bBHqyf;
            velocityTracker.computeCurrentVelocity(1000, nestedScrollView.lw3QOa);
            int yVelocity = (int) velocityTracker.getYVelocity(nestedScrollView.qLTwSRg);
            if (Math.abs(yVelocity) >= nestedScrollView.ytgMq) {
                if (!q1ORKN(yVelocity)) {
                    int i12 = -yVelocity;
                    float f10 = i12;
                    if (!dispatchNestedPreFling(0.0f, f10)) {
                        dispatchNestedFling(0.0f, f10, true);
                        mTWLV(i12);
                    }
                }
            } else if (nestedScrollView.zYD7SXW6.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            uTIfLNK0();
        }
        VelocityTracker velocityTracker2 = nestedScrollView.bBHqyf;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final boolean oyaOvpOs(int i10, int i11) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i11 >= childAt.getTop() - scrollY && i11 < childAt.getBottom() - scrollY && i10 >= childAt.getLeft() && i10 < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    public final boolean q1ORKN(int i10) {
        if (XbU7b.eLbhX59K(this.xINpNt2d) != 0.0f) {
            if (ydGaB1bU(this.xINpNt2d, i10)) {
                this.xINpNt2d.onAbsorb(i10);
                return true;
            }
            mTWLV(-i10);
            return true;
        }
        if (XbU7b.eLbhX59K(this.fdmP9GD) == 0.0f) {
            return false;
        }
        int i11 = -i10;
        if (ydGaB1bU(this.fdmP9GD, i11)) {
            this.fdmP9GD.onAbsorb(i11);
            return true;
        }
        mTWLV(i11);
        return true;
    }

    public final void qLLw0g(int i10) {
        if (i10 != 0) {
            if (this.cOkM2) {
                aNB31q(0, i10);
            } else {
                scrollBy(0, i10);
            }
        }
    }

    public boolean rJCQt16(int i10) {
        int childCount;
        boolean z10 = i10 == 130;
        int height = getHeight();
        Rect rect = this.gmzPK;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.gmzPK.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.gmzPK;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.gmzPK;
        return ceTXybVl(i10, rect3.top, rect3.bottom);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.dNE3s) {
            this.zigsCJW = view2;
        } else {
            myMyVU(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return sgXstV(rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (z10) {
            fk0tr();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.dNE3s = true;
        super.requestLayout();
    }

    public boolean rjljd6i(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return this.unpHX.zDWsfFRp(i10, i11, iArr, iArr2, i12);
    }

    public void rrOpSI(int i10, int i11, int i12, boolean z10) {
        sVizei(i10 - getScrollX(), i11 - getScrollY(), i12, z10);
    }

    public boolean rtsRj(int i10) {
        return this.unpHX.q1ORKN(i10);
    }

    public final void sMxPLer() {
        if (this.bBHqyf == null) {
            this.bBHqyf = VelocityTracker.obtain();
        }
    }

    public final void sVizei(int i10, int i11, int i12, boolean z10) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.vo5p9AUA > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.zYD7SXW6.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i11 + scrollY, Math.max(0, height - height2))) - scrollY, i12);
            egsKh(z10);
        } else {
            if (!this.zYD7SXW6.isFinished()) {
                eszJ2B0a();
            }
            scrollBy(i10, i11);
        }
        this.vo5p9AUA = AnimationUtils.currentAnimationTimeMillis();
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iOsx7Pl0E = osx7Pl0E(i10, width, width2);
            int iOsx7Pl0E2 = osx7Pl0E(i11, height, height2);
            if (iOsx7Pl0E == getScrollX() && iOsx7Pl0E2 == getScrollY()) {
                return;
            }
            super.scrollTo(iOsx7Pl0E, iOsx7Pl0E2);
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.xnFvJEz) {
            this.xnFvJEz = z10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.unpHX.uYRSwDm(z10);
    }

    public void setOnScrollChangeListener(N1vNRFSd n1vNRFSd) {
        this.egwiL = n1vNRFSd;
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.cOkM2 = z10;
    }

    public final boolean sgXstV(Rect rect, boolean z10) {
        int iDUI84 = dUI84(rect);
        boolean z11 = iDUI84 != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, iDUI84);
                return z11;
            }
            aNB31q(0, iDUI84);
        }
        return z11;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return yiLiUsMh(i10, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        bzHsCEa(0);
    }

    public final void uTIfLNK0() {
        this.qLTwSRg = -1;
        this.ca3iT = false;
        fk0tr();
        bzHsCEa(0);
        this.xINpNt2d.onRelease();
        this.fdmP9GD.onRelease();
    }

    public boolean uYRSwDm(KeyEvent keyEvent) {
        this.gmzPK.setEmpty();
        if (!ivfTYNl()) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? rJCQt16(33) : eLbhX59K(33);
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? rJCQt16(130) : eLbhX59K(130);
            }
            if (keyCode == 62) {
                gA0EO(keyEvent.isShiftPressed() ? 33 : 130);
                return false;
            }
            if (keyCode == 92) {
                return rJCQt16(33);
            }
            if (keyCode == 93) {
                return rJCQt16(130);
            }
            if (keyCode == 122) {
                gA0EO(33);
                return false;
            }
            if (keyCode == 123) {
                gA0EO(130);
                return false;
            }
        }
        return false;
    }

    public final void wtGiK9b(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.qLTwSRg) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.pz7TsV = (int) motionEvent.getY(i10);
            this.qLTwSRg = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.bBHqyf;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean ydGaB1bU(EdgeEffect edgeEffect, int i10) {
        if (i10 > 0) {
            return true;
        }
        return jAM6dcNA(-i10) < XbU7b.eLbhX59K(edgeEffect) * ((float) getHeight());
    }

    public boolean yiLiUsMh(int i10, int i11) {
        return this.unpHX.rJCQt16(i10, i11);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    public final View yxejkub(boolean z10, int i10, int i11) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z11 = false;
        for (int i12 = 0; i12 < size; i12++) {
            View view2 = focusables.get(i12);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z12 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z11 = z12;
                } else {
                    boolean z13 = (z10 && top < view.getTop()) || (!z10 && bottom > view.getBottom());
                    if (z11) {
                        if (z12 && z13) {
                            view = view2;
                        }
                    } else if (z12) {
                        view = view2;
                        z11 = true;
                    } else if (z13) {
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    public final int z3luKc(int i10, float f10) {
        float fOZ7qYn;
        int iRound;
        float width = f10 / getWidth();
        float height = i10 / getHeight();
        float f11 = 0.0f;
        if (XbU7b.eLbhX59K(this.xINpNt2d) == 0.0f) {
            if (XbU7b.eLbhX59K(this.fdmP9GD) != 0.0f) {
                fOZ7qYn = XbU7b.oZ7qYn(this.fdmP9GD, height, 1.0f - width);
                if (XbU7b.eLbhX59K(this.fdmP9GD) == 0.0f) {
                    this.fdmP9GD.onRelease();
                }
            }
            iRound = Math.round(f11 * getHeight());
            if (iRound != 0) {
                invalidate();
            }
            return iRound;
        }
        fOZ7qYn = -XbU7b.oZ7qYn(this.xINpNt2d, -height, width);
        if (XbU7b.eLbhX59K(this.xINpNt2d) == 0.0f) {
            this.xINpNt2d.onRelease();
        }
        f11 = fOZ7qYn;
        iRound = Math.round(f11 * getHeight());
        if (iRound != 0) {
            invalidate();
        }
        return iRound;
    }

    public final boolean zDWsfFRp() {
        int overScrollMode = getOverScrollMode();
        return overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0);
    }

    public void zPJpxWz(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        this.unpHX.ivfTYNl(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, qojn7z.MY3jR.nestedScrollViewStyle);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        onNestedPreScroll(view, i10, i11, iArr, 0);
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        nyeBEo(i13, i14, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return onStartNestedScroll(view, view2, i10, 0);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.gmzPK = new Rect();
        this.dNE3s = true;
        this.i2VlO = false;
        this.zigsCJW = null;
        this.ca3iT = false;
        this.cOkM2 = true;
        this.qLTwSRg = -1;
        this.kEFka3 = new int[2];
        this.nhkrxQ = new int[2];
        LNd998w lNd998w = new LNd998w();
        this.hPPIn = lNd998w;
        this.tEbMphw = new U080F(getContext(), lNd998w);
        this.xINpNt2d = XbU7b.eszJ2B0a(context, attributeSet);
        this.fdmP9GD = XbU7b.eszJ2B0a(context, attributeSet);
        this.njNibPNp = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        bsO5Vo();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, rNBr2J6, i10, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.c7YX1WU9 = new AfGFIA(this);
        this.unpHX = new ZKBAd(this);
        setNestedScrollingEnabled(true);
        B7egvu.iQPti(this, tsE7SX);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        nyeBEo(i13, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        onNestedScrollAccepted(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        if (getChildCount() <= 0) {
            super.addView(view, i10);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
