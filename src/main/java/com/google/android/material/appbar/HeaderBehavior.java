package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {
    public int dNE3s;
    public boolean fdmP9GD;
    public VelocityTracker i2VlO;
    public int pz7TsV;
    public int vskcqLTQ;
    public OverScroller xINpNt2d;
    public Runnable zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class MY3jR implements Runnable {
        public final CoordinatorLayout njNibPNp;
        public final View vo5p9AUA;

        public MY3jR(CoordinatorLayout coordinatorLayout, View view) {
            this.njNibPNp = coordinatorLayout;
            this.vo5p9AUA = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.vo5p9AUA == null || (overScroller = HeaderBehavior.this.xINpNt2d) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                HeaderBehavior.this.zPJpxWz(this.njNibPNp, this.vo5p9AUA);
                return;
            }
            HeaderBehavior headerBehavior = HeaderBehavior.this;
            headerBehavior.q1ORKN(this.njNibPNp, this.vo5p9AUA, headerBehavior.xINpNt2d.getCurrY());
            B7egvu.oFBLnx7(this.vo5p9AUA, this);
        }
    }

    public HeaderBehavior() {
        this.vskcqLTQ = -1;
        this.dNE3s = -1;
    }

    public int dUI84(View view) {
        return -view.getHeight();
    }

    public final void ivfTYNl() {
        if (this.i2VlO == null) {
            this.i2VlO = VelocityTracker.obtain();
        }
    }

    public int oZ7qYn(View view) {
        return view.getHeight();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.dNE3s < 0) {
            this.dNE3s = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.fdmP9GD) {
            int i10 = this.vskcqLTQ;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.pz7TsV) > this.dNE3s) {
                this.pz7TsV = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.vskcqLTQ = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = zDWsfFRp(view) && coordinatorLayout.isPointInChildBounds(view, x10, y11);
            this.fdmP9GD = z10;
            if (z10) {
                this.pz7TsV = y11;
                this.vskcqLTQ = motionEvent.getPointerId(0);
                ivfTYNl();
                OverScroller overScroller = this.xINpNt2d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.xINpNt2d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.i2VlO;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.i2VlO;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.i2VlO.computeCurrentVelocity(1000);
                osx7Pl0E(coordinatorLayout, view, -oZ7qYn(view), 0, this.i2VlO.getYVelocity(this.vskcqLTQ));
                z10 = true;
            }
            this.fdmP9GD = false;
            this.vskcqLTQ = -1;
            velocityTracker = this.i2VlO;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.i2VlO = null;
            }
            velocityTracker2 = this.i2VlO;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.fdmP9GD) {
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.vskcqLTQ);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int i10 = this.pz7TsV - y10;
            this.pz7TsV = y10;
            qLLw0g(coordinatorLayout, view, i10, dUI84(view), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.vskcqLTQ = motionEvent.getPointerId(i11);
                this.pz7TsV = (int) (motionEvent.getY(i11) + 0.5f);
            }
        }
        z10 = false;
        velocityTracker2 = this.i2VlO;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.fdmP9GD || z10;
        z10 = false;
        this.fdmP9GD = false;
        this.vskcqLTQ = -1;
        velocityTracker = this.i2VlO;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.i2VlO = null;
        }
        velocityTracker2 = this.i2VlO;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.fdmP9GD) {
        }
    }

    public final boolean osx7Pl0E(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, float f10) {
        Runnable runnable = this.zYD7SXW6;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.zYD7SXW6 = null;
        }
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new OverScroller(view.getContext());
        }
        this.xINpNt2d.fling(0, eszJ2B0a(), 0, Math.round(f10), 0, 0, i10, i11);
        if (!this.xINpNt2d.computeScrollOffset()) {
            zPJpxWz(coordinatorLayout, view);
            return false;
        }
        MY3jR mY3jR = new MY3jR(coordinatorLayout, view);
        this.zYD7SXW6 = mY3jR;
        B7egvu.oFBLnx7(view, mY3jR);
        return true;
    }

    public int q1ORKN(CoordinatorLayout coordinatorLayout, View view, int i10) {
        return uTIfLNK0(coordinatorLayout, view, i10, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE);
    }

    public final int qLLw0g(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        return uTIfLNK0(coordinatorLayout, view, rjljd6i() - i10, i11, i12);
    }

    public int rjljd6i() {
        return eszJ2B0a();
    }

    public int uTIfLNK0(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        int iELbhX59K;
        int iEszJ2B0a = eszJ2B0a();
        if (i11 == 0 || iEszJ2B0a < i11 || iEszJ2B0a > i12 || iEszJ2B0a == (iELbhX59K = znp7wap.MY3jR.eLbhX59K(i10, i11, i12))) {
            return 0;
        }
        eLbhX59K(iELbhX59K);
        return iEszJ2B0a - iELbhX59K;
    }

    public boolean zDWsfFRp(View view) {
        return false;
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vskcqLTQ = -1;
        this.dNE3s = -1;
    }

    public void zPJpxWz(CoordinatorLayout coordinatorLayout, View view) {
    }
}
