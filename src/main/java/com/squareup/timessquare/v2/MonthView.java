package com.squareup.timessquare.v2;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p679w9.HicDZW;
import p679w9.JQAVH;
import p708x9.LNd998w;
import p708x9.N1vNRFSd;
import p708x9.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MonthView extends LinearLayout {
    public Locale fdmP9GD;
    public MY3jR gmzPK;
    public TextView njNibPNp;
    public CalendarGridView vo5p9AUA;
    public boolean xINpNt2d;
    public List zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(N1vNRFSd n1vNRFSd);
    }

    public MonthView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static int aXYSYCVY(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        return z10 ? 8 - i12 : i12;
    }

    public static MonthView eszJ2B0a(ViewGroup viewGroup, LayoutInflater layoutInflater, DateFormat dateFormat, MY3jR mY3jR, Calendar calendar, int i10, int i11, int i12, int i13, boolean z10, int i14, List list, Locale locale, p708x9.MY3jR mY3jR2) {
        MonthView monthView = (MonthView) layoutInflater.inflate(JQAVH.month2, viewGroup, false);
        monthView.setDayViewAdapter(mY3jR2);
        monthView.setDividerColor(i10);
        monthView.setDayTextColor(i12);
        monthView.setTitleTextColor(i13);
        monthView.setDisplayHeader(z10);
        monthView.setHeaderTextColor(i14);
        if (i11 != 0) {
            monthView.setDayBackground(i11);
        }
        int i15 = calendar.get(7);
        monthView.xINpNt2d = zDWsfFRp(locale);
        monthView.fdmP9GD = locale;
        int firstDayOfWeek = calendar.getFirstDayOfWeek();
        CalendarRowView calendarRowView = (CalendarRowView) monthView.vo5p9AUA.getChildAt(0);
        calendarRowView.setVisibility(8);
        for (int i16 = 0; i16 < 7; i16++) {
            calendar.set(7, aXYSYCVY(firstDayOfWeek, i16, monthView.xINpNt2d));
            ((TextView) calendarRowView.getChildAt(i16)).setText(dateFormat.format(calendar.getTime()));
        }
        calendar.set(7, i15);
        monthView.gmzPK = mY3jR;
        monthView.zYD7SXW6 = list;
        return monthView;
    }

    public static boolean zDWsfFRp(Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
        return directionality == 1 || directionality == 2;
    }

    public void eLbhX59K(XbU7b xbU7b, List list, boolean z10, Typeface typeface, Typeface typeface2, ArrayList arrayList, boolean z11) {
        long j10;
        int i10;
        int i11;
        LNd998w.aXYSYCVY("Initializing MonthView (%d) for %s", Integer.valueOf(System.identityHashCode(this)), xbU7b);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.njNibPNp.setAlpha(1.0f);
        int i12 = 8;
        int i13 = 0;
        if (z11) {
            this.njNibPNp.setVisibility(0);
            this.njNibPNp.setText(xbU7b.aXYSYCVY());
        } else {
            this.njNibPNp.setVisibility(8);
        }
        NumberFormat numberFormat = NumberFormat.getInstance(this.fdmP9GD);
        int size = list.size();
        this.vo5p9AUA.setNumRows(size);
        int i14 = 0;
        while (i14 < 6) {
            int i15 = i14 + 1;
            CalendarRowView calendarRowView = (CalendarRowView) this.vo5p9AUA.getChildAt(i15);
            calendarRowView.setListener(this.gmzPK);
            if (i14 < size) {
                calendarRowView.setVisibility(i13);
                List list2 = (List) list.get(i14);
                int i16 = i13;
                while (i16 < list2.size()) {
                    N1vNRFSd n1vNRFSd = (N1vNRFSd) list2.get(this.xINpNt2d ? 6 - i16 : i16);
                    CalendarCellView calendarCellView = (CalendarCellView) calendarRowView.getChildAt(i16);
                    long j11 = jCurrentTimeMillis;
                    String str = numberFormat.format(n1vNRFSd.eLbhX59K());
                    if (!calendarCellView.getDayOfMonthTextView().getText().equals(str)) {
                        calendarCellView.getDayOfMonthTextView().setText(str);
                    }
                    calendarCellView.setEnabled(n1vNRFSd.zDWsfFRp());
                    i16++;
                    if (arrayList == null || !arrayList.contains(Integer.valueOf(i16))) {
                        calendarCellView.setClickable(!z10);
                    } else {
                        calendarCellView.setClickable(false);
                    }
                    if (arrayList == null || !arrayList.contains(Integer.valueOf(i16))) {
                        calendarCellView.setSelectable(n1vNRFSd.osx7Pl0E());
                        calendarCellView.setSelected(n1vNRFSd.dUI84());
                        calendarCellView.setCurrentMonth(n1vNRFSd.zDWsfFRp());
                        calendarCellView.setToday(n1vNRFSd.oZ7qYn());
                        calendarCellView.setRangeState(n1vNRFSd.aXYSYCVY());
                        calendarCellView.setHighlighted(n1vNRFSd.ivfTYNl());
                        calendarCellView.setRangeUnavailable(n1vNRFSd.rjljd6i());
                        i11 = 0;
                        calendarCellView.setDeactivated(false);
                    } else {
                        calendarCellView.setSelectable(n1vNRFSd.osx7Pl0E());
                        calendarCellView.setSelected(false);
                        calendarCellView.setCurrentMonth(n1vNRFSd.zDWsfFRp());
                        calendarCellView.setToday(n1vNRFSd.oZ7qYn());
                        calendarCellView.setRangeState(n1vNRFSd.aXYSYCVY());
                        calendarCellView.setHighlighted(n1vNRFSd.ivfTYNl());
                        calendarCellView.setRangeUnavailable(n1vNRFSd.rjljd6i());
                        calendarCellView.setDeactivated(true);
                        i11 = 0;
                    }
                    calendarCellView.setTag(n1vNRFSd);
                    List list3 = this.zYD7SXW6;
                    if (list3 != null) {
                        Iterator it2 = list3.iterator();
                        if (it2.hasNext()) {
                            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                            n1vNRFSd.eszJ2B0a();
                            throw null;
                        }
                    }
                    i13 = i11;
                    jCurrentTimeMillis = j11;
                    i12 = 8;
                }
                j10 = jCurrentTimeMillis;
                i10 = i13;
            } else {
                j10 = jCurrentTimeMillis;
                i10 = i13;
                calendarRowView.setVisibility(i12);
            }
            i13 = i10;
            i14 = i15;
            jCurrentTimeMillis = j10;
        }
        long j12 = jCurrentTimeMillis;
        if (typeface != null) {
            this.njNibPNp.setTypeface(typeface);
        }
        if (typeface2 != null) {
            this.vo5p9AUA.setTypeface(typeface2);
        }
        LNd998w.aXYSYCVY("MonthView.init took %d ms", Long.valueOf(System.currentTimeMillis() - j12));
    }

    public List<Object> getDecorators() {
        return this.zYD7SXW6;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.njNibPNp = (TextView) findViewById(HicDZW.title);
        this.vo5p9AUA = (CalendarGridView) findViewById(HicDZW.calendar_grid);
    }

    public void setDayBackground(int i10) {
        this.vo5p9AUA.setDayBackground(i10);
    }

    public void setDayTextColor(int i10) {
        this.vo5p9AUA.setDayTextColor(i10);
    }

    public void setDayViewAdapter(p708x9.MY3jR mY3jR) {
        this.vo5p9AUA.setDayViewAdapter(mY3jR);
    }

    public void setDecorators(List<Object> list) {
        this.zYD7SXW6 = list;
    }

    public void setDisplayHeader(boolean z10) {
        this.vo5p9AUA.setDisplayHeader(z10);
    }

    public void setDividerColor(int i10) {
        this.vo5p9AUA.setDividerColor(i10);
    }

    public void setHeaderTextColor(int i10) {
        this.vo5p9AUA.setHeaderTextColor(i10);
    }

    public void setTitleTextColor(int i10) {
        this.njNibPNp.setTextColor(i10);
    }
}
