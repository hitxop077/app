package net.one97.paytm.scanner.utils;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class LayoutTouchListener implements View.OnTouchListener {
    public float gmzPK;
    public OnSwipeListener njNibPNp;
    public float vo5p9AUA;
    public float xINpNt2d;
    public float zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface OnSwipeListener {
        void onSwipeUp();
    }

    public void eszJ2B0a() {
        this.njNibPNp.onSwipeUp();
        net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.eImdmIyv();
    }

    public void ivfTYNl(OnSwipeListener onSwipeListener) {
        this.njNibPNp = onSwipeListener;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.vo5p9AUA = motionEvent.getX();
            this.gmzPK = motionEvent.getY();
            return true;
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
                return true;
            }
            if (f10 > 0.0f) {
                eLbhX59K();
                return true;
            }
        }
        if (Math.abs(f11) > 100.0f) {
            if (f11 < 0.0f) {
                zDWsfFRp();
                return true;
            }
            if (f11 > 0.0f) {
                eszJ2B0a();
                return true;
            }
        }
        return false;
    }

    public void aXYSYCVY() {
    }

    public void eLbhX59K() {
    }

    public void zDWsfFRp() {
    }
}
