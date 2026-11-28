package p601tl;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GU39Hcg {
    public static String aXYSYCVY(String str) {
        String strValueOf = "";
        if (TextUtils.isDigitsOnly(str)) {
            return "";
        }
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.trim().split("\\s+");
            int length = strArrSplit.length;
            if (length == 1 && !TextUtils.isEmpty(strArrSplit[0])) {
                return String.valueOf(strArrSplit[0].charAt(0));
            }
            if (length >= 2) {
                strValueOf = TextUtils.isEmpty(strArrSplit[0]) ? "" : String.valueOf(strArrSplit[0].charAt(0));
                if (!TextUtils.isEmpty(strArrSplit[1]) && !Pattern.compile("[^A-Za-z0-9]").matcher(strArrSplit[1]).find()) {
                    return strValueOf + String.valueOf(strArrSplit[1].charAt(0));
                }
            }
        }
        return strValueOf;
    }

    public static String eszJ2B0a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            String[] strArrSplit = str.toLowerCase().split("\\s+");
            for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                String str2 = strArrSplit[i10];
                if (i10 > 0 && str2.length() > 0) {
                    sb2.append(" ");
                }
                sb2.append(str2.length() > 0 ? str2.substring(0, 1).toUpperCase() + str2.substring(1) : str2.toUpperCase());
            }
            return sb2.toString();
        } catch (Exception unused) {
            return str;
        }
    }
}
