package net.one97.paytm.common.utils;

import Sm.W7Cnq5;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CustomSwipeRelativeLayout extends RelativeLayout {
    public float gmzPK;
    public MY3jR njNibPNp;
    public float vo5p9AUA;
    public float xINpNt2d;
    public float zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a();
    }

    public CustomSwipeRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (W7Cnq5.qLLw0g()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.vo5p9AUA = motionEvent.getX();
            this.gmzPK = motionEvent.getY();
            return false;
        }
        if (action != 1) {
            return false;
        }
        this.zYD7SXW6 = motionEvent.getX();
        float y10 = motionEvent.getY();
        this.xINpNt2d = y10;
        float f10 = this.vo5p9AUA - this.zYD7SXW6;
        float f11 = this.gmzPK - y10;
        if (Math.abs(f10) > 200.0f) {
            if (f10 < 0.0f) {
                aXYSYCVY();
                return false;
            }
            if (f10 > 0.0f) {
                eLbhX59K();
                return false;
            }
        }
        if (Math.abs(f11) > 100.0f) {
            if (f11 < 0.0f) {
                zDWsfFRp();
                return false;
            }
            if (f11 > 0.0f) {
                eszJ2B0a();
            }
        }
        return false;
    }

    public void setOnCloseListener(MY3jR mY3jR) {
        this.njNibPNp = mY3jR;
    }

    public void zDWsfFRp() {
        this.njNibPNp.eszJ2B0a();
    }

    public CustomSwipeRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomSwipeRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public void aXYSYCVY() {
    }

    public void eLbhX59K() {
    }

    public void eszJ2B0a() {
    }
}
