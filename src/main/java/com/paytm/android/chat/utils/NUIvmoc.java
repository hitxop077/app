package com.paytm.android.chat.utils;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class NUIvmoc {
    public static void aXYSYCVY(Calendar calendar, int... iArr) {
        for (int i10 : iArr) {
            calendar.set(i10, 0);
        }
    }

    public static String dUI84(long j10, String str) {
        return new SimpleDateFormat(str, Locale.ENGLISH).format(new Date(j10));
    }

    public static String eLbhX59K(long j10) {
        return new SimpleDateFormat("dd/MM/yy", Locale.ENGLISH).format(Long.valueOf(j10));
    }

    public static boolean eszJ2B0a(Long l10) {
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTimeInMillis(l10.longValue());
        calendar2.setTime(new Date());
        calendar2.add(6, -7);
        return calendar.after(calendar2);
    }

    public static String ivfTYNl(long j10) {
        return new SimpleDateFormat("h:mm a", Locale.ENGLISH).format(Long.valueOf(j10));
    }

    public static String mTWLV(long j10) {
        if (j10 < 0 || j10 >= 10) {
            return "" + j10;
        }
        return "0" + j10;
    }

    public static String oZ7qYn(long j10, String str) {
        return new SimpleDateFormat(str).format(new Date(j10));
    }

    public static String osx7Pl0E(String str) {
        return new SimpleDateFormat(str).format(Calendar.getInstance().getTime());
    }

    public static boolean q1ORKN(long j10, long j11) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
        return simpleDateFormat.format(Long.valueOf(j10)).equals(simpleDateFormat.format(Long.valueOf(j11)));
    }

    public static long qLLw0g(int i10) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -i10);
        return calendar.getTime().getTime();
    }

    public static String rjljd6i(long j10) {
        return new SimpleDateFormat("EEEE", Locale.ENGLISH).format(Long.valueOf(j10));
    }

    public static boolean uTIfLNK0(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
        return simpleDateFormat.format(Long.valueOf(j10)).equals(simpleDateFormat.format(Long.valueOf(SFMiYa.eszJ2B0a())));
    }

    public static boolean uYRSwDm(long j10) {
        Calendar calendar = Calendar.getInstance();
        aXYSYCVY(calendar, 11, 12, 13, 14);
        calendar.add(5, -1);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.setTimeInMillis(j10);
        aXYSYCVY(calendar, 11, 12, 13, 14);
        return timeInMillis == calendar.getTimeInMillis();
    }

    public static String yxejkub(long j10) {
        if (j10 <= 0) {
            return "00:00";
        }
        long j11 = j10 / 1000;
        long j12 = j11 / 60;
        if (j11 < 60) {
            return "00:" + mTWLV(j11);
        }
        if (j12 < 60) {
            return mTWLV(j12) + p497q7.SFMiYa.COLON + mTWLV(j11 % 60);
        }
        long j13 = j12 / 60;
        long j14 = j12 % 60;
        return mTWLV(j13) + p497q7.SFMiYa.COLON + mTWLV(j14) + p497q7.SFMiYa.COLON + mTWLV((j11 - (3600 * j13)) - (60 * j14));
    }

    public static String zDWsfFRp(long j10) {
        if (uTIfLNK0(j10)) {
            return ivfTYNl(j10);
        }
        if (uYRSwDm(j10)) {
            return "Yesterday";
        }
        return (!eszJ2B0a(Long.valueOf(j10)) || rjljd6i(j10) == null) ? eLbhX59K(j10) : rjljd6i(j10);
    }

    public static String zPJpxWz(long j10, Context context) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (j10 >= calendar.getTimeInMillis()) {
            return "Today";
        }
        return j10 >= calendar.getTimeInMillis() - BonusExtensionDefaults.MILLIS_PER_DAY ? "Yesterday" : new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH).format(Long.valueOf(j10));
    }
}
