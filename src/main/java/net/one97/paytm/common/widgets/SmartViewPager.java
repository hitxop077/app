package net.one97.paytm.common.widgets;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SmartViewPager extends ViewPager {
    public boolean gmzPK;
    public boolean njNibPNp;
    public GestureDetector vo5p9AUA;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            return Math.abs(f10) > Math.abs(f11);
        }

        public MY3jR() {
        }
    }

    public SmartViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = false;
        this.vo5p9AUA = new GestureDetector(context, new MY3jR(), new Handler(Looper.getMainLooper()));
        this.zYD7SXW6 = true;
    }

    public boolean bsO5Vo() {
        return this.zYD7SXW6;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            if (this.zYD7SXW6) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            return false;
        } catch (IllegalArgumentException e10) {
            e10.getMessage();
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.gmzPK) {
            this.gmzPK = this.vo5p9AUA.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 1) {
            this.gmzPK = false;
            this.njNibPNp = false;
        } else {
            this.njNibPNp = true;
        }
        getParent().requestDisallowInterceptTouchEvent(this.gmzPK);
        if (this.zYD7SXW6) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setPagingEnabled(boolean z10) {
        this.zYD7SXW6 = z10;
    }
}
