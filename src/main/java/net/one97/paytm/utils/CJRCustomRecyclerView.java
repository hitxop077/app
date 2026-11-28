package net.one97.paytm.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class CJRCustomRecyclerView extends RecyclerView {
    public float gmzPK;
    public boolean njNibPNp;
    public int vo5p9AUA;
    public float zYD7SXW6;

    public CJRCustomRecyclerView(Context context) {
        super(context);
        this.njNibPNp = false;
        init(context);
    }

    private void init(Context context) {
        this.vo5p9AUA = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public final void aXYSYCVY(MotionEvent motionEvent) {
        this.njNibPNp = false;
        setOriginalMotionEvent(motionEvent);
    }

    public int calculateDistanceX(MotionEvent motionEvent) {
        return (int) Math.abs(this.gmzPK - motionEvent.getX());
    }

    public int calculateDistanceY(MotionEvent motionEvent) {
        return (int) Math.abs(this.zYD7SXW6 - motionEvent.getY());
    }

    public final boolean eLbhX59K(MotionEvent motionEvent) {
        if (this.njNibPNp) {
            return false;
        }
        int iCalculateDistanceX = calculateDistanceX(motionEvent);
        int iCalculateDistanceY = calculateDistanceY(motionEvent);
        if (iCalculateDistanceX <= this.vo5p9AUA || iCalculateDistanceX <= iCalculateDistanceY) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.njNibPNp = true;
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iELbhX59K = androidx.core.view.ItX6BnZf.eLbhX59K(motionEvent);
        if (iELbhX59K == 3 || iELbhX59K == 1) {
            this.njNibPNp = false;
            return false;
        }
        if (iELbhX59K == 0) {
            aXYSYCVY(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (iELbhX59K != 2) {
            return false;
        }
        return eLbhX59K(motionEvent);
    }

    public void setOriginalMotionEvent(MotionEvent motionEvent) {
        this.gmzPK = motionEvent.getX();
        this.zYD7SXW6 = motionEvent.getY();
    }

    public CJRCustomRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = false;
        init(context);
    }

    public CJRCustomRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = false;
        init(context);
    }
}
