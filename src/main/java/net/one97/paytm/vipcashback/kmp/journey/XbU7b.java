package net.one97.paytm.vipcashback.kmp.journey;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class XbU7b {
    public static final List aXYSYCVY(String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i10 = 0;
        boolean z10 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == '\"' && (i12 == 0 || str.charAt(i12 - 1) != '\\')) {
                z10 = !z10;
            } else if (!z10 && (cCharAt == '{' || cCharAt == '[')) {
                i11++;
            } else if (!z10 && (cCharAt == '}' || cCharAt == ']')) {
                i11--;
            } else if (!z10 && cCharAt == ',' && i11 == 0) {
                String strSubstring = str.substring(i10, i12);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                arrayList.add(StringsKt.trim((CharSequence) strSubstring).toString());
                i10 = i12 + 1;
            }
        }
        String strSubstring2 = str.substring(i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String string = StringsKt.trim((CharSequence) strSubstring2).toString();
        if (string.length() > 0) {
            arrayList.add(string);
        }
        return arrayList;
    }

    public static final String eLbhX59K(String existingJson, String key, String newValue) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(existingJson, "existingJson");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        String string = StringsKt.trim((CharSequence) existingJson).toString();
        if (!StringsKt.startsWith$default(string, "{", false, 2, (Object) null) || !StringsKt.endsWith$default(string, "}", false, 2, (Object) null)) {
            return existingJson;
        }
        String strSubstring2 = string.substring(1, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        if (strSubstring2.length() == 0) {
            return existingJson;
        }
        List<String> listAXYSYCVY = aXYSYCVY(strSubstring2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAXYSYCVY, 10));
        for (String str : listAXYSYCVY) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ':', 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0) {
                String strSubstring3 = str.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                String string2 = StringsKt.trim((CharSequence) strSubstring3).toString();
                if (StringsKt.startsWith$default(string2, "\"", false, 2, (Object) null) && StringsKt.endsWith$default(string2, "\"", false, 2, (Object) null)) {
                    strSubstring = string2.substring(1, string2.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = string2;
                }
                if (Intrinsics.areEqual(strSubstring, key)) {
                    str = string2 + ": " + newValue;
                }
            }
            arrayList.add(str);
        }
        return '{' + CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null) + '}';
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a8  */
    public static final Map eszJ2B0a(String json) {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(json, "json");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = StringsKt.trim((CharSequence) json).toString();
        if (StringsKt.startsWith$default(string, "{", false, 2, (Object) null) && StringsKt.endsWith$default(string, "}", false, 2, (Object) null)) {
            String strSubstring = string.substring(1, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String string2 = StringsKt.trim((CharSequence) strSubstring).toString();
            if (string2.length() == 0) {
                return linkedHashMap;
            }
            for (String str : aXYSYCVY(string2)) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ':', 0, false, 6, (Object) null);
                if (iIndexOf$default >= 0) {
                    String strSubstring2 = str.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    String string3 = StringsKt.trim((CharSequence) strSubstring2).toString();
                    String strSubstring3 = str.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    String string4 = StringsKt.trim((CharSequence) strSubstring3).toString();
                    if (StringsKt.startsWith$default(string3, "\"", false, 2, (Object) null) && StringsKt.endsWith$default(string3, "\"", false, 2, (Object) null)) {
                        string3 = string3.substring(1, string3.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(string3, "substring(...)");
                    }
                    if (Intrinsics.areEqual(string4, SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                        objValueOf = null;
                    } else if (Intrinsics.areEqual(string4, "true")) {
                        objValueOf = Boolean.TRUE;
                    } else if (Intrinsics.areEqual(string4, SDKConstants.FALSE)) {
                        objValueOf = Boolean.FALSE;
                    } else if (StringsKt.startsWith$default(string4, "\"", false, 2, (Object) null)) {
                        objValueOf = string4.substring(1, string4.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(objValueOf, "substring(...)");
                    } else if (StringsKt.contains$default((CharSequence) string4, (CharSequence) ".", false, 2, (Object) null)) {
                        objValueOf = StringsKt.toDoubleOrNull(string4);
                    } else {
                        Object longOrNull = StringsKt.toLongOrNull(string4);
                        if (longOrNull == null) {
                            Integer intOrNull = StringsKt.toIntOrNull(string4);
                            if (intOrNull != null) {
                                objValueOf = Long.valueOf(intOrNull.intValue());
                            } else {
                                objValueOf = null;
                            }
                        } else {
                            objValueOf = longOrNull;
                        }
                    }
                    linkedHashMap.put(string3, objValueOf);
                }
            }
        }
        return linkedHashMap;
    }
}
