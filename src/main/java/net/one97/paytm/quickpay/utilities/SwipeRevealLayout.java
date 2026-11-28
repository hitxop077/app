package net.one97.paytm.quickpay.utilities;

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
import net.one97.paytm.NkLCk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class SwipeRevealLayout extends ViewGroup {
    public RFQ3AA8 aunfN;
    public int bBHqyf;
    public final GestureDetector.OnGestureListener c7YX1WU9;
    public int cOkM2;
    public int ca3iT;
    public volatile boolean dNE3s;
    public Rect fdmP9GD;
    public Rect gmzPK;
    public O5Z56VT6 gzG2nSGx;
    public volatile boolean i2VlO;
    public float kEFka3;
    public float lw3QOa;
    public int lxTJQA;
    public l3ox0gl.RFQ3AA8 nhkrxQ;
    public View njNibPNp;
    public boolean pz7TsV;
    public float qLTwSRg;
    public int sRtu3PUY;
    public final l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 unpHX;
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
            int i12 = SwipeRevealLayout.this.ytgMq;
            if (i12 != 4) {
                return i12 != 8 ? view.getTop() : Math.max(Math.min(i10, SwipeRevealLayout.this.gmzPK.top), SwipeRevealLayout.this.gmzPK.top - SwipeRevealLayout.this.vo5p9AUA.getHeight());
            }
            return Math.max(Math.min(i10, SwipeRevealLayout.this.gmzPK.top + SwipeRevealLayout.this.vo5p9AUA.getHeight()), SwipeRevealLayout.this.gmzPK.top);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int eszJ2B0a(View view, int i10, int i11) {
            int i12 = SwipeRevealLayout.this.ytgMq;
            if (i12 != 1) {
                return i12 != 2 ? view.getLeft() : Math.max(Math.min(i10, SwipeRevealLayout.this.gmzPK.left), SwipeRevealLayout.this.gmzPK.left - SwipeRevealLayout.this.vo5p9AUA.getWidth());
            }
            return Math.max(Math.min(i10, SwipeRevealLayout.this.gmzPK.left + SwipeRevealLayout.this.vo5p9AUA.getWidth()), SwipeRevealLayout.this.gmzPK.left);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void osx7Pl0E(int i10, int i11) {
            super.osx7Pl0E(i10, i11);
            if (SwipeRevealLayout.this.zigsCJW) {
                return;
            }
            boolean z10 = false;
            boolean z11 = SwipeRevealLayout.this.ytgMq == 2 && i10 == 1;
            boolean z12 = SwipeRevealLayout.this.ytgMq == 1 && i10 == 2;
            boolean z13 = SwipeRevealLayout.this.ytgMq == 8 && i10 == 4;
            if (SwipeRevealLayout.this.ytgMq == 4 && i10 == 8) {
                z10 = true;
            }
            if (z11 || z12 || z13 || z10) {
                SwipeRevealLayout.this.nhkrxQ.eLbhX59K(SwipeRevealLayout.this.njNibPNp, i11);
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void q1ORKN(View view, float f10, float f11) {
            int i10 = (int) f10;
            boolean z10 = SwipeRevealLayout.this.ceTXybVl(i10) >= SwipeRevealLayout.this.ca3iT;
            boolean z11 = SwipeRevealLayout.this.ceTXybVl(i10) <= (-SwipeRevealLayout.this.ca3iT);
            int i11 = (int) f11;
            boolean z12 = SwipeRevealLayout.this.ceTXybVl(i11) <= (-SwipeRevealLayout.this.ca3iT);
            boolean z13 = SwipeRevealLayout.this.ceTXybVl(i11) >= SwipeRevealLayout.this.ca3iT;
            int halfwayPivotHorizontal = SwipeRevealLayout.this.getHalfwayPivotHorizontal();
            int halfwayPivotVertical = SwipeRevealLayout.this.getHalfwayPivotVertical();
            int i12 = SwipeRevealLayout.this.ytgMq;
            if (i12 == 1) {
                if (z10) {
                    SwipeRevealLayout.this.egsKh(true);
                    return;
                }
                if (z11) {
                    SwipeRevealLayout.this.eTQUrp(true);
                    return;
                } else if (SwipeRevealLayout.this.njNibPNp.getLeft() < halfwayPivotHorizontal) {
                    SwipeRevealLayout.this.eTQUrp(true);
                    return;
                } else {
                    SwipeRevealLayout.this.egsKh(true);
                    return;
                }
            }
            if (i12 == 2) {
                if (z10) {
                    SwipeRevealLayout.this.eTQUrp(true);
                    return;
                }
                if (z11) {
                    SwipeRevealLayout.this.egsKh(true);
                    return;
                } else if (SwipeRevealLayout.this.njNibPNp.getRight() < halfwayPivotHorizontal) {
                    SwipeRevealLayout.this.egsKh(true);
                    return;
                } else {
                    SwipeRevealLayout.this.eTQUrp(true);
                    return;
                }
            }
            if (i12 == 4) {
                if (z12) {
                    SwipeRevealLayout.this.eTQUrp(true);
                    return;
                }
                if (z13) {
                    SwipeRevealLayout.this.egsKh(true);
                    return;
                } else if (SwipeRevealLayout.this.njNibPNp.getTop() < halfwayPivotVertical) {
                    SwipeRevealLayout.this.eTQUrp(true);
                    return;
                } else {
                    SwipeRevealLayout.this.egsKh(true);
                    return;
                }
            }
            if (i12 != 8) {
                return;
            }
            if (z12) {
                SwipeRevealLayout.this.egsKh(true);
                return;
            }
            if (z13) {
                SwipeRevealLayout.this.eTQUrp(true);
            } else if (SwipeRevealLayout.this.njNibPNp.getBottom() < halfwayPivotVertical) {
                SwipeRevealLayout.this.egsKh(true);
            } else {
                SwipeRevealLayout.this.eTQUrp(true);
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void qLLw0g(View view, int i10, int i11, int i12, int i13) {
            super.qLLw0g(view, i10, i11, i12, i13);
            if (SwipeRevealLayout.this.xnFvJEz == 1) {
                if (SwipeRevealLayout.this.ytgMq == 1 || SwipeRevealLayout.this.ytgMq == 2) {
                    SwipeRevealLayout.this.vo5p9AUA.offsetLeftAndRight(i12);
                } else {
                    SwipeRevealLayout.this.vo5p9AUA.offsetTopAndBottom(i13);
                }
            }
            if (SwipeRevealLayout.this.njNibPNp.getLeft() == SwipeRevealLayout.this.cOkM2) {
                SwipeRevealLayout.this.njNibPNp.getTop();
                int unused = SwipeRevealLayout.this.sRtu3PUY;
            }
            SwipeRevealLayout.yxejkub(SwipeRevealLayout.this);
            SwipeRevealLayout swipeRevealLayout = SwipeRevealLayout.this;
            swipeRevealLayout.cOkM2 = swipeRevealLayout.njNibPNp.getLeft();
            SwipeRevealLayout swipeRevealLayout2 = SwipeRevealLayout.this;
            swipeRevealLayout2.sRtu3PUY = swipeRevealLayout2.njNibPNp.getTop();
            B7egvu.zlPyDfl(SwipeRevealLayout.this);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public boolean uTIfLNK0(View view, int i10) {
            SwipeRevealLayout.this.dNE3s = false;
            if (SwipeRevealLayout.this.zigsCJW) {
                return false;
            }
            SwipeRevealLayout.this.nhkrxQ.eLbhX59K(SwipeRevealLayout.this.njNibPNp, i10);
            return true;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void zPJpxWz(int i10) {
            super.zPJpxWz(i10);
            int i11 = SwipeRevealLayout.this.bBHqyf;
            if (i10 != 0) {
                if (i10 == 1) {
                    SwipeRevealLayout.this.bBHqyf = 4;
                }
            } else if (SwipeRevealLayout.this.ytgMq == 1 || SwipeRevealLayout.this.ytgMq == 2) {
                if (SwipeRevealLayout.this.njNibPNp.getLeft() == SwipeRevealLayout.this.gmzPK.left) {
                    SwipeRevealLayout.this.bBHqyf = 0;
                } else {
                    SwipeRevealLayout.this.bBHqyf = 2;
                }
            } else if (SwipeRevealLayout.this.njNibPNp.getTop() == SwipeRevealLayout.this.gmzPK.top) {
                SwipeRevealLayout.this.bBHqyf = 0;
            } else {
                SwipeRevealLayout.this.bBHqyf = 2;
            }
            if (SwipeRevealLayout.this.aunfN == null || SwipeRevealLayout.this.dNE3s || i11 == SwipeRevealLayout.this.bBHqyf) {
                return;
            }
            SwipeRevealLayout.this.aunfN.eszJ2B0a(SwipeRevealLayout.this.bBHqyf);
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
            SwipeRevealLayout.this.i2VlO = false;
            this.njNibPNp = false;
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            SwipeRevealLayout.this.i2VlO = true;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            boolean z10 = true;
            SwipeRevealLayout.this.i2VlO = true;
            if (SwipeRevealLayout.this.getParent() != null) {
                if (!this.njNibPNp) {
                    boolean z11 = SwipeRevealLayout.this.getDistToClosestEdge() >= SwipeRevealLayout.this.vskcqLTQ;
                    if (z11) {
                        this.njNibPNp = true;
                    }
                    z10 = z11;
                }
                SwipeRevealLayout.this.getParent().requestDisallowInterceptTouchEvent(z10);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void eszJ2B0a(int i10);
    }

    public SwipeRevealLayout(Context context) {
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
        this.lxTJQA = 0;
        this.c7YX1WU9 = new MY3jR();
        this.unpHX = new AAnYcst();
        jdF33N(context, null);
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

    public static /* bridge */ /* synthetic */ LNd998w yxejkub(SwipeRevealLayout swipeRevealLayout) {
        swipeRevealLayout.getClass();
        return null;
    }

    public final int ceTXybVl(int i10) {
        return (int) (i10 / (getContext().getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.nhkrxQ.uYRSwDm(true)) {
            B7egvu.zlPyDfl(this);
        }
    }

    public final boolean d3penA() {
        return this.lw3QOa >= ((float) this.nhkrxQ.eTQUrp());
    }

    public void eImdmIyv() {
        this.dNE3s = true;
        this.nhkrxQ.eszJ2B0a();
    }

    public void eTQUrp(boolean z10) {
        this.pz7TsV = false;
        this.dNE3s = false;
        if (z10) {
            this.bBHqyf = 1;
            l3ox0gl.RFQ3AA8 rfq3aa8 = this.nhkrxQ;
            View view = this.njNibPNp;
            Rect rect = this.gmzPK;
            rfq3aa8.m7KrVcu(view, rect.left, rect.top);
            RFQ3AA8 rfq3aa9 = this.aunfN;
            if (rfq3aa9 != null) {
                rfq3aa9.eszJ2B0a(this.bBHqyf);
            }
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
        B7egvu.zlPyDfl(this);
    }

    public void egsKh(boolean z10) {
        this.pz7TsV = true;
        this.dNE3s = false;
        if (z10) {
            this.bBHqyf = 3;
            l3ox0gl.RFQ3AA8 rfq3aa8 = this.nhkrxQ;
            View view = this.njNibPNp;
            Rect rect = this.zYD7SXW6;
            rfq3aa8.m7KrVcu(view, rect.left, rect.top);
            RFQ3AA8 rfq3aa9 = this.aunfN;
            if (rfq3aa9 != null) {
                rfq3aa9.eszJ2B0a(this.bBHqyf);
            }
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
        B7egvu.zlPyDfl(this);
    }

    public boolean f4bPf() {
        return this.lxTJQA < 2;
    }

    public boolean fk0tr() {
        return this.zigsCJW;
    }

    public final void gA0EO() {
        this.gmzPK.set(this.njNibPNp.getLeft(), this.njNibPNp.getTop(), this.njNibPNp.getRight(), this.njNibPNp.getBottom());
        this.xINpNt2d.set(this.vo5p9AUA.getLeft(), this.vo5p9AUA.getTop(), this.vo5p9AUA.getRight(), this.vo5p9AUA.getBottom());
        this.zYD7SXW6.set(getMainOpenLeft(), getMainOpenTop(), getMainOpenLeft() + this.njNibPNp.getWidth(), getMainOpenTop() + this.njNibPNp.getHeight());
        this.fdmP9GD.set(getSecOpenLeft(), getSecOpenTop(), getSecOpenLeft() + this.vo5p9AUA.getWidth(), getSecOpenTop() + this.vo5p9AUA.getHeight());
    }

    public int getDragEdge() {
        return this.ytgMq;
    }

    public int getMinFlingVelocity() {
        return this.ca3iT;
    }

    public final void jdF33N(Context context, AttributeSet attributeSet) {
        if (attributeSet != null && context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, NkLCk.SwipeRevealLayout, 0, 0);
            this.ytgMq = typedArrayObtainStyledAttributes.getInteger(0, 1);
            this.ca3iT = typedArrayObtainStyledAttributes.getInteger(4, 300);
            this.xnFvJEz = typedArrayObtainStyledAttributes.getInteger(7, 0);
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, wtGiK9b(1));
        }
        l3ox0gl.RFQ3AA8 rfq3aa8Yxejkub = l3ox0gl.RFQ3AA8.yxejkub(this, 1.0f, this.unpHX);
        this.nhkrxQ = rfq3aa8Yxejkub;
        rfq3aa8Yxejkub.ydGaB1bU(15);
        this.gzG2nSGx = new O5Z56VT6(context, this.c7YX1WU9);
    }

    public final void mK94T(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.lw3QOa = 0.0f;
        } else {
            this.lw3QOa += (getDragEdge() == 1 || getDragEdge() == 2) ? Math.abs(motionEvent.getX() - this.qLTwSRg) : Math.abs(motionEvent.getY() - this.kEFka3);
        }
    }

    public final boolean nyeBEo(MotionEvent motionEvent) {
        return z3luKc(motionEvent) && !d3penA();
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
        if (fk0tr()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.nhkrxQ.z3luKc(motionEvent);
        this.gzG2nSGx.eszJ2B0a(motionEvent);
        mK94T(motionEvent);
        boolean zNyeBEo = nyeBEo(motionEvent);
        boolean z10 = this.nhkrxQ.nyeBEo() == 2;
        boolean z11 = this.nhkrxQ.nyeBEo() == 0 && this.i2VlO;
        this.qLTwSRg = motionEvent.getX();
        this.kEFka3 = motionEvent.getY();
        return !zNyeBEo && (z10 || z11);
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
        gA0EO();
        if (this.pz7TsV) {
            egsKh(false);
        } else {
            eTQUrp(false);
        }
        this.cOkM2 = this.njNibPNp.getLeft();
        this.sRtu3PUY = this.njNibPNp.getTop();
        this.lxTJQA++;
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
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            measureChild(childAt, i10, i11);
            iMax = Math.max(childAt.getMeasuredWidth(), iMax);
            iMax2 = Math.max(childAt.getMeasuredHeight(), iMax2);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, mode);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, mode2);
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
            iMax2 = Math.max(childAt2.getMeasuredHeight(), iMax2);
        }
        int paddingLeft = iMax + getPaddingLeft() + getPaddingRight();
        int paddingTop = iMax2 + getPaddingTop() + getPaddingBottom();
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

    public void setDragStateChangeListener(RFQ3AA8 rfq3aa8) {
        this.aunfN = rfq3aa8;
    }

    public void setLockDrag(boolean z10) {
        this.zigsCJW = z10;
    }

    public void setMinFlingVelocity(int i10) {
        this.ca3iT = i10;
    }

    public final int wtGiK9b(int i10) {
        return (int) (i10 * (getContext().getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public final boolean z3luKc(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        return ((((float) this.njNibPNp.getTop()) > y10 ? 1 : (((float) this.njNibPNp.getTop()) == y10 ? 0 : -1)) <= 0 && (y10 > ((float) this.njNibPNp.getBottom()) ? 1 : (y10 == ((float) this.njNibPNp.getBottom()) ? 0 : -1)) <= 0) && ((((float) this.njNibPNp.getLeft()) > x10 ? 1 : (((float) this.njNibPNp.getLeft()) == x10 ? 0 : -1)) <= 0 && (x10 > ((float) this.njNibPNp.getRight()) ? 1 : (x10 == ((float) this.njNibPNp.getRight()) ? 0 : -1)) <= 0);
    }

    public SwipeRevealLayout(Context context, AttributeSet attributeSet) {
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
        this.lxTJQA = 0;
        this.c7YX1WU9 = new MY3jR();
        this.unpHX = new AAnYcst();
        jdF33N(context, attributeSet);
    }

    public void setSwipeListener(LNd998w lNd998w) {
    }

    public SwipeRevealLayout(Context context, AttributeSet attributeSet, int i10) {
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
        this.lxTJQA = 0;
        this.c7YX1WU9 = new MY3jR();
        this.unpHX = new AAnYcst();
    }
}
