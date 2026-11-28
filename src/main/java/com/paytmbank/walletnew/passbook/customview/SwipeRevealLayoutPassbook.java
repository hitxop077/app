package com.paytmbank.walletnew.passbook.customview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.B7egvu;
import androidx.core.view.O5Z56VT6;
import com.paytmbank.walletnew.MsY3Fb1M;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class SwipeRevealLayoutPassbook extends ViewGroup {
    public O5Z56VT6 aunfN;
    public int bBHqyf;
    public final l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 c7YX1WU9;
    public int cOkM2;
    public int ca3iT;
    public volatile boolean dNE3s;
    public Rect fdmP9GD;
    public Rect gmzPK;
    public l3ox0gl.RFQ3AA8 gzG2nSGx;
    public volatile boolean i2VlO;
    public float kEFka3;
    public final GestureDetector.OnGestureListener lw3QOa;
    public RFQ3AA8 lxTJQA;
    public float nhkrxQ;
    public View njNibPNp;
    public boolean pz7TsV;
    public float qLTwSRg;
    public int sRtu3PUY;
    public int unpHX;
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
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook = SwipeRevealLayoutPassbook.this;
            int i12 = swipeRevealLayoutPassbook.ytgMq;
            if (i12 == 4) {
                return Math.max(Math.min(i10, swipeRevealLayoutPassbook.gmzPK.top + swipeRevealLayoutPassbook.vo5p9AUA.getHeight()), SwipeRevealLayoutPassbook.this.gmzPK.top);
            }
            if (i12 != 8) {
                return view.getTop();
            }
            int iMin = Math.min(i10, swipeRevealLayoutPassbook.gmzPK.top);
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook2 = SwipeRevealLayoutPassbook.this;
            return Math.max(iMin, swipeRevealLayoutPassbook2.gmzPK.top - swipeRevealLayoutPassbook2.vo5p9AUA.getHeight());
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int eszJ2B0a(View view, int i10, int i11) {
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook = SwipeRevealLayoutPassbook.this;
            int i12 = swipeRevealLayoutPassbook.ytgMq;
            if (i12 == 1) {
                return Math.max(Math.min(i10, swipeRevealLayoutPassbook.gmzPK.left + swipeRevealLayoutPassbook.vo5p9AUA.getWidth()), SwipeRevealLayoutPassbook.this.gmzPK.left);
            }
            if (i12 != 2) {
                return view.getLeft();
            }
            int iMin = Math.min(i10, swipeRevealLayoutPassbook.gmzPK.left);
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook2 = SwipeRevealLayoutPassbook.this;
            return Math.max(iMin, swipeRevealLayoutPassbook2.gmzPK.left - swipeRevealLayoutPassbook2.vo5p9AUA.getWidth());
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void osx7Pl0E(int i10, int i11) {
            super.osx7Pl0E(i10, i11);
            if (SwipeRevealLayoutPassbook.this.zigsCJW) {
                return;
            }
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook = SwipeRevealLayoutPassbook.this;
            int i12 = swipeRevealLayoutPassbook.ytgMq;
            boolean z10 = false;
            boolean z11 = i12 == 2 && i10 == 1;
            boolean z12 = i12 == 1 && i10 == 2;
            boolean z13 = i12 == 8 && i10 == 4;
            if (i12 == 4 && i10 == 8) {
                z10 = true;
            }
            if (z11 || z12 || z13 || z10) {
                swipeRevealLayoutPassbook.gzG2nSGx.eLbhX59K(swipeRevealLayoutPassbook.njNibPNp, i11);
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void q1ORKN(View view, float f10, float f11) {
            int i10 = (int) f10;
            int iRjljd6i = SwipeRevealLayoutPassbook.this.rjljd6i(i10);
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook = SwipeRevealLayoutPassbook.this;
            boolean z10 = iRjljd6i >= swipeRevealLayoutPassbook.ca3iT;
            int iRjljd6i2 = swipeRevealLayoutPassbook.rjljd6i(i10);
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook2 = SwipeRevealLayoutPassbook.this;
            boolean z11 = iRjljd6i2 <= (-swipeRevealLayoutPassbook2.ca3iT);
            int i11 = (int) f11;
            int iRjljd6i3 = swipeRevealLayoutPassbook2.rjljd6i(i11);
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook3 = SwipeRevealLayoutPassbook.this;
            boolean z12 = iRjljd6i3 <= (-swipeRevealLayoutPassbook3.ca3iT);
            int iRjljd6i4 = swipeRevealLayoutPassbook3.rjljd6i(i11);
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook4 = SwipeRevealLayoutPassbook.this;
            boolean z13 = iRjljd6i4 >= swipeRevealLayoutPassbook4.ca3iT;
            int halfwayPivotHorizontal = swipeRevealLayoutPassbook4.getHalfwayPivotHorizontal();
            int halfwayPivotVertical = SwipeRevealLayoutPassbook.this.getHalfwayPivotVertical();
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook5 = SwipeRevealLayoutPassbook.this;
            int i12 = swipeRevealLayoutPassbook5.ytgMq;
            if (i12 == 1) {
                if (z10) {
                    swipeRevealLayoutPassbook5.qLLw0g(true);
                    return;
                }
                if (z11) {
                    swipeRevealLayoutPassbook5.oZ7qYn(true);
                    return;
                } else if (swipeRevealLayoutPassbook5.njNibPNp.getLeft() < halfwayPivotHorizontal) {
                    SwipeRevealLayoutPassbook.this.oZ7qYn(true);
                    return;
                } else {
                    SwipeRevealLayoutPassbook.this.qLLw0g(true);
                    return;
                }
            }
            if (i12 == 2) {
                if (z10) {
                    swipeRevealLayoutPassbook5.oZ7qYn(true);
                    return;
                }
                if (z11) {
                    swipeRevealLayoutPassbook5.qLLw0g(true);
                    return;
                } else if (swipeRevealLayoutPassbook5.njNibPNp.getRight() < halfwayPivotHorizontal) {
                    SwipeRevealLayoutPassbook.this.qLLw0g(true);
                    return;
                } else {
                    SwipeRevealLayoutPassbook.this.oZ7qYn(true);
                    return;
                }
            }
            if (i12 == 4) {
                if (z12) {
                    swipeRevealLayoutPassbook5.oZ7qYn(true);
                    return;
                }
                if (z13) {
                    swipeRevealLayoutPassbook5.qLLw0g(true);
                    return;
                } else if (swipeRevealLayoutPassbook5.njNibPNp.getTop() < halfwayPivotVertical) {
                    SwipeRevealLayoutPassbook.this.oZ7qYn(true);
                    return;
                } else {
                    SwipeRevealLayoutPassbook.this.qLLw0g(true);
                    return;
                }
            }
            if (i12 != 8) {
                return;
            }
            if (z12) {
                swipeRevealLayoutPassbook5.qLLw0g(true);
                return;
            }
            if (z13) {
                swipeRevealLayoutPassbook5.oZ7qYn(true);
            } else if (swipeRevealLayoutPassbook5.njNibPNp.getBottom() < halfwayPivotVertical) {
                SwipeRevealLayoutPassbook.this.qLLw0g(true);
            } else {
                SwipeRevealLayoutPassbook.this.oZ7qYn(true);
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void qLLw0g(View view, int i10, int i11, int i12, int i13) {
            super.qLLw0g(view, i10, i11, i12, i13);
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook = SwipeRevealLayoutPassbook.this;
            if (swipeRevealLayoutPassbook.xnFvJEz == 1) {
                int i14 = swipeRevealLayoutPassbook.ytgMq;
                if (i14 == 1 || i14 == 2) {
                    swipeRevealLayoutPassbook.vo5p9AUA.offsetLeftAndRight(i12);
                } else {
                    swipeRevealLayoutPassbook.vo5p9AUA.offsetTopAndBottom(i13);
                }
            }
            int left = SwipeRevealLayoutPassbook.this.njNibPNp.getLeft();
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook2 = SwipeRevealLayoutPassbook.this;
            if (left == swipeRevealLayoutPassbook2.cOkM2) {
                swipeRevealLayoutPassbook2.njNibPNp.getTop();
                int i15 = SwipeRevealLayoutPassbook.this.sRtu3PUY;
            }
            SwipeRevealLayoutPassbook.this.getClass();
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook3 = SwipeRevealLayoutPassbook.this;
            swipeRevealLayoutPassbook3.cOkM2 = swipeRevealLayoutPassbook3.njNibPNp.getLeft();
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook4 = SwipeRevealLayoutPassbook.this;
            swipeRevealLayoutPassbook4.sRtu3PUY = swipeRevealLayoutPassbook4.njNibPNp.getTop();
            B7egvu.zlPyDfl(SwipeRevealLayoutPassbook.this);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public boolean uTIfLNK0(View view, int i10) {
            SwipeRevealLayoutPassbook.this.dNE3s = false;
            if (SwipeRevealLayoutPassbook.this.zigsCJW) {
                return false;
            }
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook = SwipeRevealLayoutPassbook.this;
            swipeRevealLayoutPassbook.gzG2nSGx.eLbhX59K(swipeRevealLayoutPassbook.njNibPNp, i10);
            return false;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void zPJpxWz(int i10) {
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook;
            int i11;
            super.zPJpxWz(i10);
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook2 = SwipeRevealLayoutPassbook.this;
            int i12 = swipeRevealLayoutPassbook2.bBHqyf;
            if (i10 == 0) {
                int i13 = swipeRevealLayoutPassbook2.ytgMq;
                if (i13 == 1 || i13 == 2) {
                    int left = swipeRevealLayoutPassbook2.njNibPNp.getLeft();
                    SwipeRevealLayoutPassbook swipeRevealLayoutPassbook3 = SwipeRevealLayoutPassbook.this;
                    if (left == swipeRevealLayoutPassbook3.gmzPK.left) {
                        swipeRevealLayoutPassbook3.bBHqyf = 0;
                    } else {
                        swipeRevealLayoutPassbook3.bBHqyf = 2;
                    }
                } else {
                    int top = swipeRevealLayoutPassbook2.njNibPNp.getTop();
                    SwipeRevealLayoutPassbook swipeRevealLayoutPassbook4 = SwipeRevealLayoutPassbook.this;
                    if (top == swipeRevealLayoutPassbook4.gmzPK.top) {
                        swipeRevealLayoutPassbook4.bBHqyf = 0;
                    } else {
                        swipeRevealLayoutPassbook4.bBHqyf = 2;
                    }
                }
            } else if (i10 == 1) {
                swipeRevealLayoutPassbook2.bBHqyf = 4;
            }
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook5 = SwipeRevealLayoutPassbook.this;
            if (swipeRevealLayoutPassbook5.lxTJQA == null || swipeRevealLayoutPassbook5.dNE3s || i12 == (i11 = (swipeRevealLayoutPassbook = SwipeRevealLayoutPassbook.this).bBHqyf)) {
                return;
            }
            swipeRevealLayoutPassbook.lxTJQA.a(i11);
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
            SwipeRevealLayoutPassbook.this.i2VlO = false;
            this.njNibPNp = false;
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            SwipeRevealLayoutPassbook.this.i2VlO = true;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            boolean z10 = true;
            SwipeRevealLayoutPassbook.this.i2VlO = true;
            if (SwipeRevealLayoutPassbook.this.getParent() != null) {
                if (!this.njNibPNp) {
                    boolean z11 = SwipeRevealLayoutPassbook.this.getDistToClosestEdge() >= SwipeRevealLayoutPassbook.this.vskcqLTQ;
                    if (z11) {
                        this.njNibPNp = true;
                    }
                    z10 = z11;
                }
                SwipeRevealLayoutPassbook.this.getParent().requestDisallowInterceptTouchEvent(z10);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void a(int i10);
    }

    public SwipeRevealLayoutPassbook(Context context) {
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
        this.lw3QOa = new MY3jR();
        this.qLTwSRg = 0.0f;
        this.kEFka3 = -1.0f;
        this.nhkrxQ = -1.0f;
        this.c7YX1WU9 = new AAnYcst();
        this.unpHX = 0;
        osx7Pl0E(context, null);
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

    @Override // android.view.View
    public void computeScroll() {
        if (this.gzG2nSGx.uYRSwDm(true)) {
            B7egvu.zlPyDfl(this);
        }
    }

    public final void dUI84(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.qLTwSRg = 0.0f;
        } else {
            this.qLTwSRg += (getDragEdge() == 1 || getDragEdge() == 2) ? Math.abs(motionEvent.getX() - this.kEFka3) : Math.abs(motionEvent.getY() - this.nhkrxQ);
        }
    }

    public int getDragEdge() {
        return this.ytgMq;
    }

    public int getMinFlingVelocity() {
        return this.ca3iT;
    }

    public void ivfTYNl() {
        this.dNE3s = true;
        this.gzG2nSGx.eszJ2B0a();
    }

    public boolean mTWLV() {
        return this.unpHX < 2;
    }

    public void oZ7qYn(boolean z10) {
        this.pz7TsV = false;
        this.dNE3s = false;
        if (z10) {
            this.bBHqyf = 1;
            l3ox0gl.RFQ3AA8 rfq3aa8 = this.gzG2nSGx;
            View view = this.njNibPNp;
            Rect rect = this.gmzPK;
            rfq3aa8.m7KrVcu(view, rect.left, rect.top);
            RFQ3AA8 rfq3aa9 = this.lxTJQA;
            if (rfq3aa9 != null) {
                rfq3aa9.a(this.bBHqyf);
            }
        } else {
            this.bBHqyf = 0;
            this.gzG2nSGx.eszJ2B0a();
            View view2 = this.njNibPNp;
            Rect rect2 = this.gmzPK;
            view2.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
            View view3 = this.vo5p9AUA;
            Rect rect3 = this.xINpNt2d;
            view3.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        View view4 = this.njNibPNp;
        if (view4 != null) {
            view4.setImportantForAccessibility(1);
        }
        View view5 = this.vo5p9AUA;
        if (view5 != null) {
            view5.setImportantForAccessibility(4);
        }
        B7egvu.zlPyDfl(this);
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
        if (uTIfLNK0()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.gzG2nSGx.z3luKc(motionEvent);
        this.aunfN.eszJ2B0a(motionEvent);
        dUI84(motionEvent);
        boolean zQ1ORKN = q1ORKN(motionEvent);
        boolean z10 = this.gzG2nSGx.nyeBEo() == 2;
        boolean z11 = this.gzG2nSGx.nyeBEo() == 0 && this.i2VlO;
        this.kEFka3 = motionEvent.getX();
        this.nhkrxQ = motionEvent.getY();
        return !zQ1ORKN && (z10 || z11);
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
        zPJpxWz();
        if (this.pz7TsV) {
            qLLw0g(false);
        } else {
            oZ7qYn(false);
        }
        this.cOkM2 = this.njNibPNp.getLeft();
        this.sRtu3PUY = this.njNibPNp.getTop();
        this.unpHX++;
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
        int iMax2 = 0;
        for (int i12 = 1; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            measureChild(childAt, i10, i11);
            iMax2 = Math.max(childAt.getMeasuredWidth(), iMax2);
            iMax = Math.max(childAt.getMeasuredHeight(), iMax);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax2, mode);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax, mode2);
        int size = View.MeasureSpec.getSize(iMakeMeasureSpec);
        int size2 = View.MeasureSpec.getSize(iMakeMeasureSpec2);
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt2 = getChildAt(childCount);
            ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
            if (layoutParams2 != null) {
                if (childCount == 0) {
                    childAt2.setMinimumHeight(iMax);
                } else if (layoutParams2.height == -1) {
                    childAt2.setMinimumHeight(size2);
                }
                if (layoutParams2.width == -1) {
                    childAt2.setMinimumWidth(size);
                }
            }
            if (childCount != 0) {
                measureChild(childAt2, iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax2 = Math.max(childAt2.getMeasuredWidth(), iMax2);
            } else {
                measureChild(childAt2, iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(iMax, 1073741824));
            }
        }
        int paddingLeft = iMax2 + getPaddingLeft() + getPaddingRight();
        int paddingTop = iMax + getPaddingTop() + getPaddingBottom();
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
        this.aunfN.eszJ2B0a(motionEvent);
        this.gzG2nSGx.z3luKc(motionEvent);
        return true;
    }

    public final void osx7Pl0E(Context context, AttributeSet attributeSet) {
        if (attributeSet != null && context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, MsY3Fb1M.WalletSwipeRevealLayoutPassbook, 0, 0);
            this.ytgMq = typedArrayObtainStyledAttributes.getInteger(MsY3Fb1M.WalletSwipeRevealLayoutPassbook_walletdragEdgeSRLP, 1);
            this.ca3iT = typedArrayObtainStyledAttributes.getInteger(MsY3Fb1M.WalletSwipeRevealLayoutPassbook_walletflingVelocitySRLP, 300);
            this.xnFvJEz = typedArrayObtainStyledAttributes.getInteger(MsY3Fb1M.WalletSwipeRevealLayoutPassbook_walletmodeSRLP, 0);
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.WalletSwipeRevealLayoutPassbook_walletminDistRequestDisallowParentSRLP, zDWsfFRp(1));
        }
        l3ox0gl.RFQ3AA8 rfq3aa8Yxejkub = l3ox0gl.RFQ3AA8.yxejkub(this, 1.0f, this.c7YX1WU9);
        this.gzG2nSGx = rfq3aa8Yxejkub;
        rfq3aa8Yxejkub.ydGaB1bU(15);
        this.aunfN = new O5Z56VT6(context, this.lw3QOa);
    }

    public final boolean q1ORKN(MotionEvent motionEvent) {
        return uYRSwDm(motionEvent) && !yxejkub();
    }

    public void qLLw0g(boolean z10) {
        this.pz7TsV = true;
        this.dNE3s = false;
        if (z10) {
            this.bBHqyf = 3;
            l3ox0gl.RFQ3AA8 rfq3aa8 = this.gzG2nSGx;
            View view = this.njNibPNp;
            Rect rect = this.zYD7SXW6;
            rfq3aa8.m7KrVcu(view, rect.left, rect.top);
            RFQ3AA8 rfq3aa9 = this.lxTJQA;
            if (rfq3aa9 != null) {
                rfq3aa9.a(this.bBHqyf);
            }
        } else {
            this.bBHqyf = 2;
            this.gzG2nSGx.eszJ2B0a();
            View view2 = this.njNibPNp;
            Rect rect2 = this.zYD7SXW6;
            view2.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
            View view3 = this.vo5p9AUA;
            Rect rect3 = this.fdmP9GD;
            view3.layout(rect3.left, rect3.top, rect3.right, rect3.bottom);
        }
        View view4 = this.vo5p9AUA;
        if (view4 != null) {
            view4.setImportantForAccessibility(1);
        }
        View view5 = this.njNibPNp;
        if (view5 != null) {
            view5.setImportantForAccessibility(4);
        }
        B7egvu.zlPyDfl(this);
    }

    public final int rjljd6i(int i10) {
        return (int) (i10 / (getContext().getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public void setDragEdge(int i10) {
        this.ytgMq = i10;
    }

    public void setDragStateChangeListener(RFQ3AA8 rfq3aa8) {
        this.lxTJQA = rfq3aa8;
    }

    public void setLockDrag(boolean z10) {
        this.zigsCJW = z10;
    }

    public void setMinFlingVelocity(int i10) {
        this.ca3iT = i10;
    }

    public boolean uTIfLNK0() {
        return this.zigsCJW;
    }

    public final boolean uYRSwDm(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        return ((((float) this.njNibPNp.getTop()) > y10 ? 1 : (((float) this.njNibPNp.getTop()) == y10 ? 0 : -1)) <= 0 && (y10 > ((float) this.njNibPNp.getBottom()) ? 1 : (y10 == ((float) this.njNibPNp.getBottom()) ? 0 : -1)) <= 0) && ((((float) this.njNibPNp.getLeft()) > x10 ? 1 : (((float) this.njNibPNp.getLeft()) == x10 ? 0 : -1)) <= 0 && (x10 > ((float) this.njNibPNp.getRight()) ? 1 : (x10 == ((float) this.njNibPNp.getRight()) ? 0 : -1)) <= 0);
    }

    public final boolean yxejkub() {
        return this.qLTwSRg >= ((float) this.gzG2nSGx.eTQUrp());
    }

    public final int zDWsfFRp(int i10) {
        return (int) (i10 * (getContext().getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public final void zPJpxWz() {
        this.gmzPK.set(this.njNibPNp.getLeft(), this.njNibPNp.getTop(), this.njNibPNp.getRight(), this.njNibPNp.getBottom());
        this.xINpNt2d.set(this.vo5p9AUA.getLeft(), this.vo5p9AUA.getTop(), this.vo5p9AUA.getRight(), this.vo5p9AUA.getBottom());
        this.zYD7SXW6.set(getMainOpenLeft(), getMainOpenTop(), getMainOpenLeft() + this.njNibPNp.getWidth(), getMainOpenTop() + this.njNibPNp.getHeight());
        this.fdmP9GD.set(getSecOpenLeft(), getSecOpenTop(), getSecOpenLeft() + this.vo5p9AUA.getWidth(), getSecOpenTop() + this.vo5p9AUA.getHeight());
    }

    public SwipeRevealLayoutPassbook(Context context, AttributeSet attributeSet) {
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
        this.lw3QOa = new MY3jR();
        this.qLTwSRg = 0.0f;
        this.kEFka3 = -1.0f;
        this.nhkrxQ = -1.0f;
        this.c7YX1WU9 = new AAnYcst();
        this.unpHX = 0;
        osx7Pl0E(context, attributeSet);
    }

    public void setSwipeListener(LNd998w lNd998w) {
    }

    public SwipeRevealLayoutPassbook(Context context, AttributeSet attributeSet, int i10) {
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
        this.lw3QOa = new MY3jR();
        this.qLTwSRg = 0.0f;
        this.kEFka3 = -1.0f;
        this.nhkrxQ = -1.0f;
        this.c7YX1WU9 = new AAnYcst();
        this.unpHX = 0;
    }
}
