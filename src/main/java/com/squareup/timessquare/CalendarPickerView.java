package com.squareup.timessquare;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p497q7.SFMiYa;
import p679w9.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CalendarPickerView extends ListView {
    public boolean aunfN;
    public Calendar bBHqyf;
    public Typeface c7YX1WU9;
    public Calendar cOkM2;
    public DateFormat ca3iT;
    public Locale dNE3s;
    public List egwiL;
    public final List fdmP9GD;
    public final MonthView.RFQ3AA8 gmzPK;
    public int gzG2nSGx;
    public p679w9.AAnYcst hPPIn;
    public DateFormat i2VlO;
    public JQAVH jac3rpKK;
    public int kEFka3;
    public Calendar lw3QOa;
    public int lxTJQA;
    public int nhkrxQ;
    public final W7Cnq5 njNibPNp;
    public final List pz7TsV;
    public int qLTwSRg;
    public boolean sRtu3PUY;
    public Map tEbMphw;
    public Typeface unpHX;
    public final List vo5p9AUA;
    public final List vskcqLTQ;
    public boolean vzUOf;
    public final List xINpNt2d;
    public Calendar xnFvJEz;
    public Lx1jI ytgMq;
    public final List zYD7SXW6;
    public DateFormat zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg {
        public int aXYSYCVY;
        public com.squareup.timessquare.MY3jR eszJ2B0a;

        public GU39Hcg(com.squareup.timessquare.MY3jR mY3jR, int i10) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface HicDZW {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface JQAVH {
        void eszJ2B0a(Date date);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum Lx1jI {
        SINGLE,
        MULTIPLE,
        RANGE
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Lx1jI.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Lx1jI.RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Lx1jI.MULTIPLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Lx1jI.SINGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements JQAVH {
        public N1vNRFSd() {
        }

        @Override // com.squareup.timessquare.CalendarPickerView.JQAVH
        public void eszJ2B0a(Date date) {
            CalendarPickerView.this.getResources().getString(p679w9.Lx1jI.invalid_date, CalendarPickerView.this.ca3iT.format(CalendarPickerView.this.bBHqyf.getTime()), CalendarPickerView.this.ca3iT.format(CalendarPickerView.this.xnFvJEz.getTime()));
        }

        public /* synthetic */ N1vNRFSd(CalendarPickerView calendarPickerView, p679w9.MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements MonthView.RFQ3AA8 {
        public RFQ3AA8() {
        }

        @Override // com.squareup.timessquare.MonthView.RFQ3AA8
        public void eszJ2B0a(com.squareup.timessquare.MY3jR mY3jR) {
            Date dateEszJ2B0a = mY3jR.eszJ2B0a();
            CalendarPickerView.sMxPLer(CalendarPickerView.this);
            if (CalendarPickerView.eTQUrp(dateEszJ2B0a, CalendarPickerView.this.bBHqyf, CalendarPickerView.this.xnFvJEz) && CalendarPickerView.this.d3penA(dateEszJ2B0a)) {
                CalendarPickerView.this.gA0EO(dateEszJ2B0a, mY3jR);
                CalendarPickerView.ivfTYNl(CalendarPickerView.this);
            } else if (CalendarPickerView.this.jac3rpKK != null) {
                CalendarPickerView.this.jac3rpKK.eszJ2B0a(dateEszJ2B0a);
            }
        }

        public /* synthetic */ RFQ3AA8(CalendarPickerView calendarPickerView, p679w9.MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends BaseAdapter {
        public final LayoutInflater njNibPNp;

        public /* synthetic */ W7Cnq5(CalendarPickerView calendarPickerView, p679w9.MY3jR mY3jR) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return CalendarPickerView.this.zYD7SXW6.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            return CalendarPickerView.this.zYD7SXW6.get(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            MonthView monthViewEszJ2B0a = (MonthView) view;
            if (monthViewEszJ2B0a == null || !monthViewEszJ2B0a.getTag(p679w9.HicDZW.day_view_adapter_class).equals(CalendarPickerView.this.hPPIn.getClass())) {
                LayoutInflater layoutInflater = this.njNibPNp;
                DateFormat dateFormat = CalendarPickerView.this.zigsCJW;
                CalendarPickerView calendarPickerView = CalendarPickerView.this;
                monthViewEszJ2B0a = MonthView.eszJ2B0a(viewGroup, layoutInflater, dateFormat, calendarPickerView.gmzPK, calendarPickerView.lw3QOa, calendarPickerView.qLTwSRg, CalendarPickerView.this.kEFka3, CalendarPickerView.this.nhkrxQ, CalendarPickerView.this.gzG2nSGx, CalendarPickerView.this.aunfN, CalendarPickerView.this.lxTJQA, CalendarPickerView.this.egwiL, CalendarPickerView.this.dNE3s, CalendarPickerView.this.hPPIn);
                monthViewEszJ2B0a.setTag(p679w9.HicDZW.day_view_adapter_class, CalendarPickerView.this.hPPIn.getClass());
            } else {
                monthViewEszJ2B0a.setDecorators(CalendarPickerView.this.egwiL);
            }
            MonthView monthView = monthViewEszJ2B0a;
            monthView.setFromFlight(CalendarPickerView.this.vzUOf);
            if (!CalendarPickerView.this.tEbMphw.isEmpty()) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SFMiYa.HOTEL_SEARCH_CANCEL_DATE_FORMAT);
                Calendar calendar = Calendar.getInstance(CalendarPickerView.this.dNE3s);
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : CalendarPickerView.this.tEbMphw.entrySet()) {
                    calendar.setTime((Date) entry.getKey());
                    if (calendar.get(2) == ((p679w9.N1vNRFSd) CalendarPickerView.this.zYD7SXW6.get(i10)).eLbhX59K() && calendar.get(1) == ((p679w9.N1vNRFSd) CalendarPickerView.this.zYD7SXW6.get(i10)).zDWsfFRp()) {
                        arrayList.add(simpleDateFormat.format((Date) entry.getKey()) + " - " + ((String) entry.getValue()));
                    }
                }
                if (arrayList.isEmpty() || arrayList.size() <= 0) {
                    monthView.setHolidayList(null);
                } else {
                    monthView.setHolidayList(arrayList);
                }
            }
            monthView.eLbhX59K((p679w9.N1vNRFSd) CalendarPickerView.this.zYD7SXW6.get(i10), (List) CalendarPickerView.this.vo5p9AUA.get(i10), CalendarPickerView.this.sRtu3PUY, Typeface.create("sans-serif-medium", 0), CalendarPickerView.this.unpHX);
            return monthView;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return false;
        }

        public W7Cnq5() {
            this.njNibPNp = LayoutInflater.from(CalendarPickerView.this.getContext());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b {
        public XbU7b() {
        }

        public XbU7b aXYSYCVY(Collection collection) {
            if (CalendarPickerView.this.ytgMq == Lx1jI.SINGLE && collection.size() > 1) {
                throw new IllegalArgumentException("SINGLE mode can't be used with multiple selectedDates");
            }
            if (CalendarPickerView.this.ytgMq == Lx1jI.RANGE && collection.size() > 2) {
                throw new IllegalArgumentException("RANGE mode only allows two selectedDates.  You tried to pass " + collection.size());
            }
            if (collection != null) {
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    CalendarPickerView.this.m7KrVcu((Date) it2.next());
                }
            }
            CalendarPickerView.this.aNB31q();
            CalendarPickerView.this.hOK23P5();
            return this;
        }

        public XbU7b eszJ2B0a(Date date) {
            return aXYSYCVY(Collections.singletonList(date));
        }
    }

    public CalendarPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vo5p9AUA = new ArrayList();
        p679w9.MY3jR mY3jR = null;
        this.gmzPK = new RFQ3AA8(this, mY3jR);
        this.zYD7SXW6 = new ArrayList();
        this.xINpNt2d = new ArrayList();
        this.fdmP9GD = new ArrayList();
        this.vskcqLTQ = new ArrayList();
        this.pz7TsV = new ArrayList();
        this.jac3rpKK = new N1vNRFSd(this, mY3jR);
        this.hPPIn = new p679w9.RFQ3AA8();
        this.tEbMphw = new HashMap();
        this.vzUOf = false;
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.CalendarPickerView);
        int i10 = VVpVRy.CalendarPickerView_android_background;
        int i11 = p679w9.W7Cnq5.creamy_white;
        int color = typedArrayObtainStyledAttributes.getColor(i10, resources.getColor(i11));
        this.qLTwSRg = typedArrayObtainStyledAttributes.getColor(VVpVRy.CalendarPickerView_tsquare_dividerColor, resources.getColor(i11));
        this.kEFka3 = typedArrayObtainStyledAttributes.getResourceId(VVpVRy.CalendarPickerView_tsquare_dayBackground, p679w9.GU39Hcg.calender_cell_background);
        this.nhkrxQ = typedArrayObtainStyledAttributes.getResourceId(VVpVRy.CalendarPickerView_tsquare_dayTextColor, p679w9.W7Cnq5.calendar_text_selector);
        int i12 = VVpVRy.CalendarPickerView_tsquare_titleTextColor;
        int i13 = p679w9.W7Cnq5.calendar_text_active;
        this.gzG2nSGx = typedArrayObtainStyledAttributes.getColor(i12, resources.getColor(i13));
        this.aunfN = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.CalendarPickerView_tsquare_displayHeader, true);
        this.lxTJQA = typedArrayObtainStyledAttributes.getColor(VVpVRy.CalendarPickerView_tsquare_headerTextColor, resources.getColor(i13));
        typedArrayObtainStyledAttributes.recycle();
        this.njNibPNp = new W7Cnq5(this, mY3jR);
        setDivider(null);
        setDividerHeight(0);
        setBackgroundColor(color);
        setCacheColorHint(color);
        Locale locale = new Locale(getDefaultLanguage());
        this.dNE3s = locale;
        this.lw3QOa = Calendar.getInstance(locale);
        this.bBHqyf = Calendar.getInstance(this.dNE3s);
        this.xnFvJEz = Calendar.getInstance(this.dNE3s);
        this.cOkM2 = Calendar.getInstance(this.dNE3s);
        this.i2VlO = new SimpleDateFormat(context.getString(p679w9.Lx1jI.month_name_format), this.dNE3s);
        this.zigsCJW = new SimpleDateFormat(context.getString(p679w9.Lx1jI.day_name_format), this.dNE3s);
        this.ca3iT = DateFormat.getDateInstance(2, this.dNE3s);
        if (isInEditMode()) {
            Calendar calendar = Calendar.getInstance(this.dNE3s);
            calendar.add(1, 1);
            egsKh(new Date(), calendar.getTime()).eszJ2B0a(new Date());
        }
    }

    public static boolean eTQUrp(Date date, Calendar calendar, Calendar calendar2) {
        Date time = calendar.getTime();
        return (date.equals(time) || date.after(time)) && date.before(calendar2.getTime());
    }

    public static Calendar f4bPf(List list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        Collections.sort(list);
        return (Calendar) list.get(list.size() - 1);
    }

    private static String getDefaultLanguage() {
        String language = Locale.getDefault().getLanguage();
        return (language.equalsIgnoreCase("en") || language.equalsIgnoreCase("hi") || language.equalsIgnoreCase("ta") || language.equalsIgnoreCase("te") || language.equalsIgnoreCase("kn") || language.equalsIgnoreCase("pa") || language.equalsIgnoreCase("mr") || language.equalsIgnoreCase("gu") || language.equalsIgnoreCase("bn") || language.equalsIgnoreCase("or") || language.equalsIgnoreCase("ml")) ? language : "en";
    }

    public static /* synthetic */ HicDZW ivfTYNl(CalendarPickerView calendarPickerView) {
        calendarPickerView.getClass();
        return null;
    }

    public static String jdF33N(Date date, Date date2) {
        return "minDate: " + date + "\nmaxDate: " + date2;
    }

    public static boolean mK94T(Calendar calendar, Calendar calendar2, Calendar calendar3) {
        return eTQUrp(calendar.getTime(), calendar2, calendar3);
    }

    public static Calendar myMyVU(List list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        Collections.sort(list);
        return (Calendar) list.get(0);
    }

    public static /* synthetic */ AAnYcst sMxPLer(CalendarPickerView calendarPickerView) {
        calendarPickerView.getClass();
        return null;
    }

    public static void setMidnight(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    public static boolean sgXstV(Calendar calendar, Calendar calendar2) {
        return calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1) && calendar.get(5) == calendar2.get(5);
    }

    public static boolean wtGiK9b(List list, Calendar calendar) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (sgXstV(calendar, (Calendar) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean ydGaB1bU(Calendar calendar, p679w9.N1vNRFSd n1vNRFSd) {
        return calendar.get(2) == n1vNRFSd.eLbhX59K() && calendar.get(1) == n1vNRFSd.zDWsfFRp();
    }

    public final void aNB31q() {
        Calendar calendar = Calendar.getInstance(this.dNE3s);
        Integer numValueOf = null;
        Integer numValueOf2 = null;
        for (int i10 = 0; i10 < this.zYD7SXW6.size(); i10++) {
            p679w9.N1vNRFSd n1vNRFSd = (p679w9.N1vNRFSd) this.zYD7SXW6.get(i10);
            if (numValueOf == null) {
                Iterator it2 = this.vskcqLTQ.iterator();
                while (it2.hasNext()) {
                    if (ydGaB1bU((Calendar) it2.next(), n1vNRFSd)) {
                        numValueOf = Integer.valueOf(i10);
                        break;
                    }
                }
                if (numValueOf == null && numValueOf2 == null && ydGaB1bU(calendar, n1vNRFSd)) {
                    numValueOf2 = Integer.valueOf(i10);
                }
            }
        }
        if (numValueOf != null) {
            fIz14cTt(numValueOf.intValue());
        } else if (numValueOf2 != null) {
            fIz14cTt(numValueOf2.intValue());
        }
    }

    public XbU7b ceTXybVl(Date date, Date date2, Locale locale) {
        if (date == null || date2 == null) {
            throw new IllegalArgumentException("minDate and maxDate must be non-null.  " + jdF33N(date, date2));
        }
        if (date.after(date2)) {
            throw new IllegalArgumentException("minDate must be before maxDate.  " + jdF33N(date, date2));
        }
        if (locale == null) {
            throw new IllegalArgumentException("Locale is null.");
        }
        this.dNE3s = locale;
        this.lw3QOa = Calendar.getInstance(locale);
        this.bBHqyf = Calendar.getInstance(locale);
        this.xnFvJEz = Calendar.getInstance(locale);
        this.cOkM2 = Calendar.getInstance(locale);
        this.i2VlO = new SimpleDateFormat(getContext().getString(p679w9.Lx1jI.month_name_format), locale);
        for (p679w9.N1vNRFSd n1vNRFSd : this.zYD7SXW6) {
            n1vNRFSd.ivfTYNl(this.i2VlO.format(n1vNRFSd.eszJ2B0a()));
        }
        this.zigsCJW = new SimpleDateFormat(getContext().getString(p679w9.Lx1jI.day_name_format), locale);
        this.ca3iT = DateFormat.getDateInstance(2, locale);
        this.ytgMq = Lx1jI.SINGLE;
        this.vskcqLTQ.clear();
        this.xINpNt2d.clear();
        this.pz7TsV.clear();
        this.fdmP9GD.clear();
        this.vo5p9AUA.clear();
        this.zYD7SXW6.clear();
        this.bBHqyf.setTime(date);
        this.xnFvJEz.setTime(date2);
        setMidnight(this.bBHqyf);
        setMidnight(this.xnFvJEz);
        this.sRtu3PUY = false;
        this.xnFvJEz.add(12, -1);
        this.cOkM2.setTime(this.bBHqyf.getTime());
        int i10 = this.xnFvJEz.get(2);
        int i11 = this.xnFvJEz.get(1);
        while (true) {
            if ((this.cOkM2.get(2) > i10 && this.cOkM2.get(1) >= i11) || this.cOkM2.get(1) >= i11 + 1) {
                break;
            }
            Date time = this.cOkM2.getTime();
            p679w9.N1vNRFSd n1vNRFSd2 = new p679w9.N1vNRFSd(this.cOkM2.get(2), this.cOkM2.get(1), time, this.i2VlO.format(time));
            this.vo5p9AUA.add(z3luKc(n1vNRFSd2, this.cOkM2));
            p679w9.LNd998w.aXYSYCVY("Adding month %s", n1vNRFSd2);
            this.zYD7SXW6.add(n1vNRFSd2);
            this.cOkM2.add(2, 1);
        }
        hOK23P5();
        return new XbU7b();
    }

    public final boolean d3penA(Date date) {
        return true;
    }

    public final Date eImdmIyv(Date date, Calendar calendar) {
        for (com.squareup.timessquare.MY3jR mY3jR : this.xINpNt2d) {
            if (mY3jR.eszJ2B0a().equals(date)) {
                mY3jR.zPJpxWz(false);
                this.xINpNt2d.remove(mY3jR);
                date = null;
                break;
            }
        }
        for (Calendar calendar2 : this.vskcqLTQ) {
            if (sgXstV(calendar2, calendar)) {
                this.vskcqLTQ.remove(calendar2);
                break;
            }
        }
        return date;
    }

    public XbU7b egsKh(Date date, Date date2) {
        return ceTXybVl(date, date2, new Locale(getDefaultLanguage()));
    }

    public final void fIz14cTt(int i10) {
        sVizei(i10, false);
    }

    public final GU39Hcg fk0tr(Date date) {
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance(this.dNE3s);
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance(this.dNE3s);
        Iterator it2 = this.vo5p9AUA.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            Iterator it3 = ((List) it2.next()).iterator();
            while (it3.hasNext()) {
                for (com.squareup.timessquare.MY3jR mY3jR : (List) it3.next()) {
                    calendar2.setTime(mY3jR.eszJ2B0a());
                    if (sgXstV(calendar2, calendar) && mY3jR.osx7Pl0E()) {
                        return new GU39Hcg(mY3jR, i10);
                    }
                }
            }
            i10++;
        }
        return null;
    }

    public final boolean gA0EO(Date date, com.squareup.timessquare.MY3jR mY3jR) {
        Calendar calendar = Calendar.getInstance(this.dNE3s);
        calendar.setTime(date);
        setMidnight(calendar);
        Iterator it2 = this.xINpNt2d.iterator();
        while (it2.hasNext()) {
            ((com.squareup.timessquare.MY3jR) it2.next()).rjljd6i(com.squareup.timessquare.MY3jR.EnumC1302MY3jR.NONE);
        }
        int i10 = MY3jR.eszJ2B0a[this.ytgMq.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                date = eImdmIyv(date, calendar);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("Unknown selectionMode " + this.ytgMq);
                }
                nyeBEo();
            }
        } else if (this.vskcqLTQ.size() > 1) {
            nyeBEo();
        } else if (this.vskcqLTQ.size() == 1 && calendar.before(this.vskcqLTQ.get(0))) {
            nyeBEo();
        }
        if (date != null) {
            if (this.xINpNt2d.size() == 0 || !((com.squareup.timessquare.MY3jR) this.xINpNt2d.get(0)).equals(mY3jR)) {
                this.xINpNt2d.add(mY3jR);
                mY3jR.zPJpxWz(true);
            }
            this.vskcqLTQ.add(calendar);
            if (this.ytgMq == Lx1jI.RANGE && this.xINpNt2d.size() > 1) {
                Date dateEszJ2B0a = ((com.squareup.timessquare.MY3jR) this.xINpNt2d.get(0)).eszJ2B0a();
                Date dateEszJ2B0a2 = ((com.squareup.timessquare.MY3jR) this.xINpNt2d.get(1)).eszJ2B0a();
                ((com.squareup.timessquare.MY3jR) this.xINpNt2d.get(0)).rjljd6i(com.squareup.timessquare.MY3jR.EnumC1302MY3jR.FIRST);
                ((com.squareup.timessquare.MY3jR) this.xINpNt2d.get(1)).rjljd6i(com.squareup.timessquare.MY3jR.EnumC1302MY3jR.LAST);
                Iterator it3 = this.vo5p9AUA.iterator();
                while (it3.hasNext()) {
                    Iterator it4 = ((List) it3.next()).iterator();
                    while (it4.hasNext()) {
                        for (com.squareup.timessquare.MY3jR mY3jR2 : (List) it4.next()) {
                            if (mY3jR2.eszJ2B0a().after(dateEszJ2B0a) && mY3jR2.eszJ2B0a().before(dateEszJ2B0a2) && mY3jR2.osx7Pl0E()) {
                                mY3jR2.zPJpxWz(true);
                                mY3jR2.rjljd6i(com.squareup.timessquare.MY3jR.EnumC1302MY3jR.MIDDLE);
                                this.xINpNt2d.add(mY3jR2);
                            }
                        }
                    }
                }
            }
        }
        hOK23P5();
        return date != null;
    }

    public List<Object> getDecorators() {
        return this.egwiL;
    }

    public Date getSelectedDate() {
        if (this.vskcqLTQ.size() > 0) {
            return ((Calendar) this.vskcqLTQ.get(0)).getTime();
        }
        return null;
    }

    public List<Date> getSelectedDates() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.xINpNt2d.iterator();
        while (it2.hasNext()) {
            arrayList.add(((com.squareup.timessquare.MY3jR) it2.next()).eszJ2B0a());
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final void hOK23P5() {
        if (getAdapter() == null) {
            setAdapter((ListAdapter) this.njNibPNp);
        }
        this.njNibPNp.notifyDataSetChanged();
    }

    public boolean m7KrVcu(Date date) {
        return rrOpSI(date, false);
    }

    public final void nyeBEo() {
        Iterator it2 = this.xINpNt2d.iterator();
        while (it2.hasNext()) {
            ((com.squareup.timessquare.MY3jR) it2.next()).zPJpxWz(false);
        }
        this.xINpNt2d.clear();
        this.vskcqLTQ.clear();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.zYD7SXW6.isEmpty()) {
            throw new IllegalStateException("Must have at least one month to display.  Did you forget to call init()?");
        }
        super.onMeasure(i10, i11);
    }

    public boolean rrOpSI(Date date, boolean z10) {
        yiLiUsMh(date);
        GU39Hcg gU39HcgFk0tr = fk0tr(date);
        if (gU39HcgFk0tr == null || !d3penA(date)) {
            return false;
        }
        boolean zGA0EO = gA0EO(date, gU39HcgFk0tr.eszJ2B0a);
        if (zGA0EO) {
            sVizei(gU39HcgFk0tr.aXYSYCVY, z10);
        }
        return zGA0EO;
    }

    public final void sVizei(int i10, boolean z10) {
        p679w9.LNd998w.aXYSYCVY("Scrolling to position %d", Integer.valueOf(i10));
        if (z10) {
            smoothScrollToPosition(i10);
        } else {
            setSelection(i10);
        }
    }

    public void setCustomDayView(p679w9.AAnYcst aAnYcst) {
        this.hPPIn = aAnYcst;
        W7Cnq5 w7Cnq5 = this.njNibPNp;
        if (w7Cnq5 != null) {
            w7Cnq5.notifyDataSetChanged();
        }
    }

    public void setDateTypeface(Typeface typeface) {
        this.unpHX = Typeface.create("sans-serif", 0);
        hOK23P5();
    }

    public void setDecorators(List<Object> list) {
        this.egwiL = list;
        W7Cnq5 w7Cnq5 = this.njNibPNp;
        if (w7Cnq5 != null) {
            w7Cnq5.notifyDataSetChanged();
        }
    }

    public void setFromFlight(boolean z10) {
        this.vzUOf = z10;
    }

    public void setHolidayList(Map<Date, String> map) {
        this.tEbMphw = map;
        W7Cnq5 w7Cnq5 = this.njNibPNp;
        if (w7Cnq5 != null) {
            w7Cnq5.notifyDataSetChanged();
        }
    }

    public void setOnInvalidDateSelectedListener(JQAVH jqavh) {
        this.jac3rpKK = jqavh;
    }

    public void setTitleTypeface(Typeface typeface) {
        this.c7YX1WU9 = Typeface.create("sans-serif-medium", 0);
        hOK23P5();
    }

    public void setTypeface(Typeface typeface) {
        setTitleTypeface(typeface);
        setDateTypeface(typeface);
    }

    public List z3luKc(p679w9.N1vNRFSd n1vNRFSd, Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(this.dNE3s);
        calendar2.setTime(calendar.getTime());
        ArrayList arrayList = new ArrayList();
        calendar2.set(5, 1);
        int i10 = 7;
        int firstDayOfWeek = calendar2.getFirstDayOfWeek() - calendar2.get(7);
        if (firstDayOfWeek > 0) {
            firstDayOfWeek -= 7;
        }
        calendar2.add(5, firstDayOfWeek);
        Calendar calendarMyMyVU = myMyVU(this.vskcqLTQ);
        Calendar calendarF4bPf = f4bPf(this.vskcqLTQ);
        while (true) {
            if ((calendar2.get(2) >= n1vNRFSd.eLbhX59K() + 1 && calendar2.get(1) >= n1vNRFSd.zDWsfFRp()) || calendar2.get(1) > n1vNRFSd.zDWsfFRp()) {
                break;
            }
            p679w9.LNd998w.aXYSYCVY("Building week row starting at %s", calendar2.getTime());
            ArrayList arrayList2 = new ArrayList();
            arrayList.add(arrayList2);
            int i11 = 0;
            while (i11 < i10) {
                Date time = calendar2.getTime();
                boolean z10 = calendar2.get(2) == n1vNRFSd.eLbhX59K();
                boolean z11 = z10 && wtGiK9b(this.vskcqLTQ, calendar2);
                boolean z12 = z10 && mK94T(calendar2, this.bBHqyf, this.xnFvJEz) && d3penA(time);
                boolean zSgXstV = sgXstV(calendar2, this.lw3QOa);
                boolean zWtGiK9b = wtGiK9b(this.pz7TsV, calendar2);
                int i12 = calendar2.get(5);
                com.squareup.timessquare.MY3jR.EnumC1302MY3jR enumC1302MY3jR = com.squareup.timessquare.MY3jR.EnumC1302MY3jR.NONE;
                if (this.vskcqLTQ.size() > 1) {
                    if (sgXstV(calendarMyMyVU, calendar2)) {
                        enumC1302MY3jR = com.squareup.timessquare.MY3jR.EnumC1302MY3jR.FIRST;
                    } else if (sgXstV(f4bPf(this.vskcqLTQ), calendar2)) {
                        enumC1302MY3jR = com.squareup.timessquare.MY3jR.EnumC1302MY3jR.LAST;
                    } else if (mK94T(calendar2, calendarMyMyVU, calendarF4bPf)) {
                        enumC1302MY3jR = com.squareup.timessquare.MY3jR.EnumC1302MY3jR.MIDDLE;
                    }
                }
                arrayList2.add(new com.squareup.timessquare.MY3jR(time, z10, z12, z11, zSgXstV, zWtGiK9b, i12, enumC1302MY3jR));
                calendar2.add(5, 1);
                i11++;
                i10 = 7;
            }
        }
        return arrayList;
    }

    public void setCellClickInterceptor(AAnYcst aAnYcst) {
    }

    public void setDateSelectableFilter(LNd998w lNd998w) {
    }

    public void setOnDateSelectedListener(HicDZW hicDZW) {
    }

    public final void yiLiUsMh(Date date) {
    }
}
