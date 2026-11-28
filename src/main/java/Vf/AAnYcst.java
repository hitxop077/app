package Vf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static Function0 eLbhX59K;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new Character[]{' ', '-', '.', '(', ')'});

    public final void aXYSYCVY(Function0 function0) {
        eLbhX59K = function0;
    }

    public final MY3jR dUI84(String str) {
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '@', 0, false, 6, (Object) null);
        if (iLastIndexOf$default <= 0 || iLastIndexOf$default >= StringsKt.getLastIndex(str)) {
            return null;
        }
        int i10 = 0;
        String strSubstring = str.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        for (int i11 = 0; i11 < strSubstring.length(); i11++) {
            if (!Character.isDigit(strSubstring.charAt(i11))) {
                return null;
            }
        }
        String strSubstring2 = str.substring(iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        while (i12 < strSubstring.length()) {
            int i14 = i13 + 1;
            Integer numValueOf = Character.isDigit(strSubstring.charAt(i12)) ? Integer.valueOf(i13) : null;
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
            i12++;
            i13 = i14;
        }
        if (arrayList.size() < 10) {
            return null;
        }
        int size = arrayList.size() - RangesKt.coerceAtMost(4, arrayList.size());
        if (size <= 0) {
            return null;
        }
        char[] charArray = strSubstring.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Number) it2.next()).intValue();
            if (i10 >= size) {
                break;
            }
            charArray[iIntValue] = '*';
            i10++;
        }
        return eszJ2B0a(StringsKt.concatToString(charArray) + strSubstring2);
    }

    public final boolean eLbhX59K() {
        Function0 function0 = eLbhX59K;
        return function0 != null && ((Boolean) function0.invoke()).booleanValue();
    }

    public final MY3jR eszJ2B0a(String str) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '*', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return null;
        }
        return new MY3jR(str, iIndexOf$default, StringsKt.lastIndexOf$default((CharSequence) str, '*', 0, false, 6, (Object) null) + 1);
    }

    public final MY3jR ivfTYNl(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (!eLbhX59K()) {
            return null;
        }
        String string = StringsKt.trim((CharSequence) raw).toString();
        if (StringsKt.isBlank(string) || StringsKt.contains$default((CharSequence) string, '*', false, 2, (Object) null)) {
            return null;
        }
        return StringsKt.contains$default((CharSequence) string, '@', false, 2, (Object) null) ? dUI84(string) : osx7Pl0E(string);
    }

    public final int oZ7qYn(String str, int i10) {
        if (StringsKt.startsWith$default((CharSequence) str, '+', false, 2, (Object) null)) {
            return RangesKt.coerceAtLeast(i10 - 10, 0);
        }
        return 0;
    }

    public final MY3jR osx7Pl0E(String str) {
        int iOZ7qYn;
        int size;
        if (!zDWsfFRp(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i11 < str.length()) {
            int i13 = i12 + 1;
            Integer numValueOf = Character.isDigit(str.charAt(i11)) ? Integer.valueOf(i12) : null;
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
            i11++;
            i12 = i13;
        }
        if (arrayList.size() < 10 || (size = arrayList.size() - (iOZ7qYn = oZ7qYn(str, arrayList.size()))) <= 0) {
            return null;
        }
        if (size > 4) {
            size -= 4;
        }
        if (size <= 0) {
            return null;
        }
        char[] charArray = str.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        int size2 = arrayList.size();
        for (iOZ7qYn = oZ7qYn(str, arrayList.size()); iOZ7qYn < size2 && i10 < size; iOZ7qYn++) {
            charArray[((Number) arrayList.get(iOZ7qYn)).intValue()] = '*';
            i10++;
        }
        return eszJ2B0a(StringsKt.concatToString(charArray));
    }

    public final boolean zDWsfFRp(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (!Character.isDigit(cCharAt) && cCharAt != '+' && !aXYSYCVY.contains(Character.valueOf(cCharAt))) {
                return false;
            }
        }
        return true;
    }
}
