package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0000\u001a\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\f2\u0006\u0010\u000e\u001a\u00020\u0007H\u0002\u001a \u0010\u000f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"NUMERIC_PLACEHOLDER", "Lkotlin/text/Regex;", "DEFAULT_FRACTION_DIGITS", "", "numericValueOrZero", "", "raw", "", "formatNumericContent", "value", "pattern", "parseNumberOptions", "Lkotlin/Pair;", "", "placeholder", "formatNumber", "grouping", "fractionDigits", "pow10", "", "n", "groupIndian", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NumericContentFormatKt {
    private static final int DEFAULT_FRACTION_DIGITS = 2;
    private static final Regex NUMERIC_PLACEHOLDER = new Regex("\\{0(?:,[^}]*)?\\}");

    private static final String formatNumber(double d10, boolean z10, int i10) {
        String str = d10 < 0.0d ? Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER : "";
        long jPow10 = pow10(i10);
        long jRint = (long) Math.rint(Math.abs(d10) * jPow10);
        long j10 = jRint / jPow10;
        String strGroupIndian = z10 ? groupIndian(j10) : String.valueOf(j10);
        if (i10 <= 0) {
            return str + strGroupIndian;
        }
        return str + strGroupIndian + "." + StringsKt.padStart(String.valueOf(jRint % jPow10), i10, '0');
    }

    public static final String formatNumericContent(final double d10, String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        if (StringsKt.isBlank(pattern)) {
            pattern = "{0}";
        }
        return NUMERIC_PLACEHOLDER.replace(pattern, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.QZbqw9bE
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NumericContentFormatKt.formatNumericContent$lambda$0(d10, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence formatNumericContent$lambda$0(double d10, MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        Pair<Boolean, Integer> numberOptions = parseNumberOptions(match.getValue());
        return formatNumber(d10, numberOptions.component1().booleanValue(), numberOptions.component2().intValue());
    }

    private static final String groupIndian(long j10) {
        String strValueOf = String.valueOf(j10);
        if (strValueOf.length() <= 3) {
            return strValueOf;
        }
        String strTakeLast = StringsKt.takeLast(strValueOf, 3);
        return StringsKt.reversed((CharSequence) CollectionsKt.joinToString$default(StringsKt.chunked(StringsKt.reversed((CharSequence) StringsKt.dropLast(strValueOf, 3)).toString(), 2), ",", null, null, 0, null, null, 62, null)).toString() + "," + strTakeLast;
    }

    public static final double numericValueOrZero(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        StringBuilder sb2 = new StringBuilder();
        int length = raw.length();
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = raw.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            } else if (cCharAt == '.' && !z10) {
                sb2.append(cCharAt);
                z10 = true;
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Double doubleOrNull = StringsKt.toDoubleOrNull(string);
        if (doubleOrNull != null) {
            return doubleOrNull.doubleValue();
        }
        return 0.0d;
    }

    private static final Pair<Boolean, Integer> parseNumberOptions(String str) {
        int length = 2;
        String str2 = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(str, (CharSequence) "{"), (CharSequence) "}"), new String[]{","}, false, 3, 2, (Object) null), 2);
        boolean z10 = str2 != null && StringsKt.contains$default((CharSequence) str2, (CharSequence) ",", false, 2, (Object) null);
        int iIndexOf$default = str2 != null ? StringsKt.indexOf$default((CharSequence) str2, '.', 0, false, 6, (Object) null) : -1;
        if (str2 != null && iIndexOf$default >= 0) {
            length = (str2.length() - iIndexOf$default) - 1;
        }
        return TuplesKt.to(Boolean.valueOf(z10), Integer.valueOf(length));
    }

    private static final long pow10(int i10) {
        long j10 = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 *= (long) 10;
        }
        return j10;
    }
}
