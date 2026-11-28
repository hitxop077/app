package com.google.android.material.datepicker;

import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AXWzg4r {
    public static AtomicReference eszJ2B0a = new AtomicReference();

    public static DateFormat aXYSYCVY(Locale locale) {
        return eLbhX59K("MMMd", locale);
    }

    public static String dUI84(Resources resources, SimpleDateFormat simpleDateFormat) {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(g13xi.Lx1jI.mtrl_picker_text_input_year_abbr);
        String string2 = resources.getString(g13xi.Lx1jI.mtrl_picker_text_input_month_abbr);
        String string3 = resources.getString(g13xi.Lx1jI.mtrl_picker_text_input_day_abbr);
        if (Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage())) {
            pattern = pattern.replaceAll("d+", "d").replaceAll("M+", "M").replaceAll("y+", "y");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    public static DateFormat eLbhX59K(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(q1ORKN());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    public static long eszJ2B0a(long j10) {
        Calendar calendarUTIfLNK0 = uTIfLNK0();
        calendarUTIfLNK0.setTimeInMillis(j10);
        return ivfTYNl(calendarUTIfLNK0).getTimeInMillis();
    }

    public static Calendar ivfTYNl(Calendar calendar) {
        Calendar calendarUYRSwDm = uYRSwDm(calendar);
        Calendar calendarUTIfLNK0 = uTIfLNK0();
        calendarUTIfLNK0.set(calendarUYRSwDm.get(1), calendarUYRSwDm.get(2), calendarUYRSwDm.get(5));
        return calendarUTIfLNK0;
    }

    public static DateFormat mTWLV(Locale locale) {
        return eLbhX59K("yMMMM", locale);
    }

    public static DateFormat oZ7qYn(Locale locale) {
        return eLbhX59K("MMMMEEEEd", locale);
    }

    public static SimpleDateFormat osx7Pl0E() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(zDWsfFRp(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern()), Locale.getDefault());
        simpleDateFormat.setTimeZone(zPJpxWz());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    public static TimeZone q1ORKN() {
        return TimeZone.getTimeZone(p497q7.SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT);
    }

    public static Calendar qLLw0g() {
        Calendar calendarEszJ2B0a = rjljd6i().eszJ2B0a();
        calendarEszJ2B0a.set(11, 0);
        calendarEszJ2B0a.set(12, 0);
        calendarEszJ2B0a.set(13, 0);
        calendarEszJ2B0a.set(14, 0);
        calendarEszJ2B0a.setTimeZone(zPJpxWz());
        return calendarEszJ2B0a;
    }

    public static DateFormat rJCQt16(Locale locale) {
        return eLbhX59K("yMMMMEEEEd", locale);
    }

    public static O5Z56VT6 rjljd6i() {
        O5Z56VT6 o5z56vt6 = (O5Z56VT6) eszJ2B0a.get();
        return o5z56vt6 == null ? O5Z56VT6.eLbhX59K() : o5z56vt6;
    }

    public static Calendar uTIfLNK0() {
        return uYRSwDm(null);
    }

    public static Calendar uYRSwDm(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(zPJpxWz());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    public static DateFormat yxejkub(Locale locale) {
        return eLbhX59K("yMMMd", locale);
    }

    public static String zDWsfFRp(String str) {
        return str.replaceAll("[^dMy/\\-.]", "").replaceAll("d{1,2}", "dd").replaceAll("M{1,2}", "MM").replaceAll("y{1,4}", "yyyy").replaceAll("\\.$", "").replaceAll("My", "M/y");
    }

    public static java.util.TimeZone zPJpxWz() {
        return java.util.TimeZone.getTimeZone(p497q7.SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT);
    }
}
