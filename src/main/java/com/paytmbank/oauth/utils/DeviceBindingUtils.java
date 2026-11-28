package com.paytmbank.oauth.utils;

import Ac.RFQ3AA8;
import D8.MY3jR;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ku.XbU7b;
import p765z8.Country;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000bJ,\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0002J\u0018\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J \u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J \u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J \u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/paytmbank/oauth/utils/DeviceBindingUtils;", "", "<init>", "()V", "delimitersMap", "", "", "", "formatMobileNumber", "phoneNumber", "isoCode", "formatMobileNumber$oauth_consumerAppRelease", "getPatternStartIndex", "currentDelimiterIndex", "patternList", "", "delimiterList", "checkAndAddOpeningBracket", "inputText", "patternStartIndex", "checkAndAddClosingBracket", "patternLength", "checkAndAddForSpace", "checkAndAddForHyphen", "getDelimiterLength", "delimiter", "setDebExist", "", "value", "", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceBindingUtils {
    public static final DeviceBindingUtils INSTANCE = new DeviceBindingUtils();
    private static final Map<Integer, String> delimitersMap = MapsKt.mapOf(TuplesKt.to(1, "("), TuplesKt.to(2, " "), TuplesKt.to(3, RFQ3AA8.GTM_CONSTANTS_SEPERATER));

    private DeviceBindingUtils() {
    }

    private final String checkAndAddClosingBracket(String inputText, int patternLength, int patternStartIndex) {
        int i10 = patternLength + patternStartIndex + 1;
        if (inputText.length() < i10 || !StringsKt.equals(String.valueOf(inputText.charAt(patternStartIndex)), "(", true)) {
            return inputText;
        }
        if (inputText.length() == i10) {
            return inputText + ") ";
        }
        if (inputText.length() <= i10 || StringsKt.equals(String.valueOf(inputText.charAt(i10)), ")", true)) {
            return inputText;
        }
        String strSubstring = inputText.substring(0, i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = inputText.substring(i10, inputText.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + ") " + strSubstring2;
    }

    private final String checkAndAddForHyphen(String inputText, int patternLength, int patternStartIndex) {
        int i10 = patternLength + patternStartIndex;
        if (inputText.length() == i10) {
            return inputText + RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        }
        if (inputText.length() <= i10 || StringsKt.equals(String.valueOf(inputText.charAt(i10)), RFQ3AA8.GTM_CONSTANTS_SEPERATER, true)) {
            return inputText;
        }
        if (patternStartIndex > 0) {
            String strSubstring = inputText.substring(0, i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = inputText.substring(i10, inputText.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return strSubstring + RFQ3AA8.GTM_CONSTANTS_SEPERATER + strSubstring2;
        }
        String strSubstring3 = inputText.substring(patternStartIndex, i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = inputText.substring(i10, inputText.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return strSubstring3 + RFQ3AA8.GTM_CONSTANTS_SEPERATER + strSubstring4;
    }

    private final String checkAndAddForSpace(String inputText, int patternLength, int patternStartIndex) {
        int i10 = patternStartIndex + patternLength;
        if (inputText.length() == i10) {
            return inputText + " ";
        }
        if (inputText.length() <= i10 || StringsKt.equals(String.valueOf(inputText.charAt(i10)), " ", true)) {
            return inputText;
        }
        if (patternStartIndex > 0) {
            String strSubstring = inputText.substring(0, i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = inputText.substring(i10, inputText.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return strSubstring + " " + strSubstring2;
        }
        String strSubstring3 = inputText.substring(patternStartIndex, patternLength);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = inputText.substring(i10, inputText.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return strSubstring3 + " " + strSubstring4;
    }

    private final String checkAndAddOpeningBracket(String inputText, int patternStartIndex) {
        if (inputText.length() <= 0 || StringsKt.equals(String.valueOf(inputText.charAt(patternStartIndex)), "(", true)) {
            return inputText;
        }
        return "(" + inputText;
    }

    private final int getDelimiterLength(int delimiter) {
        String str = delimitersMap.get(Integer.valueOf(delimiter));
        if (str == null) {
            return 0;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == 32) {
            return !str.equals(" ") ? 0 : 1;
        }
        if (iHashCode != 40) {
            return (iHashCode == 45 && str.equals(RFQ3AA8.GTM_CONSTANTS_SEPERATER)) ? 1 : 0;
        }
        return !str.equals("(") ? 0 : 3;
    }

    private final int getPatternStartIndex(int currentDelimiterIndex, List<String> patternList, List<String> delimiterList) {
        if (currentDelimiterIndex == 0) {
            return 0;
        }
        int i10 = 1;
        if (1 > currentDelimiterIndex) {
            return 0;
        }
        int i11 = 0;
        while (true) {
            int i12 = i10 - 1;
            i11 += (patternList.size() > i12 ? Integer.parseInt(patternList.get(i12)) : 0) + getDelimiterLength(Integer.parseInt(delimiterList.get(i12)));
            if (i10 == currentDelimiterIndex) {
                return i11;
            }
            i10++;
        }
    }

    public final String formatMobileNumber$oauth_consumerAppRelease(String phoneNumber, String isoCode) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(isoCode, "isoCode");
        Country countryELbhX59K = OAuthUtils.eszJ2B0a.eLbhX59K(isoCode);
        if (countryELbhX59K == null) {
            countryELbhX59K = MY3jR.eszJ2B0a();
        }
        List<String> listSplit$default = StringsKt.split$default((CharSequence) countryELbhX59K.getPattern(), new String[]{RFQ3AA8.GTM_CONSTANTS_SEPERATER}, false, 0, 6, (Object) null);
        List<String> listSplit$default2 = StringsKt.split$default((CharSequence) countryELbhX59K.getDelimiters(), new String[]{RFQ3AA8.GTM_CONSTANTS_SEPERATER}, false, 0, 6, (Object) null);
        int size = listSplit$default2.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = Integer.parseInt(listSplit$default2.get(i10));
            if (i11 > 0) {
                int patternStartIndex = getPatternStartIndex(i10, listSplit$default, listSplit$default2);
                int i12 = listSplit$default.size() > i10 ? Integer.parseInt(listSplit$default.get(i10)) : 0;
                if (i11 == 1) {
                    phoneNumber = checkAndAddClosingBracket(checkAndAddOpeningBracket(phoneNumber, patternStartIndex), i12, patternStartIndex);
                } else if (i11 == 2) {
                    phoneNumber = checkAndAddForSpace(phoneNumber, i12, patternStartIndex);
                } else if (i11 == 3) {
                    phoneNumber = checkAndAddForHyphen(phoneNumber, i12, patternStartIndex);
                }
            }
            i10++;
        }
        return XbU7b.ANY_NON_NULL_MARKER + countryELbhX59K.getIsdCode() + " " + phoneNumber;
    }

    public final void setDebExist(boolean value) {
        OAuthPreferenceHelper.INSTANCE.setDebExist(value);
    }
}
