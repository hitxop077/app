package com.paytm.android.pd.tomobilenew.reminders;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONObject;
import p554s4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[N1vNRFSd.values().length];
            try {
                iArr[N1vNRFSd.DUE_TODAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N1vNRFSd.OVERDUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N1vNRFSd.UPCOMING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[N1vNRFSd.ALREADY_PAID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[N1vNRFSd.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final boolean osx7Pl0E(Date date, Date date2) {
        if (date2 == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, -7);
        return date2.compareTo(calendar.getTime()) >= 0 && date2.compareTo(date) <= 0;
    }

    public static /* synthetic */ Date zDWsfFRp(XbU7b xbU7b, int i10, Long l10, long j10, Date date, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            date = new Date();
        }
        return xbU7b.eLbhX59K(i10, l10, j10, date);
    }

    public final HicDZW aXYSYCVY(String str) {
        String strOptString;
        String str2;
        String strOptString2;
        String str3 = "";
        if (str != null) {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("View History");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("Pay Again");
            String strOptString3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("deeplink") : null;
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("text") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("deeplink") : null;
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            String strOptString4 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("text") : null;
            str2 = strOptString4 != null ? strOptString4 : "";
            str3 = strOptString3;
        } else {
            strOptString = "";
            str2 = strOptString;
            strOptString2 = str2;
        }
        return new HicDZW(str3, strOptString2, strOptString, str2);
    }

    public final N1vNRFSd dUI84(Date date, Date date2) {
        if (oZ7qYn(date2, date)) {
            return N1vNRFSd.DUE_TODAY;
        }
        if (date2.compareTo(date) > 0) {
            return N1vNRFSd.OVERDUE;
        }
        return date2.compareTo(eszJ2B0a(date, -7)) >= 0 ? N1vNRFSd.UPCOMING : N1vNRFSd.NONE;
    }

    public final Date eLbhX59K(int i10, Long l10, long j10, Date currentDate) {
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        N1vNRFSd n1vNRFSdIvfTYNl = ivfTYNl(i10, l10, currentDate);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentDate);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j10);
        int i11 = calendar2.get(2);
        int i12 = calendar2.get(1);
        int i13 = calendar2.get(5);
        int i14 = calendar.get(2);
        int i15 = calendar.get(1);
        Object objClone = calendar.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar3 = (Calendar) objClone;
        calendar3.set(5, RangesKt.coerceAtMost(i10, calendar3.getActualMaximum(5)));
        Date time = calendar3.getTime();
        Object objClone2 = calendar3.clone();
        Intrinsics.checkNotNull(objClone2, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar4 = (Calendar) objClone2;
        calendar4.add(2, 1);
        calendar4.set(5, RangesKt.coerceAtMost(i10, calendar4.getActualMaximum(5)));
        Date time2 = calendar4.getTime();
        if (i14 == i11 && i15 == i12) {
            if (i10 <= i13) {
                Intrinsics.checkNotNull(time2);
                return time2;
            }
            if (n1vNRFSdIvfTYNl == N1vNRFSd.ALREADY_PAID) {
                time = time2;
            }
            Intrinsics.checkNotNull(time);
            return time;
        }
        if (calendar.compareTo(calendar2) <= 0) {
            Intrinsics.checkNotNull(time);
            return time;
        }
        int i16 = MY3jR.eszJ2B0a[n1vNRFSdIvfTYNl.ordinal()];
        if (i16 == 1) {
            Intrinsics.checkNotNull(time);
            return time;
        }
        if (i16 == 2) {
            Intrinsics.checkNotNull(time);
            return time;
        }
        if (i16 == 3) {
            Intrinsics.checkNotNull(time);
            return time;
        }
        if (i16 == 4) {
            Intrinsics.checkNotNull(time2);
            return time2;
        }
        if (i16 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        if (calendar.compareTo(calendar3) > 0) {
            time = time2;
        }
        Intrinsics.checkNotNull(time);
        return time;
    }

    public final Date eszJ2B0a(Date date, int i10) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, i10);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    public final N1vNRFSd ivfTYNl(int i10, Long l10, Date date) {
        Calendar calendar = Calendar.getInstance();
        if (date != null) {
            calendar.setTime(date);
        }
        if (date == null) {
            date = new Date();
        }
        Date date2 = l10 != null ? new Date(l10.longValue()) : null;
        Object objClone = calendar.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar2 = (Calendar) objClone;
        calendar2.set(5, RangesKt.coerceAtMost(i10, calendar2.getActualMaximum(5)));
        Date time = calendar2.getTime();
        if (date2 == null) {
            Intrinsics.checkNotNull(time);
            return dUI84(time, date);
        }
        Intrinsics.checkNotNull(time);
        Date dateEszJ2B0a = eszJ2B0a(time, -7);
        Date dateEszJ2B0a2 = eszJ2B0a(time, 30);
        Date dateEszJ2B0a3 = eszJ2B0a(date, 7);
        if (RangesKt.rangeTo(dateEszJ2B0a, dateEszJ2B0a2).contains(date2) && date2.compareTo(date) <= 0) {
            return N1vNRFSd.ALREADY_PAID;
        }
        if (oZ7qYn(date, time) && !osx7Pl0E(time, date2)) {
            return N1vNRFSd.DUE_TODAY;
        }
        if (date.compareTo(time) <= 0 || osx7Pl0E(time, date2)) {
            return (date.compareTo(time) >= 0 || time.compareTo(dateEszJ2B0a3) > 0 || osx7Pl0E(time, date2)) ? N1vNRFSd.NONE : N1vNRFSd.UPCOMING;
        }
        return N1vNRFSd.OVERDUE;
    }

    public final boolean oZ7qYn(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public final String rjljd6i(Long l10, String str) {
        if (l10 == null || str == null) {
            return null;
        }
        return new SimpleDateFormat(str, Locale.getDefault()).format(new Date(l10.longValue()));
    }
}
