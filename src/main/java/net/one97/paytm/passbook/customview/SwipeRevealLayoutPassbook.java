package net.one97.paytm.passbook.customview;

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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SwipeRevealLayoutPassbook extends ViewGroup {
    public O5Z56VT6 aunfN;
    public int bBHqyf;
    public int c7YX1WU9;
    public int cOkM2;
    public int ca3iT;
    public volatile boolean dNE3s;
    public Rect fdmP9GD;
    public Rect gmzPK;
    public l3ox0gl.RFQ3AA8 gzG2nSGx;
    public volatile boolean i2VlO;
    public float kEFka3;
    public final GestureDetector.OnGestureListener lw3QOa;
    public final l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 lxTJQA;
    public float nhkrxQ;
    public View njNibPNp;
    public boolean pz7TsV;
    public float qLTwSRg;
    public int sRtu3PUY;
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
            int i12 = SwipeRevealLayoutPassbook.this.ytgMq;
            if (i12 != 4) {
                return i12 != 8 ? view.getTop() : Math.max(Math.min(i10, SwipeRevealLayoutPassbook.this.gmzPK.top), SwipeRevealLayoutPassbook.this.gmzPK.top - SwipeRevealLayoutPassbook.this.vo5p9AUA.getHeight());
            }
            return Math.max(Math.min(i10, SwipeRevealLayoutPassbook.this.gmzPK.top + SwipeRevealLayoutPassbook.this.vo5p9AUA.getHeight()), SwipeRevealLayoutPassbook.this.gmzPK.top);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int eszJ2B0a(View view, int i10, int i11) {
            int i12 = SwipeRevealLayoutPassbook.this.ytgMq;
            if (i12 != 1) {
                return i12 != 2 ? view.getLeft() : Math.max(Math.min(i10, SwipeRevealLayoutPassbook.this.gmzPK.left), SwipeRevealLayoutPassbook.this.gmzPK.left - SwipeRevealLayoutPassbook.this.vo5p9AUA.getWidth());
            }
            return Math.max(Math.min(i10, SwipeRevealLayoutPassbook.this.gmzPK.left + SwipeRevealLayoutPassbook.this.vo5p9AUA.getWidth()), SwipeRevealLayoutPassbook.this.gmzPK.left);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void osx7Pl0E(int i10, int i11) {
            super.osx7Pl0E(i10, i11);
            if (SwipeRevealLayoutPassbook.this.zigsCJW) {
                return;
            }
            boolean z10 = false;
            boolean z11 = SwipeRevealLayoutPassbook.this.ytgMq == 2 && i10 == 1;
            boolean z12 = SwipeRevealLayoutPassbook.this.ytgMq == 1 && i10 == 2;
            boolean z13 = SwipeRevealLayoutPassbook.this.ytgMq == 8 && i10 == 4;
            if (SwipeRevealLayoutPassbook.this.ytgMq == 4 && i10 == 8) {
                z10 = true;
            }
            if (z11 || z12 || z13 || z10) {
                SwipeRevealLayoutPassbook.this.gzG2nSGx.eLbhX59K(SwipeRevealLayoutPassbook.this.njNibPNp, i11);
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void q1ORKN(View view, float f10, float f11) {
            int i10 = (int) f10;
            boolean z10 = SwipeRevealLayoutPassbook.this.z3luKc(i10) >= SwipeRevealLayoutPassbook.this.ca3iT;
            boolean z11 = SwipeRevealLayoutPassbook.this.z3luKc(i10) <= (-SwipeRevealLayoutPassbook.this.ca3iT);
            int i11 = (int) f11;
            boolean z12 = SwipeRevealLayoutPassbook.this.z3luKc(i11) <= (-SwipeRevealLayoutPassbook.this.ca3iT);
            boolean z13 = SwipeRevealLayoutPassbook.this.z3luKc(i11) >= SwipeRevealLayoutPassbook.this.ca3iT;
            int halfwayPivotHorizontal = SwipeRevealLayoutPassbook.this.getHalfwayPivotHorizontal();
            int halfwayPivotVertical = SwipeRevealLayoutPassbook.this.getHalfwayPivotVertical();
            int i12 = SwipeRevealLayoutPassbook.this.ytgMq;
            if (i12 == 1) {
                if (z10) {
                    SwipeRevealLayoutPassbook.this.fk0tr(true);
                    return;
                }
                if (z11) {
                    SwipeRevealLayoutPassbook.this.eImdmIyv(true);
                    return;
                } else if (SwipeRevealLayoutPassbook.this.njNibPNp.getLeft() < halfwayPivotHorizontal) {
                    SwipeRevealLayoutPassbook.this.eImdmIyv(true);
                    return;
                } else {
                    SwipeRevealLayoutPassbook.this.fk0tr(true);
                    return;
                }
            }
            if (i12 == 2) {
                if (z10) {
                    SwipeRevealLayoutPassbook.this.eImdmIyv(true);
                    return;
                }
                if (z11) {
                    SwipeRevealLayoutPassbook.this.fk0tr(true);
                    return;
                } else if (SwipeRevealLayoutPassbook.this.njNibPNp.getRight() < halfwayPivotHorizontal) {
                    SwipeRevealLayoutPassbook.this.fk0tr(true);
                    return;
                } else {
                    SwipeRevealLayoutPassbook.this.eImdmIyv(true);
                    return;
                }
            }
            if (i12 == 4) {
                if (z12) {
                    SwipeRevealLayoutPassbook.this.eImdmIyv(true);
                    return;
                }
                if (z13) {
                    SwipeRevealLayoutPassbook.this.fk0tr(true);
                    return;
                } else if (SwipeRevealLayoutPassbook.this.njNibPNp.getTop() < halfwayPivotVertical) {
                    SwipeRevealLayoutPassbook.this.eImdmIyv(true);
                    return;
                } else {
                    SwipeRevealLayoutPassbook.this.fk0tr(true);
                    return;
                }
            }
            if (i12 != 8) {
                return;
            }
            if (z12) {
                SwipeRevealLayoutPassbook.this.fk0tr(true);
                return;
            }
            if (z13) {
                SwipeRevealLayoutPassbook.this.eImdmIyv(true);
            } else if (SwipeRevealLayoutPassbook.this.njNibPNp.getBottom() < halfwayPivotVertical) {
                SwipeRevealLayoutPassbook.this.fk0tr(true);
            } else {
                SwipeRevealLayoutPassbook.this.eImdmIyv(true);
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void qLLw0g(View view, int i10, int i11, int i12, int i13) {
            super.qLLw0g(view, i10, i11, i12, i13);
            if (SwipeRevealLayoutPassbook.this.xnFvJEz == 1) {
                if (SwipeRevealLayoutPassbook.this.ytgMq == 1 || SwipeRevealLayoutPassbook.this.ytgMq == 2) {
                    SwipeRevealLayoutPassbook.this.vo5p9AUA.offsetLeftAndRight(i12);
                } else {
                    SwipeRevealLayoutPassbook.this.vo5p9AUA.offsetTopAndBottom(i13);
                }
            }
            if (SwipeRevealLayoutPassbook.this.njNibPNp.getLeft() == SwipeRevealLayoutPassbook.this.cOkM2) {
                SwipeRevealLayoutPassbook.this.njNibPNp.getTop();
                int unused = SwipeRevealLayoutPassbook.this.sRtu3PUY;
            }
            SwipeRevealLayoutPassbook.uYRSwDm(SwipeRevealLayoutPassbook.this);
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook = SwipeRevealLayoutPassbook.this;
            swipeRevealLayoutPassbook.cOkM2 = swipeRevealLayoutPassbook.njNibPNp.getLeft();
            SwipeRevealLayoutPassbook swipeRevealLayoutPassbook2 = SwipeRevealLayoutPassbook.this;
            swipeRevealLayoutPassbook2.sRtu3PUY = swipeRevealLayoutPassbook2.njNibPNp.getTop();
            B7egvu.zlPyDfl(SwipeRevealLayoutPassbook.this);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public boolean uTIfLNK0(View view, int i10) {
            SwipeRevealLayoutPassbook.this.dNE3s = false;
            if (SwipeRevealLayoutPassbook.this.zigsCJW) {
                return false;
            }
            SwipeRevealLayoutPassbook.this.gzG2nSGx.eLbhX59K(SwipeRevealLayoutPassbook.this.njNibPNp, i10);
            return false;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void zPJpxWz(int i10) {
            super.zPJpxWz(i10);
            int unused = SwipeRevealLayoutPassbook.this.bBHqyf;
            if (i10 != 0) {
                if (i10 == 1) {
                    SwipeRevealLayoutPassbook.this.bBHqyf = 4;
                }
            } else if (SwipeRevealLayoutPassbook.this.ytgMq == 1 || SwipeRevealLayoutPassbook.this.ytgMq == 2) {
                if (SwipeRevealLayoutPassbook.this.njNibPNp.getLeft() == SwipeRevealLayoutPassbook.this.gmzPK.left) {
                    SwipeRevealLayoutPassbook.this.bBHqyf = 0;
                } else {
                    SwipeRevealLayoutPassbook.this.bBHqyf = 2;
                }
            } else if (SwipeRevealLayoutPassbook.this.njNibPNp.getTop() == SwipeRevealLayoutPassbook.this.gmzPK.top) {
                SwipeRevealLayoutPassbook.this.bBHqyf = 0;
            } else {
                SwipeRevealLayoutPassbook.this.bBHqyf = 2;
            }
            SwipeRevealLayoutPassbook.eLbhX59K(SwipeRevealLayoutPassbook.this);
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
        this.lxTJQA = new AAnYcst();
        this.c7YX1WU9 = 0;
        nyeBEo(context, null);
    }

    public static /* bridge */ /* synthetic */ RFQ3AA8 eLbhX59K(SwipeRevealLayoutPassbook swipeRevealLayoutPassbook) {
        swipeRevealLayoutPassbook.getClass();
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

    public static /* bridge */ /* synthetic */ LNd998w uYRSwDm(SwipeRevealLayoutPassbook swipeRevealLayoutPassbook) {
        swipeRevealLayoutPassbook.getClass();
        return null;
    }

    public final void c1pvtY(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.qLTwSRg = 0.0f;
        } else {
            this.qLTwSRg += (getDragEdge() == 1 || getDragEdge() == 2) ? Math.abs(motionEvent.getX() - this.kEFka3) : Math.abs(motionEvent.getY() - this.nhkrxQ);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.gzG2nSGx.uYRSwDm(true)) {
            B7egvu.zlPyDfl(this);
        }
    }

    public void eImdmIyv(boolean z10) {
        this.pz7TsV = false;
        this.dNE3s = false;
        if (z10) {
            this.bBHqyf = 1;
            l3ox0gl.RFQ3AA8 rfq3aa8 = this.gzG2nSGx;
            View view = this.njNibPNp;
            Rect rect = this.gmzPK;
            rfq3aa8.m7KrVcu(view, rect.left, rect.top);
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
        B7egvu.zlPyDfl(this);
    }

    public final int eTQUrp(int i10) {
        return (int) (i10 * (getContext().getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public final boolean egsKh() {
        return this.qLTwSRg >= ((float) this.gzG2nSGx.eTQUrp());
    }

    public void fk0tr(boolean z10) {
        this.pz7TsV = true;
        this.dNE3s = false;
        if (z10) {
            this.bBHqyf = 3;
            l3ox0gl.RFQ3AA8 rfq3aa8 = this.gzG2nSGx;
            View view = this.njNibPNp;
            Rect rect = this.zYD7SXW6;
            rfq3aa8.m7KrVcu(view, rect.left, rect.top);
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
        B7egvu.zlPyDfl(this);
    }

    public final boolean gA0EO(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        return ((((float) this.njNibPNp.getTop()) > y10 ? 1 : (((float) this.njNibPNp.getTop()) == y10 ? 0 : -1)) <= 0 && (y10 > ((float) this.njNibPNp.getBottom()) ? 1 : (y10 == ((float) this.njNibPNp.getBottom()) ? 0 : -1)) <= 0) && ((((float) this.njNibPNp.getLeft()) > x10 ? 1 : (((float) this.njNibPNp.getLeft()) == x10 ? 0 : -1)) <= 0 && (x10 > ((float) this.njNibPNp.getRight()) ? 1 : (x10 == ((float) this.njNibPNp.getRight()) ? 0 : -1)) <= 0);
    }

    public int getDragEdge() {
        return this.ytgMq;
    }

    public boolean jdF33N() {
        return this.zigsCJW;
    }

    public final boolean mK94T(MotionEvent motionEvent) {
        return gA0EO(motionEvent) && !egsKh();
    }

    public final void nyeBEo(Context context, AttributeSet attributeSet) {
        if (attributeSet != null && context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, net.one97.paytm.passbook.O5Z56VT6.SwipeRevealLayoutPassbook, 0, 0);
            this.ytgMq = typedArrayObtainStyledAttributes.getInteger(net.one97.paytm.passbook.O5Z56VT6.SwipeRevealLayoutPassbook_dragEdgeSRLP, 1);
            this.ca3iT = typedArrayObtainStyledAttributes.getInteger(net.one97.paytm.passbook.O5Z56VT6.SwipeRevealLayoutPassbook_flingVelocitySRLP, 300);
            this.xnFvJEz = typedArrayObtainStyledAttributes.getInteger(net.one97.paytm.passbook.O5Z56VT6.SwipeRevealLayoutPassbook_modeSRLP, 0);
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getDimensionPixelSize(net.one97.paytm.passbook.O5Z56VT6.SwipeRevealLayoutPassbook_minDistRequestDisallowParentSRLP, eTQUrp(1));
        }
        l3ox0gl.RFQ3AA8 rfq3aa8Yxejkub = l3ox0gl.RFQ3AA8.yxejkub(this, 1.0f, this.lxTJQA);
        this.gzG2nSGx = rfq3aa8Yxejkub;
        rfq3aa8Yxejkub.ydGaB1bU(15);
        this.aunfN = new O5Z56VT6(context, this.lw3QOa);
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
        try {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.kEFka3 = motionEvent.getX();
                this.nhkrxQ = motionEvent.getY();
                this.qLTwSRg = 0.0f;
            }
            if (actionMasked == 2 && (this.kEFka3 < 0.0f || this.nhkrxQ < 0.0f)) {
                this.kEFka3 = motionEvent.getX();
                this.nhkrxQ = motionEvent.getY();
                return false;
            }
            this.gzG2nSGx.z3luKc(motionEvent);
            this.aunfN.eszJ2B0a(motionEvent);
            c1pvtY(motionEvent);
            boolean zMK94T = mK94T(motionEvent);
            boolean z10 = this.gzG2nSGx.nyeBEo() == 2;
            boolean z11 = this.gzG2nSGx.nyeBEo() == 0 && this.i2VlO;
            this.kEFka3 = motionEvent.getX();
            this.nhkrxQ = motionEvent.getY();
            return !zMK94T && (z10 || z11);
        } catch (IllegalArgumentException unused) {
            this.kEFka3 = -1.0f;
            this.nhkrxQ = -1.0f;
            this.qLTwSRg = 0.0f;
            return false;
        }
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
            eImdmIyv(false);
        }
        this.cOkM2 = this.njNibPNp.getLeft();
        this.sRtu3PUY = this.njNibPNp.getTop();
        this.c7YX1WU9++;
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
            iMax = Math.max(childAt.getMeasuredWidth(), iMax);
            iMax2 = Math.max(childAt.getMeasuredHeight(), iMax2);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, mode);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, mode2);
        int size = View.MeasureSpec.getSize(iMakeMeasureSpec);
        int size2 = View.MeasureSpec.getSize(iMakeMeasureSpec2);
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt2 = getChildAt(childCount);
            ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
            if (layoutParams2 != null) {
                if (childCount == 0) {
                    childAt2.setMinimumHeight(iMax2);
                } else if (layoutParams2.height == -1) {
                    childAt2.setMinimumHeight(size2);
                }
                if (layoutParams2.width == -1) {
                    childAt2.setMinimumWidth(size);
                }
            }
            if (childCount != 0) {
                measureChild(childAt2, iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(childAt2.getMeasuredWidth(), iMax);
            } else {
                measureChild(childAt2, iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824));
            }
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
        this.aunfN.eszJ2B0a(motionEvent);
        this.gzG2nSGx.z3luKc(motionEvent);
        return true;
    }

    public void setLockDrag(boolean z10) {
        this.zigsCJW = z10;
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
        this.lxTJQA = new AAnYcst();
        this.c7YX1WU9 = 0;
        nyeBEo(context, attributeSet);
    }

    public void setDragStateChangeListener(RFQ3AA8 rfq3aa8) {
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
        this.lxTJQA = new AAnYcst();
        this.c7YX1WU9 = 0;
    }
}
