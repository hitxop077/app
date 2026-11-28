package com.squareup.timessquare.v2;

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
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import p679w9.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CalendarPickerView extends ListView {
    public int aunfN;
    public DateFormat bBHqyf;
    public boolean c7YX1WU9;
    public Calendar cOkM2;
    public DateFormat ca3iT;
    public ArrayList dNE3s;
    public Typeface egwiL;
    public final List fdmP9GD;
    public final MonthView.MY3jR gmzPK;
    public int gzG2nSGx;
    public JQAVH hPPIn;
    public Locale i2VlO;
    public Typeface jac3rpKK;
    public Calendar kEFka3;
    public boolean lw3QOa;
    public int lxTJQA;
    public int nhkrxQ;
    public final GU39Hcg njNibPNp;
    public final List pz7TsV;
    public Lx1jI qLTwSRg;
    public Calendar sRtu3PUY;
    public List tEbMphw;
    public boolean tsE7SX;
    public int unpHX;
    public final p708x9.RFQ3AA8 vo5p9AUA;
    public final List vskcqLTQ;
    public p708x9.MY3jR vzUOf;
    public final List xINpNt2d;
    public DateFormat xnFvJEz;
    public Calendar ytgMq;
    public final List zYD7SXW6;
    public TimeZone zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AAnYcst {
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
    public class GU39Hcg extends BaseAdapter {
        public final LayoutInflater njNibPNp;

        public /* synthetic */ GU39Hcg(CalendarPickerView calendarPickerView, MY3jR mY3jR) {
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
            if (monthViewEszJ2B0a == null || !monthViewEszJ2B0a.getTag(p679w9.HicDZW.day_view_adapter_class).equals(CalendarPickerView.this.vzUOf.getClass())) {
                LayoutInflater layoutInflater = this.njNibPNp;
                DateFormat dateFormat = CalendarPickerView.this.bBHqyf;
                CalendarPickerView calendarPickerView = CalendarPickerView.this;
                monthViewEszJ2B0a = MonthView.eszJ2B0a(viewGroup, layoutInflater, dateFormat, calendarPickerView.gmzPK, calendarPickerView.kEFka3, calendarPickerView.nhkrxQ, CalendarPickerView.this.gzG2nSGx, CalendarPickerView.this.aunfN, CalendarPickerView.this.lxTJQA, CalendarPickerView.this.c7YX1WU9, CalendarPickerView.this.unpHX, CalendarPickerView.this.tEbMphw, CalendarPickerView.this.i2VlO, CalendarPickerView.this.vzUOf);
                monthViewEszJ2B0a.setTag(p679w9.HicDZW.day_view_adapter_class, CalendarPickerView.this.vzUOf.getClass());
            } else {
                monthViewEszJ2B0a.setDecorators(CalendarPickerView.this.tEbMphw);
            }
            MonthView monthView = monthViewEszJ2B0a;
            int size = CalendarPickerView.this.tsE7SX ? (CalendarPickerView.this.zYD7SXW6.size() - i10) - 1 : i10;
            if (size == 0) {
                monthView.eLbhX59K((p708x9.XbU7b) CalendarPickerView.this.zYD7SXW6.get(size), (List) CalendarPickerView.this.vo5p9AUA.getValueAtIndex(size), CalendarPickerView.this.lw3QOa, CalendarPickerView.this.jac3rpKK, CalendarPickerView.this.egwiL, CalendarPickerView.this.dNE3s, false);
                return monthView;
            }
            monthView.eLbhX59K((p708x9.XbU7b) CalendarPickerView.this.zYD7SXW6.get(size), (List) CalendarPickerView.this.vo5p9AUA.getValueAtIndex(size), CalendarPickerView.this.lw3QOa, CalendarPickerView.this.jac3rpKK, CalendarPickerView.this.egwiL, CalendarPickerView.this.dNE3s, true);
            return monthView;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return false;
        }

        public GU39Hcg() {
            this.njNibPNp = LayoutInflater.from(CalendarPickerView.this.getContext());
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
    public class LNd998w implements MonthView.MY3jR {
        public LNd998w() {
        }

        @Override // com.squareup.timessquare.v2.MonthView.MY3jR
        public void eszJ2B0a(p708x9.N1vNRFSd n1vNRFSd) {
            Date dateEszJ2B0a = n1vNRFSd.eszJ2B0a();
            if (CalendarPickerView.this.fdmP9GD.contains(n1vNRFSd)) {
                return;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(dateEszJ2B0a);
            int i10 = calendar.get(7);
            ArrayList arrayList = CalendarPickerView.this.dNE3s;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(i10))) {
                CalendarPickerView.c1pvtY(CalendarPickerView.this);
                if (CalendarPickerView.eTQUrp(dateEszJ2B0a, CalendarPickerView.this.cOkM2, CalendarPickerView.this.sRtu3PUY) && CalendarPickerView.this.ceTXybVl(dateEszJ2B0a)) {
                    CalendarPickerView.this.gA0EO(dateEszJ2B0a, n1vNRFSd);
                    CalendarPickerView.osx7Pl0E(CalendarPickerView.this);
                } else if (CalendarPickerView.this.hPPIn != null) {
                    CalendarPickerView.this.hPPIn.eszJ2B0a(dateEszJ2B0a);
                }
            }
        }

        public /* synthetic */ LNd998w(CalendarPickerView calendarPickerView, MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum Lx1jI {
        SINGLE,
        MULTIPLE,
        RANGE
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;

        public MY3jR(int i10, boolean z10) {
            this.njNibPNp = i10;
            this.vo5p9AUA = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            p708x9.LNd998w.aXYSYCVY("Scrolling to position %d", Integer.valueOf(this.njNibPNp));
            if (this.vo5p9AUA) {
                CalendarPickerView.this.smoothScrollToPosition(this.njNibPNp);
            } else {
                CalendarPickerView.this.setSelection(this.njNibPNp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 {
        public W7Cnq5() {
        }

        public W7Cnq5 aXYSYCVY(Collection collection) {
            if (CalendarPickerView.this.qLTwSRg == Lx1jI.SINGLE && collection.size() > 1) {
                throw new IllegalArgumentException("SINGLE mode can't be used with multiple selectedDates");
            }
            if (CalendarPickerView.this.qLTwSRg == Lx1jI.RANGE && collection.size() > 2) {
                throw new IllegalArgumentException("RANGE mode only allows two selectedDates.  You tried to pass " + collection.size());
            }
            if (collection != null) {
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                }
            }
            CalendarPickerView.this.fIz14cTt();
            CalendarPickerView.this.rrOpSI();
            return this;
        }

        public W7Cnq5 eszJ2B0a(Date date) {
            return aXYSYCVY(Collections.singletonList(date));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements JQAVH {
        public XbU7b() {
        }

        public /* synthetic */ XbU7b(CalendarPickerView calendarPickerView, MY3jR mY3jR) {
            this();
        }

        @Override // com.squareup.timessquare.v2.CalendarPickerView.JQAVH
        public void eszJ2B0a(Date date) {
        }
    }

    public CalendarPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vo5p9AUA = new p708x9.RFQ3AA8();
        MY3jR mY3jR = null;
        this.gmzPK = new LNd998w(this, mY3jR);
        this.zYD7SXW6 = new ArrayList();
        this.xINpNt2d = new ArrayList();
        this.fdmP9GD = new ArrayList();
        this.vskcqLTQ = new ArrayList();
        this.pz7TsV = new ArrayList();
        this.hPPIn = new XbU7b(this, mY3jR);
        this.vzUOf = new p708x9.AAnYcst();
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.CalendarPickerView);
        int color = typedArrayObtainStyledAttributes.getColor(VVpVRy.CalendarPickerView_android_background, resources.getColor(p679w9.W7Cnq5.calendar_bg));
        this.nhkrxQ = typedArrayObtainStyledAttributes.getColor(VVpVRy.CalendarPickerView_tsquare_dividerColor, resources.getColor(p679w9.W7Cnq5.calendar_divider));
        int i10 = VVpVRy.CalendarPickerView_tsquare_dayBackground;
        this.gzG2nSGx = typedArrayObtainStyledAttributes.getResourceId(i10, p679w9.GU39Hcg.calendar_bg_selector2);
        this.aunfN = typedArrayObtainStyledAttributes.getResourceId(i10, p679w9.GU39Hcg.day_text_color2);
        this.lxTJQA = typedArrayObtainStyledAttributes.getColor(VVpVRy.CalendarPickerView_tsquare_titleTextColor, resources.getColor(p679w9.W7Cnq5.dateTimeRangePickerTitleTextColor));
        this.c7YX1WU9 = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.CalendarPickerView_tsquare_displayHeader, true);
        this.unpHX = typedArrayObtainStyledAttributes.getColor(VVpVRy.CalendarPickerView_tsquare_headerTextColor, resources.getColor(p679w9.W7Cnq5.dateTimeRangePickerHeaderTextColor));
        typedArrayObtainStyledAttributes.recycle();
        this.njNibPNp = new GU39Hcg(this, mY3jR);
        setDivider(null);
        setDividerHeight(0);
        setBackgroundColor(color);
        setCacheColorHint(color);
        Locale locale = new Locale(getDefaultLanguage());
        this.i2VlO = locale;
        this.kEFka3 = Calendar.getInstance(locale);
        this.cOkM2 = Calendar.getInstance(this.i2VlO);
        this.sRtu3PUY = Calendar.getInstance(this.i2VlO);
        this.ytgMq = Calendar.getInstance(this.i2VlO);
        this.ca3iT = new SimpleDateFormat(context.getString(p679w9.Lx1jI.month_name_format), this.i2VlO);
        this.bBHqyf = new SimpleDateFormat(context.getString(p679w9.Lx1jI.day_name_format), this.i2VlO);
        DateFormat dateInstance = DateFormat.getDateInstance(2, this.i2VlO);
        this.xnFvJEz = dateInstance;
        dateInstance.setTimeZone(this.zigsCJW);
        if (isInEditMode()) {
            Calendar calendar = Calendar.getInstance(this.i2VlO);
            calendar.add(1, 1);
            z3luKc(new Date(), calendar.getTime()).eszJ2B0a(new Date());
        }
    }

    public static boolean aNB31q(Calendar calendar, p708x9.XbU7b xbU7b) {
        return calendar.get(2) == xbU7b.eLbhX59K() && calendar.get(1) == xbU7b.zDWsfFRp();
    }

    public static /* synthetic */ RFQ3AA8 c1pvtY(CalendarPickerView calendarPickerView) {
        calendarPickerView.getClass();
        return null;
    }

    public static Calendar d3penA(List list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        Collections.sort(list);
        return (Calendar) list.get(list.size() - 1);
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
        return (Calendar) list.get(0);
    }

    public static String getDefaultLanguage() {
        String language = Locale.getDefault().getLanguage();
        return (language.equalsIgnoreCase("en") || language.equalsIgnoreCase("hi") || language.equalsIgnoreCase("ta") || language.equalsIgnoreCase("te") || language.equalsIgnoreCase("kn") || language.equalsIgnoreCase("pa") || language.equalsIgnoreCase("mr") || language.equalsIgnoreCase("gu") || language.equalsIgnoreCase("bn") || language.equalsIgnoreCase("or") || language.equalsIgnoreCase("ml")) ? language : "en";
    }

    public static String jdF33N(Date date, Date date2) {
        return "minDate: " + date + "\nmaxDate: " + date2;
    }

    public static boolean mK94T(Calendar calendar, Calendar calendar2, Calendar calendar3) {
        return eTQUrp(calendar.getTime(), calendar2, calendar3);
    }

    public static /* synthetic */ HicDZW osx7Pl0E(CalendarPickerView calendarPickerView) {
        calendarPickerView.getClass();
        return null;
    }

    public static void setMidnight(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    public static boolean wtGiK9b(List list, Calendar calendar) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (ydGaB1bU(calendar, (Calendar) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean ydGaB1bU(Calendar calendar, Calendar calendar2) {
        return calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1) && calendar.get(5) == calendar2.get(5);
    }

    public final boolean ceTXybVl(Date date) {
        return true;
    }

    public final Date eImdmIyv(Date date, Calendar calendar) {
        for (p708x9.N1vNRFSd n1vNRFSd : this.xINpNt2d) {
            if (n1vNRFSd.eszJ2B0a().equals(date)) {
                n1vNRFSd.q1ORKN(false);
                this.xINpNt2d.remove(n1vNRFSd);
                date = null;
                break;
            }
        }
        for (Calendar calendar2 : this.vskcqLTQ) {
            if (ydGaB1bU(calendar2, calendar)) {
                this.vskcqLTQ.remove(calendar2);
                break;
            }
        }
        return date;
    }

    public W7Cnq5 egsKh(Date date, Date date2, TimeZone timeZone, Locale locale) {
        if (date == null || date2 == null) {
            throw new IllegalArgumentException("minDate and maxDate must be non-null.  " + jdF33N(date, date2));
        }
        if (date.after(date2)) {
            throw new IllegalArgumentException("minDate must be before maxDate.  " + jdF33N(date, date2));
        }
        if (locale == null) {
            throw new IllegalArgumentException("Locale is null.");
        }
        if (timeZone == null) {
            throw new IllegalArgumentException("Time zone is null.");
        }
        this.zigsCJW = timeZone;
        this.i2VlO = locale;
        this.kEFka3 = Calendar.getInstance(locale);
        this.cOkM2 = Calendar.getInstance(locale);
        this.sRtu3PUY = Calendar.getInstance(locale);
        this.ytgMq = Calendar.getInstance(locale);
        this.ca3iT = new SimpleDateFormat(getContext().getString(p679w9.Lx1jI.month_name_format), locale);
        for (p708x9.XbU7b xbU7b : this.zYD7SXW6) {
            xbU7b.ivfTYNl(this.ca3iT.format(xbU7b.eszJ2B0a()));
        }
        this.bBHqyf = new SimpleDateFormat(getContext().getString(p679w9.Lx1jI.day_name_format), locale);
        DateFormat dateInstance = DateFormat.getDateInstance(2, locale);
        this.xnFvJEz = dateInstance;
        dateInstance.setTimeZone(timeZone);
        this.qLTwSRg = Lx1jI.SINGLE;
        this.vskcqLTQ.clear();
        this.xINpNt2d.clear();
        this.pz7TsV.clear();
        this.fdmP9GD.clear();
        this.vo5p9AUA.clear();
        this.zYD7SXW6.clear();
        this.cOkM2.setTime(date);
        this.sRtu3PUY.setTime(date2);
        setMidnight(this.cOkM2);
        setMidnight(this.sRtu3PUY);
        this.lw3QOa = false;
        this.sRtu3PUY.add(12, -1);
        this.ytgMq.setTime(this.cOkM2.getTime());
        int i10 = this.sRtu3PUY.get(2);
        int i11 = this.sRtu3PUY.get(1);
        while (true) {
            if ((this.ytgMq.get(2) > i10 && this.ytgMq.get(1) >= i11) || this.ytgMq.get(1) >= i11 + 1) {
                break;
            }
            Date time = this.ytgMq.getTime();
            p708x9.XbU7b xbU7b2 = new p708x9.XbU7b(this.ytgMq.get(2), this.ytgMq.get(1), time, this.ca3iT.format(time));
            this.vo5p9AUA.put(sgXstV(xbU7b2), fk0tr(xbU7b2, this.ytgMq));
            p708x9.LNd998w.aXYSYCVY("Adding month %s", xbU7b2);
            this.zYD7SXW6.add(xbU7b2);
            this.ytgMq.add(2, 1);
        }
        rrOpSI();
        return new W7Cnq5();
    }

    public final void fIz14cTt() {
        Calendar calendar = Calendar.getInstance(this.zigsCJW, this.i2VlO);
        Integer numValueOf = null;
        Integer numValueOf2 = null;
        for (int i10 = 0; i10 < this.zYD7SXW6.size(); i10++) {
            p708x9.XbU7b xbU7b = (p708x9.XbU7b) this.zYD7SXW6.get(i10);
            if (numValueOf == null) {
                Iterator it2 = this.vskcqLTQ.iterator();
                while (it2.hasNext()) {
                    if (aNB31q((Calendar) it2.next(), xbU7b)) {
                        numValueOf = Integer.valueOf(i10);
                        break;
                    }
                }
                if (numValueOf == null && numValueOf2 == null && aNB31q(calendar, xbU7b)) {
                    numValueOf2 = Integer.valueOf(i10);
                }
            }
        }
        if (numValueOf != null) {
            sVizei(numValueOf.intValue());
        } else if (numValueOf2 != null) {
            sVizei(numValueOf2.intValue());
        }
    }

    public List fk0tr(p708x9.XbU7b xbU7b, Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(this.i2VlO);
        int i10 = 2;
        calendar2.setFirstDayOfWeek(2);
        calendar2.setTime(calendar.getTime());
        ArrayList arrayList = new ArrayList();
        if (calendar.get(2) == this.cOkM2.get(2)) {
            calendar2.set(5, calendar2.get(5));
        } else {
            calendar2.set(5, 1);
        }
        int firstDayOfWeek = calendar2.getFirstDayOfWeek() - calendar2.get(7);
        if (firstDayOfWeek > 0) {
            firstDayOfWeek -= 7;
        }
        calendar2.add(5, firstDayOfWeek);
        Calendar calendarF4bPf = f4bPf(this.vskcqLTQ);
        Calendar calendarD3penA = d3penA(this.vskcqLTQ);
        while (true) {
            if ((calendar2.get(i10) >= xbU7b.eLbhX59K() + 1 && calendar2.get(1) >= xbU7b.zDWsfFRp()) || calendar2.get(1) > xbU7b.zDWsfFRp()) {
                break;
            }
            p708x9.LNd998w.aXYSYCVY("Building week row starting at %s", calendar2.getTime());
            ArrayList arrayList2 = new ArrayList();
            arrayList.add(arrayList2);
            int i11 = 0;
            while (i11 < 7) {
                Date time = calendar2.getTime();
                boolean z10 = calendar2.get(i10) == xbU7b.eLbhX59K();
                boolean z11 = z10 && wtGiK9b(this.vskcqLTQ, calendar2);
                boolean z12 = z10 && mK94T(calendar2, this.cOkM2, this.sRtu3PUY) && ceTXybVl(time);
                boolean zYdGaB1bU = ydGaB1bU(calendar2, this.kEFka3);
                boolean zWtGiK9b = wtGiK9b(this.pz7TsV, calendar2);
                int i12 = calendar2.get(5);
                p708x9.W7Cnq5 w7Cnq5 = p708x9.W7Cnq5.NONE;
                if (this.vskcqLTQ.size() > 1) {
                    if (ydGaB1bU(calendarF4bPf, calendar2)) {
                        w7Cnq5 = p708x9.W7Cnq5.FIRST;
                    } else if (ydGaB1bU(d3penA(this.vskcqLTQ), calendar2)) {
                        w7Cnq5 = p708x9.W7Cnq5.LAST;
                    } else if (mK94T(calendar2, calendarF4bPf, calendarD3penA)) {
                        w7Cnq5 = p708x9.W7Cnq5.MIDDLE;
                    }
                }
                arrayList2.add(new p708x9.N1vNRFSd(time, z10, z12, z11, zYdGaB1bU, zWtGiK9b, i12, w7Cnq5));
                calendar2.add(5, 1);
                i11++;
                i10 = 2;
            }
            if (calendar2.after(this.sRtu3PUY)) {
                break;
            }
            i10 = 2;
        }
        return arrayList;
    }

    public final boolean gA0EO(Date date, p708x9.N1vNRFSd n1vNRFSd) {
        Calendar calendar = Calendar.getInstance(this.i2VlO);
        calendar.setTime(date);
        setMidnight(calendar);
        Iterator it2 = this.xINpNt2d.iterator();
        while (it2.hasNext()) {
            ((p708x9.N1vNRFSd) it2.next()).qLLw0g(p708x9.W7Cnq5.NONE);
        }
        int i10 = AAnYcst.eszJ2B0a[this.qLTwSRg.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                date = eImdmIyv(date, calendar);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("Unknown selectionMode " + this.qLTwSRg);
                }
                nyeBEo();
            }
        } else if (this.vskcqLTQ.size() > 1) {
            nyeBEo();
        } else if (this.vskcqLTQ.size() == 1 && calendar.before(this.vskcqLTQ.get(0))) {
            nyeBEo();
        }
        if (date != null) {
            if (this.xINpNt2d.size() == 0 || !((p708x9.N1vNRFSd) this.xINpNt2d.get(0)).equals(n1vNRFSd)) {
                this.xINpNt2d.add(n1vNRFSd);
                n1vNRFSd.q1ORKN(true);
            }
            this.vskcqLTQ.add(calendar);
            if (this.qLTwSRg == Lx1jI.RANGE && this.xINpNt2d.size() > 1) {
                Date dateEszJ2B0a = ((p708x9.N1vNRFSd) this.xINpNt2d.get(0)).eszJ2B0a();
                Date dateEszJ2B0a2 = ((p708x9.N1vNRFSd) this.xINpNt2d.get(1)).eszJ2B0a();
                ((p708x9.N1vNRFSd) this.xINpNt2d.get(0)).qLLw0g(p708x9.W7Cnq5.FIRST);
                ((p708x9.N1vNRFSd) this.xINpNt2d.get(1)).qLLw0g(p708x9.W7Cnq5.LAST);
                int indexOfKey = this.vo5p9AUA.getIndexOfKey(myMyVU((Calendar) this.vskcqLTQ.get(1)));
                boolean z10 = false;
                for (int indexOfKey2 = this.vo5p9AUA.getIndexOfKey(myMyVU((Calendar) this.vskcqLTQ.get(0))); indexOfKey2 <= indexOfKey; indexOfKey2++) {
                    Iterator it3 = ((List) this.vo5p9AUA.getValueAtIndex(indexOfKey2)).iterator();
                    while (it3.hasNext()) {
                        p708x9.N1vNRFSd n1vNRFSd2 = null;
                        p708x9.N1vNRFSd n1vNRFSd3 = null;
                        for (p708x9.N1vNRFSd n1vNRFSd4 : (List) it3.next()) {
                            if (n1vNRFSd4.eszJ2B0a().after(dateEszJ2B0a) && n1vNRFSd4.eszJ2B0a().before(dateEszJ2B0a2) && n1vNRFSd4.osx7Pl0E()) {
                                if (this.fdmP9GD.contains(n1vNRFSd4)) {
                                    n1vNRFSd4.q1ORKN(false);
                                    n1vNRFSd4.uTIfLNK0(true);
                                    n1vNRFSd4.zPJpxWz(false);
                                    this.xINpNt2d.add(n1vNRFSd4);
                                } else {
                                    n1vNRFSd4.q1ORKN(true);
                                    n1vNRFSd4.qLLw0g(p708x9.W7Cnq5.MIDDLE);
                                    this.xINpNt2d.add(n1vNRFSd4);
                                }
                            }
                            if (n1vNRFSd4.zDWsfFRp()) {
                                if (n1vNRFSd2 == null) {
                                    n1vNRFSd2 = n1vNRFSd4;
                                }
                                n1vNRFSd3 = n1vNRFSd4;
                            }
                            if ((!n1vNRFSd4.zDWsfFRp() && n1vNRFSd3 != null && (n1vNRFSd3.aXYSYCVY() == p708x9.W7Cnq5.FIRST || n1vNRFSd3.aXYSYCVY() == p708x9.W7Cnq5.MIDDLE)) || (z10 && n1vNRFSd4.eszJ2B0a().before(dateEszJ2B0a2))) {
                                n1vNRFSd4.qLLw0g(p708x9.W7Cnq5.EXTEND);
                                this.xINpNt2d.add(n1vNRFSd4);
                                z10 = true;
                            }
                        }
                    }
                }
            }
        }
        rrOpSI();
        return date != null;
    }

    public List<Object> getDecorators() {
        return this.tEbMphw;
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
            arrayList.add(((p708x9.N1vNRFSd) it2.next()).eszJ2B0a());
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final void m7KrVcu(int i10, boolean z10) {
        post(new MY3jR(i10, z10));
    }

    public final String myMyVU(Calendar calendar) {
        return calendar.get(1) + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + calendar.get(2);
    }

    public final void nyeBEo() {
        for (p708x9.N1vNRFSd n1vNRFSd : this.xINpNt2d) {
            n1vNRFSd.q1ORKN(false);
            if (this.fdmP9GD.contains(n1vNRFSd)) {
                n1vNRFSd.uTIfLNK0(false);
                n1vNRFSd.zPJpxWz(true);
            }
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

    public final void rrOpSI() {
        if (getAdapter() == null) {
            setAdapter((ListAdapter) this.njNibPNp);
        }
        this.njNibPNp.notifyDataSetChanged();
    }

    public final void sVizei(int i10) {
        m7KrVcu(i10, false);
    }

    public void setCustomDayView(p708x9.MY3jR mY3jR) {
        this.vzUOf = mY3jR;
        GU39Hcg gU39Hcg = this.njNibPNp;
        if (gU39Hcg != null) {
            gU39Hcg.notifyDataSetChanged();
        }
    }

    public void setDateTypeface(Typeface typeface) {
        this.egwiL = Typeface.create("sans-serif", 0);
        rrOpSI();
    }

    public void setDecorators(List<Object> list) {
        this.tEbMphw = list;
        GU39Hcg gU39Hcg = this.njNibPNp;
        if (gU39Hcg != null) {
            gU39Hcg.notifyDataSetChanged();
        }
    }

    public void setOnInvalidDateSelectedListener(JQAVH jqavh) {
        this.hPPIn = jqavh;
    }

    public void setTitleTypeface(Typeface typeface) {
        this.jac3rpKK = Typeface.create("sans-serif-medium", 0);
        rrOpSI();
    }

    public void setTypeface(Typeface typeface) {
        setTitleTypeface(typeface);
        setDateTypeface(typeface);
    }

    public final String sgXstV(p708x9.XbU7b xbU7b) {
        return xbU7b.zDWsfFRp() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + xbU7b.eLbhX59K();
    }

    public W7Cnq5 z3luKc(Date date, Date date2) {
        return egsKh(date, date2, TimeZone.getDefault(), Locale.getDefault());
    }

    public void setCellClickInterceptor(RFQ3AA8 rfq3aa8) {
    }

    public void setDateSelectableFilter(N1vNRFSd n1vNRFSd) {
    }

    public void setOnDateSelectedListener(HicDZW hicDZW) {
    }
}
