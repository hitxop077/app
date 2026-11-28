package p596tg;

import java.io.IOException;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ku.XbU7b;
import net.one97.paytm.oauth.utils.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class VVpVRy {
    public static final VVpVRy eszJ2B0a = new VVpVRy();

    public final String aXYSYCVY(String rawDigits, W7Cnq5 country) throws IOException {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(rawDigits, "rawDigits");
        Intrinsics.checkNotNullParameter(country, "country");
        String strIvfTYNl = ivfTYNl(rawDigits);
        if (strIvfTYNl.length() == 0) {
            return "";
        }
        int[] iArrOsx7Pl0E = country.osx7Pl0E();
        if (iArrOsx7Pl0E.length == 0) {
            return strIvfTYNl;
        }
        for (int i10 : iArrOsx7Pl0E) {
            if (i10 != 0) {
                ArrayList arrayList = new ArrayList(iArrOsx7Pl0E.length);
                for (int i11 : iArrOsx7Pl0E) {
                    arrayList.add(String.valueOf(i11));
                }
                int[] iArrAXYSYCVY = country.aXYSYCVY();
                ArrayList arrayList2 = new ArrayList(iArrAXYSYCVY.length);
                for (int i12 : iArrAXYSYCVY) {
                    arrayList2.add(String.valueOf(i12));
                }
                int size = arrayList2.size();
                for (int i13 = 0; i13 < size; i13++) {
                    Integer intOrNull2 = StringsKt.toIntOrNull((String) arrayList2.get(i13));
                    int iIntValue = intOrNull2 != null ? intOrNull2.intValue() : 0;
                    if (iIntValue > 0) {
                        Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                        int iRtsRj = jg4Z0Io9.rtsRj(i13, arrayList, arrayList2);
                        String str = (String) CollectionsKt.getOrNull(arrayList, i13);
                        int iIntValue2 = (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? 0 : intOrNull.intValue();
                        if (iIntValue == 1) {
                            strIvfTYNl = jg4Z0Io9.zDWsfFRp(jg4Z0Io9.dUI84(strIvfTYNl, iRtsRj), iIntValue2, iRtsRj);
                        } else if (iIntValue == 2) {
                            strIvfTYNl = jg4Z0Io9.osx7Pl0E(strIvfTYNl, iIntValue2, iRtsRj);
                        } else if (iIntValue == 3) {
                            strIvfTYNl = jg4Z0Io9.ivfTYNl(strIvfTYNl, iIntValue2, iRtsRj);
                        }
                    }
                }
                break;
            }
        }
        return strIvfTYNl;
    }

    public final String eLbhX59K(String input, W7Cnq5 country, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(country, "country");
        if (StringsKt.isBlank(input)) {
            return "";
        }
        int iAXYSYCVY = Lx1jI.eszJ2B0a.aXYSYCVY(country);
        String strIvfTYNl = ivfTYNl(StringsKt.replace$default(input, " ", "", false, 4, (Object) null));
        if (z10) {
            String strELbhX59K = country.eLbhX59K();
            if (strELbhX59K.length() > 0 && StringsKt.startsWith$default(strIvfTYNl, strELbhX59K, false, 2, (Object) null) && strIvfTYNl.length() > iAXYSYCVY) {
                strIvfTYNl = StringsKt.removePrefix(strIvfTYNl, (CharSequence) strELbhX59K);
            }
        }
        return StringsKt.take(strIvfTYNl, iAXYSYCVY);
    }

    public final int eszJ2B0a(String input, W7Cnq5 country, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(country, "country");
        if (StringsKt.isBlank(input)) {
            return 0;
        }
        String strIvfTYNl = ivfTYNl(StringsKt.replace$default(input, " ", "", false, 4, (Object) null));
        if (z10) {
            String strELbhX59K = country.eLbhX59K();
            int iAXYSYCVY = Lx1jI.eszJ2B0a.aXYSYCVY(country);
            if (strELbhX59K.length() > 0 && StringsKt.startsWith$default(strIvfTYNl, strELbhX59K, false, 2, (Object) null) && strIvfTYNl.length() > iAXYSYCVY) {
                strIvfTYNl = StringsKt.removePrefix(strIvfTYNl, (CharSequence) strELbhX59K);
            }
        }
        return strIvfTYNl.length();
    }

    public final String ivfTYNl(String input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        StringBuilder sb2 = new StringBuilder();
        int length = input.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = input.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    public final String zDWsfFRp(String number, int i10, String isdCode) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(isdCode, "isdCode");
        if (StringsKt.isBlank(number)) {
            return "";
        }
        String strReplace$default = StringsKt.replace$default(number, " ", "", false, 4, (Object) null);
        if (i10 > 0) {
            String strReplace$default2 = StringsKt.replace$default(strReplace$default, XbU7b.ANY_NON_NULL_MARKER, "", false, 4, (Object) null);
            if (strReplace$default2.length() > i10) {
                String strSubstring = strReplace$default2.substring(strReplace$default2.length() - i10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                strReplace$default = strSubstring;
            } else {
                strReplace$default = strReplace$default2;
            }
        } else if (StringsKt.startsWith$default(strReplace$default, XbU7b.ANY_NON_NULL_MARKER, false, 2, (Object) null) && isdCode.length() > 0) {
            strReplace$default = StringsKt.removePrefix(strReplace$default, (CharSequence) XbU7b.ANY_NON_NULL_MARKER);
            if (StringsKt.startsWith$default(strReplace$default, isdCode, false, 2, (Object) null)) {
                strReplace$default = strReplace$default.substring(isdCode.length());
                Intrinsics.checkNotNullExpressionValue(strReplace$default, "substring(...)");
            }
        }
        return ivfTYNl(strReplace$default);
    }
}
