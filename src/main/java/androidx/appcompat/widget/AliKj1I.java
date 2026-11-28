package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AliKj1I implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final int[] dNE3s = new int[2];
    public Runnable fdmP9GD;
    public final int gmzPK;
    public final float njNibPNp;
    public int pz7TsV;
    public final int vo5p9AUA;
    public boolean vskcqLTQ;
    public Runnable xINpNt2d;
    public final View zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AliKj1I.this.ivfTYNl();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = AliKj1I.this.zYD7SXW6.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    public AliKj1I(View view) {
        this.zYD7SXW6 = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.njNibPNp = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.vo5p9AUA = tapTimeout;
        this.gmzPK = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    public static boolean oZ7qYn(View view, float f10, float f11, float f12) {
        float f13 = -f12;
        return f10 >= f13 && f11 >= f13 && f10 < ((float) (view.getRight() - view.getLeft())) + f12 && f11 < ((float) (view.getBottom() - view.getTop())) + f12;
    }

    public abstract w21gkqr.XbU7b aXYSYCVY();

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    public final boolean dUI84(MotionEvent motionEvent) {
        View view = this.zYD7SXW6;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.pz7TsV = motionEvent.getPointerId(0);
            if (this.xINpNt2d == null) {
                this.xINpNt2d = new MY3jR();
            }
            view.postDelayed(this.xINpNt2d, this.vo5p9AUA);
            if (this.fdmP9GD == null) {
                this.fdmP9GD = new AAnYcst();
            }
            view.postDelayed(this.fdmP9GD, this.gmzPK);
        } else if (actionMasked == 1) {
            eszJ2B0a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.pz7TsV);
            if (iFindPointerIndex >= 0 && !oZ7qYn(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.njNibPNp)) {
                eszJ2B0a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
            eszJ2B0a();
        }
        return false;
    }

    public abstract boolean eLbhX59K();

    public final void eszJ2B0a() {
        Runnable runnable = this.fdmP9GD;
        if (runnable != null) {
            this.zYD7SXW6.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.xINpNt2d;
        if (runnable2 != null) {
            this.zYD7SXW6.removeCallbacks(runnable2);
        }
    }

    public void ivfTYNl() {
        eszJ2B0a();
        View view = this.zYD7SXW6;
        if (view.isEnabled() && !view.isLongClickable() && eLbhX59K()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.vskcqLTQ = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = this.vskcqLTQ;
        if (z11) {
            z10 = osx7Pl0E(motionEvent) || !zDWsfFRp();
        } else {
            z10 = dUI84(motionEvent) && eLbhX59K();
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.zYD7SXW6.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.vskcqLTQ = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.vskcqLTQ = false;
        this.pz7TsV = -1;
        Runnable runnable = this.xINpNt2d;
        if (runnable != null) {
            this.zYD7SXW6.removeCallbacks(runnable);
        }
    }

    public final boolean osx7Pl0E(MotionEvent motionEvent) {
        IMpOqqn iMpOqqn;
        View view = this.zYD7SXW6;
        w21gkqr.XbU7b xbU7bAXYSYCVY = aXYSYCVY();
        if (xbU7bAXYSYCVY != null && xbU7bAXYSYCVY.aXYSYCVY() && (iMpOqqn = (IMpOqqn) xbU7bAXYSYCVY.zPJpxWz()) != null && iMpOqqn.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            rjljd6i(view, motionEventObtainNoHistory);
            zPJpxWz(iMpOqqn, motionEventObtainNoHistory);
            boolean zIvfTYNl = iMpOqqn.ivfTYNl(motionEventObtainNoHistory, this.pz7TsV);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zIvfTYNl && z10) {
                return true;
            }
        }
        return false;
    }

    public final boolean rjljd6i(View view, MotionEvent motionEvent) {
        int[] iArr = this.dNE3s;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(iArr[0], iArr[1]);
        return true;
    }

    public boolean zDWsfFRp() {
        w21gkqr.XbU7b xbU7bAXYSYCVY = aXYSYCVY();
        if (xbU7bAXYSYCVY == null || !xbU7bAXYSYCVY.aXYSYCVY()) {
            return true;
        }
        xbU7bAXYSYCVY.dismiss();
        return true;
    }

    public final boolean zPJpxWz(View view, MotionEvent motionEvent) {
        int[] iArr = this.dNE3s;
        view.getLocationOnScreen(iArr);
        motionEvent.offsetLocation(-iArr[0], -iArr[1]);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
