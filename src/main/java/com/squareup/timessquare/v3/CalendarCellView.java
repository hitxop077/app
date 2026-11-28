package com.squareup.timessquare.v3;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import p679w9.XbU7b;
import p737y9.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CalendarCellView extends FrameLayout {
    public TextView fdmP9GD;
    public boolean gmzPK;
    public boolean njNibPNp;
    public View pz7TsV;
    public boolean vo5p9AUA;
    public TextView vskcqLTQ;
    public W7Cnq5 xINpNt2d;
    public boolean zYD7SXW6;
    public static final int[] dNE3s = {XbU7b.tsquare_state_selectable};
    public static final int[] i2VlO = {XbU7b.tsquare_state_current_month};
    public static final int[] zigsCJW = {XbU7b.tsquare_state_today};
    public static final int[] ca3iT = {XbU7b.tsquare_state_highlighted};
    public static final int[] bBHqyf = {XbU7b.tsquare_state_range_first};
    public static final int[] xnFvJEz = {XbU7b.tsquare_state_range_middle};
    public static final int[] cOkM2 = {XbU7b.tsquare_state_range_last};

    public CalendarCellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = false;
        this.vo5p9AUA = false;
        this.gmzPK = false;
        this.zYD7SXW6 = false;
        this.xINpNt2d = W7Cnq5.NONE;
    }

    public TextView getDayOfMonthTextView() {
        TextView textView = this.fdmP9GD;
        if (textView != null) {
            return textView;
        }
        throw new IllegalStateException("You have to setDayOfMonthTextView in your custom DayViewAdapter.");
    }

    public View getFlightMarker() {
        View view = this.pz7TsV;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("You have to setFlightMarker in your custom DayViewAdapter.");
    }

    public TextView getPriceTextview() {
        TextView textView = this.vskcqLTQ;
        if (textView != null) {
            return textView;
        }
        throw new IllegalStateException("You have to setDayOfMonthTextView in your custom DayViewAdapter.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 15);
        if (this.njNibPNp) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, dNE3s);
        }
        if (this.vo5p9AUA) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, i2VlO);
        }
        if (this.gmzPK) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, zigsCJW);
        }
        if (this.zYD7SXW6) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, ca3iT);
        }
        W7Cnq5 w7Cnq5 = this.xINpNt2d;
        if (w7Cnq5 == W7Cnq5.FIRST) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, bBHqyf);
            return iArrOnCreateDrawableState;
        }
        if (w7Cnq5 == W7Cnq5.MIDDLE) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, xnFvJEz);
            return iArrOnCreateDrawableState;
        }
        if (w7Cnq5 == W7Cnq5.LAST) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, cOkM2);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCurrentMonth(boolean z10) {
        if (this.vo5p9AUA != z10) {
            this.vo5p9AUA = z10;
            refreshDrawableState();
        }
    }

    public void setDayOfMonthTextView(TextView textView) {
        this.fdmP9GD = textView;
    }

    public void setFlightMarker(View view) {
        this.pz7TsV = view;
    }

    public void setHighlighted(boolean z10) {
        if (this.zYD7SXW6 != z10) {
            this.zYD7SXW6 = z10;
            refreshDrawableState();
        }
    }

    public void setPriceTextView(TextView textView) {
        this.vskcqLTQ = textView;
    }

    public void setRangeState(W7Cnq5 w7Cnq5) {
        if (this.xINpNt2d != w7Cnq5) {
            this.xINpNt2d = w7Cnq5;
            refreshDrawableState();
        }
    }

    public void setSelectable(boolean z10) {
        if (this.njNibPNp != z10) {
            this.njNibPNp = z10;
            refreshDrawableState();
        }
    }

    public void setToday(boolean z10) {
        if (this.gmzPK != z10) {
            this.gmzPK = z10;
            refreshDrawableState();
        }
    }
}
