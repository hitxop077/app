package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QeEV5ji {
    public static final QeEV5ji eszJ2B0a = new QeEV5ji();
    public static final String[] aXYSYCVY = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    public static final String[] eLbhX59K = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

    public final String aXYSYCVY(String num) {
        String strELbhX59K;
        Intrinsics.checkNotNullParameter(num, "num");
        try {
            String strReplace$default = StringsKt.replace$default(num, ",", "", false, 4, (Object) null);
            if (strReplace$default != null && strReplace$default.length() != 0) {
                if (StringsKt.indexOf$default((CharSequence) strReplace$default, ".", 0, false, 6, (Object) null) == -1) {
                    return eszJ2B0a(Long.parseLong(strReplace$default));
                }
                String strSubstring = strReplace$default.substring(0, StringsKt.indexOf$default((CharSequence) strReplace$default, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = strReplace$default.substring(StringsKt.indexOf$default((CharSequence) strReplace$default, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String strEszJ2B0a = !TextUtils.isEmpty(strSubstring) ? eszJ2B0a(Long.parseLong(strSubstring)) : "";
                if (StringsKt.equals(".", strSubstring2, true) || TextUtils.isEmpty(strSubstring2)) {
                    strELbhX59K = "";
                } else {
                    String strSubstring3 = strSubstring2.substring(StringsKt.indexOf$default((CharSequence) strSubstring2, ".", 0, false, 6, (Object) null) + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    if (strSubstring3.length() == 1) {
                        strSubstring3 = strSubstring3 + "0";
                    }
                    strELbhX59K = eLbhX59K(Long.parseLong(strSubstring3));
                    if (!TextUtils.isEmpty(strELbhX59K)) {
                        if (StringsKt.equals(strSubstring, "-0", true)) {
                            strELbhX59K = "Minus " + strELbhX59K + " Paise";
                        } else {
                            strELbhX59K = strELbhX59K + " Paise";
                        }
                    }
                }
                if (strELbhX59K.length() == 0) {
                    return strEszJ2B0a;
                }
                if (strEszJ2B0a.length() == 0) {
                    return strELbhX59K;
                }
                return strEszJ2B0a + " and " + strELbhX59K;
            }
            return "";
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return "";
        }
    }

    public final String eLbhX59K(long j10) {
        return eszJ2B0a(j10);
    }

    public final String eszJ2B0a(long j10) {
        if (j10 < 0) {
            return "Minus " + eszJ2B0a(-j10);
        }
        if (j10 < 20) {
            return aXYSYCVY[(int) j10];
        }
        if (j10 < 100) {
            long j11 = 10;
            String str = eLbhX59K[(int) (j10 / j11)];
            long j12 = j10 % j11;
            return str + (j12 != 0 ? " " : "") + aXYSYCVY[(int) j12];
        }
        if (j10 < 1000) {
            long j13 = 100;
            String str2 = aXYSYCVY[(int) (j10 / j13)];
            long j14 = j10 % j13;
            return str2 + " Hundred" + (j14 != 0 ? " " : "") + eszJ2B0a(j14);
        }
        if (j10 < 100000) {
            long j15 = 1000;
            return eszJ2B0a(j10 / j15) + " Thousand" + (j10 % ((long) ModuleDescriptor.MODULE_VERSION) != 0 ? " " : "") + eszJ2B0a(j10 % j15);
        }
        if (j10 < 10000000) {
            long j16 = 100000;
            String strEszJ2B0a = eszJ2B0a(j10 / j16);
            long j17 = j10 % j16;
            return strEszJ2B0a + " Lakh" + (j17 != 0 ? " " : "") + eszJ2B0a(j17);
        }
        long j18 = 10000000;
        String strEszJ2B0a2 = eszJ2B0a(j10 / j18);
        long j19 = j10 % j18;
        return strEszJ2B0a2 + " Crore" + (j19 != 0 ? " " : "") + eszJ2B0a(j19);
    }
}
