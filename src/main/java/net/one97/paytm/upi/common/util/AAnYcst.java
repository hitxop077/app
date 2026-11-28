package net.one97.paytm.upi.common.util;

import Z1.RXa.UMYqOM;
import android.text.TextUtils;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AAnYcst {
    public static final String[] eszJ2B0a = {"", "One", "Two", "Three", UMYqOM.KyEjGgHxzZVOD, "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    public static final String[] aXYSYCVY = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

    public static String aXYSYCVY(String str) {
        String strELbhX59K = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(net.one97.paytm.pluginupi.common.utils.VVpVRy.uYRSwDm(str));
        if (strOsx7Pl0E.indexOf(".") == -1) {
            return eszJ2B0a(Long.parseLong(strOsx7Pl0E)).trim();
        }
        String strSubstring = strOsx7Pl0E.substring(0, strOsx7Pl0E.indexOf("."));
        String strSubstring2 = strOsx7Pl0E.substring(strOsx7Pl0E.indexOf("."));
        String strEszJ2B0a = !TextUtils.isEmpty(strSubstring) ? eszJ2B0a(Long.parseLong(strSubstring)) : "";
        if (!".".equalsIgnoreCase(strSubstring2) && !TextUtils.isEmpty(strSubstring2)) {
            String strSubstring3 = strSubstring2.substring(strSubstring2.indexOf(".") + 1);
            if (strSubstring3.length() == 1) {
                strSubstring3 = strSubstring3 + "0";
            }
            strELbhX59K = eLbhX59K(Long.parseLong(strSubstring3));
            if (!TextUtils.isEmpty(strELbhX59K)) {
                strELbhX59K = "and " + strELbhX59K + " Paise";
            }
        }
        if (strELbhX59K.length() != 0) {
            strEszJ2B0a = strEszJ2B0a + " " + strELbhX59K;
        }
        return strEszJ2B0a.trim();
    }

    public static String eLbhX59K(long j10) {
        if (j10 < 0) {
            return "Minus " + eszJ2B0a(-j10);
        }
        if (j10 < 20) {
            return eszJ2B0a[(int) j10];
        }
        if (j10 < 100) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aXYSYCVY[(int) (j10 / 10)]);
            long j11 = j10 % 10;
            sb2.append(j11 != 0 ? " " : "");
            sb2.append(eszJ2B0a[(int) j11]);
            return sb2.toString();
        }
        return eszJ2B0a[(int) (j10 / 100)] + " Hundred" + eszJ2B0a(j10 % 100);
    }

    public static String eszJ2B0a(long j10) {
        if (j10 < 0) {
            return "Minus " + eszJ2B0a(-j10);
        }
        if (j10 < 20) {
            return eszJ2B0a[(int) j10];
        }
        if (j10 < 100) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aXYSYCVY[(int) (j10 / 10)]);
            long j11 = j10 % 10;
            sb2.append(j11 == 0 ? "" : " ");
            sb2.append(eszJ2B0a[(int) j11]);
            return sb2.toString();
        }
        if (j10 < 1000) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(eszJ2B0a[(int) (j10 / 100)]);
            sb3.append(" Hundred");
            long j12 = j10 % 100;
            sb3.append(j12 == 0 ? "" : " ");
            sb3.append(eszJ2B0a(j12));
            return sb3.toString();
        }
        if (j10 < 100000) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(eszJ2B0a(j10 / 1000));
            sb4.append(" Thousand");
            sb4.append(j10 % 10000 == 0 ? "" : " ");
            sb4.append(eszJ2B0a(j10 % 1000));
            return sb4.toString();
        }
        if (j10 >= 10000000) {
            return eszJ2B0a(j10 / 10000000) + " Crore" + eszJ2B0a(j10 % 10000000);
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append(eszJ2B0a(j10 / 100000));
        sb5.append(" Lakh");
        long j13 = j10 % 100000;
        sb5.append(j13 == 0 ? "" : " ");
        sb5.append(eszJ2B0a(j13));
        return sb5.toString();
    }
}
