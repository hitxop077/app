package com.paytm.contactsSdk.models;

import android.telephony.PhoneNumberUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001¨\u0006\u0003"}, d2 = {"sanitiseNumber", "", "number", "contacts-sdk_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ContactPhoneKt {
    public static final String sanitiseNumber(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strNormalizeNumber = PhoneNumberUtils.normalizeNumber(number);
        String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        Intrinsics.checkNotNull(strNormalizeNumber);
        if (!new Regex("^(?:(?:\\+|0{1,2})91(\\s*[\\-]\\s*)?|[0]?)?[6789]\\d{9}$").matches(strNormalizeNumber)) {
            return "-1";
        }
        String strSubstring = strNormalizeNumber.substring(StringsKt.getLastIndex(strNormalizeNumber) - 9);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        return strSubstring;
    }
}
