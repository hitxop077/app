package net.one97.paytm.passbook.utility;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public static final CharSequence dUI84(MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        Integer intOrNull = StringsKt.toIntOrNull(match.getValue());
        if (intOrNull != null) {
            String strOZ7qYn = eszJ2B0a.oZ7qYn(intOrNull.intValue());
            if (strOZ7qYn == null) {
                strOZ7qYn = match.getValue();
            }
            if (strOZ7qYn != null) {
                return strOZ7qYn;
            }
        }
        return match.getValue();
    }

    public final String aXYSYCVY(String str, int i10) {
        return StringsKt.replace$default(str, String.valueOf(i10), new String[]{"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"}[i10] + " ", false, 4, (Object) null);
    }

    public final String eLbhX59K(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        return NUIvmoc.f4bPf(RNKsLmd.eszJ2B0a.jdF33N(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), amount));
    }

    public final String ivfTYNl(String description, String addWordSpace) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(addWordSpace, "addWordSpace");
        return StringsKt.replace(zDWsfFRp(description), addWordSpace, "\n" + addWordSpace, true);
    }

    public final String oZ7qYn(int i10) {
        if (i10 < 0 || i10 > 99) {
            return null;
        }
        String[] strArr = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"};
        String[] strArr2 = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety"};
        if (i10 < 20) {
            return strArr[i10];
        }
        int i11 = i10 % 10;
        if (i11 == 0) {
            return strArr2[i10 / 10];
        }
        return strArr2[i10 / 10] + " " + strArr[i11];
    }

    public final String osx7Pl0E(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        return new Regex("\\d+").replace(description, new Function1() { // from class: net.one97.paytm.passbook.utility.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AAnYcst.dUI84((MatchResult) obj);
            }
        });
    }

    public final String rjljd6i(String displayDateFormat) {
        Intrinsics.checkNotNullParameter(displayDateFormat, "displayDateFormat");
        return StringsKt.contains$default((CharSequence) displayDateFormat, (CharSequence) "MMMM", false, 2, (Object) null) ? displayDateFormat : StringsKt.replace$default(displayDateFormat, "MMM", "MMMM", false, 4, (Object) null);
    }

    public final String zDWsfFRp(String description) {
        Intrinsics.checkNotNullParameter(description, "description");
        String strAXYSYCVY = description;
        for (int i10 = 0; i10 < description.length(); i10++) {
            char cCharAt = description.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                strAXYSYCVY = eszJ2B0a.aXYSYCVY(strAXYSYCVY, Integer.parseInt(String.valueOf(cCharAt)));
            }
        }
        return strAXYSYCVY;
    }
}
