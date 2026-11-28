package com.squareup.timessquare;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p679w9.HicDZW;
import p679w9.JQAVH;
import p679w9.LNd998w;
import p679w9.Lx1jI;
import p679w9.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MonthView extends LinearLayout {
    public LinearLayout dNE3s;
    public Typeface fdmP9GD;
    public RFQ3AA8 gmzPK;
    public ListView i2VlO;
    public TextView njNibPNp;
    public List pz7TsV;
    public CalendarGridView vo5p9AUA;
    public Locale vskcqLTQ;
    public boolean xINpNt2d;
    public List zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends BaseAdapter {
        public AAnYcst() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List list = MonthView.this.pz7TsV;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return MonthView.this.pz7TsV.get(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(MonthView.this.getContext()).inflate(JQAVH.lyt_flight_holiday_list_item, viewGroup, false);
            }
            TextView textView = (TextView) view.findViewById(HicDZW.holiday_date);
            textView.setText("");
            if (MonthView.this.pz7TsV.get(i10) != null && !TextUtils.isEmpty((CharSequence) MonthView.this.pz7TsV.get(i10))) {
                textView.setText((CharSequence) MonthView.this.pz7TsV.get(i10));
            }
            return view;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void eszJ2B0a(com.squareup.timessquare.MY3jR mY3jR);
    }

    public MonthView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.fdmP9GD = Typeface.create("sans-serif", 0);
        this.pz7TsV = new ArrayList();
        this.zigsCJW = false;
    }

    public static int aXYSYCVY(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        return z10 ? 8 - i12 : i12;
    }

    public static MonthView eszJ2B0a(ViewGroup viewGroup, LayoutInflater layoutInflater, DateFormat dateFormat, RFQ3AA8 rfq3aa8, Calendar calendar, int i10, int i11, int i12, int i13, boolean z10, int i14, List list, Locale locale, p679w9.AAnYcst aAnYcst) {
        MonthView monthView = (MonthView) layoutInflater.inflate(JQAVH.month, viewGroup, false);
        monthView.setDayViewAdapter(aAnYcst);
        monthView.setDividerColor(i10);
        monthView.setDayTextColor(i12);
        monthView.setTitleTextColor(i13);
        monthView.ivfTYNl();
        monthView.osx7Pl0E();
        monthView.setDisplayHeader(z10);
        monthView.setHeaderTextColor(i14);
        if (i11 != 0) {
            monthView.setDayBackground(i11);
        }
        int i15 = calendar.get(7);
        monthView.xINpNt2d = zDWsfFRp(locale);
        monthView.vskcqLTQ = locale;
        int firstDayOfWeek = calendar.getFirstDayOfWeek();
        CalendarRowView calendarRowView = (CalendarRowView) monthView.vo5p9AUA.getChildAt(0);
        for (int i16 = 0; i16 < 7; i16++) {
            calendar.set(7, aXYSYCVY(firstDayOfWeek, i16, monthView.xINpNt2d));
            TextView textView = (TextView) calendarRowView.getChildAt(i16);
            if (dateFormat.format(calendar.getTime()) != null && !TextUtils.isEmpty(dateFormat.format(calendar.getTime()))) {
                textView.setText(locale.equals(Locale.ENGLISH) ? dateFormat.format(calendar.getTime()).charAt(0) + "" : dateFormat.format(calendar.getTime()));
            }
        }
        calendar.set(7, i15);
        monthView.gmzPK = rfq3aa8;
        monthView.zYD7SXW6 = list;
        return monthView;
    }

    public static void setListViewHeightBasedOnChildren(ListView listView) {
        AAnYcst aAnYcst = (AAnYcst) listView.getAdapter();
        if (aAnYcst == null) {
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(listView.getWidth(), 0);
        View view = null;
        int measuredHeight = 0;
        for (int i10 = 0; i10 < aAnYcst.getCount(); i10++) {
            view = aAnYcst.getView(i10, view, listView);
            if (i10 == 0) {
                view.setLayoutParams(new ViewGroup.LayoutParams(iMakeMeasureSpec, -2));
            }
            view.measure(iMakeMeasureSpec, 0);
            measuredHeight += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = measuredHeight + (listView.getDividerHeight() * (aAnYcst.getCount() - 1));
        listView.setLayoutParams(layoutParams);
    }

    public static boolean zDWsfFRp(Locale locale) {
        byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
        return directionality == 1 || directionality == 2;
    }

    public void eLbhX59K(N1vNRFSd n1vNRFSd, List list, boolean z10, Typeface typeface, Typeface typeface2) {
        boolean z11;
        MY3jR mY3jR;
        LNd998w.aXYSYCVY("Initializing MonthView (%d) for %s", Integer.valueOf(System.identityHashCode(this)), n1vNRFSd);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z12 = true;
        if (this.zigsCJW) {
            this.njNibPNp.setGravity(1);
            try {
                this.njNibPNp.setText(new SimpleDateFormat(getContext().getString(Lx1jI.month_name_format_for_flight), this.vskcqLTQ).format(new SimpleDateFormat(getContext().getString(Lx1jI.month_name_format), this.vskcqLTQ).parse(n1vNRFSd.aXYSYCVY())));
            } catch (ParseException e10) {
                e10.printStackTrace();
            }
        } else {
            this.njNibPNp.setText(n1vNRFSd.aXYSYCVY());
        }
        NumberFormat numberFormat = NumberFormat.getInstance(this.vskcqLTQ);
        int size = list.size();
        this.vo5p9AUA.setNumRows(size);
        int i10 = 0;
        while (i10 < 6) {
            int i11 = i10 + 1;
            CalendarRowView calendarRowView = (CalendarRowView) this.vo5p9AUA.getChildAt(i11);
            calendarRowView.setListener(this.gmzPK);
            if (i10 < size) {
                calendarRowView.setVisibility(0);
                List list2 = (List) list.get(i10);
                int i12 = 0;
                while (i12 < list2.size()) {
                    com.squareup.timessquare.MY3jR mY3jR2 = (com.squareup.timessquare.MY3jR) list2.get(this.xINpNt2d ? 6 - i12 : i12);
                    CalendarCellView calendarCellView = (CalendarCellView) calendarRowView.getChildAt(i12);
                    boolean z13 = z12;
                    String str = numberFormat.format(mY3jR2.eLbhX59K());
                    if (!calendarCellView.getDayOfMonthTextView().getText().equals(str)) {
                        calendarCellView.getDayOfMonthTextView().setText(str);
                        calendarCellView.getDayOfMonthTextView().setTextSize(2, 14.0f);
                        calendarCellView.getDayOfMonthTextView().setTypeface(this.fdmP9GD, 0);
                    }
                    calendarCellView.setEnabled(mY3jR2.zDWsfFRp());
                    calendarCellView.setClickable(!z10);
                    calendarCellView.setSelectable(mY3jR2.osx7Pl0E());
                    calendarCellView.setSelected(mY3jR2.dUI84());
                    calendarCellView.setCurrentMonth(mY3jR2.zDWsfFRp());
                    calendarCellView.setToday(mY3jR2.oZ7qYn());
                    calendarCellView.setRangeState(mY3jR2.aXYSYCVY());
                    calendarCellView.setHighlighted(mY3jR2.ivfTYNl());
                    calendarCellView.setTag(mY3jR2);
                    List list3 = this.zYD7SXW6;
                    if (list3 != null) {
                        Iterator it2 = list3.iterator();
                        if (it2.hasNext()) {
                            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                            mY3jR2.eszJ2B0a();
                            throw null;
                        }
                    }
                    i12++;
                    z12 = z13;
                }
                z11 = z12;
                mY3jR = null;
            } else {
                z11 = z12;
                mY3jR = null;
                calendarRowView.setVisibility(8);
            }
            List list4 = this.pz7TsV;
            if (list4 == null || list4.isEmpty() || this.pz7TsV.size() <= 0) {
                this.dNE3s.setVisibility(8);
            } else {
                this.dNE3s.setVisibility(0);
                this.i2VlO.setAdapter((ListAdapter) new AAnYcst());
                setListViewHeightBasedOnChildren(this.i2VlO);
            }
            i10 = i11;
            z12 = z11;
        }
        if (typeface != null) {
            osx7Pl0E();
        }
        if (typeface2 != null) {
            ivfTYNl();
        }
        LNd998w.aXYSYCVY("MonthView.init took %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public List<Object> getDecorators() {
        return this.zYD7SXW6;
    }

    public final void ivfTYNl() {
        CalendarGridView calendarGridView = this.vo5p9AUA;
        if (calendarGridView == null) {
            return;
        }
        calendarGridView.setTypeface(Typeface.create("sans-serif", 0));
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.njNibPNp = (TextView) findViewById(HicDZW.title);
        this.vo5p9AUA = (CalendarGridView) findViewById(HicDZW.calendar_grid);
        this.dNE3s = (LinearLayout) findViewById(HicDZW.flight_holiday_list_layout);
        this.i2VlO = (ListView) findViewById(HicDZW.flight_holiday_list);
    }

    public final void osx7Pl0E() {
        TextView textView = this.njNibPNp;
        if (textView == null) {
            return;
        }
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
    }

    public void setDayBackground(int i10) {
        this.vo5p9AUA.setDayBackground(i10);
    }

    public void setDayTextColor(int i10) {
        this.vo5p9AUA.setDayTextColor(i10);
    }

    public void setDayViewAdapter(p679w9.AAnYcst aAnYcst) {
        this.vo5p9AUA.setDayViewAdapter(aAnYcst);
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

    public void setFromFlight(boolean z10) {
        this.zigsCJW = z10;
    }

    public void setHeaderTextColor(int i10) {
        this.vo5p9AUA.setHeaderTextColor(i10);
    }

    public void setHolidayList(List<String> list) {
        this.pz7TsV = list;
    }

    public void setTitleTextColor(int i10) {
        this.njNibPNp.setTextColor(i10);
    }

    public void setImmediateDateVisibility(int i10) {
    }
}
