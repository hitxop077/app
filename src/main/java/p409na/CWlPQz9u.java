package p409na;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import p499qa.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class CWlPQz9u {
    public static final List eszJ2B0a = CollectionsKt.listOf("");

    public static final int aXYSYCVY(String str, int i10, int i11, char c10) {
        int i12 = 0;
        while (true) {
            int i13 = i10 + i12;
            if (i13 >= i11 || str.charAt(i13) != c10) {
                break;
            }
            i12++;
        }
        return i12;
    }

    public static final void dUI84(UjGBKKw ujGBKKw, String str, int i10, int i11, int i12) {
        if (i12 == 1) {
            ujGBKKw.c1pvtY("");
            String strSubstring = str.substring(i10, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            UvR31Td.qLLw0g(ujGBKKw, strSubstring);
            return;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                throw new IllegalArgumentException("Invalid file url: " + str);
            }
            ujGBKKw.c1pvtY("");
            StringBuilder sb2 = new StringBuilder();
            sb2.append('/');
            String strSubstring2 = str.substring(i10, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            sb2.append(strSubstring2);
            UvR31Td.qLLw0g(ujGBKKw, sb2.toString());
            return;
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '/', i10, false, 4, (Object) null);
        if (iIndexOf$default == -1 || iIndexOf$default == i11) {
            String strSubstring3 = str.substring(i10, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            ujGBKKw.c1pvtY(strSubstring3);
        } else {
            String strSubstring4 = str.substring(i10, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
            ujGBKKw.c1pvtY(strSubstring4);
            String strSubstring5 = str.substring(iIndexOf$default, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
            UvR31Td.qLLw0g(ujGBKKw, strSubstring5);
        }
    }

    public static final void eLbhX59K(UjGBKKw ujGBKKw, String str, int i10, int i11) {
        int i12;
        Integer numValueOf = Integer.valueOf(osx7Pl0E(str, i10, i11));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : i11;
        String strSubstring = str.substring(i10, iIntValue);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        ujGBKKw.c1pvtY(strSubstring);
        int i13 = iIntValue + 1;
        if (i13 < i11) {
            String strSubstring2 = str.substring(i13, i11);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            i12 = Integer.parseInt(strSubstring2);
        } else {
            i12 = 0;
        }
        ujGBKKw.eImdmIyv(i12);
    }

    public static final List ivfTYNl() {
        return eszJ2B0a;
    }

    public static final void oZ7qYn(UjGBKKw ujGBKKw, String str, int i10, int i11) {
        if (i10 >= i11 || str.charAt(i10) != '#') {
            return;
        }
        String strSubstring = str.substring(i10 + 1, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        ujGBKKw.rtsRj(strSubstring);
    }

    public static final int osx7Pl0E(String str, int i10, int i11) {
        boolean z10 = false;
        while (i10 < i11) {
            char cCharAt = str.charAt(i10);
            if (cCharAt != ':') {
                if (cCharAt == '[') {
                    z10 = true;
                } else if (cCharAt == ']') {
                    z10 = false;
                }
            } else if (!z10) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final UjGBKKw q1ORKN(UjGBKKw ujGBKKw, String urlString) {
        Intrinsics.checkNotNullParameter(ujGBKKw, "<this>");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        if (StringsKt.isBlank(urlString)) {
            return ujGBKKw;
        }
        try {
            return uTIfLNK0(ujGBKKw, urlString);
        } catch (Throwable th2) {
            throw new QLaNltKD(urlString, th2);
        }
    }

    public static final Unit qLLw0g(UjGBKKw ujGBKKw, String key, List values) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
        ujGBKKw.ivfTYNl().eLbhX59K(key, values);
        return Unit.INSTANCE;
    }

    public static final void rjljd6i(UjGBKKw ujGBKKw, String str, int i10, int i11) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "@", i10, false, 4, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IllegalArgumentException("Invalid mailto url: " + str + ", it should contain '@'.");
        }
        String strSubstring = str.substring(i10, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        ujGBKKw.wtGiK9b(XbU7b.rjljd6i(strSubstring, 0, 0, null, 7, null));
        String strSubstring2 = str.substring(iIndexOf$default + 1, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        ujGBKKw.c1pvtY(strSubstring2);
    }

    public static final UjGBKKw uTIfLNK0(UjGBKKw ujGBKKw, String urlString) {
        int i10;
        int iIntValue;
        Intrinsics.checkNotNullParameter(ujGBKKw, "<this>");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        int length = urlString.length();
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                i11 = -1;
                break;
            }
            if (!CharsKt.isWhitespace(urlString.charAt(i11))) {
                break;
            }
            i11++;
        }
        int length2 = urlString.length() - 1;
        if (length2 < 0) {
            i10 = -1;
            break;
        }
        while (true) {
            int i12 = length2 - 1;
            if (!CharsKt.isWhitespace(urlString.charAt(length2))) {
                i10 = length2;
                break;
            }
            if (i12 < 0) {
                i10 = -1;
                break;
            }
            length2 = i12;
        }
        int i13 = i10 + 1;
        int iZDWsfFRp = zDWsfFRp(urlString, i11, i13);
        if (iZDWsfFRp > 0) {
            String strSubstring = urlString.substring(i11, i11 + iZDWsfFRp);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            ujGBKKw.mK94T(BgOcqi.Companion.eszJ2B0a(strSubstring));
            i11 += iZDWsfFRp + 1;
        }
        int iAXYSYCVY = aXYSYCVY(urlString, i11, i13, '/');
        int iZPJpxWz = i11 + iAXYSYCVY;
        if (Intrinsics.areEqual(ujGBKKw.yxejkub().getName(), "file")) {
            dUI84(ujGBKKw, urlString, iZPJpxWz, i13, iAXYSYCVY);
            return ujGBKKw;
        }
        if (Intrinsics.areEqual(ujGBKKw.yxejkub().getName(), "mailto")) {
            if (iAXYSYCVY != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            rjljd6i(ujGBKKw, urlString, iZPJpxWz, i13);
            return ujGBKKw;
        }
        if (Intrinsics.areEqual(ujGBKKw.yxejkub().getName(), "about")) {
            if (iAXYSYCVY != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strSubstring2 = urlString.substring(iZPJpxWz, i13);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            ujGBKKw.c1pvtY(strSubstring2);
            return ujGBKKw;
        }
        if (Intrinsics.areEqual(ujGBKKw.yxejkub().getName(), "tel")) {
            if (iAXYSYCVY != 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strSubstring3 = urlString.substring(iZPJpxWz, i13);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            ujGBKKw.c1pvtY(strSubstring3);
            return ujGBKKw;
        }
        if (iAXYSYCVY >= 2) {
            while (true) {
                Integer numValueOf = Integer.valueOf(StringsKt.indexOfAny$default((CharSequence) urlString, Bv3FS.aXYSYCVY("@/\\?#"), iZPJpxWz, false, 4, (Object) null));
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                iIntValue = numValueOf != null ? numValueOf.intValue() : i13;
                if (iIntValue >= i13 || urlString.charAt(iIntValue) != '@') {
                    break;
                }
                int iOsx7Pl0E = osx7Pl0E(urlString, iZPJpxWz, iIntValue);
                if (iOsx7Pl0E != -1) {
                    String strSubstring4 = urlString.substring(iZPJpxWz, iOsx7Pl0E);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    ujGBKKw.sMxPLer(strSubstring4);
                    String strSubstring5 = urlString.substring(iOsx7Pl0E + 1, iIntValue);
                    Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                    ujGBKKw.n84TFkA9(strSubstring5);
                } else {
                    String strSubstring6 = urlString.substring(iZPJpxWz, iIntValue);
                    Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                    ujGBKKw.sMxPLer(strSubstring6);
                }
                iZPJpxWz = iIntValue + 1;
            }
            eLbhX59K(ujGBKKw, urlString, iZPJpxWz, iIntValue);
            iZPJpxWz = iIntValue;
        }
        if (iZPJpxWz >= i13) {
            ujGBKKw.bsO5Vo(urlString.charAt(i10) == '/' ? eszJ2B0a : CollectionsKt.emptyList());
            return ujGBKKw;
        }
        ujGBKKw.bsO5Vo(iAXYSYCVY == 0 ? CollectionsKt.dropLast(ujGBKKw.dUI84(), 1) : CollectionsKt.emptyList());
        Integer numValueOf2 = Integer.valueOf(StringsKt.indexOfAny$default((CharSequence) urlString, Bv3FS.aXYSYCVY("?#"), iZPJpxWz, false, 4, (Object) null));
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        int iIntValue2 = num != null ? num.intValue() : i13;
        if (iIntValue2 > iZPJpxWz) {
            String strSubstring7 = urlString.substring(iZPJpxWz, iIntValue2);
            Intrinsics.checkNotNullExpressionValue(strSubstring7, "substring(...)");
            ujGBKKw.bsO5Vo(CollectionsKt.plus((Collection) ((ujGBKKw.dUI84().size() == 1 && ((CharSequence) CollectionsKt.first(ujGBKKw.dUI84())).length() == 0) ? CollectionsKt.emptyList() : ujGBKKw.dUI84()), (Iterable) CollectionsKt.plus((Collection) (iAXYSYCVY == 1 ? eszJ2B0a : CollectionsKt.emptyList()), (Iterable) (Intrinsics.areEqual(strSubstring7, "/") ? eszJ2B0a : StringsKt.split$default((CharSequence) strSubstring7, new char[]{'/'}, false, 0, 6, (Object) null)))));
            iZPJpxWz = iIntValue2;
        }
        if (iZPJpxWz < i13 && urlString.charAt(iZPJpxWz) == '?') {
            iZPJpxWz = zPJpxWz(ujGBKKw, urlString, iZPJpxWz, i13);
        }
        oZ7qYn(ujGBKKw, urlString, iZPJpxWz, i13);
        return ujGBKKw;
    }

    public static final int zDWsfFRp(String str, int i10, int i11) {
        int i12;
        int i13;
        char cCharAt = str.charAt(i10);
        if (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '[')) {
            i12 = i10;
            i13 = i12;
        } else {
            i12 = i10;
            i13 = -1;
        }
        while (i12 < i11) {
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 == ':') {
                if (i13 == -1) {
                    return i12 - i10;
                }
                throw new IllegalArgumentException("Illegal character in scheme at position " + i13);
            }
            if (cCharAt2 == '#' || cCharAt2 == '/' || cCharAt2 == '?') {
                break;
            }
            if (i13 == -1 && (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')))) {
                i13 = i12;
            }
            i12++;
        }
        return -1;
    }

    public static final int zPJpxWz(final UjGBKKw ujGBKKw, String str, int i10, int i11) {
        int i12 = i10 + 1;
        if (i12 == i11) {
            ujGBKKw.nyeBEo(true);
            return i11;
        }
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default((CharSequence) str, '#', i12, false, 4, (Object) null));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            i11 = numValueOf.intValue();
        }
        String strSubstring = str.substring(i12, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        I1KGSb0S.zDWsfFRp(strSubstring, 0, 0, false, 6, null).eLbhX59K(new Function2() { // from class: na.YcaGN
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CWlPQz9u.qLLw0g(ujGBKKw, (String) obj, (List) obj2);
            }
        });
        return i11;
    }
}
