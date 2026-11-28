package net.one97.paytm.passbook.utility;

import android.text.TextUtils;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PGzD6265 {
    public static final PGzD6265 eszJ2B0a = new PGzD6265();
    public static final String[] aXYSYCVY = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    public static final String[] eLbhX59K = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    public static final int zDWsfFRp = 8;

    public final String aXYSYCVY(long j10) {
        if (j10 < 0) {
            return "Minus " + aXYSYCVY(-j10);
        }
        if (j10 < 20) {
            return eLbhX59K[(int) j10];
        }
        if (j10 < 100) {
            long j11 = 10;
            String str = aXYSYCVY[(int) (j10 / j11)];
            long j12 = j10 % j11;
            return str + (j12 != 0 ? " " : "") + eLbhX59K[(int) j12];
        }
        if (j10 < 1000) {
            long j13 = 100;
            String str2 = eLbhX59K[(int) (j10 / j13)];
            long j14 = j10 % j13;
            return str2 + " Hundred" + (j14 != 0 ? " " : "") + aXYSYCVY(j14);
        }
        if (j10 < 100000) {
            long j15 = 1000;
            return aXYSYCVY(j10 / j15) + " Thousand" + (j10 % ((long) ModuleDescriptor.MODULE_VERSION) != 0 ? " " : "") + aXYSYCVY(j10 % j15);
        }
        if (j10 < 10000000) {
            long j16 = 100000;
            String strAXYSYCVY = aXYSYCVY(j10 / j16);
            long j17 = j10 % j16;
            return strAXYSYCVY + " Lakh" + (j17 != 0 ? " " : "") + aXYSYCVY(j17);
        }
        long j18 = 10000000;
        String strAXYSYCVY2 = aXYSYCVY(j10 / j18);
        long j19 = j10 % j18;
        return strAXYSYCVY2 + " Crore" + (j19 != 0 ? " " : "") + aXYSYCVY(j19);
    }

    public final String eLbhX59K(String num) {
        String strEszJ2B0a;
        Intrinsics.checkNotNullParameter(num, "num");
        try {
            String strReplace$default = StringsKt.replace$default(num, ",", "", false, 4, (Object) null);
            if (strReplace$default != null && strReplace$default.length() != 0) {
                if (StringsKt.indexOf$default((CharSequence) strReplace$default, ".", 0, false, 6, (Object) null) == -1) {
                    return aXYSYCVY(Long.parseLong(strReplace$default));
                }
                String strSubstring = strReplace$default.substring(0, StringsKt.indexOf$default((CharSequence) strReplace$default, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = strReplace$default.substring(StringsKt.indexOf$default((CharSequence) strReplace$default, ".", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String strAXYSYCVY = !TextUtils.isEmpty(strSubstring) ? aXYSYCVY(Long.parseLong(strSubstring)) : "";
                if (StringsKt.equals(".", strSubstring2, true) || TextUtils.isEmpty(strSubstring2)) {
                    strEszJ2B0a = "";
                } else {
                    String strSubstring3 = strSubstring2.substring(StringsKt.indexOf$default((CharSequence) strSubstring2, ".", 0, false, 6, (Object) null) + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    if (strSubstring3.length() == 1) {
                        strSubstring3 = strSubstring3 + "0";
                    }
                    strEszJ2B0a = eszJ2B0a(Long.parseLong(strSubstring3));
                    if (!TextUtils.isEmpty(strEszJ2B0a)) {
                        if (StringsKt.equals(strSubstring, "-0", true)) {
                            strEszJ2B0a = "Minus " + strEszJ2B0a + " Paise";
                        } else {
                            strEszJ2B0a = strEszJ2B0a + " Paise";
                        }
                    }
                }
                if (strEszJ2B0a.length() == 0) {
                    return strAXYSYCVY;
                }
                if (strAXYSYCVY.length() == 0) {
                    return strEszJ2B0a;
                }
                return strAXYSYCVY + " and " + strEszJ2B0a;
            }
            return "";
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return "";
        }
    }

    public final String eszJ2B0a(long j10) {
        return aXYSYCVY(j10);
    }
}
