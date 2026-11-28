package p625uf;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();
    public static final String[] aXYSYCVY = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    public static final String[] eLbhX59K = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
    public static final int zDWsfFRp = 8;

    public static final String aXYSYCVY(String str) {
        String strELbhX59K = "";
        if (str == null || str.length() == 0) {
            return "";
        }
        String strOsx7Pl0E = ZTkvew3.osx7Pl0E(VVpVRy.uYRSwDm(str));
        Intrinsics.checkNotNull(strOsx7Pl0E);
        if (!StringsKt.contains$default((CharSequence) strOsx7Pl0E, (CharSequence) ".", false, 2, (Object) null)) {
            return StringsKt.trim((CharSequence) eszJ2B0a(Long.parseLong(strOsx7Pl0E))).toString();
        }
        String strSubstring = strOsx7Pl0E.substring(0, StringsKt.indexOf$default((CharSequence) strOsx7Pl0E, ".", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = strOsx7Pl0E.substring(StringsKt.indexOf$default((CharSequence) strOsx7Pl0E, ".", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strEszJ2B0a = strSubstring.length() > 0 ? eszJ2B0a(Long.parseLong(strSubstring)) : "";
        if (!StringsKt.equals(".", strSubstring2, true) && strSubstring2.length() > 0) {
            String strSubstring3 = strSubstring2.substring(StringsKt.indexOf$default((CharSequence) strSubstring2, ".", 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            if (strSubstring3.length() == 1) {
                strSubstring3 = strSubstring3 + "0";
            }
            strELbhX59K = eLbhX59K(Long.parseLong(strSubstring3));
            if (strELbhX59K.length() > 0) {
                strELbhX59K = "and " + strELbhX59K + " Paise";
            }
        }
        if (strELbhX59K.length() == 0) {
            return StringsKt.trim((CharSequence) strEszJ2B0a).toString();
        }
        return StringsKt.trim((CharSequence) (strEszJ2B0a + " " + strELbhX59K)).toString();
    }

    public static final String eLbhX59K(long j10) {
        if (j10 < 0) {
            return "Minus " + eszJ2B0a(-j10);
        }
        if (j10 < 20) {
            return aXYSYCVY[(int) j10];
        }
        String str = "";
        if (j10 < 100) {
            long j11 = 10;
            long j12 = j10 % j11;
            String str2 = eLbhX59K[(int) (j10 / j11)];
            if (j12 != 0) {
                str = " " + aXYSYCVY[(int) j12];
            }
            return str2 + str;
        }
        long j13 = 100;
        long j14 = j10 % j13;
        String str3 = aXYSYCVY[(int) (j10 / j13)];
        if (j14 != 0) {
            str = " " + eszJ2B0a(j14);
        }
        return str3 + " Hundred" + str;
    }

    public static final String eszJ2B0a(long j10) {
        if (j10 < 0) {
            return "Minus " + eszJ2B0a(-j10);
        }
        if (j10 < 20) {
            return aXYSYCVY[(int) j10];
        }
        String str = "";
        if (j10 < 100) {
            long j11 = 10;
            long j12 = j10 % j11;
            String str2 = eLbhX59K[(int) (j10 / j11)];
            if (j12 != 0) {
                str = " " + aXYSYCVY[(int) j12];
            }
            return str2 + str;
        }
        if (j10 < 1000) {
            long j13 = 100;
            long j14 = j10 % j13;
            String str3 = aXYSYCVY[(int) (j10 / j13)];
            if (j14 != 0) {
                str = " " + eszJ2B0a(j14);
            }
            return str3 + " Hundred" + str;
        }
        if (j10 < 100000) {
            long j15 = 1000;
            long j16 = j10 % j15;
            String strEszJ2B0a = eszJ2B0a(j10 / j15);
            if (j10 % ((long) ModuleDescriptor.MODULE_VERSION) != 0) {
                str = " " + eszJ2B0a(j16);
            }
            return strEszJ2B0a + " Thousand" + str;
        }
        if (j10 < 10000000) {
            long j17 = 100000;
            long j18 = j10 % j17;
            String strEszJ2B0a2 = eszJ2B0a(j10 / j17);
            if (j18 != 0) {
                str = " " + eszJ2B0a(j18);
            }
            return strEszJ2B0a2 + " Lakh" + str;
        }
        long j19 = 10000000;
        long j20 = j10 % j19;
        String strEszJ2B0a3 = eszJ2B0a(j10 / j19);
        if (j20 != 0) {
            str = " " + eszJ2B0a(j20);
        }
        return strEszJ2B0a3 + " Crore" + str;
    }
}
