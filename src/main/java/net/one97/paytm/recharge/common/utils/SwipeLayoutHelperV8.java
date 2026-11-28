package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class SwipeLayoutHelperV8 extends ViewGroup {
    public int aunfN;
    public int bBHqyf;
    public final l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 c7YX1WU9;
    public int cOkM2;
    public int ca3iT;
    public volatile boolean dNE3s;
    public Rect fdmP9GD;
    public Rect gmzPK;
    public androidx.core.view.O5Z56VT6 gzG2nSGx;
    public volatile boolean i2VlO;
    public float kEFka3;
    public float lw3QOa;
    public final GestureDetector.OnGestureListener lxTJQA;
    public l3ox0gl.RFQ3AA8 nhkrxQ;
    public View njNibPNp;
    public boolean pz7TsV;
    public float qLTwSRg;
    public int sRtu3PUY;
    public boolean unpHX;
    public View vo5p9AUA;
    public int vskcqLTQ;
    public Rect xINpNt2d;
    public int xnFvJEz;
    public int ytgMq;
    public Rect zYD7SXW6;
    public volatile boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int aXYSYCVY(View view, int i10, int i11) {
            int i12 = SwipeLayoutHelperV8.this.ytgMq;
            if (i12 != 4) {
                return i12 != 8 ? view.getTop() : Math.max(Math.min(i10, SwipeLayoutHelperV8.this.gmzPK.top), SwipeLayoutHelperV8.this.gmzPK.top - SwipeLayoutHelperV8.this.vo5p9AUA.getHeight());
            }
            return Math.max(Math.min(i10, SwipeLayoutHelperV8.this.gmzPK.top + SwipeLayoutHelperV8.this.vo5p9AUA.getHeight()), SwipeLayoutHelperV8.this.gmzPK.top);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int eszJ2B0a(View view, int i10, int i11) {
            int i12 = SwipeLayoutHelperV8.this.ytgMq;
            if (i12 != 1) {
                return i12 != 2 ? view.getLeft() : Math.max(Math.min(i10, SwipeLayoutHelperV8.this.gmzPK.left), SwipeLayoutHelperV8.this.gmzPK.left - SwipeLayoutHelperV8.this.vo5p9AUA.getWidth());
            }
            return Math.max(Math.min(i10, SwipeLayoutHelperV8.this.gmzPK.left + SwipeLayoutHelperV8.this.vo5p9AUA.getWidth()), SwipeLayoutHelperV8.this.gmzPK.left);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void osx7Pl0E(int i10, int i11) {
            super.osx7Pl0E(i10, i11);
            if (SwipeLayoutHelperV8.this.zigsCJW) {
                return;
            }
            boolean z10 = false;
            boolean z11 = SwipeLayoutHelperV8.this.ytgMq == 2 && i10 == 1;
            boolean z12 = SwipeLayoutHelperV8.this.ytgMq == 1 && i10 == 2;
            boolean z13 = SwipeLayoutHelperV8.this.ytgMq == 8 && i10 == 4;
            if (SwipeLayoutHelperV8.this.ytgMq == 4 && i10 == 8) {
                z10 = true;
            }
            if (z11 || z12 || z13 || z10) {
                SwipeLayoutHelperV8.this.nhkrxQ.eLbhX59K(SwipeLayoutHelperV8.this.njNibPNp, i11);
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void q1ORKN(View view, float f10, float f11) {
            int i10 = (int) f10;
            boolean z10 = SwipeLayoutHelperV8.this.z3luKc(i10) >= SwipeLayoutHelperV8.this.ca3iT;
            boolean z11 = SwipeLayoutHelperV8.this.z3luKc(i10) <= (-SwipeLayoutHelperV8.this.ca3iT);
            int i11 = (int) f11;
            boolean z12 = SwipeLayoutHelperV8.this.z3luKc(i11) <= (-SwipeLayoutHelperV8.this.ca3iT);
            boolean z13 = SwipeLayoutHelperV8.this.z3luKc(i11) >= SwipeLayoutHelperV8.this.ca3iT;
            int halfwayPivotHorizontal = SwipeLayoutHelperV8.this.getHalfwayPivotHorizontal();
            int halfwayPivotVertical = SwipeLayoutHelperV8.this.getHalfwayPivotVertical();
            int i12 = SwipeLayoutHelperV8.this.ytgMq;
            if (i12 == 1) {
                if (z10) {
                    SwipeLayoutHelperV8.this.fk0tr(true);
                    return;
                }
                if (z11) {
                    SwipeLayoutHelperV8.this.c1pvtY(true);
                    return;
                } else if (SwipeLayoutHelperV8.this.njNibPNp.getLeft() < halfwayPivotHorizontal) {
                    SwipeLayoutHelperV8.this.c1pvtY(true);
                    return;
                } else {
                    SwipeLayoutHelperV8.this.fk0tr(true);
                    return;
                }
            }
            if (i12 == 2) {
                if (z10) {
                    SwipeLayoutHelperV8.this.c1pvtY(true);
                    return;
                }
                if (z11) {
                    SwipeLayoutHelperV8.this.fk0tr(true);
                    return;
                } else if (SwipeLayoutHelperV8.this.njNibPNp.getRight() < halfwayPivotHorizontal) {
                    SwipeLayoutHelperV8.this.fk0tr(true);
                    return;
                } else {
                    SwipeLayoutHelperV8.this.c1pvtY(true);
                    return;
                }
            }
            if (i12 == 4) {
                if (z12) {
                    SwipeLayoutHelperV8.this.c1pvtY(true);
                    return;
                }
                if (z13) {
                    SwipeLayoutHelperV8.this.fk0tr(true);
                    return;
                } else if (SwipeLayoutHelperV8.this.njNibPNp.getTop() < halfwayPivotVertical) {
                    SwipeLayoutHelperV8.this.c1pvtY(true);
                    return;
                } else {
                    SwipeLayoutHelperV8.this.fk0tr(true);
                    return;
                }
            }
            if (i12 != 8) {
                return;
            }
            if (z12) {
                SwipeLayoutHelperV8.this.fk0tr(true);
                return;
            }
            if (z13) {
                SwipeLayoutHelperV8.this.c1pvtY(true);
            } else if (SwipeLayoutHelperV8.this.njNibPNp.getBottom() < halfwayPivotVertical) {
                SwipeLayoutHelperV8.this.fk0tr(true);
            } else {
                SwipeLayoutHelperV8.this.c1pvtY(true);
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void qLLw0g(View view, int i10, int i11, int i12, int i13) {
            super.qLLw0g(view, i10, i11, i12, i13);
            if (SwipeLayoutHelperV8.this.xnFvJEz == 1) {
                if (SwipeLayoutHelperV8.this.ytgMq == 1 || SwipeLayoutHelperV8.this.ytgMq == 2) {
                    SwipeLayoutHelperV8.this.vo5p9AUA.offsetLeftAndRight(i12);
                } else {
                    SwipeLayoutHelperV8.this.vo5p9AUA.offsetTopAndBottom(i13);
                }
            }
            if (SwipeLayoutHelperV8.this.njNibPNp.getLeft() == SwipeLayoutHelperV8.this.cOkM2) {
                SwipeLayoutHelperV8.this.njNibPNp.getTop();
                int unused = SwipeLayoutHelperV8.this.sRtu3PUY;
            }
            SwipeLayoutHelperV8.uYRSwDm(SwipeLayoutHelperV8.this);
            SwipeLayoutHelperV8 swipeLayoutHelperV8 = SwipeLayoutHelperV8.this;
            swipeLayoutHelperV8.cOkM2 = swipeLayoutHelperV8.njNibPNp.getLeft();
            SwipeLayoutHelperV8 swipeLayoutHelperV9 = SwipeLayoutHelperV8.this;
            swipeLayoutHelperV9.sRtu3PUY = swipeLayoutHelperV9.njNibPNp.getTop();
            androidx.core.view.B7egvu.zlPyDfl(SwipeLayoutHelperV8.this);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public boolean uTIfLNK0(View view, int i10) {
            SwipeLayoutHelperV8.this.dNE3s = false;
            if (SwipeLayoutHelperV8.this.zigsCJW) {
                return false;
            }
            SwipeLayoutHelperV8.this.nhkrxQ.eLbhX59K(SwipeLayoutHelperV8.this.njNibPNp, i10);
            return false;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void zPJpxWz(int i10) {
            super.zPJpxWz(i10);
            int unused = SwipeLayoutHelperV8.this.bBHqyf;
            if (i10 != 0) {
                if (i10 == 1) {
                    SwipeLayoutHelperV8.this.bBHqyf = 4;
                }
            } else if (SwipeLayoutHelperV8.this.ytgMq == 1 || SwipeLayoutHelperV8.this.ytgMq == 2) {
                if (SwipeLayoutHelperV8.this.njNibPNp.getLeft() == SwipeLayoutHelperV8.this.gmzPK.left) {
                    SwipeLayoutHelperV8.this.bBHqyf = 0;
                } else {
                    SwipeLayoutHelperV8.this.bBHqyf = 2;
                }
            } else if (SwipeLayoutHelperV8.this.njNibPNp.getTop() == SwipeLayoutHelperV8.this.gmzPK.top) {
                SwipeLayoutHelperV8.this.bBHqyf = 0;
            } else {
                SwipeLayoutHelperV8.this.bBHqyf = 2;
            }
            SwipeLayoutHelperV8.eLbhX59K(SwipeLayoutHelperV8.this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends GestureDetector.SimpleOnGestureListener {
        public boolean njNibPNp = false;

        public MY3jR() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            SwipeLayoutHelperV8.this.i2VlO = false;
            this.njNibPNp = false;
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            SwipeLayoutHelperV8.this.i2VlO = true;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            boolean z10 = true;
            SwipeLayoutHelperV8.this.i2VlO = true;
            if (SwipeLayoutHelperV8.this.getParent() != null) {
                if (!this.njNibPNp) {
                    boolean z11 = SwipeLayoutHelperV8.this.getDistToClosestEdge() >= SwipeLayoutHelperV8.this.vskcqLTQ;
                    if (z11) {
                        this.njNibPNp = true;
                    }
                    z10 = z11;
                }
                SwipeLayoutHelperV8.this.getParent().requestDisallowInterceptTouchEvent(z10);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
    }

    public SwipeLayoutHelperV8(Context context) {
        super(context);
        this.gmzPK = new Rect();
        this.zYD7SXW6 = new Rect();
        this.xINpNt2d = new Rect();
        this.fdmP9GD = new Rect();
        this.vskcqLTQ = 0;
        this.pz7TsV = false;
        this.dNE3s = false;
        this.i2VlO = false;
        this.zigsCJW = false;
        this.ca3iT = 300;
        this.bBHqyf = 0;
        this.xnFvJEz = 0;
        this.cOkM2 = 0;
        this.sRtu3PUY = 0;
        this.ytgMq = 1;
        this.lw3QOa = 0.0f;
        this.qLTwSRg = -1.0f;
        this.kEFka3 = -1.0f;
        this.aunfN = 0;
        this.lxTJQA = new MY3jR();
        this.c7YX1WU9 = new AAnYcst();
        this.unpHX = false;
        nyeBEo(context, null);
    }

    public static /* bridge */ /* synthetic */ RFQ3AA8 eLbhX59K(SwipeLayoutHelperV8 swipeLayoutHelperV8) {
        swipeLayoutHelperV8.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDistToClosestEdge() {
        int i10 = this.ytgMq;
        if (i10 == 1) {
            return Math.min(this.njNibPNp.getLeft() - this.gmzPK.left, (this.gmzPK.left + this.vo5p9AUA.getWidth()) - this.njNibPNp.getLeft());
        }
        if (i10 == 2) {
            return Math.min(this.njNibPNp.getRight() - (this.gmzPK.right - this.vo5p9AUA.getWidth()), this.gmzPK.right - this.njNibPNp.getRight());
        }
        if (i10 == 4) {
            int height = this.gmzPK.top + this.vo5p9AUA.getHeight();
            return Math.min(this.njNibPNp.getBottom() - height, height - this.njNibPNp.getTop());
        }
        if (i10 != 8) {
            return 0;
        }
        return Math.min(this.gmzPK.bottom - this.njNibPNp.getBottom(), this.njNibPNp.getBottom() - (this.gmzPK.bottom - this.vo5p9AUA.getHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getHalfwayPivotHorizontal() {
        return this.ytgMq == 1 ? this.gmzPK.left + (this.vo5p9AUA.getWidth() / 2) : this.gmzPK.right - (this.vo5p9AUA.getWidth() / 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getHalfwayPivotVertical() {
        return this.ytgMq == 4 ? this.gmzPK.top + (this.vo5p9AUA.getHeight() / 2) : this.gmzPK.bottom - (this.vo5p9AUA.getHeight() / 2);
    }

    private int getMainOpenLeft() {
        int i10 = this.ytgMq;
        if (i10 == 1) {
            return this.gmzPK.left + this.vo5p9AUA.getWidth();
        }
        if (i10 == 2) {
            return this.gmzPK.left - this.vo5p9AUA.getWidth();
        }
        if (i10 == 4) {
            return this.gmzPK.left;
        }
        if (i10 != 8) {
            return 0;
        }
        return this.gmzPK.left;
    }

    private int getMainOpenTop() {
        int i10 = this.ytgMq;
        if (i10 == 1) {
            return this.gmzPK.top;
        }
        if (i10 == 2) {
            return this.gmzPK.top;
        }
        if (i10 == 4) {
            return this.gmzPK.top + this.vo5p9AUA.getHeight();
        }
        if (i10 != 8) {
            return 0;
        }
        return this.gmzPK.top - this.vo5p9AUA.getHeight();
    }

    private int getSecOpenLeft() {
        int i10;
        if (this.xnFvJEz == 0 || (i10 = this.ytgMq) == 8 || i10 == 4) {
            return this.xINpNt2d.left;
        }
        return i10 == 1 ? this.xINpNt2d.left + this.vo5p9AUA.getWidth() : this.xINpNt2d.left - this.vo5p9AUA.getWidth();
    }

    private int getSecOpenTop() {
        int i10;
        if (this.xnFvJEz == 0 || (i10 = this.ytgMq) == 1 || i10 == 2) {
            return this.xINpNt2d.top;
        }
        return i10 == 4 ? this.xINpNt2d.top + this.vo5p9AUA.getHeight() : this.xINpNt2d.top - this.vo5p9AUA.getHeight();
    }

    public static /* bridge */ /* synthetic */ LNd998w uYRSwDm(SwipeLayoutHelperV8 swipeLayoutHelperV8) {
        swipeLayoutHelperV8.getClass();
        return null;
    }

    public void c1pvtY(boolean z10) {
        this.pz7TsV = false;
        this.dNE3s = false;
        if (z10) {
            this.bBHqyf = 1;
            l3ox0gl.RFQ3AA8 rfq3aa8 = this.nhkrxQ;
            View view = this.njNibPNp;
            Rect rect = this.gmzPK;
            rfq3aa8.m7KrVcu(view, rect.left, rect.top);
        } else {
            this.bBHqyf = 0;
            this.nhkrxQ.eszJ2B0a();
            View view2 = this.njNibPNp;
            Rect rect2 = this.gmzPK;
            view2.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
            View view3 = this.vo5p9AUA;
            Rect rect3 = this.xINpNt2d;
            view3.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        androidx.core.view.B7egvu.zlPyDfl(this);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.nhkrxQ.uYRSwDm(true)) {
            androidx.core.view.B7egvu.zlPyDfl(this);
        }
    }

    public final int eImdmIyv(int i10) {
        return (int) (i10 * (getContext().getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public final boolean eTQUrp(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        return x10 >= ((float) this.vo5p9AUA.getLeft()) && x10 <= ((float) this.vo5p9AUA.getRight()) && y10 >= ((float) this.vo5p9AUA.getTop()) && y10 <= ((float) this.vo5p9AUA.getBottom());
    }

    public void fk0tr(boolean z10) {
        this.pz7TsV = true;
        this.dNE3s = false;
        if (z10) {
            this.bBHqyf = 3;
            l3ox0gl.RFQ3AA8 rfq3aa8 = this.nhkrxQ;
            View view = this.njNibPNp;
            Rect rect = this.zYD7SXW6;
            rfq3aa8.m7KrVcu(view, rect.left, rect.top);
        } else {
            this.bBHqyf = 2;
            this.nhkrxQ.eszJ2B0a();
            View view2 = this.njNibPNp;
            Rect rect2 = this.zYD7SXW6;
            view2.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
            View view3 = this.vo5p9AUA;
            Rect rect3 = this.fdmP9GD;
            view3.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        androidx.core.view.B7egvu.zlPyDfl(this);
    }

    public final boolean gA0EO(MotionEvent motionEvent) {
        if (getDragEdge() == 1 || getDragEdge() == 2) {
            return Math.abs(motionEvent.getRawX() - this.qLTwSRg) < ((float) this.nhkrxQ.eTQUrp());
        }
        return Math.abs(motionEvent.getRawY() - this.kEFka3) < ((float) this.nhkrxQ.eTQUrp());
    }

    public int getDragEdge() {
        return this.ytgMq;
    }

    public int getMinFlingVelocity() {
        return this.ca3iT;
    }

    public boolean jdF33N() {
        return this.zigsCJW;
    }

    public final boolean mK94T(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        return x10 >= ((float) this.njNibPNp.getLeft()) && x10 <= ((float) this.njNibPNp.getRight()) && y10 >= ((float) this.njNibPNp.getTop()) && y10 <= ((float) this.njNibPNp.getBottom());
    }

    public final void nyeBEo(Context context, AttributeSet attributeSet) {
        if (attributeSet != null && context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, net.one97.paytm.recharge.O5Z56VT6.SwipeLayoutHelperV8, 0, 0);
            this.ytgMq = typedArrayObtainStyledAttributes.getInteger(net.one97.paytm.recharge.O5Z56VT6.SwipeLayoutHelperV8_re_dragEdge, 1);
            this.ca3iT = typedArrayObtainStyledAttributes.getInteger(net.one97.paytm.recharge.O5Z56VT6.SwipeLayoutHelperV8_re_flingVelocity, 300);
            this.xnFvJEz = typedArrayObtainStyledAttributes.getInteger(net.one97.paytm.recharge.O5Z56VT6.SwipeLayoutHelperV8_re_mode, 0);
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getDimensionPixelSize(net.one97.paytm.recharge.O5Z56VT6.SwipeLayoutHelperV8_re_minDistRequestDisallowParent, eImdmIyv(1));
        }
        l3ox0gl.RFQ3AA8 rfq3aa8Yxejkub = l3ox0gl.RFQ3AA8.yxejkub(this, 1.0f, this.c7YX1WU9);
        this.nhkrxQ = rfq3aa8Yxejkub;
        rfq3aa8Yxejkub.ydGaB1bU(15);
        this.gzG2nSGx = new androidx.core.view.O5Z56VT6(context, this.lxTJQA);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() >= 2) {
            this.vo5p9AUA = getChildAt(0);
            this.njNibPNp = getChildAt(1);
        } else if (getChildCount() == 1) {
            this.njNibPNp = getChildAt(0);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (jdF33N()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.gzG2nSGx.eszJ2B0a(motionEvent);
        this.nhkrxQ.z3luKc(motionEvent);
        if (motionEvent.getAction() == 0) {
            this.qLTwSRg = motionEvent.getRawX();
            this.kEFka3 = motionEvent.getRawY();
        }
        if (mK94T(motionEvent)) {
            if (gA0EO(motionEvent)) {
                return false;
            }
        } else if (eTQUrp(motionEvent) && gA0EO(motionEvent)) {
            return false;
        }
        return (this.nhkrxQ.nyeBEo() == 2) || (this.nhkrxQ.nyeBEo() == 0 && this.i2VlO);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        boolean z12;
        int iMin;
        int iMin2;
        int iMin3;
        int iMin4;
        int i14 = 0;
        this.dNE3s = false;
        int i15 = 0;
        while (i15 < getChildCount()) {
            View childAt = getChildAt(i15);
            int paddingLeft = getPaddingLeft();
            int iMax = Math.max((i12 - getPaddingRight()) - i10, i14);
            int paddingTop = getPaddingTop();
            int iMax2 = Math.max((i13 - getPaddingBottom()) - i11, i14);
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredWidth = childAt.getMeasuredWidth();
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams != null) {
                int i16 = layoutParams.height;
                z12 = i16 == -1 || i16 == -1;
                int i17 = layoutParams.width;
                z11 = i17 == -1 || i17 == -1;
            } else {
                z11 = false;
                z12 = false;
            }
            if (z12) {
                measuredHeight = iMax2 - paddingTop;
                layoutParams.height = measuredHeight;
            }
            if (z11) {
                measuredWidth = iMax - paddingLeft;
                layoutParams.width = measuredWidth;
            }
            int i18 = this.ytgMq;
            if (i18 == 1) {
                iMin = Math.min(getPaddingLeft(), iMax);
                iMin2 = Math.min(getPaddingTop(), iMax2);
                iMin3 = Math.min(measuredWidth + getPaddingLeft(), iMax);
                iMin4 = Math.min(measuredHeight + getPaddingTop(), iMax2);
            } else if (i18 == 2) {
                iMin = Math.max(((i12 - measuredWidth) - getPaddingRight()) - i10, paddingLeft);
                iMin2 = Math.min(getPaddingTop(), iMax2);
                iMin3 = Math.max((i12 - getPaddingRight()) - i10, paddingLeft);
                iMin4 = Math.min(measuredHeight + getPaddingTop(), iMax2);
            } else if (i18 == 4) {
                iMin = Math.min(getPaddingLeft(), iMax);
                iMin2 = Math.min(getPaddingTop(), iMax2);
                iMin3 = Math.min(measuredWidth + getPaddingLeft(), iMax);
                iMin4 = Math.min(measuredHeight + getPaddingTop(), iMax2);
            } else if (i18 != 8) {
                iMin = 0;
                iMin2 = 0;
                iMin3 = 0;
                iMin4 = 0;
            } else {
                iMin = Math.min(getPaddingLeft(), iMax);
                iMin2 = Math.max(((i13 - measuredHeight) - getPaddingBottom()) - i11, paddingTop);
                iMin3 = Math.min(measuredWidth + getPaddingLeft(), iMax);
                iMin4 = Math.max((i13 - getPaddingBottom()) - i11, paddingTop);
            }
            childAt.layout(iMin, iMin2, iMin3, iMin4);
            i15++;
            i14 = 0;
        }
        if (this.xnFvJEz == 1) {
            int i19 = this.ytgMq;
            if (i19 == 1) {
                View view = this.vo5p9AUA;
                view.offsetLeftAndRight(-view.getWidth());
            } else if (i19 == 2) {
                View view2 = this.vo5p9AUA;
                view2.offsetLeftAndRight(view2.getWidth());
            } else if (i19 == 4) {
                View view3 = this.vo5p9AUA;
                view3.offsetTopAndBottom(-view3.getHeight());
            } else if (i19 == 8) {
                View view4 = this.vo5p9AUA;
                view4.offsetTopAndBottom(view4.getHeight());
            }
        }
        wtGiK9b();
        if (this.pz7TsV) {
            fk0tr(false);
        } else {
            c1pvtY(false);
        }
        this.cOkM2 = this.njNibPNp.getLeft();
        this.sRtu3PUY = this.njNibPNp.getTop();
        this.aunfN++;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (getChildCount() < 2) {
            throw new RuntimeException("Layout must have two children");
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int iMax = 0;
        int measuredHeight = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            measureChild(childAt, i10, i11);
            iMax = Math.max(childAt.getMeasuredWidth(), iMax);
            measuredHeight = Math.max(childAt.getMeasuredHeight(), measuredHeight);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, mode);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, mode2);
        int size = View.MeasureSpec.getSize(iMakeMeasureSpec);
        int size2 = View.MeasureSpec.getSize(iMakeMeasureSpec2);
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt2 = getChildAt(i13);
            ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
            if (layoutParams2 != null) {
                if (layoutParams2.height == -1) {
                    childAt2.setMinimumHeight(size2);
                }
                if (layoutParams2.width == -1) {
                    childAt2.setMinimumWidth(size);
                }
            }
            measureChild(childAt2, iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(childAt2.getMeasuredWidth(), iMax);
            measuredHeight = this.unpHX ? childAt2.getMeasuredHeight() : Math.max(childAt2.getMeasuredHeight(), measuredHeight);
        }
        int paddingLeft = iMax + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        if (mode != 1073741824) {
            if (layoutParams.width == -1) {
                paddingLeft = size;
            }
            if (mode != Integer.MIN_VALUE || paddingLeft <= size) {
                size = paddingLeft;
            }
        }
        if (mode2 != 1073741824) {
            if (layoutParams.height == -1) {
                paddingTop = size2;
            }
            if (mode2 != Integer.MIN_VALUE || paddingTop <= size2) {
                size2 = paddingTop;
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.gzG2nSGx.eszJ2B0a(motionEvent);
        this.nhkrxQ.z3luKc(motionEvent);
        return true;
    }

    public void setDragEdge(int i10) {
        this.ytgMq = i10;
    }

    public void setLockDrag(boolean z10) {
        this.zigsCJW = z10;
    }

    public void setMinFlingVelocity(int i10) {
        this.ca3iT = i10;
    }

    public final void wtGiK9b() {
        this.gmzPK.set(this.njNibPNp.getLeft(), this.njNibPNp.getTop(), this.njNibPNp.getRight(), this.njNibPNp.getBottom());
        this.xINpNt2d.set(this.vo5p9AUA.getLeft(), this.vo5p9AUA.getTop(), this.vo5p9AUA.getRight(), this.vo5p9AUA.getBottom());
        this.zYD7SXW6.set(getMainOpenLeft(), getMainOpenTop(), getMainOpenLeft() + this.njNibPNp.getWidth(), getMainOpenTop() + this.njNibPNp.getHeight());
        this.fdmP9GD.set(getSecOpenLeft(), getSecOpenTop(), getSecOpenLeft() + this.vo5p9AUA.getWidth(), getSecOpenTop() + this.vo5p9AUA.getHeight());
    }

    public final int z3luKc(int i10) {
        return (int) (i10 / (getContext().getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public SwipeLayoutHelperV8(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = new Rect();
        this.zYD7SXW6 = new Rect();
        this.xINpNt2d = new Rect();
        this.fdmP9GD = new Rect();
        this.vskcqLTQ = 0;
        this.pz7TsV = false;
        this.dNE3s = false;
        this.i2VlO = false;
        this.zigsCJW = false;
        this.ca3iT = 300;
        this.bBHqyf = 0;
        this.xnFvJEz = 0;
        this.cOkM2 = 0;
        this.sRtu3PUY = 0;
        this.ytgMq = 1;
        this.lw3QOa = 0.0f;
        this.qLTwSRg = -1.0f;
        this.kEFka3 = -1.0f;
        this.aunfN = 0;
        this.lxTJQA = new MY3jR();
        this.c7YX1WU9 = new AAnYcst();
        this.unpHX = false;
        nyeBEo(context, attributeSet);
    }

    public void setDragStateChangeListener(RFQ3AA8 rfq3aa8) {
    }

    public void setSwipeListener(LNd998w lNd998w) {
    }

    public SwipeLayoutHelperV8(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.gmzPK = new Rect();
        this.zYD7SXW6 = new Rect();
        this.xINpNt2d = new Rect();
        this.fdmP9GD = new Rect();
        this.vskcqLTQ = 0;
        this.pz7TsV = false;
        this.dNE3s = false;
        this.i2VlO = false;
        this.zigsCJW = false;
        this.ca3iT = 300;
        this.bBHqyf = 0;
        this.xnFvJEz = 0;
        this.cOkM2 = 0;
        this.sRtu3PUY = 0;
        this.ytgMq = 1;
        this.lw3QOa = 0.0f;
        this.qLTwSRg = -1.0f;
        this.kEFka3 = -1.0f;
        this.aunfN = 0;
        this.lxTJQA = new MY3jR();
        this.c7YX1WU9 = new AAnYcst();
        this.unpHX = false;
    }
}
