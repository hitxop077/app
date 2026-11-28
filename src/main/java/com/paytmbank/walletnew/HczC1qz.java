package com.paytmbank.walletnew;

import android.text.TextUtils;
import androidx.navigation.internal.BX.meAnPBps;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HczC1qz {
    public static final String[] eszJ2B0a = {RMYshdd.aUzOPoaUTxyYz, "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", meAnPBps.fefvhrsVGFI, "Eighteen", "Nineteen"};
    public static final String[] aXYSYCVY = {RMYshdd.aUzOPoaUTxyYz, RMYshdd.aUzOPoaUTxyYz, "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

    public static String aXYSYCVY(String str) {
        String strELbhX59K = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.indexOf(".") == -1) {
            return eszJ2B0a(Long.parseLong(str));
        }
        String strSubstring = str.substring(0, str.indexOf("."));
        String strSubstring2 = str.substring(str.indexOf("."));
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
        if (strELbhX59K.length() == 0) {
            return strEszJ2B0a;
        }
        return strEszJ2B0a + " " + strELbhX59K;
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
