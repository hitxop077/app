package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import n61oxo9k.LksRT6;
import n61oxo9k.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public boolean fdmP9GD;
    public boolean gmzPK;
    public l3ox0gl.RFQ3AA8 njNibPNp;
    public RFQ3AA8 vo5p9AUA;
    public boolean zYD7SXW6;
    public float xINpNt2d = 0.0f;
    public int vskcqLTQ = 2;
    public float pz7TsV = 0.5f;
    public float dNE3s = 0.0f;
    public float i2VlO = 0.5f;
    public final l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 zigsCJW = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements PGzD6265 {
        public AAnYcst() {
        }

        @Override // n61oxo9k.PGzD6265
        public boolean eszJ2B0a(View view, PGzD6265.MY3jR mY3jR) {
            if (!SwipeDismissBehavior.this.aXYSYCVY(view)) {
                return false;
            }
            boolean z10 = B7egvu.mK94T(view) == 1;
            int i10 = SwipeDismissBehavior.this.vskcqLTQ;
            B7egvu.wZvYQ(view, (!(i10 == 0 && z10) && (i10 != 1 || z10)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            RFQ3AA8 rfq3aa8 = SwipeDismissBehavior.this.vo5p9AUA;
            if (rfq3aa8 != null) {
                rfq3aa8.aXYSYCVY(view);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Runnable {
        public final View njNibPNp;
        public final boolean vo5p9AUA;

        public LNd998w(View view, boolean z10) {
            this.njNibPNp = view;
            this.vo5p9AUA = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            RFQ3AA8 rfq3aa8;
            l3ox0gl.RFQ3AA8 rfq3aa9 = SwipeDismissBehavior.this.njNibPNp;
            if (rfq3aa9 != null && rfq3aa9.uYRSwDm(true)) {
                B7egvu.oFBLnx7(this.njNibPNp, this);
            } else {
                if (!this.vo5p9AUA || (rfq3aa8 = SwipeDismissBehavior.this.vo5p9AUA) == null) {
                    return;
                }
                rfq3aa8.aXYSYCVY(this.njNibPNp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 {
        public int aXYSYCVY = -1;
        public int eszJ2B0a;

        public MY3jR() {
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int aXYSYCVY(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int eszJ2B0a(View view, int i10, int i11) {
            int width;
            int width2;
            int width3;
            boolean z10 = B7egvu.mK94T(view) == 1;
            int i12 = SwipeDismissBehavior.this.vskcqLTQ;
            if (i12 == 0) {
                if (z10) {
                    width = this.eszJ2B0a - view.getWidth();
                    width2 = this.eszJ2B0a;
                } else {
                    width = this.eszJ2B0a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i12 != 1) {
                width = this.eszJ2B0a - view.getWidth();
                width2 = view.getWidth() + this.eszJ2B0a;
            } else if (z10) {
                width = this.eszJ2B0a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.eszJ2B0a - view.getWidth();
                width2 = this.eszJ2B0a;
            }
            return SwipeDismissBehavior.zDWsfFRp(width, i10, width2);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void q1ORKN(View view, float f10, float f11) {
            int i10;
            boolean z10;
            RFQ3AA8 rfq3aa8;
            this.aXYSYCVY = -1;
            int width = view.getWidth();
            if (uYRSwDm(view, f10)) {
                if (f10 >= 0.0f) {
                    int left = view.getLeft();
                    int i11 = this.eszJ2B0a;
                    if (left < i11) {
                        i10 = this.eszJ2B0a - width;
                    } else {
                        i10 = i11 + width;
                    }
                } else {
                    i10 = this.eszJ2B0a - width;
                }
                z10 = true;
            } else {
                i10 = this.eszJ2B0a;
                z10 = false;
            }
            if (SwipeDismissBehavior.this.njNibPNp.fIz14cTt(i10, view.getTop())) {
                B7egvu.oFBLnx7(view, new LNd998w(view, z10));
            } else {
                if (!z10 || (rfq3aa8 = SwipeDismissBehavior.this.vo5p9AUA) == null) {
                    return;
                }
                rfq3aa8.aXYSYCVY(view);
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void qLLw0g(View view, int i10, int i11, int i12, int i13) {
            float width = view.getWidth() * SwipeDismissBehavior.this.dNE3s;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.i2VlO;
            float fAbs = Math.abs(i10 - this.eszJ2B0a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.eLbhX59K(0.0f, 1.0f - SwipeDismissBehavior.osx7Pl0E(width, width2, fAbs), 1.0f));
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void rjljd6i(View view, int i10) {
            this.aXYSYCVY = i10;
            this.eszJ2B0a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.zYD7SXW6 = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.zYD7SXW6 = false;
            }
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public boolean uTIfLNK0(View view, int i10) {
            int i11 = this.aXYSYCVY;
            return (i11 == -1 || i11 == i10) && SwipeDismissBehavior.this.aXYSYCVY(view);
        }

        public final boolean uYRSwDm(View view, float f10) {
            if (f10 == 0.0f) {
                return Math.abs(view.getLeft() - this.eszJ2B0a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.pz7TsV);
            }
            boolean z10 = B7egvu.mK94T(view) == 1;
            int i10 = SwipeDismissBehavior.this.vskcqLTQ;
            if (i10 == 2) {
                return true;
            }
            if (i10 == 0) {
                if (z10) {
                    return f10 < 0.0f;
                }
                return f10 > 0.0f;
            }
            if (i10 == 1) {
                if (z10) {
                    return f10 > 0.0f;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int zDWsfFRp(View view) {
            return view.getWidth();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void zPJpxWz(int i10) {
            RFQ3AA8 rfq3aa8 = SwipeDismissBehavior.this.vo5p9AUA;
            if (rfq3aa8 != null) {
                rfq3aa8.eszJ2B0a(i10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void aXYSYCVY(View view);

        void eszJ2B0a(int i10);
    }

    public static float eLbhX59K(float f10, float f11, float f12) {
        return Math.min(Math.max(f10, f11), f12);
    }

    public static float osx7Pl0E(float f10, float f11, float f12) {
        return (f12 - f10) / (f11 - f10);
    }

    public static int zDWsfFRp(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i11), i12);
    }

    public boolean aXYSYCVY(View view) {
        return true;
    }

    public void dUI84(float f10) {
        this.i2VlO = eLbhX59K(0.0f, f10, 1.0f);
    }

    public final void ivfTYNl(ViewGroup viewGroup) {
        if (this.njNibPNp == null) {
            this.njNibPNp = this.fdmP9GD ? l3ox0gl.RFQ3AA8.yxejkub(viewGroup, this.xINpNt2d, this.zigsCJW) : l3ox0gl.RFQ3AA8.mTWLV(viewGroup, this.zigsCJW);
        }
    }

    public void oZ7qYn(RFQ3AA8 rfq3aa8) {
        this.vo5p9AUA = rfq3aa8;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zIsPointInChildBounds = this.gmzPK;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zIsPointInChildBounds = coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.gmzPK = zIsPointInChildBounds;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.gmzPK = false;
        }
        if (zIsPointInChildBounds) {
            ivfTYNl(coordinatorLayout);
            if (!this.zYD7SXW6 && this.njNibPNp.sVizei(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, view, i10);
        if (B7egvu.c1pvtY(view) == 0) {
            B7egvu.aB0u11(view, 1);
            qLLw0g(view);
        }
        return zOnLayoutChild;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.njNibPNp == null) {
            return false;
        }
        if (this.zYD7SXW6 && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.njNibPNp.z3luKc(motionEvent);
        return true;
    }

    public final void qLLw0g(View view) {
        B7egvu.supclA(view, 1048576);
        if (aXYSYCVY(view)) {
            B7egvu.qCP0O(view, LksRT6.MY3jR.eImdmIyv, null, new AAnYcst());
        }
    }

    public void rjljd6i(float f10) {
        this.dNE3s = eLbhX59K(0.0f, f10, 1.0f);
    }

    public void zPJpxWz(int i10) {
        this.vskcqLTQ = i10;
    }
}
