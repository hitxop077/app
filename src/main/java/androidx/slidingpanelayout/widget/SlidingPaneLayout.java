package androidx.slidingpanelayout.widget;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.customview.view.AbsSavedState;
import androidx.transition.ChangeBounds;
import androidx.window.layout.XbU7b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import n61oxo9k.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class SlidingPaneLayout extends ViewGroup {
    public static boolean lxTJQA;
    public androidx.slidingpanelayout.widget.MY3jR aunfN;
    public float bBHqyf;
    public final l3ox0gl.RFQ3AA8 cOkM2;
    public float ca3iT;
    public int dNE3s;
    public View fdmP9GD;
    public Drawable gmzPK;
    public androidx.slidingpanelayout.widget.MY3jR.InterfaceC0714MY3jR gzG2nSGx;
    public boolean i2VlO;
    public int kEFka3;
    public final Rect lw3QOa;
    public androidx.window.layout.RFQ3AA8 nhkrxQ;
    public int njNibPNp;
    public float pz7TsV;
    public final ArrayList qLTwSRg;
    public boolean sRtu3PUY;
    public int vo5p9AUA;
    public float vskcqLTQ;
    public boolean xINpNt2d;
    public final List xnFvJEz;
    public boolean ytgMq;
    public Drawable zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends androidx.core.view.MY3jR {
        public final Rect eszJ2B0a = new Rect();

        public AAnYcst() {
        }

        private void eLbhX59K(LksRT6 lksRT6, LksRT6 lksRT7) {
            Rect rect = this.eszJ2B0a;
            lksRT7.uYRSwDm(rect);
            lksRT6.ax4dV(rect);
            lksRT6.iQJlO(lksRT7.oFBLnx7());
            lksRT6.tV9jQB5(lksRT7.fk0tr());
            lksRT6.cNOKsX(lksRT7.rtsRj());
            lksRT6.pv6OM(lksRT7.c1pvtY());
            lksRT6.gGesuy64(lksRT7.gOqrBax());
            lksRT6.u4hrVG5i(lksRT7.hOK23P5());
            lksRT6.r5PETn(lksRT7.jNLC3lHE());
            lksRT6.pfHToxF(lksRT7.kOOHmYh());
            lksRT6.iQPti(lksRT7.sVizei());
            lksRT6.yeAakhkZ(lksRT7.pXVfQS());
            lksRT6.pwNLHN6(lksRT7.oqgjooY());
            lksRT6.eszJ2B0a(lksRT7.qLLw0g());
            lksRT6.xAepMXB(lksRT7.jdF33N());
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.slidingpanelayout.widget.SlidingPaneLayout");
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            LksRT6 lksRT6Cn2fu = LksRT6.cn2fu(lksRT6);
            super.onInitializeAccessibilityNodeInfo(view, lksRT6Cn2fu);
            eLbhX59K(lksRT6, lksRT6Cn2fu);
            lksRT6Cn2fu.e13FQ6();
            lksRT6.cNOKsX("androidx.slidingpanelayout.widget.SlidingPaneLayout");
            lksRT6.wzitIAJ8(view);
            Object objFk0tr = B7egvu.fk0tr(view);
            if (objFk0tr instanceof View) {
                lksRT6.hFmLjv((View) objFk0tr);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i10);
                if (!zDWsfFRp(childAt) && childAt.getVisibility() == 0) {
                    B7egvu.aB0u11(childAt, 1);
                    lksRT6.eLbhX59K(childAt);
                }
            }
        }

        @Override // androidx.core.view.MY3jR
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (zDWsfFRp(view)) {
                return false;
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        public boolean zDWsfFRp(View view) {
            return SlidingPaneLayout.this.zPJpxWz(view);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements androidx.slidingpanelayout.widget.MY3jR.InterfaceC0714MY3jR {
        public MY3jR() {
        }

        @Override // androidx.slidingpanelayout.widget.MY3jR.InterfaceC0714MY3jR
        public void eszJ2B0a(androidx.window.layout.RFQ3AA8 rfq3aa8) {
            SlidingPaneLayout.this.nhkrxQ = rfq3aa8;
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.nZaGFW(300L);
            changeBounds.oG3PNj(t3ijkgqf.MY3jR.eszJ2B0a(0.2f, 0.0f, 0.0f, 1.0f));
            androidx.transition.RFQ3AA8.aXYSYCVY(SlidingPaneLayout.this, changeBounds);
            SlidingPaneLayout.this.requestLayout();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends FrameLayout {
        public N1vNRFSd(View view) {
            super(view.getContext());
            addView(view);
        }

        @Override // android.view.View
        public boolean onGenericMotionEvent(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 {
        public RFQ3AA8() {
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int aXYSYCVY(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int eszJ2B0a(View view, int i10, int i11) {
            LayoutParams layoutParams = (LayoutParams) SlidingPaneLayout.this.fdmP9GD.getLayoutParams();
            if (SlidingPaneLayout.this.qLLw0g()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + SlidingPaneLayout.this.fdmP9GD.getWidth());
                return Math.max(Math.min(i10, width), width - SlidingPaneLayout.this.dNE3s);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            return Math.min(Math.max(i10, paddingLeft), SlidingPaneLayout.this.dNE3s + paddingLeft);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void oZ7qYn(int i10, int i11) {
            if (uYRSwDm()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.cOkM2.eLbhX59K(slidingPaneLayout.fdmP9GD, i11);
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void osx7Pl0E(int i10, int i11) {
            if (uYRSwDm()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.cOkM2.eLbhX59K(slidingPaneLayout.fdmP9GD, i11);
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void q1ORKN(View view, float f10, float f11) {
            int paddingLeft;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (SlidingPaneLayout.this.qLLw0g()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (f10 < 0.0f || (f10 == 0.0f && SlidingPaneLayout.this.vskcqLTQ > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.dNE3s;
                }
                paddingLeft = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.fdmP9GD.getWidth();
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                if (f10 > 0.0f || (f10 == 0.0f && SlidingPaneLayout.this.vskcqLTQ > 0.5f)) {
                    paddingLeft += SlidingPaneLayout.this.dNE3s;
                }
            }
            SlidingPaneLayout.this.cOkM2.fIz14cTt(paddingLeft, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void qLLw0g(View view, int i10, int i11, int i12, int i13) {
            SlidingPaneLayout.this.yxejkub(i10);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void rjljd6i(View view, int i10) {
            SlidingPaneLayout.this.rtsRj();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public boolean uTIfLNK0(View view, int i10) {
            if (uYRSwDm()) {
                return ((LayoutParams) view.getLayoutParams()).aXYSYCVY;
            }
            return false;
        }

        public final boolean uYRSwDm() {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.i2VlO || slidingPaneLayout.getLockMode() == 3) {
                return false;
            }
            if (SlidingPaneLayout.this.q1ORKN() && SlidingPaneLayout.this.getLockMode() == 1) {
                return false;
            }
            return SlidingPaneLayout.this.q1ORKN() || SlidingPaneLayout.this.getLockMode() != 2;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int zDWsfFRp(View view) {
            return SlidingPaneLayout.this.dNE3s;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void zPJpxWz(int i10) {
            if (SlidingPaneLayout.this.cOkM2.nyeBEo() == 0) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                if (slidingPaneLayout.vskcqLTQ != 1.0f) {
                    slidingPaneLayout.ivfTYNl(slidingPaneLayout.fdmP9GD);
                    SlidingPaneLayout.this.sRtu3PUY = true;
                } else {
                    slidingPaneLayout.bsO5Vo(slidingPaneLayout.fdmP9GD);
                    SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                    slidingPaneLayout2.zDWsfFRp(slidingPaneLayout2.fdmP9GD);
                    SlidingPaneLayout.this.sRtu3PUY = false;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public boolean njNibPNp;
        public int vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.njNibPNp ? 1 : 0);
            parcel.writeInt(this.vo5p9AUA);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.njNibPNp = parcel.readInt() != 0;
            this.vo5p9AUA = parcel.readInt();
        }
    }

    static {
        lxTJQA = Build.VERSION.SDK_INT >= 29;
    }

    public SlidingPaneLayout(Context context) {
        this(context, null);
    }

    public static Activity dUI84(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private xg1i86h.N1vNRFSd getSystemGestureInsets() {
        HTDmd hTDmdZ3luKc;
        if (!lxTJQA || (hTDmdZ3luKc = B7egvu.z3luKc(this)) == null) {
            return null;
        }
        return hTDmdZ3luKc.rjljd6i();
    }

    public static Rect oZ7qYn(androidx.window.layout.RFQ3AA8 rfq3aa8, View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i10 = iArr[0];
        Rect rect = new Rect(i10, iArr[1], view.getWidth() + i10, iArr[1] + view.getWidth());
        Rect rect2 = new Rect(rfq3aa8.getBounds());
        boolean zIntersect = rect2.intersect(rect);
        if ((rect2.width() == 0 && rect2.height() == 0) || !zIntersect) {
            return null;
        }
        rect2.offset(-iArr[0], -iArr[1]);
        return rect2;
    }

    public static int rjljd6i(View view) {
        return view instanceof N1vNRFSd ? B7egvu.nyeBEo(((N1vNRFSd) view).getChildAt(0)) : B7egvu.nyeBEo(view);
    }

    public static boolean sMxPLer(View view) {
        return view.isOpaque();
    }

    private void setFoldingFeatureObserver(androidx.slidingpanelayout.widget.MY3jR mY3jR) {
        this.aunfN = mY3jR;
        mY3jR.osx7Pl0E(this.gzG2nSGx);
    }

    public static int uYRSwDm(View view, int i10, int i11) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        return (((ViewGroup.MarginLayoutParams) layoutParams).width != 0 || layoutParams.eszJ2B0a <= 0.0f) ? View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824) : ViewGroup.getChildMeasureSpec(i10, i11, ((ViewGroup.MarginLayoutParams) layoutParams).height);
    }

    public boolean aXYSYCVY() {
        return eLbhX59K(0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 1) {
            super.addView(new N1vNRFSd(view), i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    public void bsO5Vo(View view) {
        int left;
        int right;
        int top;
        int bottom;
        View childAt;
        View view2 = view;
        boolean zQLLw0g = qLLw0g();
        int width = zQLLw0g ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = zQLLw0g ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !sMxPLer(view2)) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = view2.getLeft();
            right = view2.getRight();
            top = view2.getTop();
            bottom = view2.getBottom();
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount && (childAt = getChildAt(i10)) != view2) {
            if (childAt.getVisibility() != 8) {
                childAt.setVisibility((Math.max(zQLLw0g ? paddingLeft : width, childAt.getLeft()) < left || Math.max(paddingTop, childAt.getTop()) < top || Math.min(zQLLw0g ? width : paddingLeft, childAt.getRight()) > right || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4);
            }
            i10++;
            view2 = view;
            zQLLw0g = zQLLw0g;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.cOkM2.uYRSwDm(true)) {
            if (this.xINpNt2d) {
                B7egvu.zlPyDfl(this);
            } else {
                this.cOkM2.eszJ2B0a();
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i10;
        int right;
        super.draw(canvas);
        Drawable drawable = qLLw0g() ? this.zYD7SXW6 : this.gmzPK;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (qLLw0g()) {
            right = childAt.getRight();
            i10 = intrinsicWidth + right;
        } else {
            int left = childAt.getLeft();
            int i11 = left - intrinsicWidth;
            i10 = left;
            right = i11;
        }
        drawable.setBounds(right, top, i10, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        if (qLLw0g() ^ q1ORKN()) {
            this.cOkM2.ydGaB1bU(1);
            xg1i86h.N1vNRFSd systemGestureInsets = getSystemGestureInsets();
            if (systemGestureInsets != null) {
                l3ox0gl.RFQ3AA8 rfq3aa8 = this.cOkM2;
                rfq3aa8.sgXstV(Math.max(rfq3aa8.c1pvtY(), systemGestureInsets.eszJ2B0a));
            }
        } else {
            this.cOkM2.ydGaB1bU(2);
            xg1i86h.N1vNRFSd systemGestureInsets2 = getSystemGestureInsets();
            if (systemGestureInsets2 != null) {
                l3ox0gl.RFQ3AA8 rfq3aa9 = this.cOkM2;
                rfq3aa9.sgXstV(Math.max(rfq3aa9.c1pvtY(), systemGestureInsets2.eLbhX59K));
            }
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.xINpNt2d && !layoutParams.aXYSYCVY && this.fdmP9GD != null) {
            canvas.getClipBounds(this.lw3QOa);
            if (qLLw0g()) {
                Rect rect = this.lw3QOa;
                rect.left = Math.max(rect.left, this.fdmP9GD.getRight());
            } else {
                Rect rect2 = this.lw3QOa;
                rect2.right = Math.min(rect2.right, this.fdmP9GD.getLeft());
            }
            canvas.clipRect(this.lw3QOa);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    public final boolean eLbhX59K(int i10) {
        if (!this.xINpNt2d) {
            this.sRtu3PUY = false;
        }
        if (!this.ytgMq && !oyaOvpOs(1.0f, i10)) {
            return false;
        }
        this.sRtu3PUY = false;
        return true;
    }

    public void eszJ2B0a(LNd998w lNd998w) {
        this.xnFvJEz.add(lNd998w);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Deprecated
    public int getCoveredFadeColor() {
        return this.vo5p9AUA;
    }

    public final int getLockMode() {
        return this.kEFka3;
    }

    public int getParallaxDistance() {
        return this.zigsCJW;
    }

    @Deprecated
    public int getSliderFadeColor() {
        return this.njNibPNp;
    }

    public void ivfTYNl(View view) {
        Iterator it2 = this.xnFvJEz.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
        sendAccessibilityEvent(32);
    }

    public final void jAM6dcNA(float f10) {
        boolean zQLLw0g = qLLw0g();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt != this.fdmP9GD) {
                float f11 = 1.0f - this.pz7TsV;
                int i11 = this.zigsCJW;
                this.pz7TsV = f10;
                int i12 = ((int) (f11 * i11)) - ((int) ((1.0f - f10) * i11));
                if (zQLLw0g) {
                    i12 = -i12;
                }
                childAt.offsetLeftAndRight(i12);
            }
        }
    }

    public boolean mTWLV() {
        return rJCQt16(0);
    }

    public final ArrayList n84TFkA9() {
        Rect rectOZ7qYn;
        androidx.window.layout.RFQ3AA8 rfq3aa8 = this.nhkrxQ;
        if (rfq3aa8 == null || !rfq3aa8.aXYSYCVY() || this.nhkrxQ.getBounds().left == 0 || this.nhkrxQ.getBounds().top != 0 || (rectOZ7qYn = oZ7qYn(this.nhkrxQ, this)) == null) {
            return null;
        }
        Rect rect = new Rect(getPaddingLeft(), getPaddingTop(), Math.max(getPaddingLeft(), rectOZ7qYn.left), getHeight() - getPaddingBottom());
        int width = getWidth() - getPaddingRight();
        return new ArrayList(Arrays.asList(rect, new Rect(Math.min(width, rectOZ7qYn.right), getPaddingTop(), width, getHeight() - getPaddingBottom())));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Activity activityDUI84;
        super.onAttachedToWindow();
        this.ytgMq = true;
        if (this.aunfN == null || (activityDUI84 = dUI84(getContext())) == null) {
            return;
        }
        this.aunfN.ivfTYNl(activityDUI84);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.ytgMq = true;
        androidx.slidingpanelayout.widget.MY3jR mY3jR = this.aunfN;
        if (mY3jR != null) {
            mY3jR.dUI84();
        }
        if (this.qLTwSRg.size() <= 0) {
            this.qLTwSRg.clear();
        } else {
            android.support.v4.media.MY3jR.eszJ2B0a(this.qLTwSRg.get(0));
            throw null;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.xINpNt2d && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.sRtu3PUY = this.cOkM2.fk0tr(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.xINpNt2d || (this.i2VlO && actionMasked != 0)) {
            this.cOkM2.aXYSYCVY();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            this.cOkM2.aXYSYCVY();
            return false;
        }
        if (actionMasked == 0) {
            this.i2VlO = false;
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.ca3iT = x10;
            this.bBHqyf = y10;
            if (this.cOkM2.fk0tr(this.fdmP9GD, (int) x10, (int) y10) && zPJpxWz(this.fdmP9GD)) {
                z10 = true;
            }
            return !this.cOkM2.sVizei(motionEvent) || z10;
        }
        if (actionMasked == 2) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            float fAbs = Math.abs(x11 - this.ca3iT);
            float fAbs2 = Math.abs(y11 - this.bBHqyf);
            if (fAbs > this.cOkM2.eTQUrp() && fAbs2 > fAbs) {
                this.cOkM2.aXYSYCVY();
                this.i2VlO = true;
                return false;
            }
        }
        z10 = false;
        if (this.cOkM2.sVizei(motionEvent)) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        androidx.window.layout.RFQ3AA8 rfq3aa8;
        int iWidth;
        boolean zQLLw0g = qLLw0g();
        int i18 = i12 - i10;
        int paddingRight = zQLLw0g ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = zQLLw0g ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.ytgMq) {
            this.vskcqLTQ = (this.xINpNt2d && this.sRtu3PUY) ? 0.0f : 1.0f;
        }
        int i19 = paddingRight;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.aXYSYCVY) {
                    int i21 = i18 - paddingLeft;
                    int iMin = (Math.min(paddingRight, i21) - i19) - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    this.dNE3s = iMin;
                    int i22 = zQLLw0g ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    layoutParams.eLbhX59K = ((i19 + i22) + iMin) + (measuredWidth / 2) > i21;
                    int i23 = (int) (iMin * this.vskcqLTQ);
                    i19 += i22 + i23;
                    this.vskcqLTQ = i23 / iMin;
                } else {
                    if (!this.xINpNt2d || (i14 = this.zigsCJW) == 0) {
                        i19 = paddingRight;
                    } else {
                        i15 = (int) ((1.0f - this.vskcqLTQ) * i14);
                        i19 = paddingRight;
                    }
                    if (zQLLw0g) {
                        i17 = (i18 - i19) + i15;
                        i16 = i17 - measuredWidth;
                    } else {
                        i16 = i19 - i15;
                        i17 = i16 + measuredWidth;
                    }
                    childAt.layout(i16, paddingTop, i17, childAt.getMeasuredHeight() + paddingTop);
                    rfq3aa8 = this.nhkrxQ;
                    if (rfq3aa8 == null && rfq3aa8.eszJ2B0a() == androidx.window.layout.RFQ3AA8.MY3jR.eLbhX59K && this.nhkrxQ.aXYSYCVY()) {
                        iWidth = this.nhkrxQ.getBounds().width();
                    } else {
                        iWidth = 0;
                    }
                    paddingRight += childAt.getWidth() + Math.abs(iWidth);
                }
                i15 = 0;
                if (zQLLw0g) {
                    i17 = (i18 - i19) + i15;
                    i16 = i17 - measuredWidth;
                } else {
                    i16 = i19 - i15;
                    i17 = i16 + measuredWidth;
                }
                childAt.layout(i16, paddingTop, i17, childAt.getMeasuredHeight() + paddingTop);
                rfq3aa8 = this.nhkrxQ;
                if (rfq3aa8 == null) {
                    iWidth = 0;
                } else {
                    iWidth = 0;
                }
                paddingRight += childAt.getWidth() + Math.abs(iWidth);
            }
        }
        if (this.ytgMq) {
            if (this.xINpNt2d && this.zigsCJW != 0) {
                jAM6dcNA(this.vskcqLTQ);
            }
            bsO5Vo(this.fdmP9GD);
        }
        this.ytgMq = false;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int paddingTop;
        int iMin;
        int i12;
        int iMax;
        int iMakeMeasureSpec;
        int i13;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 != Integer.MIN_VALUE) {
            iMin = mode2 != 1073741824 ? 0 : (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop = iMin;
        } else {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            iMin = 0;
        }
        int iMax2 = Math.max((size - getPaddingLeft()) - getPaddingRight(), 0);
        int childCount = getChildCount();
        this.fdmP9GD = null;
        int i14 = 0;
        boolean z10 = false;
        int i15 = iMax2;
        float f10 = 0.0f;
        while (true) {
            i12 = 8;
            if (i14 >= childCount) {
                break;
            }
            View childAt = getChildAt(i14);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int i16 = iMax2;
            if (childAt.getVisibility() == 8) {
                layoutParams.eLbhX59K = false;
            } else {
                float f11 = layoutParams.eszJ2B0a;
                if (f11 > 0.0f) {
                    f10 += f11;
                    if (((ViewGroup.MarginLayoutParams) layoutParams).width == 0) {
                    }
                    i14 = i13 + 1;
                    iMax2 = i16;
                }
                int iMax3 = Math.max(i16 - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin), 0);
                int i17 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                i13 = i14;
                childAt.measure(i17 == -2 ? View.MeasureSpec.makeMeasureSpec(iMax3, mode == 0 ? mode : Integer.MIN_VALUE) : i17 == -1 ? View.MeasureSpec.makeMeasureSpec(iMax3, mode) : View.MeasureSpec.makeMeasureSpec(i17, 1073741824), ViewGroup.getChildMeasureSpec(i11, getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height));
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > iMin) {
                    if (mode2 == Integer.MIN_VALUE) {
                        iMin = Math.min(measuredHeight, paddingTop);
                    } else if (mode2 == 0) {
                        iMin = measuredHeight;
                    }
                }
                i15 -= measuredWidth;
                if (i13 != 0) {
                    boolean z11 = i15 < 0;
                    layoutParams.aXYSYCVY = z11;
                    z10 |= z11;
                    if (z11) {
                        this.fdmP9GD = childAt;
                    }
                }
                i14 = i13 + 1;
                iMax2 = i16;
            }
            i13 = i14;
            i14 = i13 + 1;
            iMax2 = i16;
        }
        int i18 = iMax2;
        if (z10 || f10 > 0.0f) {
            int i19 = 0;
            while (i19 < childCount) {
                View childAt2 = getChildAt(i19);
                if (childAt2.getVisibility() != i12) {
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    int measuredWidth2 = (((ViewGroup.MarginLayoutParams) layoutParams2).width != 0 || layoutParams2.eszJ2B0a <= 0.0f) ? childAt2.getMeasuredWidth() : 0;
                    if (z10) {
                        iMax = i18 - (((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    } else if (layoutParams2.eszJ2B0a > 0.0f) {
                        iMax = measuredWidth2 + ((int) ((layoutParams2.eszJ2B0a * Math.max(0, i15)) / f10));
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    } else {
                        iMax = measuredWidth2;
                        iMakeMeasureSpec = 0;
                    }
                    int iUYRSwDm = uYRSwDm(childAt2, i11, getPaddingTop() + getPaddingBottom());
                    if (measuredWidth2 != iMax) {
                        childAt2.measure(iMakeMeasureSpec, iUYRSwDm);
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        if (measuredHeight2 > iMin) {
                            if (mode2 == Integer.MIN_VALUE) {
                                iMin = Math.min(measuredHeight2, paddingTop);
                            } else if (mode2 == 0) {
                                iMin = measuredHeight2;
                            }
                        }
                    }
                }
                i19++;
                i12 = 8;
            }
        }
        ArrayList arrayListN84TFkA9 = n84TFkA9();
        if (arrayListN84TFkA9 != null && !z10) {
            for (int i20 = 0; i20 < childCount; i20++) {
                View childAt3 = getChildAt(i20);
                if (childAt3.getVisibility() != 8) {
                    Rect rect = (Rect) arrayListN84TFkA9.get(i20);
                    LayoutParams layoutParams3 = (LayoutParams) childAt3.getLayoutParams();
                    int i21 = ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin;
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredHeight(), 1073741824);
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), Integer.MIN_VALUE), iMakeMeasureSpec2);
                    if ((childAt3.getMeasuredWidthAndState() & 16777216) == 1 || (rjljd6i(childAt3) != 0 && rect.width() < rjljd6i(childAt3))) {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(i18 - i21, 1073741824), iMakeMeasureSpec2);
                        if (i20 != 0) {
                            layoutParams3.aXYSYCVY = true;
                            this.fdmP9GD = childAt3;
                            z10 = true;
                        }
                    } else {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), 1073741824), iMakeMeasureSpec2);
                    }
                }
            }
        }
        setMeasuredDimension(size, iMin + getPaddingTop() + getPaddingBottom());
        this.xINpNt2d = z10;
        if (this.cOkM2.nyeBEo() == 0 || z10) {
            return;
        }
        this.cOkM2.eszJ2B0a();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.njNibPNp) {
            mTWLV();
        } else {
            aXYSYCVY();
        }
        this.sRtu3PUY = savedState.njNibPNp;
        setLockMode(savedState.vo5p9AUA);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.njNibPNp = uTIfLNK0() ? q1ORKN() : this.sRtu3PUY;
        savedState.vo5p9AUA = this.kEFka3;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            this.ytgMq = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.xINpNt2d) {
            return super.onTouchEvent(motionEvent);
        }
        this.cOkM2.z3luKc(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.ca3iT = x10;
            this.bBHqyf = y10;
            return true;
        }
        if (actionMasked == 1 && zPJpxWz(this.fdmP9GD)) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            float f10 = x11 - this.ca3iT;
            float f11 = y11 - this.bBHqyf;
            int iETQUrp = this.cOkM2.eTQUrp();
            if ((f10 * f10) + (f11 * f11) < iETQUrp * iETQUrp && this.cOkM2.fk0tr(this.fdmP9GD, (int) x11, (int) y11)) {
                eLbhX59K(0);
            }
        }
        return true;
    }

    public void osx7Pl0E(View view) {
        Iterator it2 = this.xnFvJEz.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    public boolean oyaOvpOs(float f10, int i10) {
        int paddingLeft;
        if (!this.xINpNt2d) {
            return false;
        }
        boolean zQLLw0g = qLLw0g();
        LayoutParams layoutParams = (LayoutParams) this.fdmP9GD.getLayoutParams();
        if (zQLLw0g) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + (f10 * this.dNE3s)) + this.fdmP9GD.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + (f10 * this.dNE3s));
        }
        l3ox0gl.RFQ3AA8 rfq3aa8 = this.cOkM2;
        View view = this.fdmP9GD;
        if (!rfq3aa8.m7KrVcu(view, paddingLeft, view.getTop())) {
            return false;
        }
        rtsRj();
        B7egvu.zlPyDfl(this);
        return true;
    }

    public boolean q1ORKN() {
        return !this.xINpNt2d || this.vskcqLTQ == 0.0f;
    }

    public boolean qLLw0g() {
        return B7egvu.mK94T(this) == 1;
    }

    public final boolean rJCQt16(int i10) {
        if (!this.xINpNt2d) {
            this.sRtu3PUY = true;
        }
        if (!this.ytgMq && !oyaOvpOs(0.0f, i10)) {
            return false;
        }
        this.sRtu3PUY = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view.getParent() instanceof N1vNRFSd) {
            super.removeView((View) view.getParent());
        } else {
            super.removeView(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.xINpNt2d) {
            return;
        }
        this.sRtu3PUY = view == this.fdmP9GD;
    }

    public void rtsRj() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    @Deprecated
    public void setCoveredFadeColor(int i10) {
        this.vo5p9AUA = i10;
    }

    public final void setLockMode(int i10) {
        this.kEFka3 = i10;
    }

    @Deprecated
    public void setPanelSlideListener(LNd998w lNd998w) {
        if (lNd998w != null) {
            eszJ2B0a(lNd998w);
        }
    }

    public void setParallaxDistance(int i10) {
        this.zigsCJW = i10;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.gmzPK = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.zYD7SXW6 = drawable;
    }

    @Deprecated
    public void setShadowResource(int i10) {
        setShadowDrawableLeft(getResources().getDrawable(i10));
    }

    public void setShadowResourceLeft(int i10) {
        setShadowDrawableLeft(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10));
    }

    public void setShadowResourceRight(int i10) {
        setShadowDrawableRight(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10));
    }

    @Deprecated
    public void setSliderFadeColor(int i10) {
        this.njNibPNp = i10;
    }

    public boolean uTIfLNK0() {
        return this.xINpNt2d;
    }

    public void yxejkub(int i10) {
        if (this.fdmP9GD == null) {
            this.vskcqLTQ = 0.0f;
            return;
        }
        boolean zQLLw0g = qLLw0g();
        LayoutParams layoutParams = (LayoutParams) this.fdmP9GD.getLayoutParams();
        int width = this.fdmP9GD.getWidth();
        if (zQLLw0g) {
            i10 = (getWidth() - i10) - width;
        }
        float paddingRight = (i10 - ((zQLLw0g ? getPaddingRight() : getPaddingLeft()) + (zQLLw0g ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin))) / this.dNE3s;
        this.vskcqLTQ = paddingRight;
        if (this.zigsCJW != 0) {
            jAM6dcNA(paddingRight);
        }
        osx7Pl0E(this.fdmP9GD);
    }

    public void zDWsfFRp(View view) {
        Iterator it2 = this.xnFvJEz.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
        sendAccessibilityEvent(32);
    }

    public boolean zPJpxWz(View view) {
        if (view == null) {
            return false;
        }
        return this.xINpNt2d && ((LayoutParams) view.getLayoutParams()).eLbhX59K && this.vskcqLTQ > 0.0f;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public static final int[] zDWsfFRp = {R.attr.layout_weight};
        public boolean aXYSYCVY;
        public boolean eLbhX59K;
        public float eszJ2B0a;

        public LayoutParams() {
            super(-1, -1);
            this.eszJ2B0a = 0.0f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.eszJ2B0a = 0.0f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.eszJ2B0a = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.eszJ2B0a = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zDWsfFRp);
            this.eszJ2B0a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = 0;
        this.vskcqLTQ = 1.0f;
        this.xnFvJEz = new CopyOnWriteArrayList();
        this.ytgMq = true;
        this.lw3QOa = new Rect();
        this.qLTwSRg = new ArrayList();
        this.gzG2nSGx = new MY3jR();
        float f10 = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        B7egvu.iQPti(this, new AAnYcst());
        B7egvu.aB0u11(this, 1);
        l3ox0gl.RFQ3AA8 rfq3aa8Yxejkub = l3ox0gl.RFQ3AA8.yxejkub(this, 0.5f, new RFQ3AA8());
        this.cOkM2 = rfq3aa8Yxejkub;
        rfq3aa8Yxejkub.aNB31q(f10 * 400.0f);
        setFoldingFeatureObserver(new androidx.slidingpanelayout.widget.MY3jR(XbU7b.eszJ2B0a(context), fc6oya3h.RFQ3AA8.rjljd6i(context)));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}
