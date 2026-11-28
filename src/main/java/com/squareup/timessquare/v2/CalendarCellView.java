package com.squareup.timessquare.v2;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import p679w9.XbU7b;
import p708x9.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CalendarCellView extends FrameLayout {
    public boolean fdmP9GD;
    public boolean gmzPK;
    public boolean njNibPNp;
    public TextView pz7TsV;
    public boolean vo5p9AUA;
    public W7Cnq5 vskcqLTQ;
    public boolean xINpNt2d;
    public boolean zYD7SXW6;
    public static final int[] dNE3s = {XbU7b.tsquare_state_selectable};
    public static final int[] i2VlO = {XbU7b.tsquare_state_current_month};
    public static final int[] zigsCJW = {XbU7b.tsquare_state_today};
    public static final int[] ca3iT = {XbU7b.tsquare_state_highlighted};
    public static final int[] bBHqyf = {XbU7b.tsquare_state_range_first};
    public static final int[] xnFvJEz = {XbU7b.tsquare_state_range_middle};
    public static final int[] cOkM2 = {XbU7b.tsquare_state_range_last};
    public static final int[] sRtu3PUY = {XbU7b.tsquare_state_range_extend};
    public static final int[] ytgMq = {XbU7b.tsquare_state_unavailable};
    public static final int[] lw3QOa = {XbU7b.tsquare_state_deactivated};

    public CalendarCellView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = false;
        this.vo5p9AUA = false;
        this.gmzPK = false;
        this.zYD7SXW6 = false;
        this.xINpNt2d = false;
        this.fdmP9GD = false;
        this.vskcqLTQ = W7Cnq5.NONE;
    }

    public TextView getDayOfMonthTextView() {
        TextView textView = this.pz7TsV;
        if (textView != null) {
            return textView;
        }
        throw new IllegalStateException("You have to setDayOfMonthTextView in your custom DayViewAdapter.");
    }

    public W7Cnq5 getRangeState() {
        return this.vskcqLTQ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 5);
        if (this.njNibPNp && this.vskcqLTQ != W7Cnq5.EXTEND) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, dNE3s);
        }
        if (this.vo5p9AUA && this.vskcqLTQ != W7Cnq5.EXTEND) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, i2VlO);
        }
        if (this.gmzPK) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, zigsCJW);
        }
        if (this.zYD7SXW6 && this.vskcqLTQ != W7Cnq5.EXTEND) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, ca3iT);
        }
        if (this.xINpNt2d && this.vskcqLTQ != W7Cnq5.EXTEND) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, ytgMq);
        }
        if (this.fdmP9GD && this.vskcqLTQ != W7Cnq5.EXTEND) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, lw3QOa);
        }
        W7Cnq5 w7Cnq5 = this.vskcqLTQ;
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
            return iArrOnCreateDrawableState;
        }
        if (w7Cnq5 == W7Cnq5.EXTEND) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, sRtu3PUY);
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
        this.pz7TsV = textView;
    }

    public void setDeactivated(boolean z10) {
        if (this.fdmP9GD != z10) {
            this.fdmP9GD = z10;
            refreshDrawableState();
        }
    }

    public void setHighlighted(boolean z10) {
        if (this.zYD7SXW6 != z10) {
            this.zYD7SXW6 = z10;
            refreshDrawableState();
        }
    }

    public void setRangeState(W7Cnq5 w7Cnq5) {
        if (this.vskcqLTQ != w7Cnq5) {
            this.vskcqLTQ = w7Cnq5;
            refreshDrawableState();
        }
    }

    public void setRangeUnavailable(boolean z10) {
        if (this.xINpNt2d != z10) {
            this.xINpNt2d = z10;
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
