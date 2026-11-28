package com.google.android.material.datepicker;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg {
    public static wodoxfe.N1vNRFSd aXYSYCVY(Long l10, Long l11, SimpleDateFormat simpleDateFormat) {
        if (l10 == null && l11 == null) {
            return wodoxfe.N1vNRFSd.eszJ2B0a(null, null);
        }
        if (l10 == null) {
            return wodoxfe.N1vNRFSd.eszJ2B0a(null, zDWsfFRp(l11.longValue(), simpleDateFormat));
        }
        if (l11 == null) {
            return wodoxfe.N1vNRFSd.eszJ2B0a(zDWsfFRp(l10.longValue(), simpleDateFormat), null);
        }
        Calendar calendarQLLw0g = AXWzg4r.qLLw0g();
        Calendar calendarUTIfLNK0 = AXWzg4r.uTIfLNK0();
        calendarUTIfLNK0.setTimeInMillis(l10.longValue());
        Calendar calendarUTIfLNK1 = AXWzg4r.uTIfLNK0();
        calendarUTIfLNK1.setTimeInMillis(l11.longValue());
        if (simpleDateFormat != null) {
            return wodoxfe.N1vNRFSd.eszJ2B0a(simpleDateFormat.format(new Date(l10.longValue())), simpleDateFormat.format(new Date(l11.longValue())));
        }
        if (calendarUTIfLNK0.get(1) == calendarUTIfLNK1.get(1)) {
            return calendarUTIfLNK0.get(1) == calendarQLLw0g.get(1) ? wodoxfe.N1vNRFSd.eszJ2B0a(dUI84(l10.longValue(), Locale.getDefault()), dUI84(l11.longValue(), Locale.getDefault())) : wodoxfe.N1vNRFSd.eszJ2B0a(dUI84(l10.longValue(), Locale.getDefault()), uYRSwDm(l11.longValue(), Locale.getDefault()));
        }
        return wodoxfe.N1vNRFSd.eszJ2B0a(uYRSwDm(l10.longValue(), Locale.getDefault()), uYRSwDm(l11.longValue(), Locale.getDefault()));
    }

    public static String dUI84(long j10, Locale locale) {
        return AXWzg4r.aXYSYCVY(locale).format(new Date(j10));
    }

    public static String eLbhX59K(long j10) {
        return zDWsfFRp(j10, null);
    }

    public static wodoxfe.N1vNRFSd eszJ2B0a(Long l10, Long l11) {
        return aXYSYCVY(l10, l11, null);
    }

    public static String ivfTYNl(Context context, long j10, boolean z10, boolean z11, boolean z12) {
        String strZPJpxWz = zPJpxWz(j10);
        if (z10) {
            strZPJpxWz = String.format(context.getString(g13xi.Lx1jI.mtrl_picker_today_description), strZPJpxWz);
        }
        if (z11) {
            return String.format(context.getString(g13xi.Lx1jI.mtrl_picker_start_date_description), strZPJpxWz);
        }
        return z12 ? String.format(context.getString(g13xi.Lx1jI.mtrl_picker_end_date_description), strZPJpxWz) : strZPJpxWz;
    }

    public static String mTWLV(long j10, Locale locale) {
        return AXWzg4r.rJCQt16(locale).format(new Date(j10));
    }

    public static String oZ7qYn(long j10) {
        return rjljd6i(j10, Locale.getDefault());
    }

    public static String osx7Pl0E(long j10) {
        return dUI84(j10, Locale.getDefault());
    }

    public static String q1ORKN(long j10) {
        return AXWzg4r.mTWLV(Locale.getDefault()).format(new Date(j10));
    }

    public static String qLLw0g(Context context, int i10) {
        return AXWzg4r.qLLw0g().get(1) == i10 ? String.format(context.getString(g13xi.Lx1jI.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i10)) : String.format(context.getString(g13xi.Lx1jI.mtrl_picker_navigate_to_year_description), Integer.valueOf(i10));
    }

    public static boolean rJCQt16(long j10) {
        Calendar calendarQLLw0g = AXWzg4r.qLLw0g();
        Calendar calendarUTIfLNK0 = AXWzg4r.uTIfLNK0();
        calendarUTIfLNK0.setTimeInMillis(j10);
        return calendarQLLw0g.get(1) == calendarUTIfLNK0.get(1);
    }

    public static String rjljd6i(long j10, Locale locale) {
        return AXWzg4r.oZ7qYn(locale).format(new Date(j10));
    }

    public static String uTIfLNK0(long j10) {
        return uYRSwDm(j10, Locale.getDefault());
    }

    public static String uYRSwDm(long j10, Locale locale) {
        return AXWzg4r.yxejkub(locale).format(new Date(j10));
    }

    public static String yxejkub(long j10) {
        return mTWLV(j10, Locale.getDefault());
    }

    public static String zDWsfFRp(long j10, SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            return simpleDateFormat.format(new Date(j10));
        }
        return rJCQt16(j10) ? osx7Pl0E(j10) : uTIfLNK0(j10);
    }

    public static String zPJpxWz(long j10) {
        return rJCQt16(j10) ? oZ7qYn(j10) : yxejkub(j10);
    }
}
