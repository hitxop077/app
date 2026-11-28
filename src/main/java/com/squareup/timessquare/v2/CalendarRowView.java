package com.squareup.timessquare.v2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import easypay.manager.Constants;
import p708x9.LNd998w;
import p708x9.MY3jR;
import p708x9.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CalendarRowView extends ViewGroup implements View.OnClickListener {
    public boolean njNibPNp;
    public MonthView.MY3jR vo5p9AUA;

    public CalendarRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        view.setOnClickListener(this);
        super.addView(view, i10, layoutParams);
    }

    public int getCellHeight() {
        return Math.round((getContext().getResources().getDisplayMetrics().densityDpi / Constants.ACTION_NB_PREVIOUS_BTN_CLICKED) * 40);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MonthView.MY3jR mY3jR = this.vo5p9AUA;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a((N1vNRFSd) view.getTag());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i14 = i13 - i11;
        int i15 = i12 - i10;
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            int i17 = (i16 * i15) / 7;
            i16++;
            childAt.layout(i17, 0, (i16 * i15) / 7, i14);
        }
        LNd998w.aXYSYCVY("Row.onLayout %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int size = View.MeasureSpec.getSize(i10);
        int childCount = getChildCount();
        int i12 = 0;
        int measuredHeight = 0;
        while (i12 < childCount) {
            View childAt = getChildAt(i12);
            int i13 = (i12 * size) / 7;
            i12++;
            int i14 = ((i12 * size) / 7) - i13;
            childAt.measure(View.MeasureSpec.makeMeasureSpec(i14, 1073741824), this.njNibPNp ? View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE) : i11);
            if (childAt.getMeasuredHeight() > measuredHeight) {
                measuredHeight = childAt.getMeasuredHeight();
            }
        }
        setMeasuredDimension(size + getPaddingLeft() + getPaddingRight(), measuredHeight + getPaddingTop() + getPaddingBottom());
        LNd998w.aXYSYCVY("Row.onMeasure %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public void setCellBackground(int i10) {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            getChildAt(i11).setBackgroundResource(i10);
        }
    }

    public void setCellTextColor(int i10) {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (getChildAt(i11) instanceof CalendarCellView) {
                ((CalendarCellView) getChildAt(i11)).getDayOfMonthTextView().setTextColor(i10);
            } else {
                ((TextView) getChildAt(i11)).setTextColor(i10);
            }
        }
    }

    public void setDayViewAdapter(MY3jR mY3jR) {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            if (getChildAt(i10) instanceof CalendarCellView) {
                CalendarCellView calendarCellView = (CalendarCellView) getChildAt(i10);
                calendarCellView.removeAllViews();
                mY3jR.eszJ2B0a(calendarCellView);
            }
        }
    }

    public void setIsHeaderRow(boolean z10) {
        this.njNibPNp = z10;
    }

    public void setListener(MonthView.MY3jR mY3jR) {
        this.vo5p9AUA = mY3jR;
    }

    public void setTypeface(Typeface typeface) {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            if (getChildAt(i10) instanceof CalendarCellView) {
                ((CalendarCellView) getChildAt(i10)).getDayOfMonthTextView().setTypeface(typeface);
            } else {
                ((TextView) getChildAt(i10)).setTypeface(typeface);
            }
        }
    }

    public void setCellTextColor(ColorStateList colorStateList) {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            if (getChildAt(i10) instanceof CalendarCellView) {
                ((CalendarCellView) getChildAt(i10)).getDayOfMonthTextView().setTextColor(colorStateList);
            } else {
                ((TextView) getChildAt(i10)).setTextColor(colorStateList);
            }
        }
    }
}
