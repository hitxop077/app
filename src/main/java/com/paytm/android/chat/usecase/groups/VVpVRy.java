package com.paytm.android.chat.usecase.groups;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class VVpVRy {
    public static final String eszJ2B0a(String str) throws UnsupportedEncodingException {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Set<Character> set = StringsKt.toSet("\"#%/<>?@\\^`, ");
        ArrayList arrayList = new ArrayList(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (set.contains(Character.valueOf(cCharAt)) || cCharAt == ' ') {
                String strEncode = URLEncoder.encode(String.valueOf(cCharAt), StandardCharsets.UTF_8.toString());
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                strReplace$default = StringsKt.replace$default(strEncode, ku.XbU7b.ANY_NON_NULL_MARKER, "%20", false, 4, (Object) null);
            } else {
                strReplace$default = String.valueOf(cCharAt);
            }
            arrayList.add(strReplace$default);
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }
}
