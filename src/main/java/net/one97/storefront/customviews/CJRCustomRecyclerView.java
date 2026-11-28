package net.one97.storefront.customviews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.core.view.ItX6BnZf;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CJRCustomRecyclerView extends RecyclerView {
    private boolean mChildIsScrolling;
    private float mOriginalX;
    private float mOriginalY;
    private int mTouchSlop;

    public CJRCustomRecyclerView(Context context) {
        super(context);
        this.mChildIsScrolling = false;
        init(context);
    }

    private void init(Context context) {
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private boolean onActionMove(MotionEvent motionEvent) {
        if (this.mChildIsScrolling) {
            return true;
        }
        int iCalculateDistanceX = calculateDistanceX(motionEvent);
        int iCalculateDistanceY = calculateDistanceY(motionEvent);
        if (iCalculateDistanceX <= this.mTouchSlop || iCalculateDistanceX <= iCalculateDistanceY) {
            return false;
        }
        this.mChildIsScrolling = true;
        return true;
    }

    public int calculateDistanceX(MotionEvent motionEvent) {
        return (int) Math.abs(this.mOriginalX - motionEvent.getX());
    }

    public int calculateDistanceY(MotionEvent motionEvent) {
        return (int) Math.abs(this.mOriginalY - motionEvent.getY());
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iELbhX59K = ItX6BnZf.eLbhX59K(motionEvent);
        if (iELbhX59K == 3 || iELbhX59K == 1) {
            this.mChildIsScrolling = false;
            return false;
        }
        if (iELbhX59K == 0) {
            this.mChildIsScrolling = false;
            setOriginalMotionEvent(motionEvent);
        } else if (iELbhX59K == 2 && onActionMove(motionEvent)) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setOriginalMotionEvent(MotionEvent motionEvent) {
        this.mOriginalX = motionEvent.getX();
        this.mOriginalY = motionEvent.getY();
    }

    public CJRCustomRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildIsScrolling = false;
        init(context);
    }

    public CJRCustomRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mChildIsScrolling = false;
        init(context);
    }
}
