package net.one97.paytm.upi.common.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.DatePicker;
import android.widget.TimePicker;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class UpiCustomViewPager extends ViewPager {
    public float fdmP9GD;
    public float gmzPK;
    public DatePicker njNibPNp;
    public TimePicker vo5p9AUA;
    public float vskcqLTQ;
    public float xINpNt2d;
    public float zYD7SXW6;

    public UpiCustomViewPager(Context context) {
        super(context);
        bsO5Vo(context);
    }

    private void bsO5Vo(Context context) {
        this.vskcqLTQ = ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        TimePicker timePicker;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.gmzPK = motionEvent.getX();
            this.zYD7SXW6 = motionEvent.getY();
        } else if (action == 2) {
            this.xINpNt2d = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.fdmP9GD = y10;
            if (sMxPLer(this.gmzPK, this.zYD7SXW6, this.xINpNt2d, y10)) {
                return super.dispatchTouchEvent(motionEvent);
            }
        }
        int currentItem = getCurrentItem();
        if (currentItem == 0) {
            DatePicker datePicker = this.njNibPNp;
            if (datePicker != null) {
                datePicker.dispatchTouchEvent(motionEvent);
            }
        } else if (currentItem == 1 && (timePicker = this.vo5p9AUA) != null) {
            timePicker.dispatchTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        if (mode == 0 || mode == Integer.MIN_VALUE) {
            super.onMeasure(i10, i11);
            int i12 = 0;
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt = getChildAt(i13);
                childAt.measure(i10, View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i12) {
                    i12 = measuredHeight;
                }
            }
            i11 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        super.onMeasure(i10, i11);
        this.njNibPNp = (DatePicker) findViewById(net.one97.paytm.upi.Bv3FS.datePicker);
        this.vo5p9AUA = (TimePicker) findViewById(net.one97.paytm.upi.Bv3FS.timePicker);
    }

    public final boolean sMxPLer(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        return Math.abs(f14) > this.vskcqLTQ && Math.abs(f14) > Math.abs(f13 - f11);
    }

    public UpiCustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        bsO5Vo(context);
    }
}
