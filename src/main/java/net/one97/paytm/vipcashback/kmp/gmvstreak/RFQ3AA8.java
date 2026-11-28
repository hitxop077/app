package net.one97.paytm.vipcashback.kmp.gmvstreak;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class RFQ3AA8 {
    public static final int dUI84(String str) {
        int iIndexOf$default;
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, "\"attemptsUsed\"", 0, false, 6, (Object) null);
        if (iIndexOf$default2 < 0 || (iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ':', iIndexOf$default2 + 14, false, 4, (Object) null)) < 0) {
            return 0;
        }
        String strSubstring = str.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string = StringsKt.trimStart((CharSequence) strSubstring).toString();
        int length = string.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = string.charAt(i10);
            if (cCharAt != '-' && !Character.isDigit(cCharAt)) {
                string = string.substring(0, i10);
                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                break;
            }
        }
        Integer intOrNull = StringsKt.toIntOrNull(string);
        if (intOrNull != null) {
            return RangesKt.coerceAtLeast(intOrNull.intValue(), 0);
        }
        return 0;
    }

    public static final String eLbhX59K(String str) {
        return StringsKt.replace$default(StringsKt.replace$default(str, "\\", "\\\\", false, 4, (Object) null), "\"", "\\\"", false, 4, (Object) null);
    }

    public static final int ivfTYNl(String str, int i10) {
        while (i10 < str.length()) {
            if (str.charAt(i10) == '\"' && str.charAt(i10 - 1) != '\\') {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final String mTWLV(String existingJson, String offerTag, int i10) {
        Intrinsics.checkNotNullParameter(existingJson, "existingJson");
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        Map mutableMap = MapsKt.toMutableMap(osx7Pl0E(existingJson));
        mutableMap.put(offerTag, Integer.valueOf(RangesKt.coerceAtLeast(i10, 0)));
        return q1ORKN(mutableMap);
    }

    public static final int oZ7qYn(String existingJson, String offerTag) {
        Intrinsics.checkNotNullParameter(existingJson, "existingJson");
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        Integer num = (Integer) osx7Pl0E(existingJson).get(offerTag);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final Map osx7Pl0E(String str) {
        int i10;
        int iIvfTYNl;
        int iZDWsfFRp;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = StringsKt.trim((CharSequence) str).toString();
        int i11 = 0;
        if (StringsKt.startsWith$default(string, "{", false, 2, (Object) null) && StringsKt.endsWith$default(string, "}", false, 2, (Object) null)) {
            String strSubstring = string.substring(1, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String string2 = StringsKt.trim((CharSequence) strSubstring).toString();
            if (string2.length() == 0) {
                return linkedHashMap;
            }
            while (i11 < string2.length()) {
                while (i11 < string2.length() && (CharsKt.isWhitespace(string2.charAt(i11)) || string2.charAt(i11) == ',')) {
                    i11++;
                }
                if (i11 >= string2.length() || string2.charAt(i11) != '\"' || (iIvfTYNl = ivfTYNl(string2, (i10 = i11 + 1))) < 0) {
                    break;
                }
                String strSubstring2 = string2.substring(i10, iIvfTYNl);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String strYxejkub = yxejkub(strSubstring2);
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string2, '{', iIvfTYNl + 1, false, 4, (Object) null);
                if (iIndexOf$default < 0 || (iZDWsfFRp = zDWsfFRp(string2, iIndexOf$default)) < 0) {
                    break;
                }
                int i12 = iZDWsfFRp + 1;
                String strSubstring3 = string2.substring(iIndexOf$default, i12);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                linkedHashMap.put(strYxejkub, Integer.valueOf(dUI84(strSubstring3)));
                i11 = i12;
            }
        }
        return linkedHashMap;
    }

    public static final String q1ORKN(Map map) {
        if (map.isEmpty()) {
            return "{}";
        }
        return '{' + CollectionsKt.joinToString$default(map.entrySet(), ",", null, null, 0, null, new Function1() { // from class: net.one97.paytm.vipcashback.kmp.gmvstreak.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFQ3AA8.uTIfLNK0((Map.Entry) obj);
            }
        }, 30, null) + '}';
    }

    public static final CharSequence qLLw0g(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        return Typography.quote + ((String) entry.getKey()) + "\": " + uYRSwDm(entry.getValue());
    }

    public static final String rJCQt16(String existingJson, String key, String newValue) {
        String str;
        Intrinsics.checkNotNullParameter(existingJson, "existingJson");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        String string = StringsKt.trim((CharSequence) existingJson).toString();
        if (!StringsKt.startsWith$default(string, "{", false, 2, (Object) null) || !StringsKt.endsWith$default(string, "}", false, 2, (Object) null)) {
            return "{\"" + key + "\": " + newValue + '}';
        }
        if (net.one97.paytm.vipcashback.kmp.journey.XbU7b.eszJ2B0a(string).containsKey(key)) {
            return net.one97.paytm.vipcashback.kmp.journey.XbU7b.eLbhX59K(string, key, newValue);
        }
        String strSubstring = string.substring(1, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string2 = StringsKt.trim((CharSequence) strSubstring).toString();
        if (string2.length() == 0) {
            str = Typography.quote + key + "\": " + newValue;
        } else {
            str = string2 + ",\"" + key + "\": " + newValue;
        }
        return '{' + str + '}';
    }

    public static final CharSequence uTIfLNK0(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        String str = (String) entry.getKey();
        return Typography.quote + eLbhX59K(str) + "\":{\"attemptsUsed\":" + ((Number) entry.getValue()).intValue() + '}';
    }

    public static final String uYRSwDm(Object obj) {
        if (obj == null) {
            return SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        if (obj instanceof Boolean) {
            return String.valueOf(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Long) {
            return String.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof Integer) {
            return String.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof Double) {
            Number number = (Number) obj;
            return number.doubleValue() % 1.0d == 0.0d ? String.valueOf((long) number.doubleValue()) : String.valueOf(number.doubleValue());
        }
        return Typography.quote + StringsKt.replace$default(obj.toString(), "\"", "\\\"", false, 4, (Object) null) + Typography.quote;
    }

    public static final String yxejkub(String str) {
        return StringsKt.replace$default(StringsKt.replace$default(str, "\\\"", "\"", false, 4, (Object) null), "\\\\", "\\", false, 4, (Object) null);
    }

    public static final int zDWsfFRp(String str, int i10) {
        int i11 = 0;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '{') {
                i11++;
            } else if (cCharAt == '}' && (i11 = i11 - 1) == 0) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final String zPJpxWz(String existingJson, String key) {
        Intrinsics.checkNotNullParameter(existingJson, "existingJson");
        Intrinsics.checkNotNullParameter(key, "key");
        String string = StringsKt.trim((CharSequence) existingJson).toString();
        if (!StringsKt.startsWith$default(string, "{", false, 2, (Object) null) || !StringsKt.endsWith$default(string, "}", false, 2, (Object) null)) {
            return "{}";
        }
        Map mapEszJ2B0a = net.one97.paytm.vipcashback.kmp.journey.XbU7b.eszJ2B0a(string);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapEszJ2B0a.entrySet()) {
            if (!Intrinsics.areEqual((String) entry.getKey(), key)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            return "{}";
        }
        return '{' + CollectionsKt.joinToString$default(linkedHashMap.entrySet(), ",", null, null, 0, null, new Function1() { // from class: net.one97.paytm.vipcashback.kmp.gmvstreak.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFQ3AA8.qLLw0g((Map.Entry) obj);
            }
        }, 30, null) + '}';
    }

    public static final String rjljd6i(String str, String offerTag) {
        Intrinsics.checkNotNullParameter(str, RMYshdd.todLhYwjNF);
        Intrinsics.checkNotNullParameter(offerTag, "offerTag");
        Map mutableMap = MapsKt.toMutableMap(osx7Pl0E(str));
        mutableMap.remove(offerTag);
        return q1ORKN(mutableMap);
    }
}
