package Gd;

import Hd.RFQ3AA8;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final String aXYSYCVY(String str) {
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        String strELbhX59K = mY3jR.eLbhX59K(str);
        if (strELbhX59K != null && mY3jR.aXYSYCVY(strELbhX59K)) {
            return strELbhX59K;
        }
        return null;
    }

    public final Hd.AAnYcst dUI84(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String string = StringsKt.trim((CharSequence) raw).toString();
        if (string.length() != 0) {
            for (int i10 = 0; i10 < string.length(); i10++) {
                char cCharAt = string.charAt(i10);
                if (!CharsKt.isWhitespace(cCharAt) && !eszJ2B0a.ivfTYNl(cCharAt)) {
                }
            }
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, ':', 0, false, 6, (Object) null);
            if (iIndexOf$default <= 0) {
                return new Hd.AAnYcst.C0072AAnYcst(RFQ3AA8.MALFORMED, null, 2, null);
            }
            String strSubstring = string.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (!osx7Pl0E(strSubstring)) {
                return new Hd.AAnYcst.C0072AAnYcst(RFQ3AA8.MALFORMED, null, 2, null);
            }
            String strSubstring2 = string.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (!StringsKt.startsWith$default(strSubstring2, "//", false, 2, (Object) null)) {
                return new Hd.AAnYcst.C0072AAnYcst(RFQ3AA8.MALFORMED, null, 2, null);
            }
            String strSubstring3 = strSubstring2.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            String strEszJ2B0a = eszJ2B0a(strSubstring3);
            if (strEszJ2B0a.length() == 0) {
                return new Hd.AAnYcst.C0072AAnYcst(RFQ3AA8.EMPTY_HOST, null, 2, null);
            }
            if (StringsKt.contains$default((CharSequence) strEszJ2B0a, '@', false, 2, (Object) null)) {
                return new Hd.AAnYcst.C0072AAnYcst(RFQ3AA8.USER_INFO_PRESENT, aXYSYCVY(StringsKt.substringAfterLast$default(strEszJ2B0a, '@', (String) null, 2, (Object) null)));
            }
            if (StringsKt.contains$default((CharSequence) strEszJ2B0a, ':', false, 2, (Object) null)) {
                return new Hd.AAnYcst.C0072AAnYcst(RFQ3AA8.EXPLICIT_PORT, aXYSYCVY(StringsKt.substringBefore$default(strEszJ2B0a, ':', (String) null, 2, (Object) null)));
            }
            MY3jR mY3jR = MY3jR.eszJ2B0a;
            if (!mY3jR.aXYSYCVY(strEszJ2B0a)) {
                return new Hd.AAnYcst.C0072AAnYcst(RFQ3AA8.MALFORMED, null, 2, null);
            }
            String strELbhX59K = mY3jR.eLbhX59K(strEszJ2B0a);
            if (strELbhX59K == null) {
                return new Hd.AAnYcst.C0072AAnYcst(RFQ3AA8.EMPTY_HOST, null, 2, null);
            }
            String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return new Hd.AAnYcst.MY3jR(new Hd.MY3jR(lowerCase, strELbhX59K, rjljd6i(string)));
        }
        return new Hd.AAnYcst.C0072AAnYcst(RFQ3AA8.MALFORMED, null, 2, null);
    }

    public final int eLbhX59K(char c10) {
        Integer numDigitToIntOrNull = CharsKt.digitToIntOrNull(c10, 16);
        if (numDigitToIntOrNull != null) {
            return numDigitToIntOrNull.intValue();
        }
        return -1;
    }

    public final String eszJ2B0a(String str) {
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt == '/' || cCharAt == '?' || cCharAt == '#') {
                break;
            }
            i10++;
        }
        if (i10 < 0) {
            return str;
        }
        String strSubstring = str.substring(0, i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean ivfTYNl(char c10) {
        return c10 < ' ' || c10 == 127;
    }

    public final String oZ7qYn(String value) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(value, "value");
        if (!StringsKt.contains$default((CharSequence) value, '%', false, 2, (Object) null)) {
            return value;
        }
        ArrayList arrayList = new ArrayList(value.length());
        int i10 = 0;
        while (i10 < value.length()) {
            char cCharAt = value.charAt(i10);
            if (cCharAt == '%') {
                int i11 = i10 + 3;
                if (i11 <= value.length()) {
                    int iELbhX59K = eLbhX59K(value.charAt(i10 + 1));
                    int iELbhX59K2 = eLbhX59K(value.charAt(i10 + 2));
                    if (iELbhX59K >= 0 && iELbhX59K2 >= 0) {
                        arrayList.add(Byte.valueOf((byte) (iELbhX59K2 | (iELbhX59K << 4))));
                        i10 = i11;
                    }
                }
                return value;
            }
            for (byte b10 : StringsKt.encodeToByteArray(String.valueOf(cCharAt))) {
                arrayList.add(Byte.valueOf(b10));
            }
            i10++;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(StringsKt.decodeToString$default(CollectionsKt.toByteArray(arrayList), 0, 0, true, 3, null));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Object obj = value;
        if (!Result.m435isFailureimpl(objM429constructorimpl)) {
            obj = objM429constructorimpl;
        }
        return (String) obj;
    }

    public final boolean osx7Pl0E(String str) {
        if (str.length() == 0 || !zDWsfFRp(str.charAt(0))) {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (!eszJ2B0a.zDWsfFRp(cCharAt) && (('0' > cCharAt || cCharAt >= ':') && cCharAt != '+' && cCharAt != '-' && cCharAt != '.')) {
                return false;
            }
        }
        return true;
    }

    public final String rjljd6i(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strSubstringBefore$default = StringsKt.substringBefore$default(raw, '#', (String) null, 2, (Object) null);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strSubstringBefore$default, '?', 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return null;
        }
        String strSubstring = strSubstringBefore$default.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean zDWsfFRp(char c10) {
        if ('a' > c10 || c10 >= '{') {
            return 'A' <= c10 && c10 < '[';
        }
        return true;
    }

    public final List zPJpxWz(String query) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(query, "query");
        List<String> listSplit$default = StringsKt.split$default((CharSequence) query, new char[]{Typography.amp}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (String str : listSplit$default) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '=', 0, false, 6, (Object) null);
            if (iIndexOf$default < 0) {
                strSubstring = null;
            } else {
                strSubstring = str.substring(iIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
