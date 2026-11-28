package net.one97.paytm.pluginupi.common.utils;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ZKBAd {
    public static final void aXYSYCVY(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final String dUI84(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        List<String> listSplit = new Regex(" ").split(str, 0);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listSplit) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        for (String str2 : arrayList) {
            sb2.append(Character.toUpperCase(str2.charAt(0)));
            String strSubstring = str2.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strSubstring.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb2.append(lowerCase);
            sb2.append(" ");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trim((CharSequence) string).toString();
    }

    public static final boolean eLbhX59K(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.equals(str, Hj.NUIvmoc.MY3jR.CURRENT.getType(), true) || StringsKt.equals(str, new Gyx10a.MY3jR.C1876MY3jR(null, 1, 0 == true ? 1 : 0).getAccountTypeValue(), true);
    }

    public static final void eszJ2B0a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final String oZ7qYn(String str, Double d10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (d10 == null || new Regex("^.*[₹,Rs]\\s*[0-9].*").containsMatchIn(str)) {
            return str;
        }
        return str + " ₹" + VVpVRy.egsKh(d10);
    }

    public static final void osx7Pl0E(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final void ivfTYNl(Throwable th2) {
    }

    public static final void zDWsfFRp(Throwable th2) {
    }
}
