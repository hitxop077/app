package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class O5Z56VT6 {
    public static final O5Z56VT6 eLbhX59K = new O5Z56VT6(null, null);
    public final TimeZone aXYSYCVY;
    public final Long eszJ2B0a;

    public O5Z56VT6(Long l10, TimeZone timeZone) {
        this.eszJ2B0a = l10;
        this.aXYSYCVY = timeZone;
    }

    public static O5Z56VT6 eLbhX59K() {
        return eLbhX59K;
    }

    public Calendar aXYSYCVY(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.eszJ2B0a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }

    public Calendar eszJ2B0a() {
        return aXYSYCVY(this.aXYSYCVY);
    }
}
