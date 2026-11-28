package com.paytmbank.walletnew;

import android.content.Context;
import com.google.gson.Gson;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class F2eIDhA8 {
    public static String aXYSYCVY(double d10) {
        return p497q7.Lx1jI.jdF33N(d10, d10 - Math.floor(d10) != 0.0d ? "##,##,##,##,##0.00" : "##,##,##,##,##0.##");
    }

    public static String eLbhX59K(String str, String str2, String str3) {
        try {
            Date date = new SimpleDateFormat(str, Locale.ENGLISH).parse(str3);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(date.getTime());
            calendar.add(1, 10);
            return new SimpleDateFormat(str2).format(calendar.getTime());
        } catch (Exception unused) {
            return "";
        }
    }

    public static Object eszJ2B0a(Object obj, Class cls) {
        Gson gson = new Gson();
        return gson.fromJson(gson.toJson(obj), cls);
    }

    public static void ivfTYNl(Context context, String str, String str2, ArrayList arrayList, String str3, String str4) {
        if (str == null || context == null) {
            return;
        }
        PassbookHelper.getImplListener().sendNewCustomGTMEventsWithMultipleLabel(context, str, str2, arrayList, str3, str4, "WALLET");
    }

    public static String osx7Pl0E(String str, String str2, String str3) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2);
        try {
            return new SimpleDateFormat(str3).format(simpleDateFormat.parse(str));
        } catch (ParseException unused) {
            return "";
        }
    }

    public static void zDWsfFRp(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        PassbookHelper.getImplListener().sendNewCustomGTMEvents(context, str, str2, str3, str4, str5, str6, str7);
    }
}
