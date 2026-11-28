package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW extends BaseAdapter {
    public static final int zYD7SXW6;
    public final int gmzPK;
    public final Calendar njNibPNp;
    public final int vo5p9AUA;

    static {
        zYD7SXW6 = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public HicDZW() {
        Calendar calendarUTIfLNK0 = AXWzg4r.uTIfLNK0();
        this.njNibPNp = calendarUTIfLNK0;
        this.vo5p9AUA = calendarUTIfLNK0.getMaximum(7);
        this.gmzPK = calendarUTIfLNK0.getFirstDayOfWeek();
    }

    public final int aXYSYCVY(int i10) {
        int i11 = i10 + this.gmzPK;
        int i12 = this.vo5p9AUA;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i10) {
        if (i10 >= this.vo5p9AUA) {
            return null;
        }
        return Integer.valueOf(aXYSYCVY(i10));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.vo5p9AUA;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(g13xi.HicDZW.mtrl_calendar_day_of_week, viewGroup, false);
        }
        this.njNibPNp.set(7, aXYSYCVY(i10));
        textView.setText(this.njNibPNp.getDisplayName(7, zYD7SXW6, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(g13xi.Lx1jI.mtrl_picker_day_of_week_column_header), this.njNibPNp.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public HicDZW(int i10) {
        Calendar calendarUTIfLNK0 = AXWzg4r.uTIfLNK0();
        this.njNibPNp = calendarUTIfLNK0;
        this.vo5p9AUA = calendarUTIfLNK0.getMaximum(7);
        this.gmzPK = i10;
    }
}
