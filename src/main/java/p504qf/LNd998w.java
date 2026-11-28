package p504qf;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public final Pair eszJ2B0a(String cleanedText, String formattedText, String unformattedText, int i10) {
        Intrinsics.checkNotNullParameter(cleanedText, "cleanedText");
        Intrinsics.checkNotNullParameter(formattedText, "formattedText");
        Intrinsics.checkNotNullParameter(unformattedText, "unformattedText");
        if (StringsKt.endsWith$default((CharSequence) cleanedText, '.', false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) formattedText, '.', false, 2, (Object) null)) {
            formattedText = formattedText + ".";
        }
        String str = StringsKt.isBlank(formattedText) ? null : formattedText;
        if (str == null) {
            str = "0";
        }
        String strSubstring = unformattedText.substring(0, RangesKt.coerceAtMost(i10, unformattedText.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        int i11 = 0;
        for (int i12 = 0; i12 < strSubstring.length(); i12++) {
            if (strSubstring.charAt(i12) == ',') {
                i11++;
            }
        }
        int i13 = i10 - i11;
        int length = str.length();
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            char cCharAt = str.charAt(i16);
            if (i14 >= i13 && cCharAt != ',') {
                break;
            }
            i15++;
            if (Character.isDigit(cCharAt) || cCharAt == '.') {
                i14++;
            }
        }
        return new Pair(str, Integer.valueOf(i15));
    }
}
