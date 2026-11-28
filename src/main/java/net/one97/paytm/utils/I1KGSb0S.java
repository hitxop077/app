package net.one97.paytm.utils;

import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class I1KGSb0S {
    public static String aXYSYCVY(String str, String str2) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            Date date = simpleDateFormat.parse(str);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str2);
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone(p497q7.SFMiYa.INDIAN_TIME_ZONE));
            return simpleDateFormat2.format(date);
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public static String eLbhX59K(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = "" + Character.toUpperCase(str.charAt(0));
        for (int i10 = 1; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            str2 = str.charAt(i10 - 1) == ' ' ? str2 + Character.toUpperCase(cCharAt) : str2 + Character.toLowerCase(cCharAt);
        }
        return str2;
    }

    public static String eszJ2B0a(int i10) {
        String str;
        int i11 = i10 >= 60 ? i10 / 60 : 0;
        int i12 = i10 % 60;
        if (i11 > 0) {
            str = i11 + "Hrs ";
        } else {
            str = "";
        }
        if (i12 <= 0) {
            return str;
        }
        return str + i12 + "Mins";
    }
}
