package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AXWzg4r;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.List;
import n61oxo9k.LksRT6;
import n61oxo9k.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    public static final boolean iKLSkMU1;
    public static boolean pl7gz;
    public static final boolean qfNLGfG;
    public Drawable aunfN;
    public boolean bBHqyf;
    public Drawable c7YX1WU9;
    public int cOkM2;
    public boolean ca3iT;
    public final W7Cnq5 dNE3s;
    public Object egwiL;
    public Paint fdmP9GD;
    public final ArrayList gWHlGdCk;
    public int gmzPK;
    public float gzG2nSGx;
    public boolean hPPIn;
    public final W7Cnq5 i2VlO;
    public Matrix iAc5tE;
    public CharSequence jac3rpKK;
    public final PGzD6265 jjhZYMmG;
    public List kEFka3;
    public boolean lw3QOa;
    public Drawable lxTJQA;
    public Rect mmRtg;
    public float nhkrxQ;
    public final LNd998w njNibPNp;
    public final l3ox0gl.RFQ3AA8 pz7TsV;
    public N1vNRFSd qLTwSRg;
    public Drawable rNBr2J6;
    public int sRtu3PUY;
    public Drawable tEbMphw;
    public Drawable tsE7SX;
    public CharSequence unpHX;
    public float vo5p9AUA;
    public final l3ox0gl.RFQ3AA8 vskcqLTQ;
    public Drawable vzUOf;
    public float xINpNt2d;
    public int xnFvJEz;
    public int ytgMq;
    public int zYD7SXW6;
    public int zigsCJW;
    public static final int[] xDFeab8G = {R.attr.colorPrimaryDark};
    public static final int[] kTQyJgB = {R.attr.layout_gravity};

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst implements View.OnApplyWindowInsetsListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).setChildInsets(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends androidx.core.view.MY3jR {
        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            if (DrawerLayout.eTQUrp(view)) {
                return;
            }
            lksRT6.hFmLjv(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PGzD6265 {
        public MY3jR() {
        }

        @Override // n61oxo9k.PGzD6265
        public boolean eszJ2B0a(View view, PGzD6265.MY3jR mY3jR) {
            if (!DrawerLayout.this.jdF33N(view) || DrawerLayout.this.jAM6dcNA(view) == 2) {
                return false;
            }
            DrawerLayout.this.osx7Pl0E(view);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void onDrawerClosed(View view);

        void onDrawerOpened(View view);

        void pXVfQS(int i10);

        void rD35B(View view, float f10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends androidx.core.view.MY3jR {
        public final Rect eszJ2B0a = new Rect();

        public RFQ3AA8() {
        }

        @Override // androidx.core.view.MY3jR
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewMTWLV = DrawerLayout.this.mTWLV();
            if (viewMTWLV == null) {
                return true;
            }
            CharSequence charSequenceRtsRj = DrawerLayout.this.rtsRj(DrawerLayout.this.oyaOvpOs(viewMTWLV));
            if (charSequenceRtsRj == null) {
                return true;
            }
            text.add(charSequenceRtsRj);
            return true;
        }

        public final void eLbhX59K(LksRT6 lksRT6, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (DrawerLayout.eTQUrp(childAt)) {
                    lksRT6.eLbhX59K(childAt);
                }
            }
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
            if (DrawerLayout.qfNLGfG) {
                super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            } else {
                LksRT6 lksRT6Cn2fu = LksRT6.cn2fu(lksRT6);
                super.onInitializeAccessibilityNodeInfo(view, lksRT6Cn2fu);
                lksRT6.wzitIAJ8(view);
                Object objFk0tr = B7egvu.fk0tr(view);
                if (objFk0tr instanceof View) {
                    lksRT6.hFmLjv((View) objFk0tr);
                }
                zDWsfFRp(lksRT6, lksRT6Cn2fu);
                lksRT6Cn2fu.e13FQ6();
                eLbhX59K(lksRT6, (ViewGroup) view);
            }
            lksRT6.cNOKsX("androidx.drawerlayout.widget.DrawerLayout");
            lksRT6.r5PETn(false);
            lksRT6.pfHToxF(false);
            lksRT6.ajI4U(LksRT6.MY3jR.ivfTYNl);
            lksRT6.ajI4U(LksRT6.MY3jR.osx7Pl0E);
        }

        @Override // androidx.core.view.MY3jR
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.qfNLGfG || DrawerLayout.eTQUrp(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        public final void zDWsfFRp(LksRT6 lksRT6, LksRT6 lksRT7) {
            Rect rect = this.eszJ2B0a;
            lksRT7.uYRSwDm(rect);
            lksRT6.ax4dV(rect);
            lksRT6.iQJlO(lksRT7.oFBLnx7());
            lksRT6.tV9jQB5(lksRT7.fk0tr());
            lksRT6.cNOKsX(lksRT7.rtsRj());
            lksRT6.pv6OM(lksRT7.c1pvtY());
            lksRT6.gGesuy64(lksRT7.gOqrBax());
            lksRT6.pfHToxF(lksRT7.kOOHmYh());
            lksRT6.iQPti(lksRT7.sVizei());
            lksRT6.yeAakhkZ(lksRT7.pXVfQS());
            lksRT6.eszJ2B0a(lksRT7.qLLw0g());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 {
        public l3ox0gl.RFQ3AA8 aXYSYCVY;
        public final Runnable eLbhX59K = new MY3jR();
        public final int eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                W7Cnq5.this.yxejkub();
            }
        }

        public W7Cnq5(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int aXYSYCVY(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public boolean dUI84(int i10) {
            return false;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int eszJ2B0a(View view, int i10, int i11) {
            if (DrawerLayout.this.eLbhX59K(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i10, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i10, width));
        }

        public void mTWLV() {
            DrawerLayout.this.removeCallbacks(this.eLbhX59K);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void oZ7qYn(int i10, int i11) {
            DrawerLayout.this.postDelayed(this.eLbhX59K, 160L);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void osx7Pl0E(int i10, int i11) {
            View viewUYRSwDm = (i10 & 1) == 1 ? DrawerLayout.this.uYRSwDm(3) : DrawerLayout.this.uYRSwDm(5);
            if (viewUYRSwDm == null || DrawerLayout.this.jAM6dcNA(viewUYRSwDm) != 0) {
                return;
            }
            this.aXYSYCVY.eLbhX59K(viewUYRSwDm, i11);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void q1ORKN(View view, float f10, float f11) {
            int i10;
            float fN84TFkA9 = DrawerLayout.this.n84TFkA9(view);
            int width = view.getWidth();
            if (DrawerLayout.this.eLbhX59K(view, 3)) {
                i10 = (f10 > 0.0f || (f10 == 0.0f && fN84TFkA9 > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && fN84TFkA9 > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.aXYSYCVY.fIz14cTt(i10, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void qLLw0g(View view, int i10, int i11, int i12, int i13) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.eLbhX59K(view, 3) ? i10 + width : DrawerLayout.this.getWidth() - i10) / width;
            DrawerLayout.this.hOK23P5(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        public void rJCQt16(l3ox0gl.RFQ3AA8 rfq3aa8) {
            this.aXYSYCVY = rfq3aa8;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void rjljd6i(View view, int i10) {
            ((LayoutParams) view.getLayoutParams()).eLbhX59K = false;
            uYRSwDm();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public boolean uTIfLNK0(View view, int i10) {
            return DrawerLayout.this.gA0EO(view) && DrawerLayout.this.eLbhX59K(view, this.eszJ2B0a) && DrawerLayout.this.jAM6dcNA(view) == 0;
        }

        public final void uYRSwDm() {
            View viewUYRSwDm = DrawerLayout.this.uYRSwDm(this.eszJ2B0a == 3 ? 5 : 3);
            if (viewUYRSwDm != null) {
                DrawerLayout.this.osx7Pl0E(viewUYRSwDm);
            }
        }

        public void yxejkub() {
            View viewUYRSwDm;
            int width;
            int iEImdmIyv = this.aXYSYCVY.eImdmIyv();
            boolean z10 = this.eszJ2B0a == 3;
            if (z10) {
                viewUYRSwDm = DrawerLayout.this.uYRSwDm(3);
                width = (viewUYRSwDm != null ? -viewUYRSwDm.getWidth() : 0) + iEImdmIyv;
            } else {
                viewUYRSwDm = DrawerLayout.this.uYRSwDm(5);
                width = DrawerLayout.this.getWidth() - iEImdmIyv;
            }
            if (viewUYRSwDm != null) {
                if (((!z10 || viewUYRSwDm.getLeft() >= width) && (z10 || viewUYRSwDm.getLeft() <= width)) || DrawerLayout.this.jAM6dcNA(viewUYRSwDm) != 0) {
                    return;
                }
                LayoutParams layoutParams = (LayoutParams) viewUYRSwDm.getLayoutParams();
                this.aXYSYCVY.m7KrVcu(viewUYRSwDm, width, viewUYRSwDm.getTop());
                layoutParams.eLbhX59K = true;
                DrawerLayout.this.invalidate();
                uYRSwDm();
                DrawerLayout.this.aXYSYCVY();
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int zDWsfFRp(View view) {
            if (DrawerLayout.this.gA0EO(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void zPJpxWz(int i10) {
            DrawerLayout.this.bzHsCEa(i10, this.aXYSYCVY.sMxPLer());
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        qfNLGfG = true;
        iKLSkMU1 = true;
        pl7gz = i10 >= 29;
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    public static boolean c1pvtY(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    public static boolean eTQUrp(View view) {
        return (B7egvu.c1pvtY(view) == 4 || B7egvu.c1pvtY(view) == 2) ? false : true;
    }

    public static String sMxPLer(int i10) {
        if ((i10 & 3) == 3) {
            return "LEFT";
        }
        return (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    public void aNB31q(View view, boolean z10) {
        if (!gA0EO(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.bBHqyf) {
            layoutParams.aXYSYCVY = 1.0f;
            layoutParams.zDWsfFRp = 1;
            gOqrBax(view, true);
            yiLiUsMh(view);
        } else if (z10) {
            layoutParams.zDWsfFRp |= 2;
            if (eLbhX59K(view, 3)) {
                this.vskcqLTQ.m7KrVcu(view, 0, view.getTop());
            } else {
                this.pz7TsV.m7KrVcu(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            f4bPf(view, 1.0f);
            bzHsCEa(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void aXYSYCVY() {
        if (this.lw3QOa) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.lw3QOa = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i10, int i11) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (!gA0EO(childAt)) {
                this.gWHlGdCk.add(childAt);
            } else if (jdF33N(childAt)) {
                childAt.addFocusables(arrayList, i10, i11);
                z10 = true;
            }
        }
        if (!z10) {
            int size = this.gWHlGdCk.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view = (View) this.gWHlGdCk.get(i13);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i10, i11);
                }
            }
        }
        this.gWHlGdCk.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (yxejkub() != null || gA0EO(view)) {
            B7egvu.aB0u11(view, 4);
        } else {
            B7egvu.aB0u11(view, 1);
        }
        if (qfNLGfG) {
            return;
        }
        B7egvu.iQPti(view, this.njNibPNp);
    }

    public final MotionEvent bsO5Vo(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.iAc5tE == null) {
                this.iAc5tE = new Matrix();
            }
            matrix.invert(this.iAc5tE);
            motionEventObtain.transform(this.iAc5tE);
        }
        return motionEventObtain;
    }

    public void bzHsCEa(int i10, View view) {
        int i11;
        int iNyeBEo = this.vskcqLTQ.nyeBEo();
        int iNyeBEo2 = this.pz7TsV.nyeBEo();
        if (iNyeBEo == 1 || iNyeBEo2 == 1) {
            i11 = 1;
        } else {
            i11 = 2;
            if (iNyeBEo != 2 && iNyeBEo2 != 2) {
                i11 = 0;
            }
        }
        if (view != null && i10 == 0) {
            float f10 = ((LayoutParams) view.getLayoutParams()).aXYSYCVY;
            if (f10 == 0.0f) {
                zPJpxWz(view);
            } else if (f10 == 1.0f) {
                qLLw0g(view);
            }
        }
        if (i11 != this.zigsCJW) {
            this.zigsCJW = i11;
            List list = this.kEFka3;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((N1vNRFSd) this.kEFka3.get(size)).pXVfQS(i11);
                }
            }
        }
    }

    public boolean ceTXybVl() {
        return wtGiK9b(8388611);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((LayoutParams) getChildAt(i10).getLayoutParams()).aXYSYCVY);
        }
        this.xINpNt2d = fMax;
        boolean zUYRSwDm = this.vskcqLTQ.uYRSwDm(true);
        boolean zUYRSwDm2 = this.pz7TsV.uYRSwDm(true);
        if (zUYRSwDm || zUYRSwDm2) {
            B7egvu.zlPyDfl(this);
        }
    }

    public final void d3penA(Drawable drawable, int i10) {
        if (drawable == null || !kvnq9ju.MY3jR.oZ7qYn(drawable)) {
            return;
        }
        kvnq9ju.MY3jR.uTIfLNK0(drawable, i10);
    }

    public void dUI84(View view, boolean z10) {
        if (!gA0EO(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.bBHqyf) {
            layoutParams.aXYSYCVY = 0.0f;
            layoutParams.zDWsfFRp = 0;
        } else if (z10) {
            layoutParams.zDWsfFRp |= 4;
            if (eLbhX59K(view, 3)) {
                this.vskcqLTQ.m7KrVcu(view, -view.getWidth(), view.getTop());
            } else {
                this.pz7TsV.m7KrVcu(view, getWidth(), view.getTop());
            }
        } else {
            f4bPf(view, 0.0f);
            bzHsCEa(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.xINpNt2d <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (egsKh(x10, y10, childAt) && !nyeBEo(childAt) && uTIfLNK0(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        int height = getHeight();
        boolean zNyeBEo = nyeBEo(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i10 = 0;
        if (zNyeBEo) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0 && c1pvtY(childAt) && gA0EO(childAt) && childAt.getHeight() >= height) {
                    if (eLbhX59K(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i11) {
                            i11 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        float f10 = this.xINpNt2d;
        if (f10 > 0.0f && zNyeBEo) {
            int i13 = this.zYD7SXW6;
            this.fdmP9GD.setColor((i13 & 16777215) | (((int) ((((-16777216) & i13) >>> 24) * f10)) << 24));
            canvas.drawRect(i10, 0.0f, width, getHeight(), this.fdmP9GD);
            return zDrawChild;
        }
        if (this.lxTJQA != null && eLbhX59K(view, 3)) {
            int intrinsicWidth = this.lxTJQA.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.vskcqLTQ.eImdmIyv(), 1.0f));
            this.lxTJQA.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.lxTJQA.setAlpha((int) (fMax * 255.0f));
            this.lxTJQA.draw(canvas);
            return zDrawChild;
        }
        if (this.c7YX1WU9 != null && eLbhX59K(view, 5)) {
            int intrinsicWidth2 = this.c7YX1WU9.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.pz7TsV.eImdmIyv(), 1.0f));
            this.c7YX1WU9.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.c7YX1WU9.setAlpha((int) (fMax2 * 255.0f));
            this.c7YX1WU9.draw(canvas);
        }
        return zDrawChild;
    }

    public final boolean eImdmIyv() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((LayoutParams) getChildAt(i10).getLayoutParams()).eLbhX59K) {
                return true;
            }
        }
        return false;
    }

    public boolean eLbhX59K(View view, int i10) {
        return (oyaOvpOs(view) & i10) == i10;
    }

    public final boolean egsKh(float f10, float f11, View view) {
        if (this.mmRtg == null) {
            this.mmRtg = new Rect();
        }
        view.getHitRect(this.mmRtg);
        return this.mmRtg.contains((int) f10, (int) f11);
    }

    public void eszJ2B0a(N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd == null) {
            return;
        }
        if (this.kEFka3 == null) {
            this.kEFka3 = new ArrayList();
        }
        this.kEFka3.add(n1vNRFSd);
    }

    public void f4bPf(View view, float f10) {
        float fN84TFkA9 = n84TFkA9(view);
        float width = view.getWidth();
        int i10 = ((int) (width * f10)) - ((int) (fN84TFkA9 * width));
        if (!eLbhX59K(view, 3)) {
            i10 = -i10;
        }
        view.offsetLeftAndRight(i10);
        hOK23P5(view, f10);
    }

    public void fIz14cTt(N1vNRFSd n1vNRFSd) {
        List list;
        if (n1vNRFSd == null || (list = this.kEFka3) == null) {
            return;
        }
        list.remove(n1vNRFSd);
    }

    public boolean fk0tr(int i10) {
        View viewUYRSwDm = uYRSwDm(i10);
        if (viewUYRSwDm != null) {
            return z3luKc(viewUYRSwDm);
        }
        return false;
    }

    public boolean gA0EO(View view) {
        int iAXYSYCVY = AXWzg4r.aXYSYCVY(((LayoutParams) view.getLayoutParams()).eszJ2B0a, B7egvu.mK94T(view));
        return ((iAXYSYCVY & 3) == 0 && (iAXYSYCVY & 5) == 0) ? false : true;
    }

    public final void gOqrBax(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((z10 || gA0EO(childAt)) && !(z10 && childAt == view)) {
                B7egvu.aB0u11(childAt, 4);
            } else {
                B7egvu.aB0u11(childAt, 1);
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getDrawerElevation() {
        if (iKLSkMU1) {
            return this.vo5p9AUA;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.aunfN;
    }

    public void hOK23P5(View view, float f10) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f10 == layoutParams.aXYSYCVY) {
            return;
        }
        layoutParams.aXYSYCVY = f10;
        q1ORKN(view, f10);
    }

    public void ivfTYNl(int i10, boolean z10) {
        View viewUYRSwDm = uYRSwDm(i10);
        if (viewUYRSwDm != null) {
            dUI84(viewUYRSwDm, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + sMxPLer(i10));
    }

    public int jAM6dcNA(View view) {
        if (gA0EO(view)) {
            return rJCQt16(((LayoutParams) view.getLayoutParams()).eszJ2B0a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean jdF33N(View view) {
        if (gA0EO(view)) {
            return (((LayoutParams) view.getLayoutParams()).zDWsfFRp & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public final Drawable m7KrVcu() {
        int iMK94T = B7egvu.mK94T(this);
        if (iMK94T == 0) {
            Drawable drawable = this.vzUOf;
            if (drawable != null) {
                d3penA(drawable, iMK94T);
                return this.vzUOf;
            }
        } else {
            Drawable drawable2 = this.tEbMphw;
            if (drawable2 != null) {
                d3penA(drawable2, iMK94T);
                return this.tEbMphw;
            }
        }
        return this.rNBr2J6;
    }

    public final boolean mK94T() {
        return mTWLV() != null;
    }

    public View mTWLV() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (gA0EO(childAt) && z3luKc(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public void myMyVU(int i10) {
        sgXstV(i10, true);
    }

    public float n84TFkA9(View view) {
        return ((LayoutParams) view.getLayoutParams()).aXYSYCVY;
    }

    public boolean nyeBEo(View view) {
        return ((LayoutParams) view.getLayoutParams()).eszJ2B0a == 0;
    }

    public void oZ7qYn() {
        rjljd6i(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.bBHqyf = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.bBHqyf = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.hPPIn || this.aunfN == null) {
            return;
        }
        Object obj = this.egwiL;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.aunfN.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.aunfN.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewN84TFkA9;
        int actionMasked = motionEvent.getActionMasked();
        boolean zSVizei = this.vskcqLTQ.sVizei(motionEvent) | this.pz7TsV.sVizei(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                rjljd6i(true);
                this.lw3QOa = false;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    rjljd6i(true);
                    this.lw3QOa = false;
                }
            } else if (this.vskcqLTQ.ivfTYNl(3)) {
                this.dNE3s.mTWLV();
                this.i2VlO.mTWLV();
            }
            z10 = false;
        } else {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.nhkrxQ = x10;
            this.gzG2nSGx = y10;
            z10 = this.xINpNt2d > 0.0f && (viewN84TFkA9 = this.vskcqLTQ.n84TFkA9((int) x10, (int) y10)) != null && nyeBEo(viewN84TFkA9);
            this.lw3QOa = false;
        }
        return zSVizei || z10 || eImdmIyv() || this.lw3QOa;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !mK94T()) {
            return super.onKeyDown(i10, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View viewMTWLV = mTWLV();
        if (viewMTWLV != null && jAM6dcNA(viewMTWLV) == 0) {
            oZ7qYn();
        }
        return viewMTWLV != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        WindowInsets rootWindowInsets;
        float f10;
        int i14;
        boolean z11 = true;
        this.ca3iT = true;
        int i15 = i12 - i10;
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (nyeBEo(childAt)) {
                    int i17 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i17, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i17, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (eLbhX59K(childAt, 3)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (layoutParams.aXYSYCVY * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        int i18 = i15 - ((int) (layoutParams.aXYSYCVY * f12));
                        f10 = (i15 - i18) / f12;
                        i14 = i18;
                    }
                    boolean z12 = f10 != layoutParams.aXYSYCVY ? z11 : false;
                    int i19 = layoutParams.eszJ2B0a & 112;
                    if (i19 == 16) {
                        int i20 = i13 - i11;
                        int i21 = (i20 - measuredHeight) / 2;
                        int i22 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i21 < i22) {
                            i21 = i22;
                        } else {
                            int i23 = i21 + measuredHeight;
                            int i24 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i23 > i20 - i24) {
                                i21 = (i20 - i24) - measuredHeight;
                            }
                        }
                        childAt.layout(i14, i21, measuredWidth + i14, measuredHeight + i21);
                    } else if (i19 != 80) {
                        int i25 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i14, i25, measuredWidth + i14, measuredHeight + i25);
                    } else {
                        int i26 = i13 - i11;
                        childAt.layout(i14, (i26 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i14, i26 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z12) {
                        hOK23P5(childAt, f10);
                    }
                    int i27 = layoutParams.aXYSYCVY > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i27) {
                        childAt.setVisibility(i27);
                    }
                }
            }
            i16++;
            z11 = true;
        }
        if (pl7gz && (rootWindowInsets = getRootWindowInsets()) != null) {
            xg1i86h.N1vNRFSd n1vNRFSdRjljd6i = HTDmd.mK94T(rootWindowInsets).rjljd6i();
            l3ox0gl.RFQ3AA8 rfq3aa8 = this.vskcqLTQ;
            rfq3aa8.sgXstV(Math.max(rfq3aa8.c1pvtY(), n1vNRFSdRjljd6i.eszJ2B0a));
            l3ox0gl.RFQ3AA8 rfq3aa9 = this.pz7TsV;
            rfq3aa9.sgXstV(Math.max(rfq3aa9.c1pvtY(), n1vNRFSdRjljd6i.eLbhX59K));
        }
        this.ca3iT = false;
        this.bBHqyf = false;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z10 = this.egwiL != null && B7egvu.sMxPLer(this);
        int iMK94T = B7egvu.mK94T(this);
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z10) {
                    int iAXYSYCVY = AXWzg4r.aXYSYCVY(layoutParams.eszJ2B0a, iMK94T);
                    if (B7egvu.sMxPLer(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.egwiL;
                        if (iAXYSYCVY == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iAXYSYCVY == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.egwiL;
                        if (iAXYSYCVY == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iAXYSYCVY == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (nyeBEo(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, 1073741824));
                } else {
                    if (!gA0EO(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (iKLSkMU1) {
                        float fN84TFkA9 = B7egvu.n84TFkA9(childAt);
                        float f10 = this.vo5p9AUA;
                        if (fN84TFkA9 != f10) {
                            B7egvu.cNOKsX(childAt, f10);
                        }
                    }
                    int iOyaOvpOs = oyaOvpOs(childAt) & 7;
                    boolean z13 = iOyaOvpOs == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + sMxPLer(iOyaOvpOs) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.gmzPK + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                }
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewUYRSwDm;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i10 = savedState.njNibPNp;
        if (i10 != 0 && (viewUYRSwDm = uYRSwDm(i10)) != null) {
            ydGaB1bU(viewUYRSwDm);
        }
        int i11 = savedState.vo5p9AUA;
        if (i11 != 3) {
            setDrawerLockMode(i11, 3);
        }
        int i12 = savedState.gmzPK;
        if (i12 != 3) {
            setDrawerLockMode(i12, 5);
        }
        int i13 = savedState.zYD7SXW6;
        if (i13 != 3) {
            setDrawerLockMode(i13, 8388611);
        }
        int i14 = savedState.xINpNt2d;
        if (i14 != 3) {
            setDrawerLockMode(i14, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        rrOpSI();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i10).getLayoutParams();
            int i11 = layoutParams.zDWsfFRp;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                savedState.njNibPNp = layoutParams.eszJ2B0a;
                break;
            }
        }
        savedState.vo5p9AUA = this.xnFvJEz;
        savedState.gmzPK = this.cOkM2;
        savedState.zYD7SXW6 = this.sRtu3PUY;
        savedState.xINpNt2d = this.ytgMq;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewYxejkub;
        this.vskcqLTQ.z3luKc(motionEvent);
        this.pz7TsV.z3luKc(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.nhkrxQ = x10;
            this.gzG2nSGx = y10;
            this.lw3QOa = false;
        } else if (action == 1) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            View viewN84TFkA9 = this.vskcqLTQ.n84TFkA9((int) x11, (int) y11);
            if (viewN84TFkA9 != null && nyeBEo(viewN84TFkA9)) {
                float f10 = x11 - this.nhkrxQ;
                float f11 = y11 - this.gzG2nSGx;
                int iETQUrp = this.vskcqLTQ.eTQUrp();
                z10 = (f10 * f10) + (f11 * f11) >= ((float) (iETQUrp * iETQUrp)) || (viewYxejkub = yxejkub()) == null || jAM6dcNA(viewYxejkub) == 2;
            }
            rjljd6i(z10);
        } else if (action == 3) {
            rjljd6i(true);
            this.lw3QOa = false;
        }
        return true;
    }

    public void osx7Pl0E(View view) {
        dUI84(view, true);
    }

    public int oyaOvpOs(View view) {
        return AXWzg4r.aXYSYCVY(((LayoutParams) view.getLayoutParams()).eszJ2B0a, B7egvu.mK94T(this));
    }

    public void q1ORKN(View view, float f10) {
        List list = this.kEFka3;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((N1vNRFSd) this.kEFka3.get(size)).rD35B(view, f10);
            }
        }
    }

    public void qLLw0g(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.zDWsfFRp & 1) == 0) {
            layoutParams.zDWsfFRp = 1;
            List list = this.kEFka3;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((N1vNRFSd) this.kEFka3.get(size)).onDrawerOpened(view);
                }
            }
            gOqrBax(view, true);
            yiLiUsMh(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    public int rJCQt16(int i10) {
        int iMK94T = B7egvu.mK94T(this);
        if (i10 == 3) {
            int i11 = this.xnFvJEz;
            if (i11 != 3) {
                return i11;
            }
            int i12 = iMK94T == 0 ? this.sRtu3PUY : this.ytgMq;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i10 == 5) {
            int i13 = this.cOkM2;
            if (i13 != 3) {
                return i13;
            }
            int i14 = iMK94T == 0 ? this.ytgMq : this.sRtu3PUY;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i10 == 8388611) {
            int i15 = this.sRtu3PUY;
            if (i15 != 3) {
                return i15;
            }
            int i16 = iMK94T == 0 ? this.xnFvJEz : this.cOkM2;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i10 != 8388613) {
            return 0;
        }
        int i17 = this.ytgMq;
        if (i17 != 3) {
            return i17;
        }
        int i18 = iMK94T == 0 ? this.cOkM2 : this.xnFvJEz;
        if (i18 != 3) {
            return i18;
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            rjljd6i(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.ca3iT) {
            return;
        }
        super.requestLayout();
    }

    public void rjljd6i(boolean z10) {
        int childCount = getChildCount();
        boolean zM7KrVcu = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (gA0EO(childAt) && (!z10 || layoutParams.eLbhX59K)) {
                zM7KrVcu |= eLbhX59K(childAt, 3) ? this.vskcqLTQ.m7KrVcu(childAt, -childAt.getWidth(), childAt.getTop()) : this.pz7TsV.m7KrVcu(childAt, getWidth(), childAt.getTop());
                layoutParams.eLbhX59K = false;
            }
        }
        this.dNE3s.mTWLV();
        this.i2VlO.mTWLV();
        if (zM7KrVcu) {
            invalidate();
        }
    }

    public final void rrOpSI() {
        if (iKLSkMU1) {
            return;
        }
        this.lxTJQA = sVizei();
        this.c7YX1WU9 = m7KrVcu();
    }

    public CharSequence rtsRj(int i10) {
        int iAXYSYCVY = AXWzg4r.aXYSYCVY(i10, B7egvu.mK94T(this));
        if (iAXYSYCVY == 3) {
            return this.unpHX;
        }
        if (iAXYSYCVY == 5) {
            return this.jac3rpKK;
        }
        return null;
    }

    public final Drawable sVizei() {
        int iMK94T = B7egvu.mK94T(this);
        if (iMK94T == 0) {
            Drawable drawable = this.tEbMphw;
            if (drawable != null) {
                d3penA(drawable, iMK94T);
                return this.tEbMphw;
            }
        } else {
            Drawable drawable2 = this.vzUOf;
            if (drawable2 != null) {
                d3penA(drawable2, iMK94T);
                return this.vzUOf;
            }
        }
        return this.tsE7SX;
    }

    public void setChildInsets(Object obj, boolean z10) {
        this.egwiL = obj;
        this.hPPIn = z10;
        setWillNotDraw(!z10 && getBackground() == null);
        requestLayout();
    }

    public void setDrawerElevation(float f10) {
        this.vo5p9AUA = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (gA0EO(childAt)) {
                B7egvu.cNOKsX(childAt, this.vo5p9AUA);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(N1vNRFSd n1vNRFSd) {
        N1vNRFSd n1vNRFSd2 = this.qLTwSRg;
        if (n1vNRFSd2 != null) {
            fIz14cTt(n1vNRFSd2);
        }
        if (n1vNRFSd != null) {
            eszJ2B0a(n1vNRFSd);
        }
        this.qLTwSRg = n1vNRFSd;
    }

    public void setDrawerLockMode(int i10) {
        setDrawerLockMode(i10, 3);
        setDrawerLockMode(i10, 5);
    }

    public void setDrawerShadow(Drawable drawable, int i10) {
        if (iKLSkMU1) {
            return;
        }
        if ((i10 & 8388611) == 8388611) {
            this.tEbMphw = drawable;
        } else if ((i10 & 8388613) == 8388613) {
            this.vzUOf = drawable;
        } else if ((i10 & 3) == 3) {
            this.tsE7SX = drawable;
        } else if ((i10 & 5) != 5) {
            return;
        } else {
            this.rNBr2J6 = drawable;
        }
        rrOpSI();
        invalidate();
    }

    public void setDrawerTitle(int i10, CharSequence charSequence) {
        int iAXYSYCVY = AXWzg4r.aXYSYCVY(i10, B7egvu.mK94T(this));
        if (iAXYSYCVY == 3) {
            this.unpHX = charSequence;
        } else if (iAXYSYCVY == 5) {
            this.jac3rpKK = charSequence;
        }
    }

    public void setScrimColor(int i10) {
        this.zYD7SXW6 = i10;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.aunfN = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i10) {
        this.aunfN = new ColorDrawable(i10);
        invalidate();
    }

    public void sgXstV(int i10, boolean z10) {
        View viewUYRSwDm = uYRSwDm(i10);
        if (viewUYRSwDm != null) {
            aNB31q(viewUYRSwDm, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + sMxPLer(i10));
    }

    public final boolean uTIfLNK0(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventBsO5Vo = bsO5Vo(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventBsO5Vo);
            motionEventBsO5Vo.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    public View uYRSwDm(int i10) {
        int iAXYSYCVY = AXWzg4r.aXYSYCVY(i10, B7egvu.mK94T(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((oyaOvpOs(childAt) & 7) == iAXYSYCVY) {
                return childAt;
            }
        }
        return null;
    }

    public boolean wtGiK9b(int i10) {
        View viewUYRSwDm = uYRSwDm(i10);
        if (viewUYRSwDm != null) {
            return jdF33N(viewUYRSwDm);
        }
        return false;
    }

    public void ydGaB1bU(View view) {
        aNB31q(view, true);
    }

    public final void yiLiUsMh(View view) {
        LksRT6.MY3jR mY3jR = LksRT6.MY3jR.eImdmIyv;
        B7egvu.supclA(view, mY3jR.aXYSYCVY());
        if (!jdF33N(view) || jAM6dcNA(view) == 2) {
            return;
        }
        B7egvu.qCP0O(view, mY3jR, null, this.jjhZYMmG);
    }

    public View yxejkub() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((LayoutParams) childAt.getLayoutParams()).zDWsfFRp & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public boolean z3luKc(View view) {
        if (gA0EO(view)) {
            return ((LayoutParams) view.getLayoutParams()).aXYSYCVY > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void zDWsfFRp(int i10) {
        ivfTYNl(i10, true);
    }

    public void zPJpxWz(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.zDWsfFRp & 1) == 1) {
            layoutParams.zDWsfFRp = 0;
            List list = this.kEFka3;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((N1vNRFSd) this.kEFka3.get(size)).onDrawerClosed(view);
                }
            }
            gOqrBax(view, false);
            yiLiUsMh(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, rqwetn25.MY3jR.drawerLayoutStyle);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new LNd998w();
        this.zYD7SXW6 = -1728053248;
        this.fdmP9GD = new Paint();
        this.bBHqyf = true;
        this.xnFvJEz = 3;
        this.cOkM2 = 3;
        this.sRtu3PUY = 3;
        this.ytgMq = 3;
        this.tEbMphw = null;
        this.vzUOf = null;
        this.tsE7SX = null;
        this.rNBr2J6 = null;
        this.jjhZYMmG = new MY3jR();
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.gmzPK = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        this.dNE3s = w7Cnq5;
        W7Cnq5 w7Cnq6 = new W7Cnq5(5);
        this.i2VlO = w7Cnq6;
        l3ox0gl.RFQ3AA8 rfq3aa8Yxejkub = l3ox0gl.RFQ3AA8.yxejkub(this, 1.0f, w7Cnq5);
        this.vskcqLTQ = rfq3aa8Yxejkub;
        rfq3aa8Yxejkub.ydGaB1bU(1);
        rfq3aa8Yxejkub.aNB31q(f11);
        w7Cnq5.rJCQt16(rfq3aa8Yxejkub);
        l3ox0gl.RFQ3AA8 rfq3aa8Yxejkub2 = l3ox0gl.RFQ3AA8.yxejkub(this, 1.0f, w7Cnq6);
        this.pz7TsV = rfq3aa8Yxejkub2;
        rfq3aa8Yxejkub2.ydGaB1bU(2);
        rfq3aa8Yxejkub2.aNB31q(f11);
        w7Cnq6.rJCQt16(rfq3aa8Yxejkub2);
        setFocusableInTouchMode(true);
        B7egvu.aB0u11(this, 1);
        B7egvu.iQPti(this, new RFQ3AA8());
        setMotionEventSplittingEnabled(false);
        if (B7egvu.sMxPLer(this)) {
            setOnApplyWindowInsetsListener(new AAnYcst());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(xDFeab8G);
            try {
                this.aunfN = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, rqwetn25.RFQ3AA8.DrawerLayout, i10, 0);
        try {
            int i11 = rqwetn25.RFQ3AA8.DrawerLayout_elevation;
            if (typedArrayObtainStyledAttributes2.hasValue(i11)) {
                this.vo5p9AUA = typedArrayObtainStyledAttributes2.getDimension(i11, 0.0f);
            } else {
                this.vo5p9AUA = getResources().getDimension(rqwetn25.AAnYcst.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.gWHlGdCk = new ArrayList();
        } catch (Throwable th3) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th3;
        }
    }

    public void setDrawerLockMode(int i10, int i11) {
        View viewUYRSwDm;
        int iAXYSYCVY = AXWzg4r.aXYSYCVY(i11, B7egvu.mK94T(this));
        if (i11 == 3) {
            this.xnFvJEz = i10;
        } else if (i11 == 5) {
            this.cOkM2 = i10;
        } else if (i11 == 8388611) {
            this.sRtu3PUY = i10;
        } else if (i11 == 8388613) {
            this.ytgMq = i10;
        }
        if (i10 != 0) {
            (iAXYSYCVY == 3 ? this.vskcqLTQ : this.pz7TsV).aXYSYCVY();
        }
        if (i10 != 1) {
            if (i10 == 2 && (viewUYRSwDm = uYRSwDm(iAXYSYCVY)) != null) {
                ydGaB1bU(viewUYRSwDm);
                return;
            }
            return;
        }
        View viewUYRSwDm2 = uYRSwDm(iAXYSYCVY);
        if (viewUYRSwDm2 != null) {
            osx7Pl0E(viewUYRSwDm2);
        }
    }

    public void setStatusBarBackground(int i10) {
        this.aunfN = i10 != 0 ? fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10) : null;
        invalidate();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public float aXYSYCVY;
        public boolean eLbhX59K;
        public int eszJ2B0a;
        public int zDWsfFRp;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.eszJ2B0a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.kTQyJgB);
            this.eszJ2B0a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.eszJ2B0a = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.eszJ2B0a = 0;
            this.eszJ2B0a = layoutParams.eszJ2B0a;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.eszJ2B0a = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.eszJ2B0a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public int gmzPK;
        public int njNibPNp;
        public int vo5p9AUA;
        public int xINpNt2d;
        public int zYD7SXW6;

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
            this.njNibPNp = 0;
            this.njNibPNp = parcel.readInt();
            this.vo5p9AUA = parcel.readInt();
            this.gmzPK = parcel.readInt();
            this.zYD7SXW6 = parcel.readInt();
            this.xINpNt2d = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.njNibPNp);
            parcel.writeInt(this.vo5p9AUA);
            parcel.writeInt(this.gmzPK);
            parcel.writeInt(this.zYD7SXW6);
            parcel.writeInt(this.xINpNt2d);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.njNibPNp = 0;
        }
    }

    public void setDrawerShadow(int i10, int i11) {
        setDrawerShadow(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10), i11);
    }

    public void setDrawerLockMode(int i10, View view) {
        if (gA0EO(view)) {
            setDrawerLockMode(i10, ((LayoutParams) view.getLayoutParams()).eszJ2B0a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class XbU7b implements N1vNRFSd {
        @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
        public void pXVfQS(int i10) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.N1vNRFSd
        public void rD35B(View view, float f10) {
        }
    }
}
