package com.squareup.timessquare.v4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import p679w9.W7Cnq5;
import p766z9.AAnYcst;
import p766z9.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CalendarGridView extends ViewGroup {
    public int gmzPK;
    public final Paint njNibPNp;
    public int vo5p9AUA;

    public CalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.njNibPNp = paint;
        paint.setStrokeWidth(5.0f);
        paint.setColor(getResources().getColor(W7Cnq5.creamy_white));
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 0) {
            ((CalendarRowView) view).setIsHeaderRow(true);
        }
        super.addView(view, i10, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ViewGroup viewGroup = (ViewGroup) getChildAt(1);
        int top = viewGroup.getTop();
        int bottom = getBottom();
        int left = viewGroup.getChildAt(0).getLeft() + getLeft();
        float f10 = left + 0.5f;
        float f11 = top;
        float f12 = bottom;
        canvas.drawLine(f10, f11, f10, f12, this.njNibPNp);
        for (int i10 = 0; i10 < 7; i10++) {
            float right = (viewGroup.getChildAt(i10).getRight() + left) - 0.5f;
            float f13 = f11;
            canvas.drawLine(right, f13, right, f12, this.njNibPNp);
            f11 = f13;
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        float bottom = view.getBottom() - 1;
        canvas.drawLine(view.getLeft(), bottom, view.getRight() - 2, bottom, this.njNibPNp);
        return zDrawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int childCount = getChildCount();
        int i14 = 0;
        int i15 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            int measuredHeight = childAt.getMeasuredHeight() + i15;
            childAt.layout(i10, i15, i12, measuredHeight);
            i14++;
            i15 = measuredHeight;
        }
        LNd998w.aXYSYCVY("Grid.onLayout %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        LNd998w.aXYSYCVY("Grid.onMeasure w=%s h=%s", View.MeasureSpec.toString(i10), View.MeasureSpec.toString(i11));
        int size = View.MeasureSpec.getSize(i10);
        if (this.vo5p9AUA == size) {
            LNd998w.eszJ2B0a("SKIP Grid.onMeasure");
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.vo5p9AUA = size;
        int i12 = size / 7;
        int i13 = i12 * 7;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        int childCount = getChildCount();
        int measuredHeight = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 0) {
                if (i14 == 0) {
                    measureChild(childAt, iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE));
                } else {
                    measureChild(childAt, iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                measuredHeight += childAt.getMeasuredHeight();
            }
        }
        setMeasuredDimension(i13 + 2, measuredHeight);
        LNd998w.aXYSYCVY("Grid.onMeasure %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public void setDayBackground(int i10) {
        for (int i11 = 1; i11 < getChildCount(); i11++) {
            ((CalendarRowView) getChildAt(i11)).setCellBackground(i10);
        }
    }

    public void setDayTextColor(int i10) {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ((CalendarRowView) getChildAt(i11)).setCellTextColor(getResources().getColorStateList(i10));
        }
    }

    public void setDayViewAdapter(AAnYcst aAnYcst) {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((CalendarRowView) getChildAt(i10)).setDayViewAdapter(aAnYcst);
        }
    }

    public void setDisplayHeader(boolean z10) {
        getChildAt(0).setVisibility(z10 ? 0 : 8);
    }

    public void setDividerColor(int i10) {
        this.njNibPNp.setStrokeWidth(5.0f);
        this.njNibPNp.setColor(i10);
    }

    public void setHeaderTextColor(int i10) {
        ((CalendarRowView) getChildAt(0)).setCellTextColor(i10);
    }

    public void setNumRows(int i10) {
        if (this.gmzPK != i10) {
            this.vo5p9AUA = 0;
        }
        this.gmzPK = i10;
    }

    public void setTypeface(Typeface typeface) {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            ((CalendarRowView) getChildAt(i10)).setTypeface(Typeface.create("sans-serif", 0));
        }
    }
}
