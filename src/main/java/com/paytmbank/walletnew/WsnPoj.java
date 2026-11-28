package com.paytmbank.walletnew;

import android.text.TextUtils;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class WsnPoj {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static String aXYSYCVY = "₹ ";
    public static String eLbhX59K = "##,##,##,##,###";
    public static String zDWsfFRp = "##,##,##,##,###.";
    public static final int ivfTYNl = 2;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            String str2 = new DecimalFormat(WsnPoj.aXYSYCVY + WsnPoj.eLbhX59K, DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        public final String eLbhX59K(String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            int length = (str.length() - 1) - StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
            String str2 = "";
            if (length == 0) {
                return "00";
            }
            for (int i10 = 0; i10 < length && i10 < WsnPoj.ivfTYNl; i10++) {
                str2 = str2 + "0";
            }
            return str2;
        }

        public final String eszJ2B0a(String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            if (Intrinsics.areEqual(str, ".")) {
                return WsnPoj.aXYSYCVY + ".";
            }
            String str2 = new DecimalFormat(WsnPoj.aXYSYCVY + WsnPoj.zDWsfFRp + eLbhX59K(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        public final String zDWsfFRp(String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            String strReplace = new Regex("[₹, ]").replace(str, "");
            int length = strReplace.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.compare((int) strReplace.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            String strReplace2 = new Regex("^\\s+").replace(strReplace.subSequence(i10, length + 1).toString(), "");
            try {
                if (!TextUtils.isEmpty(strReplace2)) {
                    return StringsKt.contains$default((CharSequence) strReplace2, (CharSequence) ".", false, 2, (Object) null) ? eszJ2B0a(strReplace2) : aXYSYCVY(strReplace2);
                }
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
            return "";
        }

        public MY3jR() {
        }
    }
}
